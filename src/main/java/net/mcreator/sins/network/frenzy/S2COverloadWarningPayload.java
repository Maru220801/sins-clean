package net.mcreator.sins.network.frenzy;

import net.neoforged.neoforge.network.handling.IPayloadContext;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.sins.SinsMod;

public record S2COverloadWarningPayload(
		boolean active,
		float intensity,
		int leftTicks,
		int totalTicks,
		int powerStage,
		int unlockedStage
) implements CustomPacketPayload {

	public static final Type<S2COverloadWarningPayload> TYPE =
			new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "s2c_overload_warning"));

	public static final StreamCodec<RegistryFriendlyByteBuf, S2COverloadWarningPayload> STREAM_CODEC =
			StreamCodec.of((buf, msg) -> {
				buf.writeBoolean(msg.active);
				buf.writeFloat(msg.intensity);
				buf.writeInt(msg.leftTicks);
				buf.writeInt(msg.totalTicks);
				buf.writeInt(msg.powerStage);
				buf.writeInt(msg.unlockedStage);
			}, buf -> new S2COverloadWarningPayload(
					buf.readBoolean(),
					buf.readFloat(),
					buf.readInt(),
					buf.readInt(),
					buf.readInt(),
					buf.readInt()
			));

	@Override
	public Type<S2COverloadWarningPayload> type() {
		return TYPE;
	}

	public static void handleData(final S2COverloadWarningPayload message, final IPayloadContext context) {
		if (context.flow() != PacketFlow.CLIENTBOUND) return;

		context.enqueueWork(() -> SinsOverloadClientState.on(message))
				.exceptionally(e -> {
					context.connection().disconnect(Component.literal(e.getMessage()));
					return null;
				});
	}
}