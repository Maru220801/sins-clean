package net.mcreator.sins.procedures;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.skills.MagicScaling;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class DivineChantHoldProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null || entity.level().isClientSide()) return;

		int level = getSkillLevel(entity, "divine_chant");
		double mp = MagicScaling.getMagicPower(entity);

		double radius = 200.0 * MagicScaling.radiusMultiplier(entity);
		double allyManaGain = (4.4 + level * 0.45) * (1.0 + 0.005 * mp);

		// Мана кастера уже списывается системой hold-per-tick (SkillHoldManager).
		sendPhoton(entity, "photon:divine_chant", 0, 0, 0, 1.2 + level * 0.05);

		for (LivingEntity target : world.getEntitiesOfClass(LivingEntity.class,
			new AABB(entity.getX() - radius, entity.getY() - radius, entity.getZ() - radius,
				entity.getX() + radius, entity.getY() + radius, entity.getZ() + radius))) {
			if (target == entity) continue;
			if (!isSameParty(entity, target)) continue;

			var targetVars = target.getData(SinsModVariables.PLAYER_VARIABLES);
			targetVars.Minmana = targetVars.Minmana + allyManaGain;
			targetVars.markSyncDirty();

			sendPhoton(target, "photon:divine_chant_target", 0, 0, 0, 0.9 + level * 0.03);
		}
	}

	private static int getSkillLevel(Entity entity, String skillId) {
		if (entity instanceof Player player) {
			Skill skill = SkillRegistry.getByStringId(skillId);
			if (skill != null) return skill.getLevel(player);
		}
		return 1;
	}

	private static boolean isSameParty(Entity source, Entity target) {
		if (!(source instanceof LivingEntity sourceLiving) || !(target instanceof LivingEntity targetLiving)) return false;
		String teamA = getTeamName(sourceLiving);
		String teamB = getTeamName(targetLiving);
		return !teamA.isEmpty() && teamA.equals(teamB);
	}

	private static String getTeamName(LivingEntity entity) {
		return entity.level().getScoreboard().getPlayersTeam(entity instanceof Player p ? p.getGameProfile().getName() : entity.getStringUUID()) != null
			? entity.level().getScoreboard().getPlayersTeam(entity instanceof Player p ? p.getGameProfile().getName() : entity.getStringUUID()).getName()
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
		} catch (Exception ignored) {}
	}
}