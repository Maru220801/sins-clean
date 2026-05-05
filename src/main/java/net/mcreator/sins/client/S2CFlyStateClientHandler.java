package net.mcreator.sins.client;

import net.mcreator.sins.FlightState;
import net.mcreator.sins.network.S2CFlyStatePacket;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public final class S2CFlyStateClientHandler {
    private S2CFlyStateClientHandler() {}

    public static void handle(S2CFlyStatePacket msg, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            FlightState.setClientFlying(msg.flying());
            if (!msg.flying()) {
                FlightState.setClientBoosting(false);
            }
        });
    }
}