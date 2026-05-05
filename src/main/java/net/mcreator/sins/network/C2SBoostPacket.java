package net.mcreator.sins.network;

import net.mcreator.sins.FlightHandler;
import net.mcreator.sins.FlightState;
import net.mcreator.sins.SinsMod;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record C2SBoostPacket(boolean boosting) implements CustomPacketPayload {

	public static final Type<C2SBoostPacket> TYPE =
		new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "boost"));

	public static final StreamCodec<ByteBuf, C2SBoostPacket> STREAM_CODEC =
		StreamCodec.composite(
			ByteBufCodecs.BOOL, C2SBoostPacket::boosting,
			C2SBoostPacket::new
		);

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	public static void handle(C2SBoostPacket packet, IPayloadContext context) {
		context.enqueueWork(() -> {
			if (!(context.player() instanceof ServerPlayer player)) return;

			if (packet.boosting()) {
				// ВКЛЮЧЕНИЕ буста только через проверку энергии/кд
				FlightHandler.tryStartBoost(player);
			} else {
				// ВЫКЛЮЧЕНИЕ буста по отпусканию кнопки
				FlightState.setBoosting(player.getUUID(), false);
			}
		});
	}
}