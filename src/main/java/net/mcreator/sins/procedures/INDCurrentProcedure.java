package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class INDCurrentProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).DmV1Active != true) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).meditation == true) {
				return Math.round(entity.getData(SinsModVariables.PLAYER_VARIABLES).MeditationCurrent) + "/"
						+ Math.round(entity.getData(SinsModVariables.PLAYER_VARIABLES).meditationneed + 60 * entity.getData(SinsModVariables.PLAYER_VARIABLES).Meditation);
			}
		}
		return "" + Math.round(entity.getData(SinsModVariables.PLAYER_VARIABLES).MeditationCurrent);
	}
}