package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class SunINDProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Sun > 1) {
			return "" + Math.round(entity.getData(SinsModVariables.PLAYER_VARIABLES).Sun);
		}
		return "" + Math.round(entity.getData(SinsModVariables.PLAYER_VARIABLES).Sun);
	}
}