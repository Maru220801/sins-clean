package net.mcreator.sins.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class CountdownGS1Procedure {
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
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).CDGS1 > 0) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.CDGS1 = entity.getData(SinsModVariables.PLAYER_VARIABLES).CDGS1 - 1;
				_vars.markSyncDirty();
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS9 > 0) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.CDS9 = entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS9 - 1;
				_vars.markSyncDirty();
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS10 > 0) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.CDS10 = entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS10 - 1;
				_vars.markSyncDirty();
			}
		}
	}
}