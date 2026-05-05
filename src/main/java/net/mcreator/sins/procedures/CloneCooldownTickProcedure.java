package net.mcreator.sins.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.server.level.ServerPlayer;

import net.mcreator.sins.entity.CloneManager;

@EventBusSubscriber
public class CloneCooldownTickProcedure {

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            // Тикаем кулдауны клонов
            CloneManager.tickCooldowns(player);
        }
    }
}