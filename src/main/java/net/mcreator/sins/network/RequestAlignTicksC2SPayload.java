package net.mcreator.sins.network;

import net.mcreator.sins.SinsMod;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.handling.IPayloadHandler;
import net.minecraft.server.level.ServerPlayer;

public record RequestAlignTicksC2SPayload(int ticks) implements CustomPacketPayload {
public static final Type<RequestAlignTicksC2SPayload> TYPE =
new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "req_align_ticks"));
public static final StreamCodec<FriendlyByteBuf, RequestAlignTicksC2SPayload> STREAM_CODEC = new StreamCodec<>() {
    @Override public RequestAlignTicksC2SPayload decode(FriendlyByteBuf buf) { return new RequestAlignTicksC2SPayload(buf.readVarInt()); }
    @Override public void encode(FriendlyByteBuf buf, RequestAlignTicksC2SPayload msg) { buf.writeVarInt(msg.ticks()); }
};

public static final IPayloadHandler<RequestAlignTicksC2SPayload> HANDLER = (msg, ctx) -> {
    ctx.enqueueWork(() -> {
        if (!(ctx.player() instanceof ServerPlayer sp)) return;
        PacketDistributor.sendToPlayersTrackingEntityAndSelf(
            sp, new SetAlignTicksPayload(sp.getId(), msg.ticks())
        );
    });
};

@Override
public Type<? extends CustomPacketPayload> type() { return TYPE; }
}