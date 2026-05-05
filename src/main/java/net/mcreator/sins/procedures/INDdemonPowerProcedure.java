package net.mcreator.sins.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.init.SinsModMobEffects;

public class INDdemonPowerProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(SinsModMobEffects.DEMON_MARK_1)) {
			return "Demon Power: " + Math.round(entity.getData(SinsModVariables.PLAYER_VARIABLES).DemonMarkPickPower) + "%";
		}
		return "" + Math.round(entity.getData(SinsModVariables.PLAYER_VARIABLES).DemonMarkPickPower);
	}
}