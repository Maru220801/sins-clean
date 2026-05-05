package net.mcreator.sins.fairyforest;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.fairyforest.FairyForestKingMenuPayloads.C2SAction;
import net.mcreator.sins.fairyforest.FairyForestKingMenuPayloads.C2SRequestMenu;
import net.mcreator.sins.fairyforest.FairyForestKingMenuPayloads.S2COpenMenu;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;

@EventBusSubscriber(modid = SinsMod.MODID, bus = EventBusSubscriber.Bus.MOD)
public class FairyForestKingMenuNetworking {

	@SubscribeEvent
	public static void register(RegisterPayloadHandlersEvent event) {
		var registrar = event.registrar(SinsMod.MODID);
		registrar.playToServer(C2SRequestMenu.TYPE, C2SRequestMenu.STREAM_CODEC, FairyForestKingMenuNetworking::handleRequestMenu);
		registrar.playToServer(C2SAction.TYPE, C2SAction.STREAM_CODEC, FairyForestKingMenuNetworking::handleAction);
		registrar.playToClient(S2COpenMenu.TYPE, S2COpenMenu.STREAM_CODEC, (msg, ctx) -> {
			ctx.enqueueWork(() -> FairyForestKingMenuClient.setLatestData(msg));
		});
	}

	private static void handleRequestMenu(C2SRequestMenu msg, IPayloadContext ctx) {
		ctx.enqueueWork(() -> {
			if (!(ctx.player() instanceof ServerPlayer player)) return;
			if (!(player.level() instanceof ServerLevel level)) return;
			if (level.dimension() != Level.OVERWORLD) return;
			if (!FairyForestManager.isForestKing(player, level)) return;
			sendMenu(player, level);
		});
	}

	private static void handleAction(C2SAction msg, IPayloadContext ctx) {
		ctx.enqueueWork(() -> {
			if (!(ctx.player() instanceof ServerPlayer player)) return;
			if (!(player.level() instanceof ServerLevel level)) return;
			if (level.dimension() != Level.OVERWORLD) return;
			if (!FairyForestManager.isForestKing(player, level)) return;

			FairyForestManager.applyWheelAction(player, msg.actionId());
			sendMenu(player, level);
		});
	}

	public static void sendMenu(ServerPlayer player, ServerLevel level) {
		FairyForestSavedData d = FairyForestSavedData.get(level);

		S2COpenMenu payload = new S2COpenMenu(
			d.forestPlanted,
			d.fairyKingName == null ? "" : d.fairyKingName,
			d.kingOnline,
			d.accessMode,
			d.sanctuarySealed,
			d.sanctuarySealProgress,
			d.centralGrowthPaused,
			d.forestGrowthPaused,
			FairyForestManager.getSourceState(d),
			d.forestTierCurrent,
			d.treeTierCurrent,
			d.radiusBlocks,
			d.fountainPresent,
			(int) d.fountainFluidCurrent,
			(int) d.fountainFluidMax,
			(int) d.bloodNourishment,
			(int) d.corruption,
			(int) d.vitality,
			(int) d.treeCoreHealth,
			(int) d.treeCoreMaxHealth,
			d.treeDestroyed,
			FairyForestBarrierSystem.getBarrierStateName(d),
			FairyForestBarrierSystem.getBarrierEnergyCurrentInt(d),
			FairyForestBarrierSystem.getBarrierEnergyMaxInt(d),
			d.barrierCollapsed,
			FairyForestBarrierSystem.getSourceShieldState(d)
		);

		PacketDistributor.sendToPlayer(player, payload);
	}
}