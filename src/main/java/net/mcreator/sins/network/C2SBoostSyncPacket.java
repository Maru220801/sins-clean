package net.mcreator.sins.network;

import net.mcreator.sins.FlightState;
import net.mcreator.sins.SinsMod;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/**
 * FIX: клиент НЕ имеет права задавать velocity серверу.
 * Сервер сам считает движение в FlightHandler.
 *
 * Пакет оставлен для совместимости (можно вообще удалить отправку на клиенте).
 */
public record C2SBoostSyncPacket(double x, double y, double z) implements CustomPacketPayload {

	public static final Type<C2SBoostSyncPacket> TYPE =
		new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "boost_sync"));

	public static final StreamCodec<ByteBuf, C2SBoostSyncPacket> STREAM_CODEC =
		StreamCodec.composite(
			ByteBufCodecs.DOUBLE, C2SBoostSyncPacket::x,
			ByteBufCodecs.DOUBLE, C2SBoostSyncPacket::y,
			ByteBufCodecs.DOUBLE, C2SBoostSyncPacket::z,
			C2SBoostSyncPacket::new
		);

	@Override
	public Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	public static void handle(C2SBoostSyncPacket packet, IPayloadContext context) {
		context.enqueueWork(() -> {
			if (!(context.player() instanceof ServerPlayer player)) return;
			// Ничего не делаем. Буст — сервер-авторитетный.
			if (!FlightState.isBoosting(player.getUUID())) return;
		});
	}
}