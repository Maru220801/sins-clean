package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class BuffedPriOtpuskaniiKlavishiProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		{
			SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
			_vars.pressed_sunstrike = false;
			_vars.markSyncDirty();
		}
	}
}