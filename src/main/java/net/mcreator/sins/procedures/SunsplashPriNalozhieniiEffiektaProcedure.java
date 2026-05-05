package net.mcreator.sins.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;

import net.mcreator.sins.init.SinsModMobEffects;
import net.mcreator.sins.SinsMod;

import java.util.Comparator;

public class SunsplashPriNalozhieniiEffiektaProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SUNSPLASH) ? _livEnt.getEffect(SinsModMobEffects.SUNSPLASH).getAmplifier() : 0) == 1) {
			{
				final Vec3 _center = new Vec3(x, y, z);
				for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(20 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
					if (!(entity == entityiterator)) {
						entityiterator.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), 20);
						entityiterator.igniteForSeconds(15);
					}
				}
			}
		}
		if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SUNSPLASH) ? _livEnt.getEffect(SinsModMobEffects.SUNSPLASH).getAmplifier() : 0) == 2) {
			{
				final Vec3 _center = new Vec3(x, y, z);
				for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(10 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
					if (!(entity == entityiterator)) {
						if (entityiterator.onGround()) {
							entityiterator.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), 20);
							entityiterator.igniteForSeconds(15);
						}
					}
				}
			}
			SinsMod.queueServerWork(10, () -> {
				{
					final Vec3 _center = new Vec3(x, y, z);
					for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(20 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
						if (!(entity == entityiterator)) {
							if (entityiterator.onGround()) {
								entityiterator.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), 20);
								entityiterator.igniteForSeconds(15);
							}
						}
					}
				}
				SinsMod.queueServerWork(10, () -> {
					{
						final Vec3 _center = new Vec3(x, y, z);
						for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(25 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
							if (!(entity == entityiterator)) {
								if (entityiterator.onGround()) {
									entityiterator.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), 20);
									entityiterator.igniteForSeconds(15);
								}
							}
						}
					}
					SinsMod.queueServerWork(10, () -> {
						{
							final Vec3 _center = new Vec3(x, y, z);
							for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(35 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
								if (!(entity == entityiterator)) {
									if (entityiterator.onGround()) {
										entityiterator.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), 20);
										entityiterator.igniteForSeconds(15);
									}
								}
							}
						}
					});
				});
			});
		}
	}
}