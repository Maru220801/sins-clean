package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class UsloviaProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).DmV1Active != true) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).meditation == true) {
				return true;
			}
		}
		return false;
	}
}