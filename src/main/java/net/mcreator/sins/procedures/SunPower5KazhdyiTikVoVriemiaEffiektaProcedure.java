package net.mcreator.sins.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.core.particles.ParticleTypes;

import net.mcreator.sins.init.SinsModMobEffects;

public class SunPower5KazhdyiTikVoVriemiaEffiektaProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double particleRadius = 0;
		double particleAmount = 0;
		double ParA = 0;
		double ParR = 0;
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SUN_POWER_5) ? _livEnt.getEffect(SinsModMobEffects.SUN_POWER_5).getAmplifier() : 0) == 1) {
			particleAmount = 60;
			particleRadius = 10;
			for (int index0 = 0; index0 < (int) particleAmount; index0++) {
				world.addParticle(ParticleTypes.FLAME, (x + 0 + Mth.nextDouble(RandomSource.create(), -0.1, 0.1) * particleRadius), (y + 0 + Mth.nextDouble(RandomSource.create(), 0, 5) * particleRadius),
						(z + 0 + Mth.nextDouble(RandomSource.create(), -0.1, 0.1) * particleRadius), 0, 0, 0);
			}
		}
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SUN_POWER_5) ? _livEnt.getEffect(SinsModMobEffects.SUN_POWER_5).getAmplifier() : 0) == 2) {
			ParA = 4;
			ParR = 4;
			for (int index1 = 0; index1 < (int) ParA; index1++) {
				world.addParticle(ParticleTypes.FLAME, (x + 0 + Mth.nextDouble(RandomSource.create(), -1, 1) * ParR), (y + 0 + Mth.nextDouble(RandomSource.create(), -0.5, 0.5)), (z + 0 + Mth.nextDouble(RandomSource.create(), -1, 1) * ParR), 0, 0, 0);
			}
		}
	}
}