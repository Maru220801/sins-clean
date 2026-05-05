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
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

public class GracePulseProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (world == null || entity == null)
			return;
		if (!(entity instanceof Player player))
			return;

		Skill skill = SkillRegistry.getByStringId("grace_pulse");
		if (skill == null)
			return;

		int level = skill.getLevel(player);
		if (level <= 0)
			return;

		// LENGTH: 5 -> 10 (масштабирование от уровня)
		double maxLength = 5.0 + (10.0 - 5.0) * ((level - 1.0) / 14.0);

		// WIDTH: 3 -> 10 (масштабирование от уровня)
		double maxWidth = 3.0 + (10.0 - 3.0) * ((level - 1.0) / 14.0);

		// DAMAGE: 7 + (level-1) * (25-7)/14 + MagicPower * 0.1
		// Base: 7, Max level bonus: 18, MagicPower bonus: 0.1 per MP
		// MP=100 -> +10, MP=500 -> +50
		double baseDamage = 7.0 + (25.0 - 7.0) * ((level - 1.0) / 14.0);
		float damage = (float) (baseDamage + player.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 0.1);

		// BLIND: 5s -> 20s (масштабирование от уровня)
		int blindSeconds = 5 + Math.round((level - 1) * (15f / 14f));
		int blindTicks = blindSeconds * 20;

		// FX SCALE: 1 -> 2.5 (масштабирование от уровня)
		double maxScale = 1.0 + (2.5 - 1.0) * ((level - 1.0) / 14.0);

		doPulse(world, entity, maxLength, maxWidth, damage, blindTicks, maxScale, 1);
		net.mcreator.sins.SinsMod.queueServerWork(20, () -> doPulse(world, entity, maxLength, maxWidth, damage, blindTicks, maxScale, 2));
		net.mcreator.sins.SinsMod.queueServerWork(40, () -> doPulse(world, entity, maxLength, maxWidth, damage, blindTicks, maxScale, 3));
	}

	private static void doPulse(LevelAccessor world, Entity entity, double maxLength, double maxWidth, float damage, int blindTicks, double maxScale, int wave) {
		if (world == null || entity == null)
			return;

		Vec3 origin = entity.getEyePosition();
		Vec3 look = entity.getLookAngle().normalize();

		// Три волны: 1/3, 2/3, 3/3 от максимальной дистанции
		double currentLength = maxLength * (wave / 3.0);
		double currentWidth = maxWidth * (wave / 3.0);
		double currentScale = maxScale * (wave / 3.0);

		List<Entity> targets = world.getEntitiesOfClass(Entity.class, entity.getBoundingBox().inflate(currentLength + currentWidth), e -> e instanceof LivingEntity && e != entity).stream().filter(target -> {
			Vec3 targetCenter = target.getBoundingBox().getCenter();
			Vec3 rel = targetCenter.subtract(origin);

			double forward = rel.dot(look);
			if (forward < 0 || forward > currentLength)
				return false;

			Vec3 projected = look.scale(forward);
			double sideDist = rel.subtract(projected).length();

			return sideDist <= (currentWidth / 2.0);
		}).toList();

		for (Entity target : targets) {
			if (!(target instanceof LivingEntity livingTarget))
				continue;

			livingTarget.hurt(entity.damageSources().magic(), damage);

			if (!livingTarget.level().isClientSide()) {
				livingTarget.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, blindTicks, 0, false, true));
			}

			EntityEffectCommand hitFx = new EntityEffectCommand();
			hitFx.setLocation(ResourceLocation.parse("photon:grace_pulse_hit"));
			hitFx.setEntities(List.of(target));
			hitFx.setOffset(new Vec3(0, 0, 0));
			hitFx.setRotation(new Vec3(0, 0, 0));
			hitFx.setScale(new Vec3(1, 1, 1));
			hitFx.setDelay(0);
			hitFx.setForcedDeath(false);
			hitFx.setAllowMulti(true);
			hitFx.setAutoRotate(EntityEffectExecutor.AutoRotate.NONE);
			PacketDistributor.sendToAllPlayers(hitFx);
		}

		EntityEffectCommand pulseFx = new EntityEffectCommand();
		pulseFx.setLocation(ResourceLocation.parse("photon:grace_pulse"));
		pulseFx.setEntities(List.of(entity));
		pulseFx.setOffset(new Vec3(0, 0, 0));
		pulseFx.setRotation(new Vec3(0, 0, 0));
		pulseFx.setScale(new Vec3(currentScale, currentScale, currentScale));
		pulseFx.setDelay(0);
		pulseFx.setForcedDeath(false);
		pulseFx.setAllowMulti(true);
		pulseFx.setAutoRotate(EntityEffectExecutor.AutoRotate.LOOK);
		PacketDistributor.sendToAllPlayers(pulseFx);
	}
}
