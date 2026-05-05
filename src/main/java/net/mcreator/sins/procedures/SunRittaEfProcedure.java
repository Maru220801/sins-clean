package net.mcreator.sins.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.sins.init.SinsModMobEffects;

public class SunRittaEfProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SUN_RITTA) ? _livEnt.getEffect(SinsModMobEffects.SUN_RITTA).getAmplifier() : 0) == 1) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 9999, 3));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 9999, 3));
		}
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SUN_RITTA) ? _livEnt.getEffect(SinsModMobEffects.SUN_RITTA).getAmplifier() : 0) == 2) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 9999, 6));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 9999, 6));
		}
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SUN_RITTA) ? _livEnt.getEffect(SinsModMobEffects.SUN_RITTA).getAmplifier() : 0) == 3) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 9999, 9));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 9999, 9));
		}
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SUN_RITTA) ? _livEnt.getEffect(SinsModMobEffects.SUN_RITTA).getAmplifier() : 0) == 4) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 9999, 12));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 9999, 12));
		}
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SUN_RITTA) ? _livEnt.getEffect(SinsModMobEffects.SUN_RITTA).getAmplifier() : 0) == 5) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 9999, 15));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 9999, 15));
		}
	}
}