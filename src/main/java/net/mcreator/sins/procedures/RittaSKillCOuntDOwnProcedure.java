package net.mcreator.sins.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class RittaSKillCOuntDOwnProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).RittaNightCd >= 0) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.RittaNightCd = entity.getData(SinsModVariables.PLAYER_VARIABLES).RittaNightCd - 1;
				_vars.markSyncDirty();
			}
		}
	}
}