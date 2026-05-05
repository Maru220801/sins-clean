package net.mcreator.sins.fairyforest;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;

import net.mcreator.sins.SinsMod;

@EventBusSubscriber(modid = SinsMod.MODID)
public class FairyForestEvents {

	@SubscribeEvent
	public static void onLevelTick(LevelTickEvent.Post event) {
		if (!(event.getLevel() instanceof ServerLevel level)) return;
		if (level.dimension() != Level.OVERWORLD) return;

		FairyForestManager.tick(level);
		FairyForestBarrierSystem.tick(level);
	}

	@SubscribeEvent
	public static void onEntityTick(EntityTickEvent.Post event) {
		if (!(event.getEntity().level() instanceof ServerLevel level)) return;
		if (level.dimension() != Level.OVERWORLD) return;

		if (event.getEntity() instanceof ServerPlayer player) {
			FairyForestBarrierSystem.handlePlayerCollision(player, level);
			return;
		}

		if (event.getEntity() instanceof Projectile projectile) {
			FairyForestBarrierSystem.handleProjectileCollision(projectile, level);
			return;
		}

		if (event.getEntity() instanceof LivingEntity living) {
			FairyForestBarrierSystem.handleMobCollision(living, level);
		}
	}

	@SubscribeEvent
	public static void onProjectileJoin(EntityJoinLevelEvent event) {
		if (!(event.getLevel() instanceof ServerLevel level)) return;
		if (level.dimension() != Level.OVERWORLD) return;
		if (!(event.getEntity() instanceof Projectile projectile)) return;

		FairyForestBarrierSystem.handleProjectileCollision(projectile, level);
	}

	@SubscribeEvent
	public static void onIncomingDamage(LivingIncomingDamageEvent event) {
		if (!(event.getEntity().level() instanceof ServerLevel level)) return;
		if (level.dimension() != Level.OVERWORLD) return;
		if (event.getSource() == null) return;

		if (FairyForestBarrierSystem.shouldBlockIncomingDamage(level, event.getSource(), event.getEntity())) {
			event.setCanceled(true);
		}
	}
}
