package net.mcreator.sins.network;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.chat.Component;
import net.minecraft.network.RegistryFriendlyByteBuf;

import net.mcreator.sins.SinsMod;

@EventBusSubscriber
public record ModesSK3Message(int eventType, int pressedms) implements CustomPacketPayload {
	public static final Type<ModesSK3Message> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "key_modes_sk_3"));
	public static final StreamCodec<RegistryFriendlyByteBuf, ModesSK3Message> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, ModesSK3Message message) -> {
		buffer.writeInt(message.eventType);
		buffer.writeInt(message.pressedms);
	}, (RegistryFriendlyByteBuf buffer) -> new ModesSK3Message(buffer.readInt(), buffer.readInt()));

	@Override
	public Type<ModesSK3Message> type() {
		return TYPE;
	}

	public static void handleData(final ModesSK3Message message, final IPayloadContext context) {
		if (context.flow() == PacketFlow.SERVERBOUND) {
			context.enqueueWork(() -> {
			}).exceptionally(e -> {
				context.connection().disconnect(Component.literal(e.getMessage()));
				return null;
			});
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		SinsMod.addNetworkMessage(ModesSK3Message.TYPE, ModesSK3Message.STREAM_CODEC, ModesSK3Message::handleData);
	}
}