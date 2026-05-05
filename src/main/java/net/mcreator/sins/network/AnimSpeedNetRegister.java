package net.mcreator.sins.network;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = "sins", bus = EventBusSubscriber.Bus.MOD)
public final class AnimSpeedNetRegister {
    @SubscribeEvent
    public static void register(final RegisterPayloadHandlersEvent event) {
        PayloadRegistrar reg = event.registrar("sins");

        // S2C — только анимация
        reg.playToClient(
            SetAnimSpeedPayload.TYPE,
            SetAnimSpeedPayload.STREAM_CODEC,
            new SetAnimSpeedPayload.Handler()
        );
        
        // LMB и RMB теперь регистрируются в SinsNetworkRegistry.java
    }
}