package net.mcreator.sins.network;

import net.mcreator.sins.SinsMod;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record FlightTrailSyncPayload(int entityId, boolean active) implements CustomPacketPayload {

    public static final Type<FlightTrailSyncPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "flight_trail_sync"));

    public static final StreamCodec<FriendlyByteBuf, FlightTrailSyncPayload> STREAM_CODEC =
            StreamCodec.of(
                    (buf, msg) -> {
                        buf.writeInt(msg.entityId);
                        buf.writeBoolean(msg.active);
                    },
                    buf -> new FlightTrailSyncPayload(buf.readInt(), buf.readBoolean())
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(FlightTrailSyncPayload msg, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            Player local = ctx.player();
            if (local == null || local.level() == null) return;
            Entity target = local.level().getEntity(msg.entityId);
            if (target != null) {
                target.getPersistentData().putBoolean("FlightTrailActive", msg.active);
            }
        });
    }
}