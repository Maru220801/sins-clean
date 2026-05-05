package net.mcreator.sins.network;

import net.mcreator.sins.SinsMod;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record GrapplePacket(boolean active, boolean down) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<GrapplePacket> TYPE = 
        new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "grapple"));

    public static final StreamCodec<FriendlyByteBuf, GrapplePacket> STREAM_CODEC = StreamCodec.composite(
        ByteBufCodecs.BOOL, GrapplePacket::active,
        ByteBufCodecs.BOOL, GrapplePacket::down,
        GrapplePacket::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(GrapplePacket packet, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            if (ctx.player() instanceof ServerPlayer player) {
                var v = player.getData(SinsModVariables.PLAYER_VARIABLES);
                
                if (packet.active()) {
                    v.AbyssGrappleTicks = 80;
                    v.AbyssGrappleDown = packet.down();
                } else {
                    v.AbyssGrappleTicks = 0;
                }
                v.markSyncDirty();
            }
        });
    }
}