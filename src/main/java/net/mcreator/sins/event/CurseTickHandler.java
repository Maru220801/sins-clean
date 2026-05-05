package net.mcreator.sins.event;

import net.mcreator.sins.procedures.CurseEffectsProcedure;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber
public class CurseTickHandler {

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        
        // Только на сервере
        if (player.level().isClientSide()) return;
        
        // Hungry Gambit - проверка голода
        CurseEffectsProcedure.applyHungryGambit(player);
        
        // Lunar Zenith - проверка полуночи
        CurseEffectsProcedure.applyLunarZenith(player);
    }
}