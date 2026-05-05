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
import net.minecraft.core.BlockPos;

import net.mcreator.sins.procedures.VitalityProcedure;
import net.mcreator.sins.procedures.UpIntelegentProcedure;
import net.mcreator.sins.procedures.StrengthProcedure;
import net.mcreator.sins.procedures.StatmaxmanaProcedure;
import net.mcreator.sins.procedures.DexterityProcedure;
import net.mcreator.sins.SinsMod;

@EventBusSubscriber
public record StatHudButtonMessage(int buttonID, int x, int y, int z) implements CustomPacketPayload {

	public static final Type<StatHudButtonMessage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "stat_hud_buttons"));
	public static final StreamCodec<RegistryFriendlyByteBuf, StatHudButtonMessage> STREAM_CODEC = StreamCodec.of((RegistryFriendlyByteBuf buffer, StatHudButtonMessage message) -> {
		buffer.writeInt(message.buttonID);
		buffer.writeInt(message.x);
		buffer.writeInt(message.y);
		buffer.writeInt(message.z);
	}, (RegistryFriendlyByteBuf buffer) -> new StatHudButtonMessage(buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readInt()));
	@Override
	public Type<StatHudButtonMessage> type() {
		return TYPE;
	}

	public static void handleData(final StatHudButtonMessage message, final IPayloadContext context) {
		if (context.flow() == PacketFlow.SERVERBOUND) {
			context.enqueueWork(() -> handleButtonAction(context.player(), message.buttonID, message.x, message.y, message.z)).exceptionally(e -> {
				context.connection().disconnect(Component.literal(e.getMessage()));
				return null;
			});
		}
	}

	public static void handleButtonAction(Player entity, int buttonID, int x, int y, int z) {
		Level world = entity.level();
		// security measure to prevent arbitrary chunk generation
		if (!world.hasChunkAt(new BlockPos(x, y, z)))
			return;
		if (buttonID == 0) {

			StrengthProcedure.execute(entity);
		}
		if (buttonID == 1) {

			DexterityProcedure.execute(entity);
		}
		if (buttonID == 2) {

			VitalityProcedure.execute(entity);
		}
		if (buttonID == 3) {

			StatmaxmanaProcedure.execute(entity);
		}
		if (buttonID == 4) {

			UpIntelegentProcedure.execute(entity);
		}
	}

	@SubscribeEvent
	public static void registerMessage(FMLCommonSetupEvent event) {
		SinsMod.addNetworkMessage(StatHudButtonMessage.TYPE, StatHudButtonMessage.STREAM_CODEC, StatHudButtonMessage::handleData);
	}
}