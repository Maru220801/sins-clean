package net.mcreator.sins.procedures;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.network.SinsModVariables;

@EventBusSubscriber(modid = SinsMod.MODID)
public class BattlePowerProcedure {

	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "Battle Power: " + (long) computeBattlePower(entity);
	}

	public static double computeBattlePower(Entity entity) {
		if (entity == null)
			return 0.0;

		SinsModVariables.PlayerVariables vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);

		return Math.round(
				vars.max_mana
				+ vars.Resistans * 100.0
				+ vars.Strength * 100.0
				+ vars.Health * 100.0
				+ vars.Speed * 100.0
				+ vars.Level * 100.0
				+ vars.Intelegent * 100.0
		);
	}

	public static void refreshBattlePower(Entity entity) {
		if (entity == null)
			return;

		SinsModVariables.PlayerVariables vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
		double newBP = computeBattlePower(entity);

		if (vars.BP != newBP) {
			vars.BP = newBP;
			vars.markSyncDirty();
		}
	}

	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		if (!(event.getEntity() instanceof ServerPlayer player))
			return;

		// не каждый тик, чтобы не спамить
		if (player.tickCount % 20 != 0)
			return;

		refreshBattlePower(player);
	}
}