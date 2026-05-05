package net.mcreator.sins.network.lockon;

import net.neoforged.neoforge.network.handling.IPayloadContext;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.sins.SinsMod;

public record S2CLockOnTargetPayload(int targetId) implements CustomPacketPayload {

	public static final Type<S2CLockOnTargetPayload> TYPE =
			new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "s2c_lockon_target"));

	public static final StreamCodec<RegistryFriendlyByteBuf, S2CLockOnTargetPayload> STREAM_CODEC =
			StreamCodec.of((buf, msg) -> buf.writeInt(msg.targetId),
					buf -> new S2CLockOnTargetPayload(buf.readInt()));

	@Override
	public Type<S2CLockOnTargetPayload> type() {
		return TYPE;
	}

	public static void handleData(final S2CLockOnTargetPayload message, final IPayloadContext context) {
		if (context.flow() != PacketFlow.CLIENTBOUND) return;

		context.enqueueWork(() -> net.mcreator.sins.client.lockon.SinsLockOnClientState.setTarget(message.targetId))
				.exceptionally(e -> {
					context.connection().disconnect(Component.literal(e.getMessage()));
					return null;
				});
	}
}