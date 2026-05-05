package net.mcreator.sins.procedures;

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

import java.util.Comparator;
import java.util.List;

public class SealOfLightProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null || entity.level().isClientSide()) return;

		int level = getSkillLevel(entity, "seal_of_light");

		double range = 3.0 * MagicScaling.radiusMultiplier(entity);
		double damageMul = MagicScaling.damageMultiplier(entity);
		double durationMul = MagicScaling.dotMultiplier(entity);

		Vec3 eyePos = entity.getEyePosition(1.0F);
		Vec3 look = entity.getLookAngle().normalize();
		Vec3 endPos = eyePos.add(look.scale(range));

		LivingEntity target = world.getEntitiesOfClass(LivingEntity.class,
				new AABB(eyePos, endPos).inflate(1.0),
				e -> e != entity)
			.stream()
			.filter(e -> isInLookDirection(entity, e, range))
			.min(Comparator.comparingDouble(e -> e.distanceToSqr(entity)))
			.orElse(null);

		if (target == null) return;

		if (isSameParty(entity, target)) {
			double heal = (6.0 + level * 1.4) * damageMul;
			int duration = (int) Math.round((80 + level * 8) * durationMul);

			target.heal((float) heal);
			target.addEffect(new MobEffectInstance(MobEffects.REGENERATION, duration, Math.min(2, level / 5), false, true));
			target.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, duration, Math.min(1, level / 7), false, true));
			target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, duration, Math.min(1, level / 7), false, true));
			target.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, duration, Math.min(1, level / 7), false, true));

			sendPhoton(target, "photon:seal_of_light_ally", 0, 0, 0, 1.0 + level * 0.06);
		} else {
			double damage = (4.0 + level * 1.0) * damageMul;
			int duration = (int) Math.round((60 + level * 6) * durationMul);

			if (entity instanceof Player player) {
				target.hurt(entity.level().damageSources().indirectMagic(player, player), (float) damage);
			} else {
				target.hurt(entity.level().damageSources().magic(), (float) damage);
			}

			target.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, duration, 0, false, true));
			target.addEffect(new MobEffectInstance(MobEffects.GLOWING, duration, 0, false, true));

			sendPhoton(target, "photon:seal_of_light_enemy", 0, 0, 0, 1.0 + level * 0.06);
		}

		sendPhoton(entity, "photon:seal_of_light_cast", 0, 0, 0, 0.9 + level * 0.04);
	}

	private static boolean isInLookDirection(Entity caster, LivingEntity target, double maxRange) {
		Vec3 eyePos = caster.getEyePosition(1.0F);
		Vec3 look = caster.getLookAngle().normalize();
		Vec3 toTarget = target.getBoundingBox().getCenter().subtract(eyePos);

		if (toTarget.length() > maxRange) return false;

		Vec3 dirToTarget = toTarget.normalize();
		double dot = look.dot(dirToTarget);
		return dot >= 0.92;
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
		} catch (Exception ignored) {}
	}
}