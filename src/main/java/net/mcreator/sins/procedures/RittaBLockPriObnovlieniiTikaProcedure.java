package net.mcreator.sins.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.SimpleParticleType;

import net.mcreator.sins.init.SinsModParticleTypes;

public class RittaBLockPriObnovlieniiTikaProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (world instanceof ServerLevel _level)
			_level.sendParticles((SimpleParticleType) (SinsModParticleTypes.FIRE_SUN.get()), x, y, z, 5, 0.5, 0.5, 0.5, 0.5);
	}
}