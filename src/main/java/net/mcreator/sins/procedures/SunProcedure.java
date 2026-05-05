package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class SunProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Sun <= 5 && entity.getData(SinsModVariables.PLAYER_VARIABLES).Sun >= 1) {
			return true;
		}
		return false;
	}
}