package net.mcreator.sins.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class EffectFormPriIstiechieniiEffiektaProcedure {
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
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana - 1 >= entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana - 1;
				_vars.markSyncDirty();
			}
		}
	}
}