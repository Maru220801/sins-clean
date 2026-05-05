package net.mcreator.sins.network;

import net.mcreator.sins.FlightHandler;
import net.mcreator.sins.FlightState;
import net.mcreator.sins.SinsMod;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record C2SFlyTogglePacket() implements CustomPacketPayload {

    public static final Type<C2SFlyTogglePacket> TYPE =
        new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "fly_toggle"));

    public static final StreamCodec<FriendlyByteBuf, C2SFlyTogglePacket> STREAM_CODEC =
        StreamCodec.unit(new C2SFlyTogglePacket());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(C2SFlyTogglePacket packet, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) {
                FlightHandler.toggleFlight(player);
                boolean flying = FlightState.isFlying(player.getUUID());
                PacketDistributor.sendToPlayer(player, new S2CFlyStatePacket(flying));
            }
        });
    }
}