package net.mcreator.sins.client;

import net.mcreator.sins.SinsMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@EventBusSubscriber(modid = SinsMod.MODID, value = Dist.CLIENT)
public final class SinsClientTickHandler {
    private SinsClientTickHandler() {}

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        ClientLevel level = mc.level;
        if (level == null) return;

        // Перебираем всех игроков в мире
        for (Player player : level.players()) {
            // Трейл от меча (уже был)
            PlayerRightItemPhotonFxLayer.onClientEntityTick(player);

            // Трейл от полёта (новый)
            FlightTrailLayer.onClientEntityTick(player);
        }
    }
}