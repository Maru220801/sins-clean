package net.mcreator.sins.procedures;

import virtuoel.pehkui.api.ScaleTypes;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.init.SinsModMobEffects;

import java.util.Comparator;

public class DvijenieKazhdyiTikVoVriemiaEffiektaProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity.onGround()) {
			entity.setDeltaMovement(new Vec3((entity.getLookAngle().x), (entity.getLookAngle().y * 2), (entity.getLookAngle().z)));
		} else if (entity.isShiftKeyDown()) {
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(SinsModMobEffects.DVIJENIE);
		}
		{
			final Vec3 _center = new Vec3(x, y, z);
			for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(30 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
				if (!(entityiterator == entity)) {
					if (entityiterator instanceof LivingEntity _livEnt8 && _livEnt8.hasEffect(MobEffects.DAMAGE_RESISTANCE)) {
						if (entityiterator instanceof LivingEntity _entity)
							_entity.setHealth((float) ((entityiterator instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1)
									- (0.1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength / 200) / (ScaleTypes.DEFENSE.getScaleData(entity).getTargetScale()
											+ (entityiterator instanceof LivingEntity _livEnt && _livEnt.hasEffect(MobEffects.DAMAGE_RESISTANCE) ? _livEnt.getEffect(MobEffects.DAMAGE_RESISTANCE).getAmplifier() : 0))));
						entityiterator.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), 5);
					}
					if (!(entityiterator instanceof LivingEntity _livEnt15 && _livEnt15.hasEffect(MobEffects.DAMAGE_RESISTANCE))) {
						if (entityiterator instanceof LivingEntity _entity)
							_entity.setHealth((float) ((entityiterator instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1)
									- (0.1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength / 200) / ScaleTypes.DEFENSE.getScaleData(entity).getTargetScale()));
						entityiterator.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), 5);
					}
				}
			}
		}
	}
}