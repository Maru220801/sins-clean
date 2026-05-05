package net.mcreator.sins.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;

import net.mcreator.sins.network.SinsModVariables;

import java.util.Comparator;

public class RittaBarrageKazhdyiTikVoVriemiaEffiektaProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		{
			final Vec3 _center = new Vec3(x, y, z);
			for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(20 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
				if (!(entityiterator == entity)) {
					if (entityiterator instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(MobEffects.DAMAGE_RESISTANCE)) {
						if (entityiterator instanceof LivingEntity _entity)
							_entity.setHealth((float) ((entityiterator instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1)
									- (2 / (entityiterator instanceof LivingEntity _livEnt && _livEnt.hasEffect(MobEffects.DAMAGE_RESISTANCE) ? _livEnt.getEffect(MobEffects.DAMAGE_RESISTANCE).getAmplifier() : 0)
											+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower / 100)));
						entityiterator.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), 5);
					}
					if (!(entityiterator instanceof LivingEntity _livEnt7 && _livEnt7.hasEffect(MobEffects.DAMAGE_RESISTANCE))) {
						if (entityiterator instanceof LivingEntity _entity)
							_entity.setHealth((float) ((entityiterator instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1) - (2 + entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower / 100)));
						entityiterator.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), 5);
					}
					{
						SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
						_vars.EXP = entity.getData(SinsModVariables.PLAYER_VARIABLES).EXP + 2 + entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower / 100;
						_vars.markSyncDirty();
					}
				}
			}
		}
	}
}