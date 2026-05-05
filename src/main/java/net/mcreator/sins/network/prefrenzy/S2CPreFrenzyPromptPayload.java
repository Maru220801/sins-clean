package net.mcreator.sins.network.prefrenzy;

import net.neoforged.neoforge.network.handling.IPayloadContext;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.sins.SinsMod;

public record S2CPreFrenzyPromptPayload(
		int nonce,
		byte expected,     // 0=W 1=A 2=S 3=D
		boolean visible,
		int buildRaw,      // 0..1000
		int totalTicks,
		int leftTicks
) implements CustomPacketPayload {

	public static final Type<S2CPreFrenzyPromptPayload> TYPE =
			new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "s2c_prefrenzy_prompt"));

	public static final StreamCodec<RegistryFriendlyByteBuf, S2CPreFrenzyPromptPayload> STREAM_CODEC =
			StreamCodec.of((buf, msg) -> {
				buf.writeInt(msg.nonce);
				buf.writeByte(msg.expected);
				buf.writeBoolean(msg.visible);
				buf.writeInt(msg.buildRaw);
				buf.writeInt(msg.totalTicks);
				buf.writeInt(msg.leftTicks);
			}, buf -> new S2CPreFrenzyPromptPayload(
					buf.readInt(),
					buf.readByte(),
					buf.readBoolean(),
					buf.readInt(),
					buf.readInt(),
					buf.readInt()
			));

	@Override
	public Type<S2CPreFrenzyPromptPayload> type() {
		return TYPE;
	}

	public static void handleData(final S2CPreFrenzyPromptPayload message, final IPayloadContext context) {
		if (context.flow() != PacketFlow.CLIENTBOUND) return;

		context.enqueueWork(() -> net.mcreator.sins.client.prefrenzy.SinsPreFrenzyClientState.on(message))
				.exceptionally(e -> {
					context.connection().disconnect(Component.literal(e.getMessage()));
					return null;
				});
	}
}