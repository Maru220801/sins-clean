package net.mcreator.sins.network;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.client.SoulDrainClientState;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.UUID;

public record SoulDrainEndPacket(
    UUID duelId,
    int resultOrdinal
) implements CustomPacketPayload {

    public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "soul_drain_end");
    public static final Type<SoulDrainEndPacket> TYPE = new Type<>(ID);

    public static final StreamCodec<FriendlyByteBuf, SoulDrainEndPacket> CODEC = StreamCodec.ofMember(
        SoulDrainEndPacket::write,
        SoulDrainEndPacket::read
    );

    public void write(FriendlyByteBuf buf) {
        buf.writeUUID(duelId);
        buf.writeVarInt(resultOrdinal);
    }

    public static SoulDrainEndPacket read(FriendlyByteBuf buf) {
        return new SoulDrainEndPacket(
            buf.readUUID(),
            buf.readVarInt()
        );
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(SoulDrainEndPacket packet, IPayloadContext context) {
        context.enqueueWork(() -> {
            SoulDrainClientState.endDuel();
        });
    }
}