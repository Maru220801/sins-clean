package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class BanrelicKazhdyiTikVInvientarieProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Banrelic <= 0) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.Banrelic = 1;
				_vars.markSyncDirty();
			}
		}
	}
}