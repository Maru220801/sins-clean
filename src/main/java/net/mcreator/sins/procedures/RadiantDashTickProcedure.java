package net.mcreator.sins.procedures;

import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.command.EntityEffectCommand;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.skills.MagicScaling;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.List;

@EventBusSubscriber
public class RadiantDashTickProcedure {
	@SubscribeEvent
	public static void onEntityTick(EntityTickEvent.Pre event) {
		if (event.getEntity() != null) {
			execute(event.getEntity().level(), event.getEntity());
		}
	}

	public static void execute(LevelAccessor world, Entity entity) {
		if (world == null || entity == null)
			return;

		if (!entity.getPersistentData().getBoolean("RadiantDashActive"))
			return;

		int ticksLeft = entity.getPersistentData().getInt("RadiantDashTicksLeft");
		if (ticksLeft <= 0) {
			stopDash(entity);
			return;
		}

		double dirX = entity.getPersistentData().getDouble("RadiantDashDirX");
		double dirY = entity.getPersistentData().getDouble("RadiantDashDirY");
		double dirZ = entity.getPersistentData().getDouble("RadiantDashDirZ");
		double speed = entity.getPersistentData().getDouble("RadiantDashSpeed");
		int level = (int) entity.getPersistentData().getDouble("RadiantDashLevel");

		Vec3 dir = new Vec3(dirX, dirY, dirZ).normalize();
		Vec3 motion = dir.scale(speed);

		if (entity.horizontalCollision) {
			stopDash(entity);
			return;
		}

		entity.setDeltaMovement(motion.x, entity.getDeltaMovement().y * 0.2, motion.z);
		entity.hurtMarked = true;

		// DAMAGE: 5 + (level-1) * (18-5)/14 + MagicPower * 0.3
		// Base: 5, Max level bonus: 13, MagicPower bonus: 0.3 per MP
		// MP=100 -> +30, MP=500 -> +150
		double baseDamage = 5.0 + (18.0 - 5.0) * ((level - 1.0) / 14.0);
		float damage = (float) (baseDamage + entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 0.3);

		// BLIND: 2s -> 6s (масштабирование от уровня)
		int blindSeconds = 2 + Math.round((level - 1) * (4f / 14f));
		int blindTicks = blindSeconds * 20;

		AABB hitBox = entity.getBoundingBox().inflate(1.2);

		List<Entity> hitEntities = world.getEntitiesOfClass(Entity.class, hitBox, e ->
				e instanceof LivingEntity
						&& e != entity
						&& e.isPickable()
		);

		for (Entity target : hitEntities) {
			if (!(target instanceof LivingEntity livingTarget))
				continue;

			if (target.getPersistentData().getBoolean("RadiantDashJustHit"))
				continue;

			livingTarget.hurt(entity.damageSources().magic(), damage);

			if (!livingTarget.level().isClientSide()) {
				livingTarget.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, blindTicks, 0, false, true));
			}

			Vec3 kb = target.position().subtract(entity.position());
			if (kb.lengthSqr() > 0.001) {
				kb = kb.normalize().scale(1.2);
				target.setDeltaMovement(target.getDeltaMovement().add(kb.x, 0.25, kb.z));
				target.hurtMarked = true;
			}

			target.getPersistentData().putBoolean("RadiantDashJustHit", true);
			target.getPersistentData().putInt("RadiantDashHitCooldown", 6);

			EntityEffectCommand hitFx = new EntityEffectCommand();
			hitFx.setLocation(ResourceLocation.parse("photon:radiant_dash_hit"));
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

		EntityEffectCommand dashFx = new EntityEffectCommand();
		dashFx.setLocation(ResourceLocation.parse("photon:radiant_dash"));
		dashFx.setEntities(List.of(entity));
		dashFx.setOffset(new Vec3(0, 0, 0));
		dashFx.setRotation(new Vec3(0, 0, 0));
		dashFx.setScale(new Vec3(1, 1, 1));
		dashFx.setDelay(0);
		dashFx.setForcedDeath(false);
		dashFx.setAllowMulti(true);
		dashFx.setAutoRotate(EntityEffectExecutor.AutoRotate.LOOK);
		PacketDistributor.sendToAllPlayers(dashFx);

		entity.getPersistentData().putInt("RadiantDashTicksLeft", ticksLeft - 1);

		if (ticksLeft - 1 <= 0) {
			stopDash(entity);
		}
	}

	private static void stopDash(Entity entity) {
		entity.getPersistentData().putBoolean("RadiantDashActive", false);
		entity.getPersistentData().putInt("RadiantDashTicksLeft", 0);
		entity.getPersistentData().putDouble("RadiantDashDirX", 0);
		entity.getPersistentData().putDouble("RadiantDashDirY", 0);
		entity.getPersistentData().putDouble("RadiantDashDirZ", 0);
		entity.getPersistentData().putDouble("RadiantDashSpeed", 0);
		entity.getPersistentData().putDouble("RadiantDashLevel", 0);
		entity.getPersistentData().putBoolean("RadiantDashHitMode", false);
	}
}
