package net.mcreator.sins.procedures;

import virtuoel.pehkui.api.ScaleTypes;
import virtuoel.pehkui.api.ScaleOperations;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.init.SinsModMobEffects;
import net.mcreator.sins.SinsMod;

import javax.annotation.Nullable;

@EventBusSubscriber
public class SunBlessingProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity().level(), event.getEntity());
	}

	public static void execute(LevelAccessor world, Entity entity) {
		execute(null, world, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).SUN == true) {
			if (world.dayTime() >= 0 && world.dayTime() <= 450) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SUN_EFFECT, 300, 1));
				if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SIZE_BLESSING) ? _livEnt.getEffect(SinsModMobEffects.SIZE_BLESSING).getAmplifier() : 0) == 0) {
					ScaleTypes.HEIGHT.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.HEIGHT.getScaleData(entity).getTargetScale(), 1.25));
					ScaleTypes.WIDTH.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.WIDTH.getScaleData(entity).getTargetScale(), 1.25));
					{
						SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
						_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana + 2000;
						_vars.markSyncDirty();
					}
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SIZE_BLESSING, 1000, 1));
					if (entity instanceof LivingEntity _livingEntity8 && _livingEntity8.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
						_livingEntity8.getAttribute(Attributes.MAX_HEALTH)
								.setBaseValue(((entity instanceof LivingEntity _livingEntity7 && _livingEntity7.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity7.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0) + 20));
					if (entity instanceof LivingEntity _livingEntity10 && _livingEntity10.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
						_livingEntity10.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(
								((entity instanceof LivingEntity _livingEntity9 && _livingEntity9.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED) ? _livingEntity9.getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue() : 0) + 0.1));
					if (entity instanceof LivingEntity _livingEntity12 && _livingEntity12.getAttributes().hasAttribute(Attributes.ATTACK_SPEED))
						_livingEntity12.getAttribute(Attributes.ATTACK_SPEED)
								.setBaseValue(((entity instanceof LivingEntity _livingEntity11 && _livingEntity11.getAttributes().hasAttribute(Attributes.ATTACK_SPEED) ? _livingEntity11.getAttribute(Attributes.ATTACK_SPEED).getBaseValue() : 0) + 1));
					if (entity instanceof LivingEntity _livingEntity14 && _livingEntity14.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
						_livingEntity14.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(
								((entity instanceof LivingEntity _livingEntity13 && _livingEntity13.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity13.getAttribute(Attributes.ATTACK_DAMAGE).getBaseValue() : 0) + 10));
				}
			}
			if (world.dayTime() >= 450 && world.dayTime() <= 1000) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SUN_EFFECT, 60, 2));
				if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SIZE_BLESSING_1) ? _livEnt.getEffect(SinsModMobEffects.SIZE_BLESSING_1).getAmplifier() : 0) == 0) {
					ScaleTypes.HEIGHT.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.HEIGHT.getScaleData(entity).getTargetScale(), 1.3));
					ScaleTypes.WIDTH.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.WIDTH.getScaleData(entity).getTargetScale(), 1.3));
					ScaleTypes.DEFENSE.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.DEFENSE.getScaleData(entity).getTargetScale(), (1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans)));
					if (entity instanceof LivingEntity _livingEntity23 && _livingEntity23.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
						_livingEntity23.getAttribute(Attributes.MAX_HEALTH)
								.setBaseValue(((entity instanceof LivingEntity _livingEntity22 && _livingEntity22.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity22.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0) + 20));
					if (entity instanceof LivingEntity _livingEntity25 && _livingEntity25.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
						_livingEntity25.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(
								((entity instanceof LivingEntity _livingEntity24 && _livingEntity24.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity24.getAttribute(Attributes.ATTACK_DAMAGE).getBaseValue() : 0) + 10));
					if (entity instanceof LivingEntity _livingEntity27 && _livingEntity27.getAttributes().hasAttribute(Attributes.ATTACK_SPEED))
						_livingEntity27.getAttribute(Attributes.ATTACK_SPEED)
								.setBaseValue(((entity instanceof LivingEntity _livingEntity26 && _livingEntity26.getAttributes().hasAttribute(Attributes.ATTACK_SPEED) ? _livingEntity26.getAttribute(Attributes.ATTACK_SPEED).getBaseValue() : 0) + 1));
					if (entity instanceof LivingEntity _livingEntity28 && _livingEntity28.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
						_livingEntity28.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue((0.1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed));
					SinsMod.queueServerWork(1, () -> {
						{
							SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
							_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana + 2500;
							_vars.markSyncDirty();
						}
						if (entity instanceof LivingEntity _livingEntity30 && _livingEntity30.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
							_livingEntity30.getAttribute(Attributes.MAX_HEALTH).setBaseValue(
									((entity instanceof LivingEntity _livingEntity29 && _livingEntity29.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity29.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0) + 40));
						if (entity instanceof LivingEntity _livingEntity32 && _livingEntity32.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
							_livingEntity32.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(
									((entity instanceof LivingEntity _livingEntity31 && _livingEntity31.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED) ? _livingEntity31.getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue() : 0) + 0.3));
						if (entity instanceof LivingEntity _livingEntity34 && _livingEntity34.getAttributes().hasAttribute(Attributes.ATTACK_SPEED))
							_livingEntity34.getAttribute(Attributes.ATTACK_SPEED).setBaseValue(
									((entity instanceof LivingEntity _livingEntity33 && _livingEntity33.getAttributes().hasAttribute(Attributes.ATTACK_SPEED) ? _livingEntity33.getAttribute(Attributes.ATTACK_SPEED).getBaseValue() : 0) + 1));
						if (entity instanceof LivingEntity _livingEntity36 && _livingEntity36.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
							_livingEntity36.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(
									((entity instanceof LivingEntity _livingEntity35 && _livingEntity35.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity35.getAttribute(Attributes.ATTACK_DAMAGE).getBaseValue() : 0) + 20));
					});
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SIZE_BLESSING_1, 1000, 1));
				}
			}
			if (world.dayTime() >= 1000 && world.dayTime() <= 4283) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SUN_EFFECT, 60, 3));
				if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SIZE_BLESSING_2) ? _livEnt.getEffect(SinsModMobEffects.SIZE_BLESSING_2).getAmplifier() : 0) == 0) {
					ScaleTypes.HEIGHT.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.HEIGHT.getScaleData(entity).getTargetScale(), 1.35));
					ScaleTypes.WIDTH.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.WIDTH.getScaleData(entity).getTargetScale(), 1.35));
					ScaleTypes.DEFENSE.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.DEFENSE.getScaleData(entity).getTargetScale(), (1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans)));
					if (entity instanceof LivingEntity _livingEntity47 && _livingEntity47.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
						_livingEntity47.getAttribute(Attributes.MAX_HEALTH)
								.setBaseValue(((entity instanceof LivingEntity _livingEntity46 && _livingEntity46.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity46.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0) + 20));
					if (entity instanceof LivingEntity _livingEntity49 && _livingEntity49.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
						_livingEntity49.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(
								((entity instanceof LivingEntity _livingEntity48 && _livingEntity48.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity48.getAttribute(Attributes.ATTACK_DAMAGE).getBaseValue() : 0) + 10));
					if (entity instanceof LivingEntity _livingEntity51 && _livingEntity51.getAttributes().hasAttribute(Attributes.ATTACK_SPEED))
						_livingEntity51.getAttribute(Attributes.ATTACK_SPEED)
								.setBaseValue(((entity instanceof LivingEntity _livingEntity50 && _livingEntity50.getAttributes().hasAttribute(Attributes.ATTACK_SPEED) ? _livingEntity50.getAttribute(Attributes.ATTACK_SPEED).getBaseValue() : 0) + 1));
					if (entity instanceof LivingEntity _livingEntity52 && _livingEntity52.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
						_livingEntity52.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue((0.1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed));
					SinsMod.queueServerWork(1, () -> {
						{
							SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
							_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana + 4000;
							_vars.markSyncDirty();
						}
						if (entity instanceof LivingEntity _livingEntity54 && _livingEntity54.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
							_livingEntity54.getAttribute(Attributes.MAX_HEALTH).setBaseValue(
									((entity instanceof LivingEntity _livingEntity53 && _livingEntity53.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity53.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0) + 80));
						if (entity instanceof LivingEntity _livingEntity56 && _livingEntity56.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
							_livingEntity56.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(
									((entity instanceof LivingEntity _livingEntity55 && _livingEntity55.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED) ? _livingEntity55.getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue() : 0) + 0.35));
						if (entity instanceof LivingEntity _livingEntity58 && _livingEntity58.getAttributes().hasAttribute(Attributes.ATTACK_SPEED))
							_livingEntity58.getAttribute(Attributes.ATTACK_SPEED).setBaseValue(
									((entity instanceof LivingEntity _livingEntity57 && _livingEntity57.getAttributes().hasAttribute(Attributes.ATTACK_SPEED) ? _livingEntity57.getAttribute(Attributes.ATTACK_SPEED).getBaseValue() : 0) + 2));
						if (entity instanceof LivingEntity _livingEntity60 && _livingEntity60.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
							_livingEntity60.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(
									((entity instanceof LivingEntity _livingEntity59 && _livingEntity59.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity59.getAttribute(Attributes.ATTACK_DAMAGE).getBaseValue() : 0) + 25));
					});
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SIZE_BLESSING_2, 1000, 1));
				}
			}
			if (world.dayTime() >= 4283 && world.dayTime() <= 6000) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SUN_EFFECT, 60, 4));
				if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SIZE_BLESSING_3) ? _livEnt.getEffect(SinsModMobEffects.SIZE_BLESSING_3).getAmplifier() : 0) == 0) {
					ScaleTypes.HEIGHT.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.HEIGHT.getScaleData(entity).getTargetScale(), 1.6));
					ScaleTypes.WIDTH.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.WIDTH.getScaleData(entity).getTargetScale(), 1.6));
					ScaleTypes.DEFENSE.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.DEFENSE.getScaleData(entity).getTargetScale(), (1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans)));
					if (entity instanceof LivingEntity _livingEntity71 && _livingEntity71.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
						_livingEntity71.getAttribute(Attributes.MAX_HEALTH)
								.setBaseValue(((entity instanceof LivingEntity _livingEntity70 && _livingEntity70.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity70.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0) + 20));
					if (entity instanceof LivingEntity _livingEntity73 && _livingEntity73.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
						_livingEntity73.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(
								((entity instanceof LivingEntity _livingEntity72 && _livingEntity72.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity72.getAttribute(Attributes.ATTACK_DAMAGE).getBaseValue() : 0) + 10));
					if (entity instanceof LivingEntity _livingEntity75 && _livingEntity75.getAttributes().hasAttribute(Attributes.ATTACK_SPEED))
						_livingEntity75.getAttribute(Attributes.ATTACK_SPEED)
								.setBaseValue(((entity instanceof LivingEntity _livingEntity74 && _livingEntity74.getAttributes().hasAttribute(Attributes.ATTACK_SPEED) ? _livingEntity74.getAttribute(Attributes.ATTACK_SPEED).getBaseValue() : 0) + 1));
					if (entity instanceof LivingEntity _livingEntity76 && _livingEntity76.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
						_livingEntity76.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue((0.1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed));
					SinsMod.queueServerWork(1, () -> {
						{
							SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
							_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana + 8000;
							_vars.markSyncDirty();
						}
						if (entity instanceof LivingEntity _livingEntity78 && _livingEntity78.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
							_livingEntity78.getAttribute(Attributes.MAX_HEALTH).setBaseValue(
									((entity instanceof LivingEntity _livingEntity77 && _livingEntity77.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity77.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0) + 100));
						if (entity instanceof LivingEntity _livingEntity80 && _livingEntity80.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
							_livingEntity80.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(
									((entity instanceof LivingEntity _livingEntity79 && _livingEntity79.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED) ? _livingEntity79.getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue() : 0) + 0.4));
						if (entity instanceof LivingEntity _livingEntity82 && _livingEntity82.getAttributes().hasAttribute(Attributes.ATTACK_SPEED))
							_livingEntity82.getAttribute(Attributes.ATTACK_SPEED).setBaseValue(
									((entity instanceof LivingEntity _livingEntity81 && _livingEntity81.getAttributes().hasAttribute(Attributes.ATTACK_SPEED) ? _livingEntity81.getAttribute(Attributes.ATTACK_SPEED).getBaseValue() : 0) + 3));
						if (entity instanceof LivingEntity _livingEntity84 && _livingEntity84.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
							_livingEntity84.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(
									((entity instanceof LivingEntity _livingEntity83 && _livingEntity83.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity83.getAttribute(Attributes.ATTACK_DAMAGE).getBaseValue() : 0) + 30));
					});
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SIZE_BLESSING_3, 1000, 1));
				}
			}
			if (world.dayTime() >= 6001 && world.dayTime() <= 7700) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SUN_EFFECT, 60, 5));
				if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SIZE_BLESSING_4) ? _livEnt.getEffect(SinsModMobEffects.SIZE_BLESSING_4).getAmplifier() : 0) == 0) {
					ScaleTypes.HEIGHT.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.HEIGHT.getScaleData(entity).getTargetScale(), 1.8));
					ScaleTypes.WIDTH.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.WIDTH.getScaleData(entity).getTargetScale(), 1.8));
					ScaleTypes.DEFENSE.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.DEFENSE.getScaleData(entity).getTargetScale(), (1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans)));
					if (entity instanceof LivingEntity _livingEntity95 && _livingEntity95.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
						_livingEntity95.getAttribute(Attributes.MAX_HEALTH)
								.setBaseValue(((entity instanceof LivingEntity _livingEntity94 && _livingEntity94.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity94.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0) + 20));
					if (entity instanceof LivingEntity _livingEntity97 && _livingEntity97.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
						_livingEntity97.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(
								((entity instanceof LivingEntity _livingEntity96 && _livingEntity96.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity96.getAttribute(Attributes.ATTACK_DAMAGE).getBaseValue() : 0) + 10));
					if (entity instanceof LivingEntity _livingEntity99 && _livingEntity99.getAttributes().hasAttribute(Attributes.ATTACK_SPEED))
						_livingEntity99.getAttribute(Attributes.ATTACK_SPEED)
								.setBaseValue(((entity instanceof LivingEntity _livingEntity98 && _livingEntity98.getAttributes().hasAttribute(Attributes.ATTACK_SPEED) ? _livingEntity98.getAttribute(Attributes.ATTACK_SPEED).getBaseValue() : 0) + 1));
					if (entity instanceof LivingEntity _livingEntity100 && _livingEntity100.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
						_livingEntity100.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue((0.1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed));
					SinsMod.queueServerWork(1, () -> {
						{
							SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
							_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana + 15000;
							_vars.markSyncDirty();
						}
						if (entity instanceof LivingEntity _livingEntity102 && _livingEntity102.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
							_livingEntity102.getAttribute(Attributes.MAX_HEALTH).setBaseValue(
									((entity instanceof LivingEntity _livingEntity101 && _livingEntity101.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity101.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0) + 150));
						if (entity instanceof LivingEntity _livingEntity104 && _livingEntity104.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
							_livingEntity104.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(
									((entity instanceof LivingEntity _livingEntity103 && _livingEntity103.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED) ? _livingEntity103.getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue() : 0) + 0.5));
						if (entity instanceof LivingEntity _livingEntity106 && _livingEntity106.getAttributes().hasAttribute(Attributes.ATTACK_SPEED))
							_livingEntity106.getAttribute(Attributes.ATTACK_SPEED).setBaseValue(
									((entity instanceof LivingEntity _livingEntity105 && _livingEntity105.getAttributes().hasAttribute(Attributes.ATTACK_SPEED) ? _livingEntity105.getAttribute(Attributes.ATTACK_SPEED).getBaseValue() : 0) + 4));
						if (entity instanceof LivingEntity _livingEntity108 && _livingEntity108.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
							_livingEntity108.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(
									((entity instanceof LivingEntity _livingEntity107 && _livingEntity107.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity107.getAttribute(Attributes.ATTACK_DAMAGE).getBaseValue() : 0) + 45));
					});
					{
						Entity _ent = entity;
						if (!_ent.level().isClientSide() && _ent.getServer() != null) {
							_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
									_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:theonlyone entity @s 0 0 0 0 0 0 0 true true");
						}
					}
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SIZE_BLESSING_4, 1000, 1));
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SUN_POWER_5, 100, 1));
					SinsMod.queueServerWork(100, () -> {
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SUN_POWER_5, 1600, 2));
					});
				}
			}
			if (world.dayTime() >= 7700 && world.dayTime() <= 11616) {
				SinsMod.queueServerWork(1, () -> {
					{
						Entity _ent = entity;
						if (!_ent.level().isClientSide() && _ent.getServer() != null) {
							_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
									_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx remove entity Maru false photon:theonlyone");
						}
					}
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SUN_EFFECT, 60, 4));
				});
				if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SIZE_BLESSING_5) ? _livEnt.getEffect(SinsModMobEffects.SIZE_BLESSING_5).getAmplifier() : 0) == 0) {
					ScaleTypes.HEIGHT.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.HEIGHT.getScaleData(entity).getTargetScale(), 1.6));
					ScaleTypes.WIDTH.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.WIDTH.getScaleData(entity).getTargetScale(), 1.6));
					ScaleTypes.DEFENSE.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.DEFENSE.getScaleData(entity).getTargetScale(), (1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans)));
					if (entity instanceof LivingEntity _livingEntity125 && _livingEntity125.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
						_livingEntity125.getAttribute(Attributes.MAX_HEALTH)
								.setBaseValue(((entity instanceof LivingEntity _livingEntity124 && _livingEntity124.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity124.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0) + 20));
					if (entity instanceof LivingEntity _livingEntity127 && _livingEntity127.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
						_livingEntity127.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(
								((entity instanceof LivingEntity _livingEntity126 && _livingEntity126.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity126.getAttribute(Attributes.ATTACK_DAMAGE).getBaseValue() : 0) + 10));
					if (entity instanceof LivingEntity _livingEntity129 && _livingEntity129.getAttributes().hasAttribute(Attributes.ATTACK_SPEED))
						_livingEntity129.getAttribute(Attributes.ATTACK_SPEED).setBaseValue(
								((entity instanceof LivingEntity _livingEntity128 && _livingEntity128.getAttributes().hasAttribute(Attributes.ATTACK_SPEED) ? _livingEntity128.getAttribute(Attributes.ATTACK_SPEED).getBaseValue() : 0) + 1));
					if (entity instanceof LivingEntity _livingEntity130 && _livingEntity130.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
						_livingEntity130.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue((0.1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed));
					SinsMod.queueServerWork(1, () -> {
						{
							SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
							_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana + 8000;
							_vars.markSyncDirty();
						}
						if (entity instanceof LivingEntity _livingEntity132 && _livingEntity132.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
							_livingEntity132.getAttribute(Attributes.MAX_HEALTH).setBaseValue(
									((entity instanceof LivingEntity _livingEntity131 && _livingEntity131.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity131.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0) + 100));
						if (entity instanceof LivingEntity _livingEntity134 && _livingEntity134.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
							_livingEntity134.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(
									((entity instanceof LivingEntity _livingEntity133 && _livingEntity133.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED) ? _livingEntity133.getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue() : 0) + 0.4));
						if (entity instanceof LivingEntity _livingEntity136 && _livingEntity136.getAttributes().hasAttribute(Attributes.ATTACK_SPEED))
							_livingEntity136.getAttribute(Attributes.ATTACK_SPEED).setBaseValue(
									((entity instanceof LivingEntity _livingEntity135 && _livingEntity135.getAttributes().hasAttribute(Attributes.ATTACK_SPEED) ? _livingEntity135.getAttribute(Attributes.ATTACK_SPEED).getBaseValue() : 0) + 3));
						if (entity instanceof LivingEntity _livingEntity138 && _livingEntity138.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
							_livingEntity138.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(
									((entity instanceof LivingEntity _livingEntity137 && _livingEntity137.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity137.getAttribute(Attributes.ATTACK_DAMAGE).getBaseValue() : 0) + 30));
					});
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SIZE_BLESSING_5, 1000, 1));
					if (entity instanceof LivingEntity _entity)
						_entity.removeEffect(MobEffects.DAMAGE_RESISTANCE);
					if (entity instanceof LivingEntity _entity)
						_entity.removeEffect(MobEffects.DAMAGE_BOOST);
					{
						Entity _ent = entity;
						if (!_ent.level().isClientSide() && _ent.getServer() != null) {
							_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
									_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:sunparform entity @s 0 0 0 0 0 0 0 true true");
						}
					}
				}
			}
			if (world.dayTime() >= 11616 && world.dayTime() <= 12516) {
				SinsMod.queueServerWork(1, () -> {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SUN_EFFECT, 60, 3));
				});
				if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SIZE_BLESSING_6) ? _livEnt.getEffect(SinsModMobEffects.SIZE_BLESSING_6).getAmplifier() : 0) == 0) {
					ScaleTypes.HEIGHT.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.HEIGHT.getScaleData(entity).getTargetScale(), 1.35));
					ScaleTypes.WIDTH.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.WIDTH.getScaleData(entity).getTargetScale(), 1.35));
					ScaleTypes.DEFENSE.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.DEFENSE.getScaleData(entity).getTargetScale(), (1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans)));
					if (entity instanceof LivingEntity _livingEntity153 && _livingEntity153.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
						_livingEntity153.getAttribute(Attributes.MAX_HEALTH)
								.setBaseValue(((entity instanceof LivingEntity _livingEntity152 && _livingEntity152.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity152.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0) + 20));
					if (entity instanceof LivingEntity _livingEntity155 && _livingEntity155.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
						_livingEntity155.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(
								((entity instanceof LivingEntity _livingEntity154 && _livingEntity154.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity154.getAttribute(Attributes.ATTACK_DAMAGE).getBaseValue() : 0) + 10));
					if (entity instanceof LivingEntity _livingEntity157 && _livingEntity157.getAttributes().hasAttribute(Attributes.ATTACK_SPEED))
						_livingEntity157.getAttribute(Attributes.ATTACK_SPEED).setBaseValue(
								((entity instanceof LivingEntity _livingEntity156 && _livingEntity156.getAttributes().hasAttribute(Attributes.ATTACK_SPEED) ? _livingEntity156.getAttribute(Attributes.ATTACK_SPEED).getBaseValue() : 0) + 1));
					if (entity instanceof LivingEntity _livingEntity158 && _livingEntity158.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
						_livingEntity158.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue((0.1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed));
					SinsMod.queueServerWork(1, () -> {
						{
							SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
							_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana + 4000;
							_vars.markSyncDirty();
						}
						if (entity instanceof LivingEntity _livingEntity160 && _livingEntity160.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
							_livingEntity160.getAttribute(Attributes.MAX_HEALTH).setBaseValue(
									((entity instanceof LivingEntity _livingEntity159 && _livingEntity159.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity159.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0) + 80));
						if (entity instanceof LivingEntity _livingEntity162 && _livingEntity162.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
							_livingEntity162.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(
									((entity instanceof LivingEntity _livingEntity161 && _livingEntity161.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED) ? _livingEntity161.getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue() : 0) + 0.35));
						if (entity instanceof LivingEntity _livingEntity164 && _livingEntity164.getAttributes().hasAttribute(Attributes.ATTACK_SPEED))
							_livingEntity164.getAttribute(Attributes.ATTACK_SPEED).setBaseValue(
									((entity instanceof LivingEntity _livingEntity163 && _livingEntity163.getAttributes().hasAttribute(Attributes.ATTACK_SPEED) ? _livingEntity163.getAttribute(Attributes.ATTACK_SPEED).getBaseValue() : 0) + 2));
						if (entity instanceof LivingEntity _livingEntity166 && _livingEntity166.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
							_livingEntity166.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(
									((entity instanceof LivingEntity _livingEntity165 && _livingEntity165.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity165.getAttribute(Attributes.ATTACK_DAMAGE).getBaseValue() : 0) + 25));
					});
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SIZE_BLESSING_6, 1000, 2));
					if (entity instanceof LivingEntity _entity)
						_entity.removeEffect(MobEffects.DAMAGE_RESISTANCE);
					if (entity instanceof LivingEntity _entity)
						_entity.removeEffect(MobEffects.DAMAGE_BOOST);
					{
						Entity _ent = entity;
						if (!_ent.level().isClientSide() && _ent.getServer() != null) {
							_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
									_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:sunparform entity @s 0 0 0 0 0 0 0 true true");
						}
					}
				}
			}
			if (world.dayTime() >= 12516 && world.dayTime() <= 12566) {
				SinsMod.queueServerWork(1, () -> {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SUN_EFFECT, 60, 2));
				});
				if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SIZE_BLESSING_7) ? _livEnt.getEffect(SinsModMobEffects.SIZE_BLESSING_7).getAmplifier() : 0) == 0) {
					ScaleTypes.HEIGHT.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.HEIGHT.getScaleData(entity).getTargetScale(), 1.3));
					ScaleTypes.WIDTH.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.WIDTH.getScaleData(entity).getTargetScale(), 1.3));
					ScaleTypes.DEFENSE.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.DEFENSE.getScaleData(entity).getTargetScale(), (1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans)));
					if (entity instanceof LivingEntity _livingEntity181 && _livingEntity181.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
						_livingEntity181.getAttribute(Attributes.MAX_HEALTH)
								.setBaseValue(((entity instanceof LivingEntity _livingEntity180 && _livingEntity180.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity180.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0) + 20));
					if (entity instanceof LivingEntity _livingEntity183 && _livingEntity183.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
						_livingEntity183.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(
								((entity instanceof LivingEntity _livingEntity182 && _livingEntity182.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity182.getAttribute(Attributes.ATTACK_DAMAGE).getBaseValue() : 0) + 10));
					if (entity instanceof LivingEntity _livingEntity185 && _livingEntity185.getAttributes().hasAttribute(Attributes.ATTACK_SPEED))
						_livingEntity185.getAttribute(Attributes.ATTACK_SPEED).setBaseValue(
								((entity instanceof LivingEntity _livingEntity184 && _livingEntity184.getAttributes().hasAttribute(Attributes.ATTACK_SPEED) ? _livingEntity184.getAttribute(Attributes.ATTACK_SPEED).getBaseValue() : 0) + 1));
					if (entity instanceof LivingEntity _livingEntity186 && _livingEntity186.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
						_livingEntity186.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue((0.1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed));
					SinsMod.queueServerWork(1, () -> {
						{
							SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
							_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana + 2500;
							_vars.markSyncDirty();
						}
						if (entity instanceof LivingEntity _livingEntity188 && _livingEntity188.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
							_livingEntity188.getAttribute(Attributes.MAX_HEALTH).setBaseValue(
									((entity instanceof LivingEntity _livingEntity187 && _livingEntity187.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity187.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0) + 40));
						if (entity instanceof LivingEntity _livingEntity190 && _livingEntity190.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
							_livingEntity190.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(
									((entity instanceof LivingEntity _livingEntity189 && _livingEntity189.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED) ? _livingEntity189.getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue() : 0) + 0.3));
						if (entity instanceof LivingEntity _livingEntity192 && _livingEntity192.getAttributes().hasAttribute(Attributes.ATTACK_SPEED))
							_livingEntity192.getAttribute(Attributes.ATTACK_SPEED).setBaseValue(
									((entity instanceof LivingEntity _livingEntity191 && _livingEntity191.getAttributes().hasAttribute(Attributes.ATTACK_SPEED) ? _livingEntity191.getAttribute(Attributes.ATTACK_SPEED).getBaseValue() : 0) + 1));
						if (entity instanceof LivingEntity _livingEntity194 && _livingEntity194.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
							_livingEntity194.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(
									((entity instanceof LivingEntity _livingEntity193 && _livingEntity193.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity193.getAttribute(Attributes.ATTACK_DAMAGE).getBaseValue() : 0) + 20));
					});
					if (entity instanceof LivingEntity _entity)
						_entity.removeEffect(MobEffects.DAMAGE_RESISTANCE);
					if (entity instanceof LivingEntity _entity)
						_entity.removeEffect(MobEffects.DAMAGE_BOOST);
					{
						Entity _ent = entity;
						if (!_ent.level().isClientSide() && _ent.getServer() != null) {
							_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
									_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:sunparform entity @s 0 0 0 0 0 0 0 true true");
						}
					}
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(SinsModMobEffects.SIZE_BLESSING_7, 1000, 1));
				}
			}
			if (world.dayTime() >= 13050 && world.dayTime() <= 22915) {
				if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(SinsModMobEffects.SUNDEACT) ? _livEnt.getEffect(SinsModMobEffects.SUNDEACT).getAmplifier() : 0) >= 1) {
					if (entity instanceof LivingEntity _livingEntity203 && _livingEntity203.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
						_livingEntity203.getAttribute(Attributes.MAX_HEALTH).setBaseValue((20 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Health));
					if (entity instanceof LivingEntity _livingEntity204 && _livingEntity204.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
						_livingEntity204.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue((1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).StrengthAttack));
					if (entity instanceof LivingEntity _livingEntity205 && _livingEntity205.getAttributes().hasAttribute(Attributes.ATTACK_SPEED))
						_livingEntity205.getAttribute(Attributes.ATTACK_SPEED).setBaseValue((4 + entity.getData(SinsModVariables.PLAYER_VARIABLES).SpeedAttack));
					if (entity instanceof LivingEntity _livingEntity206 && _livingEntity206.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
						_livingEntity206.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue((0.1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed));
					ScaleTypes.DEFENSE.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.DEFENSE.getScaleData(entity).getTargetScale(), (1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans)));
					ScaleTypes.HEIGHT.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.HEIGHT.getScaleData(entity).getTargetScale(), 1));
					ScaleTypes.WIDTH.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.WIDTH.getScaleData(entity).getTargetScale(), 1));
					if (entity instanceof LivingEntity _entity)
						_entity.removeEffect(MobEffects.DAMAGE_RESISTANCE);
					if (entity instanceof LivingEntity _entity)
						_entity.removeEffect(SinsModMobEffects.SIZE_BLESSING);
					if (entity instanceof LivingEntity _entity)
						_entity.removeEffect(MobEffects.DAMAGE_BOOST);
					if (entity instanceof LivingEntity _entity)
						_entity.removeEffect(SinsModMobEffects.SUNDEACT);
				}
			}
		}
	}
}