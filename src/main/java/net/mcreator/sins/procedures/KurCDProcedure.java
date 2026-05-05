package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class KurCDProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).RelicsCD >= 0) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.RelicsCD = entity.getData(SinsModVariables.PLAYER_VARIABLES).RelicsCD - 1;
				_vars.markSyncDirty();
			}
		}
	}
}