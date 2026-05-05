package net.mcreator.sins.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.init.SinsModMobEffects;

public class INDdemoncontrolProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(SinsModMobEffects.DEMON_MARK_1)) {
			return "Mental State: " + Math.round(entity.getData(SinsModVariables.PLAYER_VARIABLES).mentalstate);
		}
		return "" + Math.round(entity.getData(SinsModVariables.PLAYER_VARIABLES).mentalstate);
	}
}