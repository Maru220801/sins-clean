package net.mcreator.sins.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record DashTrailSyncPayload(
        int entityId,
        boolean active
) implements CustomPacketPayload {

    public static final Type<DashTrailSyncPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath("sins", "dash_trail_sync"));

    public static final StreamCodec<FriendlyByteBuf, DashTrailSyncPayload> STREAM_CODEC =
            StreamCodec.of(DashTrailSyncPayload::write, DashTrailSyncPayload::read);

    public static DashTrailSyncPayload read(FriendlyByteBuf buf) {
        return new DashTrailSyncPayload(buf.readInt(), buf.readBoolean());
    }

    public static void write(FriendlyByteBuf buf, DashTrailSyncPayload payload) {
        buf.writeInt(payload.entityId);
        buf.writeBoolean(payload.active);
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}