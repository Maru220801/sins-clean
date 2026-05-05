package net.mcreator.sins.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.init.SinsModMobEffects;
import net.mcreator.sins.SinsMod;

import java.util.Comparator;

public class RittaPKMProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (!entity.isShiftKeyDown()) {
			if (!(world instanceof Level _lvl1 && _lvl1.isDay())) {
				if (!(entity instanceof LivingEntity _livEnt2 && _livEnt2.hasEffect(SinsModMobEffects.SUN_RITTA) || entity instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(SinsModMobEffects.SUN_EFFECT))) {
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).SUN == true) {
						if (entity.getData(SinsModVariables.PLAYER_VARIABLES).RittaNightCd < 0) {
							if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SUN_POWER_5, 60, 1));
							SinsMod.queueServerWork(60, () -> {
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("sins:sunforfinalform")), SoundSource.NEUTRAL, 1, 1);
									} else {
										_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("sins:sunforfinalform")), SoundSource.NEUTRAL, 1, 1, false);
									}
								}
								{
									Entity _ent = entity;
									if (!_ent.level().isClientSide() && _ent.getServer() != null) {
										_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(),
												_ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4, _ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent),
												"/photon fx photon:sunfinal entity @s 0 0 0 0 0 0 0 true false");
									}
								}
								if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 140, 100));
								if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SUN_POWER_5, 1200, 2));
								if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SUN_RITTA, 1200, 3));
								{
									SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
									_vars.RittaNightCd = 3000;
									_vars.markSyncDirty();
								}
								SinsMod.queueServerWork(1200, () -> {
									if (entity instanceof LivingEntity _entity)
										_entity.removeEffect(SinsModMobEffects.SUN_RITTA);
									SinsMod.queueServerWork(1, () -> {
										if (entity instanceof LivingEntity _entity)
											_entity.removeEffect(MobEffects.DAMAGE_RESISTANCE);
										if (entity instanceof LivingEntity _entity)
											_entity.removeEffect(MobEffects.DAMAGE_BOOST);
									});
								});
							});
						}
					}
				}
			}
		}
		if (entity instanceof LivingEntity _livEnt16 && _livEnt16.hasEffect(SinsModMobEffects.SUN_RITTA) || entity instanceof LivingEntity _livEnt17 && _livEnt17.hasEffect(SinsModMobEffects.SUN_EFFECT)) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).RelicsSkill == 1) {
				{
					final Vec3 _center = new Vec3(x, y, z);
					for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(20 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
						if (!(entityiterator == entity)) {
							entityiterator.igniteForSeconds(15);
							if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 45, 5));
						}
					}
				}
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(SinsModMobEffects.RITTA_BARRAGE, 20, 5));
				{
					Entity _ent = entity;
					if (!_ent.level().isClientSide() && _ent.getServer() != null) {
						_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
								_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:rittabarrage entity @s 0 0 0 0 0 0 0 true true");
					}
				}
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.RittaCD = 180;
					_vars.markSyncDirty();
				}
			}
		}
	}
}