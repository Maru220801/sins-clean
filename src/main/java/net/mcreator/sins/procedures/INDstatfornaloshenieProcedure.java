package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class INDstatfornaloshenieProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		return "SkillPoints: " + Math.round(entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint);
	}
}