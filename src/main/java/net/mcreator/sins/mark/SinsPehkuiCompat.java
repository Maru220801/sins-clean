package net.mcreator.sins.mark;

import net.minecraft.server.level.ServerPlayer;

public class SinsPehkuiCompat {

	/**
	 * Applies non-stacking multiplier to Pehkui DEFENSE scale target using reflection.
	 * If Pehkui is missing or API differs, does nothing (no crash).
	 *
	 * We store last multiplier in player persistent data under lastMulKey, and update:
	 * newTarget = (currentTarget / lastMul) * newMul
	 */
	public static void applyDefenseMultiplier(ServerPlayer sp, float newMul, String lastMulKey) {
		if (sp == null) return;

		try {
			Class<?> scaleTypesCl = Class.forName("virtuoel.pehkui.api.ScaleTypes");

			// Try DEFENSE first, then DEFENCE (just in case)
			Object scaleType;
			try {
				scaleType = scaleTypesCl.getField("DEFENSE").get(null);
			} catch (NoSuchFieldException ex) {
				scaleType = scaleTypesCl.getField("DEFENCE").get(null);
			}

			// scaleType.getScaleData(entity)
			var getScaleData = scaleType.getClass().getMethod("getScaleData", net.minecraft.world.entity.Entity.class);
			Object scaleData = getScaleData.invoke(scaleType, sp);

			// scaleData.getTargetScale() / setTargetScale(float)
			var getTarget = scaleData.getClass().getMethod("getTargetScale");
			var setTarget = scaleData.getClass().getMethod("setTargetScale", float.class);

			float curTarget = ((Number) getTarget.invoke(scaleData)).floatValue();

			float lastMul = (float) sp.getPersistentData().getDouble(lastMulKey);
			if (lastMul <= 0.0001f) lastMul = 1.0f;

			float baseTarget = curTarget / lastMul;
			float newTarget = baseTarget * newMul;

			setTarget.invoke(scaleData, newTarget);
			sp.getPersistentData().putDouble(lastMulKey, newMul);
		} catch (Throwable ignored) {
			// If Pehkui isn't present or API differs, just do nothing.
		}
	}
}