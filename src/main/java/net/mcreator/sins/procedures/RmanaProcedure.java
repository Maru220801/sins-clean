package net.mcreator.sins.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.init.SinsModMobEffects;

public class RmanaProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		if (!(entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(SinsModMobEffects.COMBAT_EF))) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.RegenMana = true;
				_vars.markSyncDirty();
			}
		}
		return "" + entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana;
	}
}