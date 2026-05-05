package net.mcreator.sins.procedures;

import virtuoel.pehkui.api.ScaleTypes;
import virtuoel.pehkui.api.ScaleOperations;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.init.SinsModMobEffects;

public class SunEffectPriIstiechieniiEffiektaProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SUN_EFFECT) ? _livEnt.getEffect(SinsModMobEffects.SUN_EFFECT).getAmplifier() : 0) == 1) {
			ScaleTypes.WIDTH.getScaleData(entity).setTargetScale((float) ScaleOperations.SUBTRACT.applyAsDouble(ScaleTypes.WIDTH.getScaleData(entity).getTargetScale(), 0.25));
			ScaleTypes.HEIGHT.getScaleData(entity).setTargetScale((float) ScaleOperations.SUBTRACT.applyAsDouble(ScaleTypes.HEIGHT.getScaleData(entity).getTargetScale(), 0.25));
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.max_mana = entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana - 2000;
				_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana - 2000;
				_vars.markSyncDirty();
			}
		}
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SUN_EFFECT) ? _livEnt.getEffect(SinsModMobEffects.SUN_EFFECT).getAmplifier() : 0) == 2) {
			ScaleTypes.WIDTH.getScaleData(entity).setTargetScale((float) ScaleOperations.SUBTRACT.applyAsDouble(ScaleTypes.WIDTH.getScaleData(entity).getTargetScale(), 0.3));
			ScaleTypes.HEIGHT.getScaleData(entity).setTargetScale((float) ScaleOperations.SUBTRACT.applyAsDouble(ScaleTypes.HEIGHT.getScaleData(entity).getTargetScale(), 0.3));
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.max_mana = entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana - 2500;
				_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana - 2500;
				_vars.markSyncDirty();
			}
		}
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SUN_EFFECT) ? _livEnt.getEffect(SinsModMobEffects.SUN_EFFECT).getAmplifier() : 0) == 3) {
			ScaleTypes.HEIGHT.getScaleData(entity).setTargetScale((float) ScaleOperations.SUBTRACT.applyAsDouble(ScaleTypes.HEIGHT.getScaleData(entity).getTargetScale(), 0.35));
			ScaleTypes.WIDTH.getScaleData(entity).setTargetScale((float) ScaleOperations.SUBTRACT.applyAsDouble(ScaleTypes.WIDTH.getScaleData(entity).getTargetScale(), 0.35));
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.max_mana = entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana - 3500;
				_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana - 3500;
				_vars.markSyncDirty();
			}
		}
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SUN_EFFECT) ? _livEnt.getEffect(SinsModMobEffects.SUN_EFFECT).getAmplifier() : 0) == 4) {
			ScaleTypes.HEIGHT.getScaleData(entity).setTargetScale((float) ScaleOperations.SUBTRACT.applyAsDouble(ScaleTypes.HEIGHT.getScaleData(entity).getTargetScale(), 0.6));
			ScaleTypes.WIDTH.getScaleData(entity).setTargetScale((float) ScaleOperations.SUBTRACT.applyAsDouble(ScaleTypes.WIDTH.getScaleData(entity).getTargetScale(), 0.6));
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.max_mana = entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana - 4000;
				_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana - 4000;
				_vars.markSyncDirty();
			}
		}
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SUN_EFFECT) ? _livEnt.getEffect(SinsModMobEffects.SUN_EFFECT).getAmplifier() : 0) == 5) {
			ScaleTypes.HEIGHT.getScaleData(entity).setTargetScale((float) ScaleOperations.SUBTRACT.applyAsDouble(ScaleTypes.HEIGHT.getScaleData(entity).getTargetScale(), 0.8));
			ScaleTypes.WIDTH.getScaleData(entity).setTargetScale((float) ScaleOperations.SUBTRACT.applyAsDouble(ScaleTypes.WIDTH.getScaleData(entity).getTargetScale(), 0.8));
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.max_mana = entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana - 5000;
				_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana - 5000;
				_vars.markSyncDirty();
			}
		}
	}
}