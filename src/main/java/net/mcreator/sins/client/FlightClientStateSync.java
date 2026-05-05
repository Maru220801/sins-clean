package net.mcreator.sins.client;

import net.mcreator.sins.FlightState;
import net.mcreator.sins.SinsMod;
import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@EventBusSubscriber(modid = SinsMod.MODID, value = Dist.CLIENT)
public final class FlightClientStateSync {
    private FlightClientStateSync() {}

    private static boolean prevFlying = false;
    private static boolean prevBoosting = false;

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) return;

        SinsModVariables.PlayerVariables vars = player.getData(SinsModVariables.PLAYER_VARIABLES);

        boolean flying = vars.isFlying;
        boolean boosting = vars.flightBoosting;

        // ЖЁСТКО: если стамина кончилась — считаем буст выключенным (даже если синк лагает)
        if (vars.FlightEnergy <= 0.01) {
            boosting = false;
        }

        FlightState.setClientFlying(flying);
        FlightState.setClientBoosting(flying && boosting);

        boolean nowBoosting = flying && boosting;

        // Если буст кончился (в т.ч. от стамины) — гарантированный сброс камеры
        if (prevBoosting && !nowBoosting) {
            FlightCameraHandler.forceReset();
        }

        // Если полёт выключили — тоже сброс
        if (prevFlying && !flying) {
            FlightCameraHandler.forceReset();
        }

        prevFlying = flying;
        prevBoosting = nowBoosting;
    }
}