package net.mcreator.sins.events;

import net.mcreator.sins.procedures.DoubleJumpProcedure;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber
public class PlayerLandingHandler {
    
    private static boolean wasOnGround = true;
    
    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        var player = event.getEntity();
        
        boolean onGround = player.onGround();
        
        // Только что приземлился
        if (onGround && !wasOnGround) {
            DoubleJumpProcedure.resetOnGround(player);
        }
        
        wasOnGround = onGround;
    }
}