package net.mcreator.sins;

import net.mcreator.sins.duel.SoulDrainManager;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

@EventBusSubscriber(modid = SinsMod.MODID)
public class ServerTickHandler {
    
    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        var server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) return;
        
        for (ServerLevel level : server.getAllLevels()) {
            SoulDrainManager.get().tick(level);
            break;
        }
    }
}