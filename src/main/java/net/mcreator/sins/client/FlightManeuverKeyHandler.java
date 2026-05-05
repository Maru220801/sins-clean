package net.mcreator.sins.client;

import net.mcreator.sins.FlightState;
import net.mcreator.sins.SinsMod;
import net.mcreator.sins.network.C2SSideDashPacket;
import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = SinsMod.MODID, value = Dist.CLIENT)
public class FlightManeuverKeyHandler {

    private static final long DOUBLE_TAP_WINDOW_MS = 300;
    private static final long COOLDOWN_DASH_MS = 450;
    private static final double MIN_ENERGY_DASH = 10.0;

    private static boolean wasADown = false;
    private static boolean wasDDown = false;

    private static long lastAPressTime = -1;
    private static long lastDPressTime = -1;

    private static long lastDashTime = 0;

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) return;
        if (mc.screen != null) return;

        // ЖЁСТКО: рывки только если твой полёт включен + abilities.flying
        if (!(FlightState.isClientFlying() && player.getAbilities().flying)) {
            reset();
            return;
        }

        long now = System.currentTimeMillis();

        boolean aDown = mc.options.keyLeft.isDown();
        boolean dDown = mc.options.keyRight.isDown();

        // double A => dash LEFT
        if (aDown && !wasADown) {
            if (lastAPressTime != -1 && now - lastAPressTime <= DOUBLE_TAP_WINDOW_MS) {
                tryDash(player, false, now); // false = left
                lastAPressTime = -1;
            } else {
                lastAPressTime = now;
            }
        }

        // double D => dash RIGHT
        if (dDown && !wasDDown) {
            if (lastDPressTime != -1 && now - lastDPressTime <= DOUBLE_TAP_WINDOW_MS) {
                tryDash(player, true, now); // true = right
                lastDPressTime = -1;
            } else {
                lastDPressTime = now;
            }
        }

        if (lastAPressTime != -1 && now - lastAPressTime > DOUBLE_TAP_WINDOW_MS) lastAPressTime = -1;
        if (lastDPressTime != -1 && now - lastDPressTime > DOUBLE_TAP_WINDOW_MS) lastDPressTime = -1;

        wasADown = aDown;
        wasDDown = dDown;
    }

    private static void tryDash(LocalPlayer player, boolean right, long now) {
        if (now - lastDashTime < COOLDOWN_DASH_MS) return;

        SinsModVariables.PlayerVariables vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
        if (vars.FlightEnergy < MIN_ENERGY_DASH) return;

        lastDashTime = now;

        PacketDistributor.sendToServer(new C2SSideDashPacket(right));

        // Анимация локально всегда
        FlightCameraHandler.triggerSideDashAnimation(right);
    }

    private static void reset() {
        wasADown = false;
        wasDDown = false;
        lastAPressTime = -1;
        lastDPressTime = -1;
    }
}