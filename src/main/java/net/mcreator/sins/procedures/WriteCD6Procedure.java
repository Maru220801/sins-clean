package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class WriteCD6Procedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "CD Skill 6: " + Math.round(entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS6);
	}
}