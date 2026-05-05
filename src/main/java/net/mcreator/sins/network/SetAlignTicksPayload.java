package net.mcreator.sins.network;

import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record SetAlignTicksPayload(int entityId, int ticks) implements CustomPacketPayload {
public static final Type<SetAlignTicksPayload> TYPE =
new Type<>(ResourceLocation.fromNamespaceAndPath("sins", "set_align_ticks"));
public static final StreamCodec<FriendlyByteBuf, SetAlignTicksPayload> STREAM_CODEC = new StreamCodec<>() {
    @Override public SetAlignTicksPayload decode(FriendlyByteBuf buf) {
        return new SetAlignTicksPayload(buf.readVarInt(), buf.readVarInt());
    }
    @Override public void encode(FriendlyByteBuf buf, SetAlignTicksPayload msg) {
        buf.writeVarInt(msg.entityId());
        buf.writeVarInt(msg.ticks());
    }
};

public static final net.neoforged.neoforge.network.handling.IPayloadHandler<SetAlignTicksPayload> HANDLER =
        (msg, ctx) -> ctx.enqueueWork(() -> {
            var level = Minecraft.getInstance().level;
            if (level == null) return;
            Entity e = level.getEntity(msg.entityId());
            if (e instanceof LivingEntity le) {
                le.getPersistentData().putInt("bs_align_ticks", msg.ticks());
            }
        });

@Override
public Type<? extends CustomPacketPayload> type() {
    return TYPE;
}
}