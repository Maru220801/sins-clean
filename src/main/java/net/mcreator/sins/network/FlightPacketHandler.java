package net.mcreator.sins.network;

import net.mcreator.sins.SinsMod;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = SinsMod.MODID, bus = EventBusSubscriber.Bus.MOD)
public class FlightPacketHandler {

    @SubscribeEvent
    public static void onRegisterPayloadHandlers(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar(SinsMod.MODID + "_flight");

        // Клиент → Сервер: toggle полёта
        registrar.playToServer(
            C2SFlyTogglePacket.TYPE,
            C2SFlyTogglePacket.STREAM_CODEC,
            C2SFlyTogglePacket::handle
        );

        // Клиент → Сервер: вкл/выкл boost
        registrar.playToServer(
            C2SBoostPacket.TYPE,
            C2SBoostPacket.STREAM_CODEC,
            C2SBoostPacket::handle
        );

        // Клиент → Сервер: синхронизация velocity в boost
        registrar.playToServer(
            C2SBoostSyncPacket.TYPE,
            C2SBoostSyncPacket.STREAM_CODEC,
            C2SBoostSyncPacket::handle
        );

        // Сервер → Клиент: состояние полёта
        registrar.playToClient(
            S2CFlyStatePacket.TYPE,
            S2CFlyStatePacket.STREAM_CODEC,
            S2CFlyStatePacket::handle
        );
    }
}