package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class ExpUp100Procedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		{
			SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
			_vars.EXP = entity.getData(SinsModVariables.PLAYER_VARIABLES).EXP + 100;
			_vars.markSyncDirty();
		}
	}
}