package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class ShowEXPProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return Math.round(Math.floor(entity.getData(SinsModVariables.PLAYER_VARIABLES).EXP)) + "/" + Math.round(Math.floor(entity.getData(SinsModVariables.PLAYER_VARIABLES).EXPLEVELUP));
	}
}