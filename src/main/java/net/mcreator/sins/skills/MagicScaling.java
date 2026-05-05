package net.mcreator.sins.skills;

import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public final class MagicScaling {

	private static final double MP_MIN = 0.0;
	private static final double MP_MAX = 100.0;

	private MagicScaling() {}

	public static double getMagicPower(Entity entity) {
		if (!(entity instanceof Player player)) return 0.0;
		var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
		return clamp(vars.MagicPower, MP_MIN, MP_MAX);
	}

	// На MP=100 -> x1.70
	public static double damageMultiplier(Entity entity) {
		return 1.0 + 0.007 * getMagicPower(entity);
	}

	// На MP=100 -> x1.30
	public static double radiusMultiplier(Entity entity) {
		return 1.0 + 0.003 * getMagicPower(entity);
	}

	// На MP=100 -> x1.50
	public static double dotMultiplier(Entity entity) {
		return 1.0 + 0.005 * getMagicPower(entity);
	}

	// На MP=100 -> 65% кд
	public static double cooldownMultiplier(Entity entity) {
		return Math.max(0.65, 1.0 - 0.0035 * getMagicPower(entity));
	}

	// На MP=100 -> 70% маны
	public static double manaMultiplier(Entity entity) {
		return Math.max(0.70, 1.0 - 0.003 * getMagicPower(entity));
	}

	// На MP=100 -> 55% cast-time
	public static double castTimeMultiplier(Entity entity) {
		return Math.max(0.55, 1.0 - 0.0045 * getMagicPower(entity));
	}

	// На MP=100 -> x3 скорость hold-зарядки
	public static double holdChargeSpeedMultiplier(Entity entity) {
		return 1.0 + 0.02 * getMagicPower(entity);
	}

	public static int scaleManaCost(int baseCost, Entity entity) {
		if (baseCost <= 0) return 0;
		return Math.max(0, (int) Math.round(baseCost * manaMultiplier(entity)));
	}

	public static int scaleCooldownTicks(int baseTicks, Entity entity) {
		if (baseTicks <= 0) return 0;
		return Math.max(0, (int) Math.round(baseTicks * cooldownMultiplier(entity)));
	}

	public static int scaleCastTimeTicks(int baseTicks, Entity entity) {
		if (baseTicks <= 0) return 0;
		return Math.max(1, (int) Math.round(baseTicks * castTimeMultiplier(entity)));
	}

	private static double clamp(double value, double min, double max) {
		return Math.max(min, Math.min(max, value));
	}
}