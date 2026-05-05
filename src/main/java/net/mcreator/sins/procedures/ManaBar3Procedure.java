package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class ManaBar3Procedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana * 0.6 <= entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana) {
			return true;
		}
		return false;
	}
}