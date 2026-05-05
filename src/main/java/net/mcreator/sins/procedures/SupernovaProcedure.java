// src/main/java/net/mcreator/sins/procedures/SupernovaProcedure.java
package net.mcreator.sins.procedures;

import net.mcreator.sins.entity.SupernovaProjectileEntity;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.skills.MagicScaling;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;

import java.util.UUID;

public class SupernovaProcedure {

	public static final double ASCEND_HEIGHT = 22.0;
	public static final double ASCEND_SPEED = 2.4;
	public static final double HOVER_Y = 0.08;
	public static final int RELEASE_HOVER_TICKS = 20;

	private static final String TAG_ACTIVE = "SupernovaActive";
	private static final String TAG_START_Y = "SupernovaStartY";
	private static final String TAG_ASCENDED = "SupernovaAscended";
	private static final String TAG_ORB_UUID = "SupernovaOrbUUID";
	private static final String TAG_RELEASE_HOVER_LEFT = "SupernovaReleaseHoverLeft";
	private static final String TAG_OVERCHARGE_PENALTY_TICK = "SupernovaOverchargePenaltyTick";

	private static final String TAG_OVERCHARGE_COST = "overcharge_mana_hp";

	public static void executeHold(LevelAccessor world, Entity entity, int holdTicks) {
		if (!(entity instanceof Player player)) return;
		if (!(world instanceof Level level)) return;
		if (level.isClientSide) return;

		Skill skill = SkillRegistry.getByStringId("supernova");
		if (skill == null) return;
		if (skill.getCooldown(player) > 0) return;

		var nbt = player.getPersistentData();

		if (!nbt.getBoolean(TAG_ACTIVE)) {
			nbt.putBoolean(TAG_ACTIVE, true);
			nbt.putDouble(TAG_START_Y, player.getY());
			nbt.putBoolean(TAG_ASCENDED, false);
			nbt.putString(TAG_ORB_UUID, "");
		}

		boolean ascended = nbt.getBoolean(TAG_ASCENDED);
		double startY = nbt.getDouble(TAG_START_Y);

		if (!ascended) {
			player.setDeltaMovement(0, ASCEND_SPEED, 0);
			player.hurtMarked = true;
			player.fallDistance = 0;

			if (player.getY() >= startY + ASCEND_HEIGHT) {
				nbt.putBoolean(TAG_ASCENDED, true);
				player.setDeltaMovement(0, 0, 0);
				player.hurtMarked = true;
			}
			return;
		}

		player.setDeltaMovement(0, HOVER_Y, 0);
		player.hurtMarked = true;
		player.fallDistance = 0;

		String uuidStr = nbt.getString(TAG_ORB_UUID);
		SupernovaProjectileEntity orb = getOrb((ServerLevel) level, uuidStr);

		if (orb == null) {
			int lvl = skill.getLevel(player);
			double dmgMul = MagicScaling.damageMultiplier(player);
			double radiusMul = MagicScaling.radiusMultiplier(player);

			int maxCharge = Math.max(1, skill.maxHoldTicks());
			float baseDamage = (float) ((18f + lvl * 4f) * dmgMul);
			float extraDamage = (float) ((50f + lvl * 6f) * dmgMul);
			float baseRadius = (float) ((5f + lvl * 0.6f) * radiusMul);
			float extraRadius = (float) ((7f + lvl * 0.8f) * radiusMul);

			orb = new SupernovaProjectileEntity(level, player, maxCharge, baseDamage, extraDamage, baseRadius, extraRadius);
			level.addFreshEntity(orb);

			nbt.putString(TAG_ORB_UUID, orb.getUUID().toString());
		}

		orb.setChargeTicks(holdTicks);
		applyOverchargePenalty(player, skill, holdTicks);
	}

	public static void executeRelease(LevelAccessor world, Entity entity, int holdTicks) {
		if (!(entity instanceof Player player)) return;
		if (!(world instanceof Level level)) return;
		if (level.isClientSide) return;

		var nbt = player.getPersistentData();
		String uuidStr = nbt.getString(TAG_ORB_UUID);

		SupernovaProjectileEntity orb = getOrb((ServerLevel) level, uuidStr);
		if (orb != null && orb.isCharging()) {
			Vec3 dir = player.getLookAngle();
			orb.launch(dir);
		}

		nbt.putBoolean(TAG_ACTIVE, false);
		nbt.putBoolean(TAG_ASCENDED, false);
		nbt.putString(TAG_ORB_UUID, "");
		nbt.putInt(TAG_OVERCHARGE_PENALTY_TICK, 0);

		nbt.putInt(TAG_RELEASE_HOVER_LEFT, RELEASE_HOVER_TICKS);
		player.setDeltaMovement(0, 0, 0);
		player.hurtMarked = true;
		player.fallDistance = 0;
	}

	public static void tickPlayer(LevelAccessor world, Entity entity) {
		if (!(entity instanceof Player player)) return;
		if (!(world instanceof Level level)) return;
		if (level.isClientSide) return;

		var nbt = player.getPersistentData();

		// failsafe: если hold сломан, чистим висящий шар
		boolean active = nbt.getBoolean(TAG_ACTIVE);
		if (active) {
			boolean holdingSupernova = net.mcreator.sins.skills.SkillHoldManager.isHolding(player)
				&& "supernova".equals(net.mcreator.sins.skills.SkillHoldManager.getHoldingSkillId(player));
			if (!holdingSupernova) {
				SupernovaProjectileEntity orb = getOrb((ServerLevel) level, nbt.getString(TAG_ORB_UUID));
				if (orb != null && orb.isCharging()) orb.discard();

				nbt.putBoolean(TAG_ACTIVE, false);
				nbt.putBoolean(TAG_ASCENDED, false);
				nbt.putString(TAG_ORB_UUID, "");
				nbt.putInt(TAG_OVERCHARGE_PENALTY_TICK, 0);
			}
		}

		int left = nbt.getInt(TAG_RELEASE_HOVER_LEFT);
		if (left <= 0) return;

		left -= 1;
		nbt.putInt(TAG_RELEASE_HOVER_LEFT, left);

		if (left > 0) {
			player.setDeltaMovement(0, 0, 0);
			player.hurtMarked = true;
			player.fallDistance = 0;
		} else {
			player.setDeltaMovement(0, -0.8, 0);
			player.hurtMarked = true;
		}
	}

	private static SupernovaProjectileEntity getOrb(ServerLevel level, String uuidStr) {
		if (uuidStr == null || uuidStr.isEmpty()) return null;
		try {
			Entity e = level.getEntity(UUID.fromString(uuidStr));
			return (e instanceof SupernovaProjectileEntity s) ? s : null;
		} catch (Exception ignored) {
			return null;
		}
	}

	private static void applyOverchargePenalty(Player player, Skill skill, int holdTicks) {
		if (!skill.hasTag(TAG_OVERCHARGE_COST)) return;

		int max = Math.max(1, skill.maxHoldTicks());
		if (holdTicks <= max) return;

		var nbt = player.getPersistentData();
		int tick = nbt.getInt(TAG_OVERCHARGE_PENALTY_TICK) + 1;
		nbt.putInt(TAG_OVERCHARGE_PENALTY_TICK, tick);

		if (tick < 20) return;
		nbt.putInt(TAG_OVERCHARGE_PENALTY_TICK, 0);

		var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
		int doubledMana = Math.max(0, skill.getEffectiveManaCost(player) * 2);
		if (doubledMana > 0) {
			vars.Minmana = Math.max(0, vars.Minmana - doubledMana);
			vars.markSyncDirty();
		}

		float selfDamage = Math.max(0.1f, player.getHealth() * 0.10f);
		var src = player.level().damageSources().indirectMagic(player, player);
		player.hurt(src, selfDamage);
	}
}