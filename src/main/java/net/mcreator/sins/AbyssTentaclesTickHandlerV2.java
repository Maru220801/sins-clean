package net.mcreator.sins;

import net.mcreator.sins.procedures.AbyssTentaclesTickProcedure;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = SinsMod.MODID)
public class AbyssTentaclesTickHandlerV2 {

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            AbyssTentaclesTickProcedure.execute(player.level(), player);
        }
    }
}