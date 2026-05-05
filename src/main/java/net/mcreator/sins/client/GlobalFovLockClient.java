package net.mcreator.sins.client;

import net.mcreator.sins.FlightState;
import net.mcreator.sins.SinsMod;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ComputeFovModifierEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;

@EventBusSubscriber(modid = SinsMod.MODID, value = Dist.CLIENT)
public final class GlobalFovLockClient {

    private static final boolean ENABLED = true;

    private static float smoothFovModifier = 1.0f;

    private static final float FOV_NORMAL_FLIGHT = 1.05f;
    private static final float FOV_BOOST = 1.18f;
    private static final float FOV_BOOST_START = 1.28f;
    private static final float FOV_LERP_UP = 0.06f;
    private static final float FOV_LERP_DOWN = 0.10f;

    private static boolean wasBoosting = false;
    private static float boostStartPulse = 0f;

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onFovModifier(ComputeFovModifierEvent event) {
        if (!ENABLED) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) {
            event.setNewFovModifier(1.0f);
            return;
        }

        boolean flying = FlightState.isClientFlying() && mc.player.getAbilities().flying;
        if (!flying) {
            event.setNewFovModifier(1.0f);
            return;
        }

        event.setNewFovModifier(smoothFovModifier);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onViewportFov(ViewportEvent.ComputeFov event) {
        if (!ENABLED) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        boolean flying = FlightState.isClientFlying() && mc.player.getAbilities().flying;
        if (!flying) {
            double base = 70.0;
            try {
                base = mc.options.fov().get();
            } catch (Throwable ignored) {}
            event.setFOV((float) base);
        }
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        if (!ENABLED) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        boolean flying = FlightState.isClientFlying() && mc.player.getAbilities().flying;

        if (!flying) {
            try {
                if (mc.options.fovEffectScale().get() != 0.0) {
                    mc.options.fovEffectScale().set(0.0);
                }
            } catch (Throwable ignored) {}
        }

        tickFovSmooth(flying);
    }

    private static void tickFovSmooth(boolean flying) {
        if (!flying) {
            smoothFovModifier = Mth.lerp(FOV_LERP_DOWN, smoothFovModifier, 1.0f);
            wasBoosting = false;
            boostStartPulse = 0f;
            return;
        }

        boolean boosting = FlightState.isClientBoosting();

        if (boosting && !wasBoosting) {
            boostStartPulse = 1.0f;
        }
        wasBoosting = boosting;

        boostStartPulse *= 0.75f;
        if (boostStartPulse < 0.01f) boostStartPulse = 0f;

        float targetModifier;
        if (boosting) {
            float boostPulseBonus = boostStartPulse * (FOV_BOOST_START - FOV_BOOST);
            targetModifier = FOV_BOOST + boostPulseBonus;
        } else {
            targetModifier = FOV_NORMAL_FLIGHT;
        }

        float lerpSpeed = smoothFovModifier < targetModifier ? FOV_LERP_UP : FOV_LERP_DOWN;
        smoothFovModifier = Mth.lerp(lerpSpeed, smoothFovModifier, targetModifier);
    }
}