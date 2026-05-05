package net.mcreator.sins.network;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.client.SoulDrainClientState;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.UUID;

public record SoulDrainSyncPacket(
    UUID duelId,
    float bar,
    int currentKey,
    float keyX,
    float keyY,
    int phase,
    int combo,
    float countdownTimer,
    float keyTimeLimit,
    long keySpawnTime,
    float timeRemaining,
    boolean isCaster
) implements CustomPacketPayload {

    public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "soul_drain_sync");
    public static final Type<SoulDrainSyncPacket> TYPE = new Type<>(ID);

    public static final StreamCodec<FriendlyByteBuf, SoulDrainSyncPacket> CODEC = StreamCodec.ofMember(
        SoulDrainSyncPacket::write,
        SoulDrainSyncPacket::read
    );

    public void write(FriendlyByteBuf buf) {
        buf.writeUUID(duelId);
        buf.writeFloat(bar);
        buf.writeVarInt(currentKey);
        buf.writeFloat(keyX);
        buf.writeFloat(keyY);
        buf.writeVarInt(phase);
        buf.writeVarInt(combo);
        buf.writeFloat(countdownTimer);
        buf.writeFloat(keyTimeLimit);
        buf.writeLong(keySpawnTime);
        buf.writeFloat(timeRemaining);
        buf.writeBoolean(isCaster);
    }

    public static SoulDrainSyncPacket read(FriendlyByteBuf buf) {
        return new SoulDrainSyncPacket(
            buf.readUUID(),
            buf.readFloat(),
            buf.readVarInt(),
            buf.readFloat(),
            buf.readFloat(),
            buf.readVarInt(),
            buf.readVarInt(),
            buf.readFloat(),
            buf.readFloat(),
            buf.readLong(),
            buf.readFloat(),
            buf.readBoolean()
        );
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(SoulDrainSyncPacket packet, IPayloadContext context) {
        context.enqueueWork(() -> {
            SoulDrainClientState.syncDuel(packet);
        });
    }
}