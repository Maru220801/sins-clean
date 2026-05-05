package net.mcreator.sins.network;

import net.mcreator.sins.FlightHandler;
import net.mcreator.sins.SinsMod;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record C2SSideDashPacket(boolean dashRight) implements CustomPacketPayload {

    public static final Type<C2SSideDashPacket> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "side_dash"));

    public static final StreamCodec<FriendlyByteBuf, C2SSideDashPacket> STREAM_CODEC =
            StreamCodec.of(
                    (buf, msg) -> buf.writeBoolean(msg.dashRight),
                    buf -> new C2SSideDashPacket(buf.readBoolean())
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(C2SSideDashPacket msg, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            if (ctx.player() instanceof ServerPlayer player) {
                FlightHandler.trySideDash(player, msg.dashRight());
            }
        });
    }
}