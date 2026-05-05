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
public record ModesSK2Message(int eventType, int pressedms) implements CustomPacketPayload {
	public static final Type<ModesSK2Message> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "key_modes_sk_2"));
	public static final StreamCodec<RegistryFriendlyByteBuf, ModesSK2Message> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, ModesSK2Message message) -> {
		buffer.writeInt(message.eventType);
		buffer.writeInt(message.pressedms);
	}, (RegistryFriendlyByteBuf buffer) -> new ModesSK2Message(buffer.readInt(), buffer.readInt()));

	@Override
	public Type<ModesSK2Message> type() {
		return TYPE;
	}

	public static void handleData(final ModesSK2Message message, final IPayloadContext context) {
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
		SinsMod.addNetworkMessage(ModesSK2Message.TYPE, ModesSK2Message.STREAM_CODEC, ModesSK2Message::handleData);
	}
}