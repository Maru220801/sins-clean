package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class LevelBar4Procedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).EXPLEVELUP * 0.8 < entity.getData(SinsModVariables.PLAYER_VARIABLES).EXP) {
			return true;
		}
		return false;
	}
}