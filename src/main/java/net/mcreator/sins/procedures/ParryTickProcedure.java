package net.mcreator.sins.procedures;

import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.ICancellableEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.network.PlayPlayerAnimationMessage;
import net.mcreator.sins.entity.PlayerCloneEntity;

import javax.annotation.Nullable;

@EventBusSubscriber
public class ParryTickProcedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingIncomingDamageEvent event) {
		if (event.getEntity() != null) {
			execute(event, event.getEntity().level(), event.getSource(), event.getEntity(), event.getSource().getDirectEntity(), event.getSource().getEntity(), event.getAmount());
		}
	}

	public static void execute(LevelAccessor world, DamageSource damagesource, Entity entity, Entity immediatesourceentity, Entity sourceentity, double amount) {
		execute(null, world, damagesource, entity, immediatesourceentity, sourceentity, amount);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, DamageSource damagesource, Entity entity, Entity immediatesourceentity, Entity sourceentity, double amount) {
		if (damagesource == null || entity == null || immediatesourceentity == null || sourceentity == null)
			return;
		String myid = "";
		double lookX = 0;
		double lookY = 0;
		double lookZ = 0;
		double ax = 0;
		double ay = 0;
		double az = 0;
		double lenSqLook = 0;
		double lenSqto = 0;
		double eps = 0;
		double lenLook = 0;
		double lenTo = 0;
		double nxL = 0;
		double nyL = 0;
		double nzL = 0;
		double nxT = 0;
		double nyT = 0;
		double dot = 0;
		double nzT = 0;
		double halfW = 0;
		double yLow = 0;
		double sx = 0;
		double sz = 0;
		double range = 0;
		double hitstart = 0;
		double yHigh = 0;
		double startOff = 0;
		double swing = 0;
		double ex = 0;
		double ez = 0;
		double selfHalf = 0;
		double radiusproj = 0;
		double myAttackID = 0;
		double hitend = 0;
		if (!((damagesource.getDirectEntity()) == null)) {
			if (!(entity == null)) {
				if (entity.getPersistentData().getBoolean("Parry") == true) {
					lookX = entity.getLookAngle().x;
					lookY = 0;
					lookZ = entity.getLookAngle().z;
					ax = entity.getX() - (damagesource.getDirectEntity()).getX();
					ay = 0;
					az = entity.getZ() - (damagesource.getDirectEntity()).getZ();
					lenSqLook = lookX * lookX + lookY * lookY + lookZ * lookZ;
					lenSqto = ax * ax + ay * ay + az * az;
					eps = 0.000001;
					lenLook = Math.sqrt(lenSqLook);
					lenTo = Math.sqrt(lenSqto);
					nxL = lookX / lenLook;
					nyL = lookY / lenLook;
					nzL = lookZ / lenLook;
					nxT = ax / lenTo;
					nyT = ay / lenTo;
					nzT = az / lenTo;
					dot = nxL * nxT + nyL * nyT + nzL * nzT;
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Arm_heath - amount > 0) {
						if (sourceentity.getPersistentData().getBoolean("Unparry") == false) {
							if ((damagesource.getDirectEntity()) instanceof LivingEntity && !((damagesource.getDirectEntity()) instanceof Projectile)) {
								if (!(lenSqLook < eps || lenSqto < eps)) {
									if (dot <= -0.5) {
										entity.getPersistentData().putDouble("parrytickanimation", 11.6);
										if (entity instanceof Player) {
											if (entity.level().isClientSide()) {
												CompoundTag data = entity.getPersistentData();
												data.putString("PlayerCurrentAnimation", "sins:parrydef");
												data.putBoolean("OverrideCurrentAnimation", true);
												data.putBoolean("FirstPersonAnimation", true);
											} else {
												PacketDistributor.sendToPlayersInDimension((ServerLevel) entity.level(), new PlayPlayerAnimationMessage(entity.getId(), "sins:parrydef", true, true));
											}
										}
										{
											Entity _ent = entity;
											if (!_ent.level().isClientSide() && _ent.getServer() != null) {
												_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(),
														_ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4, _ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent),
														"/photon fx photon:parrydef entity @s 0 0 0 0 0 0 0.5 0.5 0.5 0 false true");
											}
										}
										if (event instanceof ICancellableEvent _cancellable) {
											_cancellable.setCanceled(true);
										}
										(damagesource.getDirectEntity()).push((((damagesource.getDirectEntity()).getX() - entity.getX()) / 2), (((damagesource.getDirectEntity()).getY() - entity.getY()) / 7),
												(((damagesource.getDirectEntity()).getZ() - entity.getZ()) / 2));
										{
											SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
											_vars.Arm_heath = entity.getData(SinsModVariables.PLAYER_VARIABLES).Arm_heath - amount;
											_vars.markSyncDirty();
										}
										if (entity instanceof Player _player && !_player.level().isClientSide())
											_player.displayClientMessage(Component.literal(("" + Math.round(entity.getData(SinsModVariables.PLAYER_VARIABLES).Arm_heath))), true);
									}
								}
							} else if ((damagesource.getDirectEntity()) instanceof Projectile) {
								if ((damagesource.getDirectEntity()) instanceof Arrow) {
									if (!(lenSqLook < eps || lenSqto < eps)) {
										if (dot <= -0.5) {
											if (entity instanceof Player) {
												if (entity.level().isClientSide()) {
													CompoundTag data = entity.getPersistentData();
													data.putString("PlayerCurrentAnimation", "sins:parrydef");
													data.putBoolean("OverrideCurrentAnimation", true);
													data.putBoolean("FirstPersonAnimation", true);
												} else {
													PacketDistributor.sendToPlayersInDimension((ServerLevel) entity.level(), new PlayPlayerAnimationMessage(entity.getId(), "sins:parrydef", true, true));
												}
											}
											entity.getPersistentData().putDouble("parrytickanimation", 11.6);
											{
												Entity _ent = entity;
												if (!_ent.level().isClientSide() && _ent.getServer() != null) {
													_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(),
															_ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4, _ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent),
															"/photon fx photon:parrydef entity @s 0 0 0 0 0 0 0.5 0.5 0.5 0 false true");
												}
											}
											if (event instanceof ICancellableEvent _cancellable) {
												_cancellable.setCanceled(true);
											}
											(damagesource.getDirectEntity()).push((((damagesource.getDirectEntity()).getX() - entity.getX()) / 2), (((damagesource.getDirectEntity()).getY() - entity.getY()) / 7),
													(((damagesource.getDirectEntity()).getZ() - entity.getZ()) / 2));
											{
												SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
												_vars.Arm_heath = entity.getData(SinsModVariables.PLAYER_VARIABLES).Arm_heath - amount;
												_vars.markSyncDirty();
											}
											if (entity instanceof Player _player && !_player.level().isClientSide())
												_player.displayClientMessage(Component.literal(("" + Math.round(entity.getData(SinsModVariables.PLAYER_VARIABLES).Arm_heath))), true);
										}
									}
								}
							}
						}
					} else {
						entity.getPersistentData().putBoolean("Parry", false);
					}
				} else {
					{
						Entity _ent = entity;
						if (!_ent.level().isClientSide() && _ent.getServer() != null) {
							_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
									_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:hitbattlesystem entity @s 0 -1 0 0 0 0 0.5 0.5 0.5 0 false true");
						}
					}
				}
			}
		}
		if (entity.getPersistentData().getBoolean("armregen") == false) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Arm_heath < (entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1)) {
				entity.getPersistentData().putBoolean("armregen", true);
			}
		} else if (entity.getPersistentData().getBoolean("armregen") == true) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Arm_heath >= (entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1)) {
				entity.getPersistentData().putBoolean("armregen", false);
			} else if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Arm_heath < (entity instanceof LivingEntity _livEnt ? _livEnt.getHealth() : -1)) {
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.Arm_heath = entity.getData(SinsModVariables.PLAYER_VARIABLES).Arm_heath + 2;
					_vars.markSyncDirty();
				}
			}
		}
		if (entity.getPersistentData().getBoolean("ClickParry") == true) {
			if (sourceentity instanceof LivingEntity || immediatesourceentity instanceof LivingEntity) {
				if (sourceentity.getPersistentData().getBoolean("Unparry") == false) {
					if (sourceentity == immediatesourceentity || sourceentity instanceof PlayerCloneEntity || immediatesourceentity instanceof PlayerCloneEntity) {
						if ((entity instanceof LivingEntity _livingEntity64 && _livingEntity64.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity64.getAttribute(Attributes.ATTACK_DAMAGE).getValue() : 0) >= amount) {
							sourceentity.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC), entity),
									(float) ((entity instanceof LivingEntity _livingEntity65 && _livingEntity65.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity65.getAttribute(Attributes.ATTACK_DAMAGE).getValue() : 0)
											- amount));
						} else if ((entity instanceof LivingEntity _livingEntity68 && _livingEntity68.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity68.getAttribute(Attributes.ATTACK_DAMAGE).getValue() : 0) <= amount) {
							entity.hurt(new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), (float) (amount
									- (entity instanceof LivingEntity _livingEntity69 && _livingEntity69.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity69.getAttribute(Attributes.ATTACK_DAMAGE).getValue() : 0)));
						}
						{
							Entity _ent = entity;
							if (!_ent.level().isClientSide() && _ent.getServer() != null) {
								_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
										_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:parrydef entity @s 0 0 0 0 0 0 0.5 0.5 0.5 0 false true");
							}
						}
						entity.getPersistentData().putBoolean("ClickParry", false);
						entity.getPersistentData().putBoolean("ClickParryTrue", true);
						if (event instanceof ICancellableEvent _cancellable) {
							_cancellable.setCanceled(true);
						}
					}
				}
			}
		}
		if (sourceentity.getPersistentData().getBoolean("ClickParryTrue") == true) {
			sourceentity.getPersistentData().putBoolean("Attacking", false);
			sourceentity.getPersistentData().putBoolean("ClickParry", false);
			sourceentity.getPersistentData().putDouble("AttackWindow", 0);
			if (!world.isClientSide()) {
				if (entity instanceof net.minecraft.world.entity.player.Player _p) {
					net.neoforged.neoforge.network.PacketDistributor.sendToPlayersTrackingEntityAndSelf(_p, new net.mcreator.sins.network.SetAnimSpeedPayload(_p.getId(), false, 1.0, ""));
				}
			}
			sourceentity.getPersistentData().putBoolean("ClickParryTrue", false);
		}
		if (entity instanceof Player) {
			entity.getPersistentData().putDouble("aps", (entity instanceof LivingEntity _livingEntity81 && _livingEntity81.getAttributes().hasAttribute(Attributes.ATTACK_SPEED) ? _livingEntity81.getAttribute(Attributes.ATTACK_SPEED).getValue() : 0));
			entity.getPersistentData().putDouble("stagger", Math.max(2, 10 - entity.getPersistentData().getDouble("aps") * 2));
			entity.getPersistentData().putDouble("StaggerTime", (entity.getPersistentData().getDouble("stagger")));
			entity.getPersistentData().putBoolean("Attacking", false);
			entity.getPersistentData().putDouble("AttackWindow", 0);
		}
	}
}