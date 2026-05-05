package net.mcreator.sins.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@EventBusSubscriber(modid = "sins", value = Dist.CLIENT, bus = EventBusSubscriber.Bus.GAME)
public final class PhotonFxFirstPersonTick {
    private PhotonFxFirstPersonTick() {}

    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        // Вызываем обновление только для клиента
        PlayerRightItemPhotonFxLayer.onClientEntityTick(event.getEntity());
    }
}