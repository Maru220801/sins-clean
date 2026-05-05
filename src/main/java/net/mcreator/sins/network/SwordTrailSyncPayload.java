package net.mcreator.sins.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record SwordTrailSyncPayload(
        int entityId,
        boolean active
) implements CustomPacketPayload {

    public static final Type<SwordTrailSyncPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath("sins", "sword_trail_sync"));

    public static final StreamCodec<FriendlyByteBuf, SwordTrailSyncPayload> STREAM_CODEC =
            StreamCodec.of(SwordTrailSyncPayload::write, SwordTrailSyncPayload::read);

    public static SwordTrailSyncPayload read(FriendlyByteBuf buf) {
        return new SwordTrailSyncPayload(buf.readInt(), buf.readBoolean());
    }

    public static void write(FriendlyByteBuf buf, SwordTrailSyncPayload payload) {
        buf.writeInt(payload.entityId);
        buf.writeBoolean(payload.active);
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}