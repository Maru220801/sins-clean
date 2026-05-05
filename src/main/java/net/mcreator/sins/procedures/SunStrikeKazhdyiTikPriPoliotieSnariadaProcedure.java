package net.mcreator.sins.procedures;

import virtuoel.pehkui.api.ScaleTypes;
import virtuoel.pehkui.api.ScaleOperations;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.SimpleParticleType;

import net.mcreator.sins.init.SinsModParticleTypes;
import net.mcreator.sins.SinsMod;

public class SunStrikeKazhdyiTikPriPoliotieSnariadaProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity immediatesourceentity) {
		if (immediatesourceentity == null)
			return;
		if (ScaleTypes.WIDTH.getScaleData(immediatesourceentity).getTargetScale() >= 3) {
			SinsMod.queueServerWork(30, () -> {
				if (world instanceof Level _level && !_level.isClientSide())
					_level.explode(null, x, y, z, 6, Level.ExplosionInteraction.MOB);
			});
		}
		ScaleTypes.WIDTH.getScaleData(immediatesourceentity).setTargetScale((float) ScaleOperations.ADD.applyAsDouble(ScaleTypes.WIDTH.getScaleData(immediatesourceentity).getTargetScale(), 0.2));
		ScaleTypes.HEIGHT.getScaleData(immediatesourceentity).setTargetScale((float) ScaleOperations.ADD.applyAsDouble(ScaleTypes.HEIGHT.getScaleData(immediatesourceentity).getTargetScale(), 0.2));
		SinsMod.queueServerWork(50, () -> {
			if (!immediatesourceentity.level().isClientSide())
				immediatesourceentity.discard();
		});
		immediatesourceentity.setNoGravity(true);
		if (world instanceof ServerLevel _level)
			_level.sendParticles((SimpleParticleType) (SinsModParticleTypes.FIRE_SUN.get()), x, y, z, 30, 1, 1, 1, 1);
	}
}