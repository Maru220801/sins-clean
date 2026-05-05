package net.mcreator.sins.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.particles.SimpleParticleType;

import net.mcreator.sins.init.SinsModParticleTypes;

public class RMBClickBattleSystemProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof Player) {
			world.addParticle((SimpleParticleType) (SinsModParticleTypes.FIRE_SUN.get()), x, y, z, 0, 1, 0);
		}
	}
}