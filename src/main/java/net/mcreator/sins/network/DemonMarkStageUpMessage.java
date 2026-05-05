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
public record DemonMarkStageUpMessage(int eventType, int pressedms) implements CustomPacketPayload {
	public static final Type<DemonMarkStageUpMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "key_demon_mark_stage_up"));
	public static final StreamCodec<RegistryFriendlyByteBuf, DemonMarkStageUpMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, DemonMarkStageUpMessage message) -> {
		buffer.writeInt(message.eventType);
		buffer.writeInt(message.pressedms);
	}, (RegistryFriendlyByteBuf buffer) -> new DemonMarkStageUpMessage(buffer.readInt(), buffer.readInt()));

	@Override
	public Type<DemonMarkStageUpMessage> type() {
		return TYPE;
	}

	public static void handleData(final DemonMarkStageUpMessage message, final IPayloadContext context) {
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
		SinsMod.addNetworkMessage(DemonMarkStageUpMessage.TYPE, DemonMarkStageUpMessage.STREAM_CODEC, DemonMarkStageUpMessage::handleData);
	}
}