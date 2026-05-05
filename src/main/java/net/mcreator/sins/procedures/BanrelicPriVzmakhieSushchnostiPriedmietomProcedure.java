package net.mcreator.sins.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.ParticleTypes;

import net.mcreator.sins.network.SinsModVariables;

import java.util.Comparator;

public class BanrelicPriVzmakhieSushchnostiPriedmietomProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		{
			final Vec3 _center = new Vec3(x, y, z);
			for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(10 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
				if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana >= 100) {
					if (entityiterator.getData(SinsModVariables.PLAYER_VARIABLES).Banrelic == 0) {
						if (world instanceof ServerLevel _level)
							_level.sendParticles(ParticleTypes.SWEEP_ATTACK, x, y, z, 5, 1, 1, 1, 1);
						entityiterator.hurt(new DamageSource(world.holderOrThrow(DamageTypes.MAGIC)), 18);
						{
							SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
							_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana - 100;
							_vars.markSyncDirty();
						}
					}
				}
			}
		}
	}
}