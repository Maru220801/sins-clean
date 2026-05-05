package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class INDManaburstProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).DmV1Active == false) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).meditation == true) {
				return "Mana Burst: " + Math.round(entity.getData(SinsModVariables.PLAYER_VARIABLES).ManaBurst);
			}
		}
		return "" + Math.round(entity.getData(SinsModVariables.PLAYER_VARIABLES).ManaBurst);
	}
}