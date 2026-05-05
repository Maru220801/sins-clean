package net.mcreator.sins.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.sins.init.SinsModMobEffects;

public class UsloviaMarkProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(SinsModMobEffects.DEMON_MARK_1)) {
			return true;
		}
		return false;
	}
}