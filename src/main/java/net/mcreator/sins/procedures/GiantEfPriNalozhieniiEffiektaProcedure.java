package net.mcreator.sins.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.init.SinsModMobEffects;

public class GiantEfPriNalozhieniiEffiektaProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana - 150 >= 0) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana - 150;
				_vars.markSyncDirty();
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Unlock1 == 1) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.GIANT_EF) ? _livEnt.getEffect(SinsModMobEffects.GIANT_EF).getDuration() : 0, 3));
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Unlock1 == 2) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.GIANT_EF) ? _livEnt.getEffect(SinsModMobEffects.GIANT_EF).getDuration() : 0, 4));
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Unlock1 == 3) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.GIANT_EF) ? _livEnt.getEffect(SinsModMobEffects.GIANT_EF).getDuration() : 0, 5));
		}
	}
}