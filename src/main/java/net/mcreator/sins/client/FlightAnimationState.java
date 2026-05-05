package net.mcreator.sins.client;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;

/**
 * v6: Поддержка двух режимов анимации:
 *   1. Normal flight — стоит как в GM1, руки/ноги слегка покачиваются
 *   2. Boost flight — полный elytra-style наклон, динамические руки/ноги
 *
 * Новые поля:
 *   - isNormalFlying — для mixin: нужно ли анимировать обычный полёт
 *   - windSway — покачивание от "ветра" (sine, зависит от скорости)
 */
public class FlightAnimationState {

    // ── Текущие плавные значения ──
    private static float smoothRoll = 0f;
    private static float smoothYawDelta = 0f;
    private static float smoothPitchTilt = 0f;

    // ── Предыдущие значения (для partialTick) ──
    private static float prevSmoothRoll = 0f;
    private static float prevSmoothYawDelta = 0f;
    private static float prevSmoothPitchTilt = 0f;

    // ── Камера ──
    private static float prevPlayerYaw = 0f;
    private static boolean initialized = false;

    // ── Momentum ──
    private static double momentum = 0.0;

    // ── Режимы ──
    private static boolean isBoosting = false;
    private static boolean isNormalFlying = false;

    // ── Покачивание (для обоих режимов) ──
    private static float windSway = 0f;
    private static int tickCounter = 0;

    // ── Коэффициенты ──
    private static final float ROLL_LERP = 0.12f;
    private static final float YAW_DELTA_LERP = 0.15f;
    private static final float PITCH_LERP = 0.10f;
    private static final float RETURN_LERP = 0.20f;

    /**
     * Вызывается каждый тик из ClientEvents.
     * @param boosting — в режиме boost
     * @param normalFlying — в обычном полёте (без boost)
     * @param strafeLeft — A
     * @param strafeRight — D
     */
    public static void tick(LocalPlayer player, boolean boosting,
                            boolean normalFlying,
                            boolean strafeLeft, boolean strafeRight) {
        prevSmoothRoll = smoothRoll;
        prevSmoothYawDelta = smoothYawDelta;
        prevSmoothPitchTilt = smoothPitchTilt;

        isBoosting = boosting;
        isNormalFlying = normalFlying;
        tickCounter++;

        // Покачивание от ветра
        double hSpeed = Math.sqrt(
            player.getDeltaMovement().x * player.getDeltaMovement().x +
            player.getDeltaMovement().z * player.getDeltaMovement().z
        );
        float swayIntensity = (float) Math.min(1.0, hSpeed * 3.0);
        windSway = (float) Math.sin(tickCounter * 0.07) * 0.04f * (0.3f + swayIntensity);

        if (!initialized) {
            prevPlayerYaw = player.getYRot();
            initialized = true;
        }

        if (!boosting && !normalFlying) {
            // Не летим — плавный сброс
            smoothRoll      = lerp(smoothRoll, 0f, RETURN_LERP);
            smoothYawDelta  = lerp(smoothYawDelta, 0f, 0.25f);
            smoothPitchTilt = lerp(smoothPitchTilt, 0f, RETURN_LERP);
            prevPlayerYaw = player.getYRot();
            return;
        }

        float currentYaw = player.getYRot();

        // ── Дельта поворота камеры ──
        float rawYawDelta = currentYaw - prevPlayerYaw;
        while (rawYawDelta > 180f) rawYawDelta -= 360f;
        while (rawYawDelta < -180f) rawYawDelta += 360f;
        rawYawDelta = Mth.clamp(rawYawDelta, -30f, 30f);
        smoothYawDelta = lerp(smoothYawDelta, rawYawDelta, YAW_DELTA_LERP);

        if (boosting) {
            // ── Boost roll ──
            float targetRoll = 0f;
            if (strafeLeft)  targetRoll += 28f;
            if (strafeRight) targetRoll -= 28f;
            targetRoll += smoothYawDelta * 2.5f;
            targetRoll = Mth.clamp(targetRoll, -45f, 45f);
            smoothRoll = lerp(smoothRoll, targetRoll, ROLL_LERP);

            // ── Boost pitch ──
            smoothPitchTilt = lerp(smoothPitchTilt, player.getXRot(), PITCH_LERP);
        } else {
            // ── Normal flight: лёгкий roll от стрейфа/поворота ──
            float targetRoll = smoothYawDelta * 0.8f;
            if (strafeLeft)  targetRoll += 8f;
            if (strafeRight) targetRoll -= 8f;
            targetRoll = Mth.clamp(targetRoll, -15f, 15f);
            smoothRoll = lerp(smoothRoll, targetRoll, 0.08f);

            smoothPitchTilt = lerp(smoothPitchTilt, 0f, 0.15f);
        }

        prevPlayerYaw = currentYaw;
    }

    // ── Momentum ──
    public static void updateMomentum(float pitchDeg, boolean holdingForward) {
        if (holdingForward && pitchDeg > 10f) {
            momentum += (pitchDeg / 90.0) * 0.15;
            momentum = Math.min(momentum, 4.0);
        }
        momentum *= 0.985;
        if (momentum < 0.01) momentum = 0;
    }

    // ── Геттеры ──
    public static float getSmoothRoll(float pt) {
        return Mth.lerp(pt, prevSmoothRoll, smoothRoll);
    }
    public static float getSmoothYawDelta(float pt) {
        return Mth.lerp(pt, prevSmoothYawDelta, smoothYawDelta);
    }
    public static float getSmoothPitchTilt(float pt) {
        return Mth.lerp(pt, prevSmoothPitchTilt, smoothPitchTilt);
    }

    public static float getSmoothRoll()      { return smoothRoll; }
    public static float getSmoothYawDelta()   { return smoothYawDelta; }
    public static float getSmoothPitchTilt()  { return smoothPitchTilt; }
    public static double getMomentum()        { return momentum; }
    public static float getWindSway()         { return windSway; }
    public static boolean isBoosting()        { return isBoosting; }
    public static boolean isNormalFlying()     { return isNormalFlying; }
    public static int getTickCounter()        { return tickCounter; }

    public static void reset() {
        smoothRoll = 0f;
        smoothYawDelta = 0f;
        smoothPitchTilt = 0f;
        prevSmoothRoll = 0f;
        prevSmoothYawDelta = 0f;
        prevSmoothPitchTilt = 0f;
        prevPlayerYaw = 0f;
        momentum = 0.0;
        isBoosting = false;
        isNormalFlying = false;
        windSway = 0f;
        tickCounter = 0;
        initialized = false;
    }

    private static float lerp(float current, float target, float factor) {
        return current + (target - current) * factor;
    }
}