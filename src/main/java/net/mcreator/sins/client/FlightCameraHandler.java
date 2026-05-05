package net.mcreator.sins.client;

import net.mcreator.sins.FlightState;
import net.mcreator.sins.SinsMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;

@EventBusSubscriber(modid = SinsMod.MODID, value = Dist.CLIENT)
public final class FlightCameraHandler {
    private FlightCameraHandler() {}

    // ── Крен от поворота (движение камеры во время полёта) ──
    private static float turnRoll = 0f;
    private static float prevYaw = 0f;
    private static final float MAX_TURN_ROLL = 10f;
    private static final float TURN_LERP = 0.12f;
    private static final float TURN_RETURN = 0.16f;

    // ── Анимация рывка (короткий крен) ──
    private static float dashRoll = 0f;
    private static float dashKick = 0f;

    private static final float DASH_KICK = 18.0f;
    private static final float DASH_DAMPING = 0.78f;

    // ── Динамический FOV (перенесено сюда из HUD) ──
    private static final double MAX_FOV_ADD = 25.0;
    private static final double SPEED_FOR_MAX_FOV = 2.8;
    private static double currentFovIncrease = 0.0;

    // Общие переменные
    private static long lastNanos = 0L;

    /** Важно: если вдруг знак не совпадёт с ощущением — просто поменяй +/- здесь */
    public static void triggerSideDashAnimation(boolean right) {
        // right=true => наклон вправо
        dashKick += (right ? 1f : -1f) * DASH_KICK;
    }

    /** Сброс всех камерных эффектов (в 0) */
    public static void forceReset() {
        turnRoll = 0f;
        dashRoll = 0f;
        dashKick = 0f;
        currentFovIncrease = 0.0;
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) return;
        
        // Расчет Delta Time (dt) для плавной анимации
        long now = System.nanoTime();
        if (lastNanos == 0L) lastNanos = now;
        double dt = (now - lastNanos) / 1_000_000_000.0;
        lastNanos = now;
        if (dt < 0) dt = 0;
        if (dt > 0.25) dt = 0.25;

        // --- Обновление крена от рывка (dash roll) ---
        dashRoll += dashKick;
        dashKick = 0f;
        dashRoll *= DASH_DAMPING;
        if (Math.abs(dashRoll) < 0.01f) dashRoll = 0f;
        
        // --- Обновление FOV ---
        updateFov(player, dt);

        // если игрок НЕ летит — быстрее гасим всё, чтобы ничего не “залипало”
        boolean flying = FlightState.isClientFlying() || player.getAbilities().flying;
        if (!flying) {
            turnRoll *= 0.55f;
            dashRoll *= 0.55f;
            if (Math.abs(turnRoll) < 0.01f) turnRoll = 0f;
            if (Math.abs(dashRoll) < 0.01f) dashRoll = 0f;
        }
    }
    
    // Логика расчета FOV, перенесенная из HudOverlay
    private static void updateFov(LocalPlayer player, double dt) {
        double targetFov = 0.0;
        boolean isFlying = FlightState.isClientFlying() || player.getAbilities().flying;

        if (isFlying) {
            Vec3 vel = player.getDeltaMovement();
            double speed = vel.length();
            double progress = Math.min(1.0, speed / SPEED_FOR_MAX_FOV);
            targetFov = MAX_FOV_ADD * progress * progress; // Квадратичная зависимость для более резкого эффекта на скорости
        }

        // Плавное приближение к целевому значению
        double approachSpeed = 50.0; // Можно настроить
        double maxDelta = approachSpeed * dt;
        double diff = targetFov - currentFovIncrease;
        
        if (diff > maxDelta) currentFovIncrease += maxDelta;
        else if (diff < -maxDelta) currentFovIncrease -= maxDelta;
        else currentFovIncrease = targetFov;
    }

    /**
     * LOWEST — чтобы наша камера применялась последней.
     * Это часто решает “анимаций нет”, когда другой обработчик перетирает roll.
     */
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onCameraAngles(ViewportEvent.ComputeCameraAngles event) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) return;

        boolean flying = FlightState.isClientFlying() || player.getAbilities().flying;

        // ── turn roll ──
        if (flying) {
            float yaw = player.getYRot();
            float delta = yaw - prevYaw;
            while (delta > 180f) delta -= 360f;
            while (delta < -180f) delta += 360f;
            prevYaw = yaw;

            float target = -delta * 2.2f;
            float max = MAX_TURN_ROLL;

            if (FlightState.isClientBoosting()) {
                target *= 1.35f;
                max *= 1.35f;
            }

            if (target > max) target = max;
            if (target < -max) target = -max;

            turnRoll += (target - turnRoll) * TURN_LERP;
        } else {
            turnRoll *= (1f - TURN_RETURN);
            if (Math.abs(turnRoll) < 0.01f) turnRoll = 0f;
            prevYaw = player.getYRot();
        }

        float totalRoll = turnRoll + dashRoll;

        if (totalRoll != 0f) {
            event.setRoll(event.getRoll() + totalRoll);
        }
    }

    @SubscribeEvent
    public static void onComputeFov(ViewportEvent.ComputeFov event) {
        if (currentFovIncrease > 0.01) {
            event.setFOV(event.getFOV() + currentFovIncrease);
        }
    }
}