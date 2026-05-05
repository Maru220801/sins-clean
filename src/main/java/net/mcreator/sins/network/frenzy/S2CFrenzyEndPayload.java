package net.mcreator.sins.network.frenzy;

import net.neoforged.neoforge.network.handling.IPayloadContext;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.sins.SinsMod;

public record S2CFrenzyEndPayload(boolean broken, int cooldownTicks) implements CustomPacketPayload {
	public static final Type<S2CFrenzyEndPayload> TYPE =
			new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "s2c_frenzy_end"));

	public static final StreamCodec<RegistryFriendlyByteBuf, S2CFrenzyEndPayload> STREAM_CODEC =
			StreamCodec.of((buf, msg) -> {
				buf.writeBoolean(msg.broken);
				buf.writeInt(msg.cooldownTicks);
			}, buf -> new S2CFrenzyEndPayload(buf.readBoolean(), buf.readInt()));

	@Override
	public Type<S2CFrenzyEndPayload> type() {
		return TYPE;
	}

	public static void handleData(final S2CFrenzyEndPayload message, final IPayloadContext context) {
		if (context.flow() != PacketFlow.CLIENTBOUND) return;

		context.enqueueWork(() -> {
			SinsFrenzyClientState.onFrenzyEnd(message);

			try {
				net.mcreator.sins.client.prefrenzy.SinsPreFrenzyClientState.stop();
			} catch (Throwable ignored) {
			}

			try {
				net.mcreator.sins.client.lockon.SinsLockOnClientState.setTarget(-1);
			} catch (Throwable ignored) {
			}
		}).exceptionally(e -> {
			context.connection().disconnect(Component.literal(e.getMessage()));
			return null;
		});
	}
}