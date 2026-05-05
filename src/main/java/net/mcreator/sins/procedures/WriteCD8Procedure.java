package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class WriteCD8Procedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "CD Skill 8: " + Math.round(entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS8);
	}
}