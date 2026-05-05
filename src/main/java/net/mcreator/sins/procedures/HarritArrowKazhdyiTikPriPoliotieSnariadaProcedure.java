package net.mcreator.sins.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.SimpleParticleType;

import net.mcreator.sins.init.SinsModParticleTypes;

public class HarritArrowKazhdyiTikPriPoliotieSnariadaProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (world instanceof ServerLevel _level)
			_level.sendParticles((SimpleParticleType) (SinsModParticleTypes.PARTIC_HARRIT.get()), x, y, z, 40, 0.5, 0.5, 0.5, 1);
	}
}