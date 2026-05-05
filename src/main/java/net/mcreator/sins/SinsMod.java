package net.mcreator.sins;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.network.handling.IPayloadHandler;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.capabilities.EntityCapability;
import net.neoforged.fml.util.thread.SidedThreadGroups;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModList;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.IEventBus;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.util.Tuple;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.sins.skills.SinsSkillInit;
import net.mcreator.sins.network.fairyforest.FairyForestWheelNetworking;
import net.mcreator.sins.network.*;
import net.mcreator.sins.init.*;
import net.mcreator.sins.entity.SinsCustomEntities;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.util.Collection;
import java.util.ArrayList;

@Mod("sins")
public class SinsMod {
	public static final Logger LOGGER = LogManager.getLogger(SinsMod.class);
	public static final String MODID = "sins";

	public SinsMod(IEventBus modEventBus) {
		// Start of user code block mod constructor
		SinsModCustomEntities.register(modEventBus);
		// End of user code block mod constructor
		NeoForge.EVENT_BUS.register(this);
		modEventBus.addListener(this::registerNetworking);
		SinsModSounds.REGISTRY.register(modEventBus);
		SinsModItems.REGISTRY.register(modEventBus);
		SinsModEntities.REGISTRY.register(modEventBus);
		SinsModTabs.REGISTRY.register(modEventBus);
		SinsModVariables.ATTACHMENT_TYPES.register(modEventBus);
		SinsModMobEffects.REGISTRY.register(modEventBus);
		SinsModMenus.REGISTRY.register(modEventBus);
		SinsModParticleTypes.REGISTRY.register(modEventBus);
		SinsModAttributes.REGISTRY.register(modEventBus);
		// Start of user code block mod init
		SinsModFairyForestContent.register(modEventBus);
		FairyForestWheelNetworking.registerMessages();
		SinsMod.addNetworkMessage(BindSkillC2SPayload.TYPE, BindSkillC2SPayload.STREAM_CODEC, BindSkillC2SPayload::handleData);
		SinsMod.addNetworkMessage(SoulDrainStartPacket.TYPE, SoulDrainStartPacket.CODEC, SoulDrainStartPacket::handle);
		SinsMod.addNetworkMessage(SoulDrainSyncPacket.TYPE, SoulDrainSyncPacket.CODEC, SoulDrainSyncPacket::handle);
		SinsMod.addNetworkMessage(SoulDrainQTEPressPacket.TYPE, SoulDrainQTEPressPacket.CODEC, SoulDrainQTEPressPacket::handle);
		SinsMod.addNetworkMessage(SoulDrainEndPacket.TYPE, SoulDrainEndPacket.CODEC, SoulDrainEndPacket::handle);
		// ВОТ ЭТО ДОБАВЬ:
		SinsMod.addNetworkMessage(TentacleInputC2SPayload.TYPE, TentacleInputC2SPayload.STREAM_CODEC, TentacleInputC2SPayload::handleData);
		SinsSkillInit.init();
		SinsCustomEntities.register(modEventBus);
		// End of user code block mod init
	}

	// Start of user code block mod methods
	// End of user code block mod methods
	private static boolean networkingRegistered = false;
	private static final Map<CustomPacketPayload.Type<?>, NetworkMessage<?>> MESSAGES = new HashMap<>();

	private record NetworkMessage<T extends CustomPacketPayload>(StreamCodec<? extends FriendlyByteBuf, T> reader, IPayloadHandler<T> handler) {
	}

	public static <T extends CustomPacketPayload> void addNetworkMessage(CustomPacketPayload.Type<T> id, StreamCodec<? extends FriendlyByteBuf, T> reader, IPayloadHandler<T> handler) {
		if (networkingRegistered)
			throw new IllegalStateException("Cannot register new network messages after networking has been registered");
		MESSAGES.put(id, new NetworkMessage<>(reader, handler));
	}

	@SuppressWarnings({"rawtypes", "unchecked"})
	private void registerNetworking(final RegisterPayloadHandlersEvent event) {
		final PayloadRegistrar registrar = event.registrar(MODID);
		MESSAGES.forEach((id, networkMessage) -> registrar.playBidirectional(id, ((NetworkMessage) networkMessage).reader(), ((NetworkMessage) networkMessage).handler()));
		networkingRegistered = true;
	}

	private static final Collection<Tuple<Runnable, Integer>> workQueue = new ConcurrentLinkedQueue<>();

	public static void queueServerWork(int tick, Runnable action) {
		if (Thread.currentThread().getThreadGroup() == SidedThreadGroups.SERVER)
			workQueue.add(new Tuple<>(action, tick));
	}

	@SubscribeEvent
	public void tick(ServerTickEvent.Post event) {
		List<Tuple<Runnable, Integer>> actions = new ArrayList<>();
		workQueue.forEach(work -> {
			work.setB(work.getB() - 1);
			if (work.getB() == 0)
				actions.add(work);
		});
		actions.forEach(e -> e.getA().run());
		workQueue.removeAll(actions);
	}

	public static class CuriosApiHelper {
		private static final EntityCapability<IItemHandler, Void> CURIOS_INVENTORY = EntityCapability.createVoid(ResourceLocation.fromNamespaceAndPath("curios", "item_handler"), IItemHandler.class);

		public static IItemHandler getCuriosInventory(Player player) {
			if (ModList.get().isLoaded("curios")) {
				return player.getCapability(CURIOS_INVENTORY);
			}
			return null;
		}

		public static boolean isCurioItem(ItemStack itemstack) {
			return BuiltInRegistries.ITEM.getTagNames().filter(tagKey -> tagKey.location().getNamespace().equals("curios")).anyMatch(itemstack::is);
		}
	}
}