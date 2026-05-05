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

import net.mcreator.sins.procedures.BoundSlot1PressedProcedure;
import net.mcreator.sins.procedures.BoundSlot1ReleasedProcedure;
import net.mcreator.sins.procedures.BoundSlot2PressedProcedure;
import net.mcreator.sins.procedures.BoundSlot2ReleasedProcedure;
import net.mcreator.sins.procedures.BoundSlot3PressedProcedure;
import net.mcreator.sins.procedures.BoundSlot3ReleasedProcedure;
import net.mcreator.sins.procedures.BoundSlot4PressedProcedure;
import net.mcreator.sins.procedures.BoundSlot4ReleasedProcedure;
import net.mcreator.sins.procedures.BoundSlot5PressedProcedure;
import net.mcreator.sins.procedures.BoundSlot5ReleasedProcedure;
import net.mcreator.sins.procedures.BoundSlot6PressedProcedure;
import net.mcreator.sins.procedures.BoundSlot6ReleasedProcedure;
import net.mcreator.sins.procedures.BoundSlot7PressedProcedure;
import net.mcreator.sins.procedures.BoundSlot7ReleasedProcedure;
import net.mcreator.sins.procedures.BoundSlot8PressedProcedure;
import net.mcreator.sins.procedures.BoundSlot8ReleasedProcedure;
import net.mcreator.sins.procedures.BoundSlot9PressedProcedure;
import net.mcreator.sins.procedures.BoundSlot9ReleasedProcedure;
import net.mcreator.sins.procedures.BoundSlot10PressedProcedure;
import net.mcreator.sins.procedures.BoundSlot10ReleasedProcedure;
import net.mcreator.sins.SinsMod;

@EventBusSubscriber
public record KeyBindSkillMessage(int eventType, int pressedms) implements CustomPacketPayload {
	public static final Type<KeyBindSkillMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "key_key_bind_skill"));
	public static final StreamCodec<RegistryFriendlyByteBuf, KeyBindSkillMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, KeyBindSkillMessage message) -> {
		buffer.writeInt(message.eventType);
		buffer.writeInt(message.pressedms);
	}, (RegistryFriendlyByteBuf buffer) -> new KeyBindSkillMessage(buffer.readInt(), buffer.readInt()));

	@Override
	public Type<KeyBindSkillMessage> type() {
		return TYPE;
	}

	public static void handleData(final KeyBindSkillMessage message, final IPayloadContext context) {
		if (context.flow() == PacketFlow.SERVERBOUND) {
			context.enqueueWork(() -> {
				pressAction(context.player(), message.eventType, message.pressedms);
			}).exceptionally(e -> {
				context.connection().disconnect(Component.literal(e.getMessage()));
				return null;
			});
		}
	}

	public static void pressAction(Player entity, int type, int pressedms) {
		Level world = entity.level();

		if (!world.hasChunkAt(entity.blockPosition()))
			return;

		if (type == 0)
			BoundSlot1PressedProcedure.execute(world, entity);
		if (type == 1)
			BoundSlot1ReleasedProcedure.execute(world, entity);

		if (type == 2)
			BoundSlot2PressedProcedure.execute(world, entity);
		if (type == 3)
			BoundSlot2ReleasedProcedure.execute(world, entity);

		if (type == 4)
			BoundSlot3PressedProcedure.execute(world, entity);
		if (type == 5)
			BoundSlot3ReleasedProcedure.execute(world, entity);

		if (type == 6)
			BoundSlot4PressedProcedure.execute(world, entity);
		if (type == 7)
			BoundSlot4ReleasedProcedure.execute(world, entity);

		if (type == 8)
			BoundSlot5PressedProcedure.execute(world, entity);
		if (type == 9)
			BoundSlot5ReleasedProcedure.execute(world, entity);

		if (type == 10)
			BoundSlot6PressedProcedure.execute(world, entity);
		if (type == 11)
			BoundSlot6ReleasedProcedure.execute(world, entity);

		if (type == 12)
			BoundSlot7PressedProcedure.execute(world, entity);
		if (type == 13)
			BoundSlot7ReleasedProcedure.execute(world, entity);

		if (type == 14)
			BoundSlot8PressedProcedure.execute(world, entity);
		if (type == 15)
			BoundSlot8ReleasedProcedure.execute(world, entity);

		if (type == 16)
			BoundSlot9PressedProcedure.execute(world, entity);
		if (type == 17)
			BoundSlot9ReleasedProcedure.execute(world, entity);

		if (type == 18)
			BoundSlot10PressedProcedure.execute(world, entity);
		if (type == 19)
			BoundSlot10ReleasedProcedure.execute(world, entity);
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		SinsMod.addNetworkMessage(KeyBindSkillMessage.TYPE, KeyBindSkillMessage.STREAM_CODEC, KeyBindSkillMessage::handleData);
	}
}