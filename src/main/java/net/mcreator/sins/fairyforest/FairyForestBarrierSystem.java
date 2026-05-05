package net.mcreator.sins.fairyforest;

import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

public class FairyForestBarrierSystem {

	private static final double BARRIER_MIN_MANA_CHARGE = 20.0;
	private static final double BARRIER_UPKEEP_LOSS_PER_SECOND = 4.0;
	private static final double BARRIER_PUSH_COST = 20.0;
	private static final double BARRIER_PROJECTILE_COST = 20.0;
	private static final double BARRIER_DAMAGE_BLOCK_COST = 20.0;
	private static final double BARRIER_MOB_PUSH_COST = 10.0;
	private static final int BARRIER_COLLAPSE_RECOVERY_TICKS = 20 * 6;
	private static final int PUSH_COOLDOWN_TICKS = 12;

	private static final double BARRIER_THICKNESS = 3.0;

	private static final double PLAYER_KNOCKBACK_STRENGTH = 2.8;
	private static final double PLAYER_KNOCKBACK_UP = 0.6;
	private static final double MOB_KNOCKBACK_STRENGTH = 3.5;
	private static final double MOB_KNOCKBACK_UP = 0.8;
	private static final float MOB_BARRIER_DAMAGE = 6.0f;

	private static final Map<UUID, Long> PUSH_COOLDOWNS = new HashMap<>();

	private FairyForestBarrierSystem() {}

	public static void tick(ServerLevel level) {
		FairyForestSavedData d = FairyForestSavedData.get(level);
		if (!d.forestPlanted) return;

		cleanupCooldowns(level.getGameTime());

		d.barrierEnergyMax = computeBarrierEnergyMax(level, d);
		if (d.barrierEnergyCurrent > d.barrierEnergyMax) d.barrierEnergyCurrent = d.barrierEnergyMax;
		if (d.barrierEnergyCurrent < 0.0) d.barrierEnergyCurrent = 0.0;

		if (d.barrierCollapsed && level.getGameTime() >= d.barrierCollapsedUntil && d.barrierEnergyCurrent >= d.barrierEnergyMax * 0.30) {
			d.barrierCollapsed = false;
		}

		if (level.getGameTime() - d.barrierLastManaDrainTick >= 20L) {
			d.barrierLastManaDrainTick = level.getGameTime();

			if (isBarrierNeeded(d)) {
				d.barrierEnergyCurrent = Math.max(0.0, d.barrierEnergyCurrent - BARRIER_UPKEEP_LOSS_PER_SECOND);
			}

			if (FairyForestManager.hasLifeSource(d) && d.barrierEnergyCurrent < d.barrierEnergyMax) {
				// Барьер восстанавливается на 2% только если внешний лес поставлен на паузу
				if (d.forestGrowthPaused) {
					double recovery = d.barrierEnergyMax * 0.02;
					d.barrierEnergyCurrent = Math.min(d.barrierEnergyMax, d.barrierEnergyCurrent + recovery);
				} else {
					absorbKingMana(level, d);
				}
			}

			if (isBarrierNeeded(d) && d.barrierEnergyCurrent <= 0.0 && !d.barrierCollapsed) {
				collapseBarrier(level, d, new Vec3(d.centerX + 0.5, d.centerY + 0.9, d.centerZ + 0.5));
			}

			Vec3 sourcePos = new Vec3(d.centerX + 0.5, d.centerY + 0.9, d.centerZ + 0.5);
			if (FairyForestManager.hasLifeSource(d)) {
				if (isBarrierNeeded(d)) {
					FairyForestBarrierPhotonHooks.spawnBarrierShellClosed(level, sourcePos);
					FairyForestBarrierPhotonHooks.spawnSourceShieldOn(level, sourcePos);
				} else {
					FairyForestBarrierPhotonHooks.spawnBarrierShellOpen(level, sourcePos);
					FairyForestBarrierPhotonHooks.spawnSourceShieldOff(level, sourcePos);
				}
			}

			d.markDirtySync();
		}
	}

	private static boolean isInBarrierZone(FairyForestSavedData d, double x, double z) {
		double dx = x - d.centerX;
		double dz = z - d.centerZ;
		double dist = Math.sqrt(dx * dx + dz * dz);

		double innerEdge = d.radiusBlocks - BARRIER_THICKNESS;
		double outerEdge = d.radiusBlocks + BARRIER_THICKNESS;

		return dist >= innerEdge && dist <= outerEdge;
	}

	private static boolean isMovingInward(FairyForestSavedData d, Entity entity) {
		double dx = entity.getX() - d.centerX;
		double dz = entity.getZ() - d.centerZ;
		Vec3 velocity = entity.getDeltaMovement();
		double dot = dx * velocity.x + dz * velocity.z;
		return dot < 0;
	}

	public static boolean handlePlayerCollision(ServerPlayer player, ServerLevel level) {
		FairyForestSavedData d = FairyForestSavedData.get(level);
		if (!isFullBarrierActive(d)) return false;

		// Феи всегда проходят
		if (FairyForestManager.isFairyPlayer(player)) return false;

		if (d.accessMode == FairyForestManager.ACCESS_OPEN) return false;
		if (!isInBarrierZone(d, player.getX(), player.getZ())) return false;
		if (!isMovingInward(d, player)) return false;

		UUID id = player.getUUID();
		long now = level.getGameTime();
		long until = PUSH_COOLDOWNS.getOrDefault(id, 0L);
		if (until > now) return true;

		double dx = player.getX() - d.centerX;
		double dz = player.getZ() - d.centerZ;
		double dist = Math.sqrt(dx * dx + dz * dz);

		double nx;
		double nz;
		if (dist < 0.001) {
			nx = 1.0;
			nz = 0.0;
		} else {
			nx = dx / dist;
			nz = dz / dist;
		}

		if (!spendBarrierEnergy(level, d, BARRIER_PUSH_COST, player.position())) {
			return false;
		}

		applyKnockback(player, nx, nz, PLAYER_KNOCKBACK_STRENGTH, PLAYER_KNOCKBACK_UP);
		spawnBarrierPushEffects(level, player.position(), nx, nz);

		level.playSound(null, player.getX(), player.getY(), player.getZ(),
			SoundEvents.SHIELD_BLOCK, SoundSource.PLAYERS, 1.2f, 0.7f);

		if (now % 20L == 0L) {
			player.displayClientMessage(net.minecraft.network.chat.Component.literal("§dБарьер Леса Фей отталкивает тебя."), true);
		}

		PUSH_COOLDOWNS.put(id, now + PUSH_COOLDOWN_TICKS);
		return true;
	}

	public static boolean handleMobCollision(LivingEntity mob, ServerLevel level) {
		if (mob instanceof ServerPlayer) return false;

		FairyForestSavedData d = FairyForestSavedData.get(level);
		if (!isFullBarrierActive(d)) return false;

		if (!isInBarrierZone(d, mob.getX(), mob.getZ())) return false;
		if (!isMovingInward(d, mob)) return false;

		UUID id = mob.getUUID();
		long now = level.getGameTime();
		long until = PUSH_COOLDOWNS.getOrDefault(id, 0L);
		if (until > now) return true;

		double dx = mob.getX() - d.centerX;
		double dz = mob.getZ() - d.centerZ;
		double dist = Math.sqrt(dx * dx + dz * dz);

		double nx;
		double nz;
		if (dist < 0.001) {
			nx = 1.0;
			nz = 0.0;
		} else {
			nx = dx / dist;
			nz = dz / dist;
		}

		boolean isHostile = mob instanceof Monster || mob instanceof Slime;
		if (isHostile) {
			if (!spendBarrierEnergy(level, d, BARRIER_MOB_PUSH_COST, mob.position())) {
				return false;
			}

			applyKnockback(mob, nx, nz, MOB_KNOCKBACK_STRENGTH, MOB_KNOCKBACK_UP);
			mob.hurt(level.damageSources().magic(), MOB_BARRIER_DAMAGE);
			spawnBarrierPushEffects(level, mob.position(), nx, nz);

			level.playSound(null, mob.getX(), mob.getY(), mob.getZ(),
				SoundEvents.THORNS_HIT, SoundSource.HOSTILE, 1.0f, 1.2f);

			PUSH_COOLDOWNS.put(id, now + PUSH_COOLDOWN_TICKS + 8);
		}

		return true;
	}

	private static void applyKnockback(LivingEntity entity, double dirX, double dirZ, double strength, double upward) {
		Vec3 currentVelocity = entity.getDeltaMovement();
		double newVx = dirX * strength;
		double newVy = Math.max(currentVelocity.y, 0.0) + upward;
		double newVz = dirZ * strength;

		entity.setDeltaMovement(newVx, newVy, newVz);
		entity.hurtMarked = true;
		entity.setOnGround(false);
	}

	private static void spawnBarrierPushEffects(ServerLevel level, Vec3 pos, double dirX, double dirZ) {
		for (int i = 0; i < 12; i++) {
			double offsetX = (level.random.nextDouble() - 0.5) * 1.5;
			double offsetY = level.random.nextDouble() * 2.0;
			double offsetZ = (level.random.nextDouble() - 0.5) * 1.5;

			level.sendParticles(
				ParticleTypes.ENCHANT,
				pos.x + offsetX, pos.y + offsetY, pos.z + offsetZ,
				1,
				dirX * 0.3, 0.1, dirZ * 0.3,
				0.15
			);
		}

		for (int i = 0; i < 6; i++) {
			double offsetX = (level.random.nextDouble() - 0.5) * 1.0;
			double offsetY = level.random.nextDouble() * 1.5;
			double offsetZ = (level.random.nextDouble() - 0.5) * 1.0;

			level.sendParticles(
				ParticleTypes.END_ROD,
				pos.x + offsetX, pos.y + offsetY, pos.z + offsetZ,
				1,
				dirX * 0.1, 0.2, dirZ * 0.1,
				0.05
			);
		}
	}

	public static boolean handleProjectileCollision(Projectile projectile, ServerLevel level) {
		FairyForestSavedData d = FairyForestSavedData.get(level);
		if (!isFullBarrierActive(d)) return false;
		if (d.accessMode == FairyForestManager.ACCESS_OPEN) return false;

		Vec3 end = projectile.position();
		Vec3 start = end.subtract(projectile.getDeltaMovement());
		if (!segmentCrossesBarrier(d, start, end)) return false;

		Vec3 impact = midpoint(start, end);
		if (!spendBarrierEnergy(level, d, BARRIER_PROJECTILE_COST, impact)) {
			return false;
		}

		spawnProjectileBlockEffects(level, impact);

		level.playSound(null, impact.x, impact.y, impact.z,
			SoundEvents.SHIELD_BLOCK, SoundSource.BLOCKS, 0.8f, 1.4f);

		projectile.discard();
		return true;
	}

	private static void spawnProjectileBlockEffects(ServerLevel level, Vec3 pos) {
		for (int i = 0; i < 8; i++) {
			double offsetX = (level.random.nextDouble() - 0.5) * 0.8;
			double offsetY = (level.random.nextDouble() - 0.5) * 0.8;
			double offsetZ = (level.random.nextDouble() - 0.5) * 0.8;

			level.sendParticles(
				ParticleTypes.CRIT,
				pos.x + offsetX, pos.y + offsetY, pos.z + offsetZ,
				1,
				0.0, 0.0, 0.0,
				0.1
			);
		}

		level.sendParticles(
			ParticleTypes.FLASH,
			pos.x, pos.y, pos.z,
			1,
			0.0, 0.0, 0.0,
			0.0
		);
	}

	public static boolean shouldBlockIncomingDamage(ServerLevel level, DamageSource source, Entity target) {
		FairyForestSavedData d = FairyForestSavedData.get(level);
		if (!isFullBarrierActive(d)) return false;
		if (d.accessMode == FairyForestManager.ACCESS_OPEN) return false;
		if (source == null || target == null) return false;

		Vec3 start = resolveDamageSourcePosition(source);
		if (start == null) return false;

		Vec3 end = target.position();
		if (!segmentCrossesBarrier(d, start, end)) return false;

		Vec3 impact = midpoint(start, end);
		return spendBarrierEnergy(level, d, BARRIER_DAMAGE_BLOCK_COST, impact);
	}

	public static Vec3 resolveDamageSourcePosition(DamageSource source) {
		if (source == null) return null;
		Entity direct = source.getDirectEntity();
		if (direct != null) return direct.position();
		Entity attacker = source.getEntity();
		if (attacker != null) return attacker.position();
		return null;
	}

	public static boolean isFullBarrierActive(FairyForestSavedData d) {
		return isBarrierNeeded(d)
			&& FairyForestManager.hasLifeSource(d)
			&& !d.barrierCollapsed
			&& d.barrierEnergyCurrent > 0.0;
	}

	public static boolean isBarrierNeeded(FairyForestSavedData d) {
		if (!d.forestPlanted) return false;
		if (!FairyForestManager.hasLifeSource(d)) return false;
		return d.accessMode == FairyForestManager.ACCESS_CLOSED || d.sanctuarySealed;
	}

	public static double computeBarrierEnergyMax(ServerLevel level, FairyForestSavedData d) {
		double bp = Math.max(0.0, d.cachedKingBP);
		double bpPart = Math.sqrt(bp) * 2.5;
		double fountainPart = FairyForestManager.hasRealFountain(d) ? 160.0 : (d.bloodNourishment > 0.0 ? 70.0 : 0.0);
		double vitalityPart = Math.max(0.0, d.vitality) * 0.15;
		double minmanaPart = 0.0;

		ServerPlayer king = getOnlineKing(level, d);
		if (king != null) {
			SinsModVariables.PlayerVariables vars = king.getData(SinsModVariables.PLAYER_VARIABLES);
			minmanaPart = Math.floor(Math.max(0.0, vars.Minmana) / 10000.0) * 2500.0;
		}

		return Mth.clamp(120.0 + bpPart + fountainPart + vitalityPart + minmanaPart, 80.0, 100000.0);
	}

	public static int getBarrierEnergyCurrentInt(FairyForestSavedData d) {
		return Mth.floor(Math.max(0.0, d.barrierEnergyCurrent));
	}

	public static int getBarrierEnergyMaxInt(FairyForestSavedData d) {
		return Mth.floor(Math.max(0.0, d.barrierEnergyMax));
	}

	public static String getBarrierStateName(FairyForestSavedData d) {
		if (!d.forestPlanted || !FairyForestManager.hasLifeSource(d)) return "Нет";
		if (isBarrierNeeded(d)) {
			if (d.barrierCollapsed || d.barrierEnergyCurrent <= 0.0) return "Разрушен";
			double ratio = d.barrierEnergyCurrent / Math.max(1.0, d.barrierEnergyMax);
			if (ratio < 0.25) return "Нестабилен";
			return "Купол";
		}
		return "Малый щит";
	}

	public static String getSourceShieldState(FairyForestSavedData d) {
		if (!d.forestPlanted || !FairyForestManager.hasLifeSource(d)) return "Нет";
		if (d.barrierCollapsed) return "Источник нестабилен";
		if (isBarrierNeeded(d)) return "Источник питает купол";
		return "Малый щит источника";
	}

	private static boolean absorbKingMana(ServerLevel level, FairyForestSavedData d) {
		ServerPlayer king = getOnlineKing(level, d);
		if (king == null) return false;

		SinsModVariables.PlayerVariables vars = king.getData(SinsModVariables.PLAYER_VARIABLES);
		if (vars.Minmana < BARRIER_MIN_MANA_CHARGE) return false;

		vars.Minmana -= BARRIER_MIN_MANA_CHARGE;
		vars.markSyncDirty();

		d.barrierEnergyCurrent = Math.min(d.barrierEnergyMax, d.barrierEnergyCurrent + BARRIER_MIN_MANA_CHARGE);
		return true;
	}

	private static ServerPlayer getOnlineKing(ServerLevel level, FairyForestSavedData d) {
		if (d.fairyKingUuid == null || d.fairyKingUuid.isEmpty()) return null;
		try {
			UUID id = UUID.fromString(d.fairyKingUuid);
			return level.getServer().getPlayerList().getPlayer(id);
		} catch (Exception ignored) {
			return null;
		}
	}

	private static boolean spendBarrierEnergy(ServerLevel level, FairyForestSavedData d, double amount, Vec3 impact) {
		if (!isBarrierNeeded(d)) return false;
		if (d.barrierCollapsed) return false;
		if (d.barrierEnergyCurrent < amount) {
			d.barrierEnergyCurrent = 0.0;
			collapseBarrier(level, d, impact);
			return false;
		}

		d.barrierEnergyCurrent -= amount;
		if (d.barrierEnergyCurrent <= 0.0) {
			d.barrierEnergyCurrent = 0.0;
			collapseBarrier(level, d, impact);
			return false;
		}

		FairyForestBarrierPhotonHooks.spawnBarrierImpact(level, impact, d);
		d.markDirtySync();
		return true;
	}

	private static void collapseBarrier(ServerLevel level, FairyForestSavedData d, Vec3 impact) {
		d.barrierCollapsed = true;
		d.barrierCollapsedUntil = Math.max(d.barrierCollapsedUntil, level.getGameTime() + BARRIER_COLLAPSE_RECOVERY_TICKS);
		FairyForestBarrierPhotonHooks.spawnBarrierCollapse(level, impact, d);

		level.playSound(null, impact.x, impact.y, impact.z,
			SoundEvents.GLASS_BREAK, SoundSource.BLOCKS, 2.0f, 0.5f);

		d.markDirtySync();
	}

	private static boolean segmentCrossesBarrier(FairyForestSavedData d, Vec3 a, Vec3 b) {
		double distA = getDistanceFromCenter(d, a.x, a.z);
		double distB = getDistanceFromCenter(d, b.x, b.z);

		boolean aInside = distA < d.radiusBlocks;
		boolean bInside = distB < d.radiusBlocks;

		return aInside != bInside;
	}

	private static double getDistanceFromCenter(FairyForestSavedData d, double x, double z) {
		double dx = x - d.centerX;
		double dz = z - d.centerZ;
		return Math.sqrt(dx * dx + dz * dz);
	}

	private static Vec3 midpoint(Vec3 a, Vec3 b) {
		return new Vec3((a.x + b.x) * 0.5, (a.y + b.y) * 0.5, (a.z + b.z) * 0.5);
	}

	private static void cleanupCooldowns(long now) {
		Iterator<Map.Entry<UUID, Long>> it = PUSH_COOLDOWNS.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<UUID, Long> entry = it.next();
			if (entry.getValue() + 60L < now) it.remove();
		}
	}
}