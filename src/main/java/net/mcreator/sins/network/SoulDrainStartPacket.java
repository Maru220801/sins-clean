package net.mcreator.sins.network;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.client.SoulDrainClientState;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.UUID;

public record SoulDrainStartPacket(
    UUID duelId,
    int opponentEntityId,
    String opponentName,
    boolean isCaster,
    int currentKey,
    float keyX,
    float keyY,
    float keyTimeLimit,
    float totalDuration,
    int skillLevel
) implements CustomPacketPayload {

    public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "soul_drain_start");
    public static final Type<SoulDrainStartPacket> TYPE = new Type<>(ID);

    public static final StreamCodec<FriendlyByteBuf, SoulDrainStartPacket> CODEC = StreamCodec.ofMember(
        SoulDrainStartPacket::write,
        SoulDrainStartPacket::read
    );

    public void write(FriendlyByteBuf buf) {
        buf.writeUUID(duelId);
        buf.writeVarInt(opponentEntityId);
        buf.writeUtf(opponentName);
        buf.writeBoolean(isCaster);
        buf.writeVarInt(currentKey);
        buf.writeFloat(keyX);
        buf.writeFloat(keyY);
        buf.writeFloat(keyTimeLimit);
        buf.writeFloat(totalDuration);
        buf.writeVarInt(skillLevel);
    }

    public static SoulDrainStartPacket read(FriendlyByteBuf buf) {
        return new SoulDrainStartPacket(
            buf.readUUID(),
            buf.readVarInt(),
            buf.readUtf(),
            buf.readBoolean(),
            buf.readVarInt(),
            buf.readFloat(),
            buf.readFloat(),
            buf.readFloat(),
            buf.readFloat(),
            buf.readVarInt()
        );
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(SoulDrainStartPacket packet, IPayloadContext context) {
        context.enqueueWork(() -> {
            SoulDrainClientState.startDuel(
                packet.duelId,
                packet.opponentEntityId,
                packet.opponentName,
                packet.isCaster,
                packet.currentKey,
                packet.keyX,
                packet.keyY,
                packet.keyTimeLimit,
                packet.totalDuration,
                packet.skillLevel
            );
        });
    }
}