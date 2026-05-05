package net.mcreator.sins.network.frenzy;

import net.neoforged.neoforge.network.handling.IPayloadContext;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.sins.SinsMod;

public record S2CQtePromptPayload(
		int nonce,
		byte expected,        // 0=W,1=A,2=S,3=D
		boolean visible,
		int rage,
		int streak,
		int totalTicks,
		int leftTicks
) implements CustomPacketPayload {

	public static final Type<S2CQtePromptPayload> TYPE =
			new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "s2c_qte_prompt"));

	public static final StreamCodec<RegistryFriendlyByteBuf, S2CQtePromptPayload> STREAM_CODEC =
			StreamCodec.of((buf, msg) -> {
				buf.writeInt(msg.nonce);
				buf.writeByte(msg.expected);
				buf.writeBoolean(msg.visible);
				buf.writeInt(msg.rage);
				buf.writeInt(msg.streak);
				buf.writeInt(msg.totalTicks);
				buf.writeInt(msg.leftTicks);
			}, buf -> new S2CQtePromptPayload(
					buf.readInt(),
					buf.readByte(),
					buf.readBoolean(),
					buf.readInt(),
					buf.readInt(),
					buf.readInt(),
					buf.readInt()
			));

	@Override
	public Type<S2CQtePromptPayload> type() {
		return TYPE;
	}

	public static void handleData(final S2CQtePromptPayload message, final IPayloadContext context) {
		if (context.flow() != PacketFlow.CLIENTBOUND) return;

		context.enqueueWork(() -> {
			// Настоящий Frenzy prompt всегда выключает pre-frenzy overlay
			try {
				net.mcreator.sins.client.prefrenzy.SinsPreFrenzyClientState.stop();
			} catch (Throwable ignored) {
			}

			SinsFrenzyClientState.onPrompt(message);
		}).exceptionally(e -> {
			context.connection().disconnect(Component.literal(e.getMessage()));
			return null;
		});
	}
}