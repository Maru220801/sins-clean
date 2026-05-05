package net.mcreator.sins.network;

import net.mcreator.sins.client.SwordTrailSyncClientHandler;
import net.mcreator.sins.client.DashTrailSyncClientHandler;
import net.mcreator.sins.client.FlightTrailSyncClientHandler;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = "sins", bus = EventBusSubscriber.Bus.MOD)
public final class SinsNetworkRegistry {
    private SinsNetworkRegistry() {}

    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("sins").versioned("1.0").optional();

        // ===== C2S =====
        registrar.playToServer(
                LMBClickC2SPayload.TYPE,
                LMBClickC2SPayload.STREAM_CODEC,
                LMBClickC2SPayload.HANDLER
        );

        registrar.playToServer(
                RMBClickC2SPayload.TYPE,
                RMBClickC2SPayload.STREAM_CODEC,
                RMBClickC2SPayload.HANDLER
        );

        registrar.playToServer(
                UpgradeSkillC2SPayload.TYPE,
                UpgradeSkillC2SPayload.STREAM_CODEC,
                UpgradeSkillC2SPayload.HANDLER
        );

        registrar.playToServer(
                C2SDoubleJumpPacket.TYPE,
                C2SDoubleJumpPacket.STREAM_CODEC,
                C2SDoubleJumpPacket::handle
        );

        // ✅ РЫВОК В СТОРОНУ (double A/D)
        registrar.playToServer(
                C2SSideDashPacket.TYPE,
                C2SSideDashPacket.STREAM_CODEC,
                C2SSideDashPacket::handle
        );

        // ❌ Бочка отключена — НЕ регистрируем:
        // registrar.playToServer(C2SBarrelRollPacket.TYPE, ...)

        // ===== S2C =====
        if (FMLEnvironment.dist == Dist.CLIENT) {
            registrar.playToClient(
                    SwordTrailSyncPayload.TYPE,
                    SwordTrailSyncPayload.STREAM_CODEC,
                    SwordTrailSyncClientHandler::handle
            );
            registrar.playToClient(
                    DashTrailSyncPayload.TYPE,
                    DashTrailSyncPayload.STREAM_CODEC,
                    DashTrailSyncClientHandler::handle
            );
            registrar.playToClient(
                    FlightTrailSyncPayload.TYPE,
                    FlightTrailSyncPayload.STREAM_CODEC,
                    FlightTrailSyncClientHandler::handle
            );
        } else {
            registrar.playToClient(
                    SwordTrailSyncPayload.TYPE,
                    SwordTrailSyncPayload.STREAM_CODEC,
                    (payload, ctx) -> {}
            );
            registrar.playToClient(
                    DashTrailSyncPayload.TYPE,
                    DashTrailSyncPayload.STREAM_CODEC,
                    (payload, ctx) -> {}
            );
            registrar.playToClient(
                    FlightTrailSyncPayload.TYPE,
                    FlightTrailSyncPayload.STREAM_CODEC,
                    (payload, ctx) -> {}
            );
        }
    }
}