package net.mcreator.sins.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class FlyWings2Procedure {
	@SubscribeEvent
	public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		if (!(entity == null)) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.wings = entity.getData(SinsModVariables.PLAYER_VARIABLES).wings == false;
				_vars.markSyncDirty();
			}
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).wings == false) {
				if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Fairy >= 1 || entity.getData(SinsModVariables.PLAYER_VARIABLES).Godless >= 1) {
					if (entity instanceof Player _player) {
						_player.getAbilities().mayfly = (entity.getData(SinsModVariables.PLAYER_VARIABLES).wings == true);
						_player.onUpdateAbilities();
					}
					{
						SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
						_vars.wings = entity.getData(SinsModVariables.PLAYER_VARIABLES).wings == true;
						_vars.markSyncDirty();
					}
				}
			}
		}
	}
}