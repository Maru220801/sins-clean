package net.mcreator.sins.network.frenzy;

import net.neoforged.neoforge.network.handling.IPayloadContext;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.frenzy.SinsFrenzySystem;
import net.mcreator.sins.mark.SinsDemonMarkSystem;

public record C2SQteKeyPayload(byte keyIndex) implements CustomPacketPayload {
	public static final Type<C2SQteKeyPayload> TYPE =
			new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "c2s_qte_key"));

	public static final StreamCodec<RegistryFriendlyByteBuf, C2SQteKeyPayload> STREAM_CODEC =
			StreamCodec.of((buf, msg) -> buf.writeByte(msg.keyIndex),
					buf -> new C2SQteKeyPayload(buf.readByte()));

	@Override
	public Type<C2SQteKeyPayload> type() {
		return TYPE;
	}

	public static void handleData(final C2SQteKeyPayload message, final IPayloadContext context) {
		if (context.flow() != PacketFlow.SERVERBOUND) return;

		context.enqueueWork(() -> {
			if (!(context.player() instanceof ServerPlayer sp)) return;

			// If in Frenzy -> Frenzy QTE
			if (sp.getPersistentData().getBoolean("sins_frenzy")) {
				SinsFrenzySystem.handleQteKey(sp, message.keyIndex);
			} else {
				// Otherwise -> PreFrenzy QTE (if active)
				SinsDemonMarkSystem.handlePreFrenzyKey(sp, message.keyIndex);
			}
		}).exceptionally(e -> {
			context.connection().disconnect(Component.literal(e.getMessage()));
			return null;
		});
	}
}