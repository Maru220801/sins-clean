package net.mcreator.sins.network;

import net.mcreator.sins.FlightState;
import net.mcreator.sins.PehkuiHitbox;
import net.mcreator.sins.SinsMod;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record S2CFlyStatePacket(boolean flying) implements CustomPacketPayload {

    public static final Type<S2CFlyStatePacket> TYPE =
        new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "fly_state"));

    public static final StreamCodec<ByteBuf, S2CFlyStatePacket> STREAM_CODEC =
        StreamCodec.composite(
            ByteBufCodecs.BOOL, S2CFlyStatePacket::flying,
            S2CFlyStatePacket::new
        );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(S2CFlyStatePacket packet, IPayloadContext context) {
        context.enqueueWork(() -> {
            FlightState.setClientFlying(packet.flying());
            if (!packet.flying()) {
                FlightState.setClientBoosting(false);
                if (context.player() != null) {
                    PehkuiHitbox.setBoostHitbox(context.player(), false);
                }
            }
        });
    }
}