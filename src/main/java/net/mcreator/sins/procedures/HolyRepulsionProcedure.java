package net.mcreator.sins.procedures;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.EntityEffectCommand;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.skills.MagicScaling;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class HolyRepulsionProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null || entity.level().isClientSide())
			return;

		int level = getSkillLevel(entity, "holy_repulsion");
		double magicPower = entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower;

		// RADIUS: 4 + (level-1) * (20-4)/14
		double radius = 4.0 + (level - 1) * (16.0 / 14.0);

		// DAMAGE: 5 + level * 1.2 + MagicPower / 4.0
		// Base: 5, Level bonus: 1.2 per level, MagicPower bonus: 0.25 per MP
		// MP=100 -> +25, MP=500 -> +125
		double damage = 5.0 + level * 1.2 + magicPower / 4.0;

		// BLIND: 40 + level * 3 тиков (2s -> ~6s)
		int blindTicks = 40 + level * 3;

		// KNOCKBACK: 1.0 + level * 0.03
		double knockback = 1.0 + level * 0.03;

		sendPhoton(entity, "photon:holy_repulsion", 0, 0, 0, radius / 4.0);

		for (LivingEntity target : world.getEntitiesOfClass(LivingEntity.class,
				new AABB(entity.getX() - radius, entity.getY() - radius, entity.getZ() - radius,
						entity.getX() + radius, entity.getY() + radius, entity.getZ() + radius))) {
			if (target == entity)
				continue;
			if (isSameParty(entity, target))
				continue;

			target.hurt(entity.damageSources().magic(), (float) damage);
			target.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, blindTicks, 0, false, true));

			Vec3 push = new Vec3(target.getX() - entity.getX(), 0, target.getZ() - entity.getZ());
			if (push.lengthSqr() < 0.0001) {
				Vec3 look = entity.getLookAngle();
				push = new Vec3(look.x, 0, look.z);
			}

			push = push.normalize().scale(knockback);
			target.push(push.x, 0.2, push.z);
			target.hurtMarked = true;
		}
	}

	private static int getSkillLevel(Entity entity, String skillId) {
		if (entity instanceof Player player) {
			Skill skill = SkillRegistry.getByStringId(skillId);
			if (skill != null)
				return skill.getLevel(player);
		}
		return 1;
	}

	private static boolean isSameParty(Entity source, Entity target) {
		if (!(source instanceof LivingEntity sourceLiving) || !(target instanceof LivingEntity targetLiving))
			return false;

		String teamA = getTeamName(sourceLiving);
		String teamB = getTeamName(targetLiving);
		return !teamA.isEmpty() && teamA.equals(teamB);
	}

	private static String getTeamName(LivingEntity entity) {
		return entity.level().getScoreboard().getPlayersTeam(entity instanceof Player player ? player.getGameProfile().getName() : entity.getStringUUID()) != null
				? entity.level().getScoreboard().getPlayersTeam(entity instanceof Player player ? player.getGameProfile().getName() : entity.getStringUUID()).getName()
				: "";
	}

	private static void sendPhoton(Entity anchor, String effectId, double offX, double offY, double offZ, double scale) {
		try {
			com.lowdragmc.photon.command.EntityEffectCommand command = new com.lowdragmc.photon.command.EntityEffectCommand();
			command.setLocation(ResourceLocation.parse(effectId));
			command.setEntities(List.of(anchor));
			command.setOffset(new Vec3(offX, offY, offZ));
			command.setRotation(Vec3.ZERO);
			command.setScale(new Vec3(scale, scale, scale));
			command.setDelay(0);
			command.setForcedDeath(false);
			command.setAllowMulti(true);
			command.setAutoRotate(com.lowdragmc.photon.client.fx.EntityEffectExecutor.AutoRotate.NONE);
			PacketDistributor.sendToAllPlayers(command);
		} catch (Exception ignored) {
		}
	}
}
