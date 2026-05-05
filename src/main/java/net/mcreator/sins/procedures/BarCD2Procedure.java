package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class BarCD2Procedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS2 > 0) {
			return true;
		}
		return false;
	}
}