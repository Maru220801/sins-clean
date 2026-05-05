package net.mcreator.sins.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.sins.init.SinsModMobEffects;

public class SunEffectKazhdyiTikVoVriemiaEffiektaProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SUN_EFFECT) ? _livEnt.getEffect(SinsModMobEffects.SUN_EFFECT).getAmplifier() : 0) == 1) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 9999, 1));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 9999, 3));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SUNDEACT, 9999, 1));
		}
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SUN_EFFECT) ? _livEnt.getEffect(SinsModMobEffects.SUN_EFFECT).getAmplifier() : 0) == 2) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 9999, 2));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SUNDEACT, 9999, 1));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 9999, 5));
		}
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SUN_EFFECT) ? _livEnt.getEffect(SinsModMobEffects.SUN_EFFECT).getAmplifier() : 0) == 3) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 9999, 3));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 9999, 6));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SUNDEACT, 9999, 1));
		}
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SUN_EFFECT) ? _livEnt.getEffect(SinsModMobEffects.SUN_EFFECT).getAmplifier() : 0) == 4) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 9999, 4));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SUNDEACT, 9999, 1));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 9999, 8));
		}
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SUN_EFFECT) ? _livEnt.getEffect(SinsModMobEffects.SUN_EFFECT).getAmplifier() : 0) == 5) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 9999, 5));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SUNDEACT, 9999, 1));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 9999, 10));
		}
	}
}