package net.mcreator.sins.network;

import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.chat.Component;
import net.minecraft.network.RegistryFriendlyByteBuf;

import net.mcreator.sins.procedures.DashDirectionProcedure;
import net.mcreator.sins.SinsMod;

@EventBusSubscriber
public record DashDirectionButtonMessage(int eventType, int pressedms, String direction) implements CustomPacketPayload {
	public static final Type<DashDirectionButtonMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "key_dash_direction_button"));
	
	public static final StreamCodec<RegistryFriendlyByteBuf, DashDirectionButtonMessage> STREAM_CODEC = StreamCodec.of(
		(RegistryFriendlyByteBuf buffer, DashDirectionButtonMessage message) -> {
			buffer.writeInt(message.eventType);
			buffer.writeInt(message.pressedms);
			buffer.writeUtf(message.direction);
		}, 
		(RegistryFriendlyByteBuf buffer) -> new DashDirectionButtonMessage(
			buffer.readInt(), 
			buffer.readInt(), 
			buffer.readUtf(32)
		)
	);

	// Конструктор который вызывает MCreator (без direction)
	// Автоматически определяет направление на КЛИЕНТЕ
	public DashDirectionButtonMessage(int eventType, int pressedms) {
		this(eventType, pressedms, getDirectionFromClient());
	}

	@Override
	public Type<DashDirectionButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final DashDirectionButtonMessage message, final IPayloadContext context) {
		if (context.flow() == PacketFlow.SERVERBOUND) {
			context.enqueueWork(() -> {
				pressAction(context.player(), message.eventType, message.pressedms, message.direction);
			}).exceptionally(e -> {
				context.connection().disconnect(Component.literal(e.getMessage()));
				return null;
			});
		}
	}

	// Метод с 4 аргументами — вызывается при получении пакета на сервере
	public static void pressAction(Player entity, int type, int pressedms, String direction) {
		Level world = entity.level();
		if (!world.hasChunkAt(entity.blockPosition()))
			return;
		if (type == 0) {
			DashDirectionProcedure.execute(entity, direction);
		}
	}

	// Метод с 3 аргументами — вызывается MCreator локально на клиенте
	// Ничего не делаем на клиенте, вся логика на сервере
	public static void pressAction(Player entity, int type, int pressedms) {
		// Пустой метод для совместимости с MCreator
		// Реальная логика выполняется на сервере через пакет
	}

	// Определение направления на клиенте
	private static String getDirectionFromClient() {
		try {
			var mc = net.minecraft.client.Minecraft.getInstance();
			if (mc.player == null) return "forward";
			if (mc.options.keyDown.isDown()) return "backward";
			if (mc.options.keyLeft.isDown()) return "left";
			if (mc.options.keyRight.isDown()) return "right";
			return "forward";
		} catch (Throwable t) {
			return "forward";
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		SinsMod.addNetworkMessage(DashDirectionButtonMessage.TYPE, DashDirectionButtonMessage.STREAM_CODEC, DashDirectionButtonMessage::handleData);
	}
}