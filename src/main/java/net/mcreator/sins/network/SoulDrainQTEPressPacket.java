package net.mcreator.sins.network;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.duel.SoulDrainDuel;
import net.mcreator.sins.duel.SoulDrainManager;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record SoulDrainQTEPressPacket(
    int keyOrdinal,
    boolean isCaster
) implements CustomPacketPayload {

    public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "soul_drain_qte_press");
    public static final Type<SoulDrainQTEPressPacket> TYPE = new Type<>(ID);

    public static final StreamCodec<FriendlyByteBuf, SoulDrainQTEPressPacket> CODEC = StreamCodec.ofMember(
        SoulDrainQTEPressPacket::write,
        SoulDrainQTEPressPacket::read
    );

    public void write(FriendlyByteBuf buf) {
        buf.writeVarInt(keyOrdinal);
        buf.writeBoolean(isCaster);
    }

    public static SoulDrainQTEPressPacket read(FriendlyByteBuf buf) {
        return new SoulDrainQTEPressPacket(
            buf.readVarInt(),
            buf.readBoolean()
        );
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(SoulDrainQTEPressPacket packet, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) {
                SoulDrainDuel.QTEKey key = SoulDrainDuel.QTEKey.values()[packet.keyOrdinal];
                if (packet.isCaster) {
                    SoulDrainManager.get().handleCasterKeyPress(player, key);
                } else {
                    SoulDrainManager.get().handleVictimKeyPress(player, key);
                }
            }
        });
    }
}