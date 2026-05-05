package net.mcreator.sins.network;

import net.mcreator.sins.AbyssTentacleInputs;
import net.mcreator.sins.SinsMod;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record TentacleInputC2SPayload(float forward, float strafe, boolean jump, boolean sneak) implements CustomPacketPayload {

    public static final Type<TentacleInputC2SPayload> TYPE =
        new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "tentacle_input"));

    public static final StreamCodec<FriendlyByteBuf, TentacleInputC2SPayload> STREAM_CODEC =
        StreamCodec.of(
            (buf, msg) -> {
                buf.writeFloat(msg.forward);
                buf.writeFloat(msg.strafe);
                buf.writeBoolean(msg.jump);
                buf.writeBoolean(msg.sneak);
            },
            buf -> new TentacleInputC2SPayload(
                buf.readFloat(),
                buf.readFloat(),
                buf.readBoolean(),
                buf.readBoolean()
            )
        );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handleData(TentacleInputC2SPayload msg, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            if (ctx.player() instanceof ServerPlayer sp) {
                AbyssTentacleInputs.set(sp, msg.forward(), msg.strafe(), msg.jump(), msg.sneak());
            }
        });
    }
}