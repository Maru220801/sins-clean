package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.SinsMod;

public class DemonProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Demon == 1) {
			SinsMod.LOGGER.info("Demon");
		}
		return "Demon";
	}
}