package net.mcreator.sins.procedures;

import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.TraceableEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.network.PlayPlayerAnimationMessage;
import net.mcreator.sins.init.SinsModMobEffects;
import net.mcreator.sins.init.SinsModItems;

import javax.annotation.Nullable;

@EventBusSubscriber
public class TickLKMProcedure {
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
		String myid = "";
		double yHigh = 0;
		double startOff = 0;
		double halfW = 0;
		double yLow = 0;
		double ex = 0;
		double sx = 0;
		double ez = 0;
		double sz = 0;
		double range = 0;
		double selfHalf = 0;
		double eps = 0;
		double swing = 0;
		double hitstart = 0;
		double hitend = 0;
		double nyL = 0;
		double nzL = 0;
		double nxL = 0;
		double nyT = 0;
		double dot = 0;
		double nzT = 0;
		double nxT = 0;
		double lenTo = 0;
		double lenSqLook = 0;
		double ax = 0;
		double ay = 0;
		double lenLook = 0;
		double az = 0;
		double lookY = 0;
		double lookZ = 0;
		double lenSqto = 0;
		double lookX = 0;
		double myAttackID = 0;
		double radiusproj = 0;
		double locaps = 0;
		double pb = 0;
		double swingF = 0;
		double armor = 0;
		if (!(entity == null)) {// AIR COMBO таймер
			if (entity.getPersistentData().getBoolean("InAirCombo")) {
				int timer = entity.getPersistentData().getInt("AirComboTimer");
				if (timer > 0) {
					entity.getPersistentData().putInt("AirComboTimer", timer - 1);
					// Замедлить падение игрока
					entity.setDeltaMovement(entity.getDeltaMovement().x * 0.5, Math.max(entity.getDeltaMovement().y, 0.0), entity.getDeltaMovement().z * 0.5);
					entity.hurtMarked = true;
					if (entity instanceof ServerPlayer sp) {
						sp.connection.send(new ClientboundSetEntityMotionPacket(sp));
					}
					// Найти моба и замедлить его тоже
					String targetUUID = entity.getPersistentData().getString("AirComboTarget");
					if (targetUUID != null && !targetUUID.isEmpty()) {
						for (Entity e : world.getEntitiesOfClass(Entity.class, entity.getBoundingBox().inflate(15), ent -> ent.getStringUUID().equals(targetUUID))) {
							if (e instanceof LivingEntity target) {
								// Замедлить падение моба
								target.setDeltaMovement(target.getDeltaMovement().x * 0.5, Math.max(target.getDeltaMovement().y, 0.0), target.getDeltaMovement().z * 0.5);
								target.hurtMarked = true;
								// Держать позу
								int hits = entity.getPersistentData().getInt("AirComboHits");
								if (hits == 0) {
									target.setXRot(-30);
									target.xRotO = -30;
								} else if (hits == 1) {
									target.setXRot(-50);
									target.xRotO = -50;
								} else if (hits == 2) {
									target.setXRot(-70);
									target.xRotO = -70;
								}
							}
							break;
						}
					}
				} else {
					// Таймер кончился — сбросить
					String targetUUID = entity.getPersistentData().getString("AirComboTarget");
					if (targetUUID != null && !targetUUID.isEmpty()) {
						for (Entity e : world.getEntitiesOfClass(Entity.class, entity.getBoundingBox().inflate(15), ent -> ent.getStringUUID().equals(targetUUID))) {
							if (e instanceof LivingEntity target) {
								target.setXRot(0);
								target.xRotO = 0;
							}
							break;
						}
					}
					entity.getPersistentData().putBoolean("InAirCombo", false);
					entity.getPersistentData().putBoolean("AirComboVictim", false);
					entity.getPersistentData().putInt("AirComboHits", 0);
					entity.getPersistentData().putString("AirComboTarget", "");
				}
			}
			if (entity.getPersistentData().getDouble("AttackWaiting") >= 0) {
				entity.getPersistentData().putDouble("AttackWaiting", Math.max(0, entity.getPersistentData().getDouble("AttackWaiting") - 1));
			}
			if (entity.getPersistentData().getDouble("StaggerTime") > 0) {
				entity.getPersistentData().putDouble("StaggerTime", (entity.getPersistentData().getDouble("StaggerTime") - 1));
			}
			if (!world.isClientSide()) {
				if (entity.getPersistentData().getDouble("ParryBuffer") > 0) {
					entity.getPersistentData().putDouble("ParryBuffer", (entity.getPersistentData().getDouble("ParryBuffer") - 1));
				}
			}
			if (entity.getPersistentData().getBoolean("Attacking") == true) {
				if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() instanceof SwordItem
						|| entity instanceof LivingEntity _livEnt14 && _livEnt14.hasEffect(SinsModMobEffects.GODLIGHTBLADE) && (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Blocks.AIR.asItem()) {
					if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == SinsModItems.LOST_VAYNE_SWORD.get()) {
						range = 3.4;
						halfW = 0.5;
					} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Items.WOODEN_SWORD
							|| (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Items.STONE_SWORD
							|| (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Items.IRON_SWORD
							|| (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Items.GOLDEN_SWORD
							|| (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Items.DIAMOND_SWORD
							|| (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Items.NETHERITE_SWORD) {
						range = 3.2;
						halfW = 0.5;
					} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == SinsModItems.RITTACORALBLADE.get()) {
						range = 4.3;
						halfW = 1;
					} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == SinsModItems.HAUZER_LANCE.get()) {
						range = 5;
						halfW = 0.3;
					} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == SinsModItems.GILLA_RAPIER.get()) {
						range = 3.8;
						halfW = 0.6;
					} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == SinsModItems.GALANSICKLE.get()) {
						range = 4.6;
						halfW = 1.1;
					} else if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == SinsModItems.ZELDRIS_SWORD.get()) {
						range = 4;
						halfW = 0.6;
					} else if (entity instanceof LivingEntity _livEnt41 && _livEnt41.hasEffect(SinsModMobEffects.GODLIGHTBLADE)) {
						range = 4;
						halfW = 0.6;
					}
					myid = entity.getStringUUID();
					myAttackID = entity.getPersistentData().getDouble("AttackID");
					entity.getPersistentData().putDouble("AttackWindow", (entity.getPersistentData().getDouble("AttackWindow") + 1));
					swing = entity.getPersistentData().getDouble("AttackSwing");
					if (swing <= 0) {
						swing = 1;
					}
					hitstart = Math.max(1, Math.floor(swing * 0.25));
					hitend = Math.max(hitstart, Math.floor(swing * 0.5));
					yLow = 0;
					yHigh = entity.getEyeHeight() + 2;
					selfHalf = entity.getBbWidth() / 2d;
					startOff = 0.4;
					eps = 0.02;
					sx = entity.getX() + entity.getLookAngle().x * startOff;
					sz = entity.getZ() + entity.getLookAngle().z * startOff;
					ex = entity.getX() + entity.getLookAngle().x * range;
					ez = entity.getZ() + entity.getLookAngle().z * range;
					radiusproj = 3;
					for (Entity entityiterator : world.getEntities(entity, new AABB((Math.min(sx, ex) - halfW), (entity.getY() + yLow), (Math.min(sz, ez) - halfW), (Math.max(sx, ex) + halfW), (entity.getY() + yHigh), (Math.max(sz, ez) + halfW)))) {
						if (entity.getPersistentData().getDouble("AttackWindow") >= hitstart && entity.getPersistentData().getDouble("AttackWindow") <= hitend) {
							if (entityiterator instanceof LivingEntity) {
								if (!world.isClientSide()) {
									if (entityiterator.getPersistentData().getDouble("LastHitAttack") != myAttackID || !(entityiterator.getPersistentData().getString("LastHitById")).equals(myid)) {
										if (entityiterator instanceof net.minecraft.world.entity.LivingEntity le) {
											le.invulnerableTime = 5;
											le.hurtTime = 5;
											le.hurtDuration = 5;
										}
										entityiterator.getPersistentData().putDouble("LastHitAttack", myAttackID);
										entityiterator.getPersistentData().putString("LastHitById", myid);
										if (entityiterator instanceof LivingEntity _livEnt67 && _livEnt67.hasEffect(MobEffects.DAMAGE_RESISTANCE)) {
											armor = ((entityiterator instanceof LivingEntity _livEnt ? _livEnt.getArmorValue() : 0)
													+ ((entityiterator instanceof LivingEntity _livEnt && _livEnt.hasEffect(MobEffects.DAMAGE_RESISTANCE) ? _livEnt.getEffect(MobEffects.DAMAGE_RESISTANCE).getAmplifier() : 0) + 1) * 20)
													* (1 - entity.getData(SinsModVariables.PLAYER_VARIABLES).INDArmorPen / 100);
										} else {
											armor = (entityiterator instanceof LivingEntity _livEnt ? _livEnt.getArmorValue() : 0) * (1 - entity.getData(SinsModVariables.PLAYER_VARIABLES).INDArmorPen / 100);
										} // ===== СОЗДАЁМ ПРАВИЛЬНЫЙ DAMAGE SOURCE =====
										DamageSource playerDamage = new DamageSource(world.holderOrThrow(DamageTypes.PLAYER_ATTACK), entity, // direct entity (кто нанёс удар)
												entity // causing entity (источник урона)
										);
										// ========== AIR COMBO + УРОН ==========
										// 1. УЖЕ в AIR COMBO? (+ проверка таймера)
										if (entity.getPersistentData().getBoolean("InAirCombo") && entity.getPersistentData().getInt("AirComboTimer") > 0) {
											String targetUUID = entity.getPersistentData().getString("AirComboTarget");
											if (entityiterator.getStringUUID().equals(targetUUID)) {
												int hits = entity.getPersistentData().getInt("AirComboHits") + 1;
												entity.getPersistentData().putInt("AirComboHits", hits);
												entity.getPersistentData().putInt("AirComboTimer", 15);
												entityiterator.getPersistentData().putInt("AirComboTimer", 15);
												if (hits == 1) {
													entity.setDeltaMovement(0, 0.3, 0);
													entity.hurtMarked = true;
													entity.hasImpulse = true;
													if (entity instanceof ServerPlayer sp) {
														sp.connection.send(new ClientboundSetEntityMotionPacket(sp));
													}
													entityiterator.setDeltaMovement(0, 0.3, 0);
													entityiterator.hurtMarked = true;
													entityiterator.hasImpulse = true;
													if (entity instanceof Player) {
														if (!entity.level().isClientSide()) {
															PacketDistributor.sendToPlayersInDimension((ServerLevel) entity.level(), new PlayPlayerAnimationMessage(entity.getId(), "sins:attackexctenderaircombomidattack", true, true));
														}
													}
													if (!entity.level().isClientSide() && entity.getServer() != null) {
														entity.getServer().getCommands().performPrefixedCommand(
																new CommandSourceStack(CommandSource.NULL, entityiterator.position(), entityiterator.getRotationVector(), entity.level() instanceof ServerLevel ? (ServerLevel) entity.level() : null, 4,
																		entityiterator.getName().getString(), entityiterator.getDisplayName(), entity.level().getServer(), entityiterator),
																"/photon fx photon:aircombo_hit1 entity @s 0 0 0 0 0 0 1 1 1 0 false true");
													}
												} else if (hits == 2) {
													entity.setDeltaMovement(0, 0.3, 0);
													entity.hurtMarked = true;
													entity.hasImpulse = true;
													if (entity instanceof ServerPlayer sp) {
														sp.connection.send(new ClientboundSetEntityMotionPacket(sp));
													}
													entityiterator.setDeltaMovement(0, 0.3, 0);
													entityiterator.hurtMarked = true;
													entityiterator.hasImpulse = true;
													if (entity instanceof Player) {
														if (!entity.level().isClientSide()) {
															PacketDistributor.sendToPlayersInDimension((ServerLevel) entity.level(), new PlayPlayerAnimationMessage(entity.getId(), "sins:attackexctenderaircombomidattack2", true, true));
														}
													}
													if (!entity.level().isClientSide() && entity.getServer() != null) {
														entity.getServer().getCommands().performPrefixedCommand(
																new CommandSourceStack(CommandSource.NULL, entityiterator.position(), entityiterator.getRotationVector(), entity.level() instanceof ServerLevel ? (ServerLevel) entity.level() : null, 4,
																		entityiterator.getName().getString(), entityiterator.getDisplayName(), entity.level().getServer(), entityiterator),
																"/photon fx photon:aircombo_hit2 entity @s 0 0 0 0 0 0 1 1 1 0 false true");
													}
												} else {
													entityiterator.setDeltaMovement((entityiterator.getX() - entity.getX()) * 1.5, -2.5, (entityiterator.getZ() - entity.getZ()) * 1.5);
													entityiterator.hurtMarked = true;
													entityiterator.hasImpulse = true;
													if (entityiterator instanceof LivingEntity le) {
														le.setXRot(0);
														le.xRotO = 0;
													}
													entity.getPersistentData().putBoolean("InAirCombo", false);
													entity.getPersistentData().putInt("AirComboHits", 0);
													entity.getPersistentData().putString("AirComboTarget", "");
													entityiterator.getPersistentData().putBoolean("InAirCombo", false);
													entityiterator.getPersistentData().putBoolean("AirComboVictim", false);
													if (entity instanceof Player) {
														if (!entity.level().isClientSide()) {
															PacketDistributor.sendToPlayersInDimension((ServerLevel) entity.level(), new PlayPlayerAnimationMessage(entity.getId(), "sins:attackexctenderaircombofinisher", true, true));
														}
													}
													if (!entity.level().isClientSide() && entity.getServer() != null) {
														entity.getServer().getCommands().performPrefixedCommand(
																new CommandSourceStack(CommandSource.NULL, entityiterator.position(), entityiterator.getRotationVector(), entity.level() instanceof ServerLevel ? (ServerLevel) entity.level() : null, 4,
																		entityiterator.getName().getString(), entityiterator.getDisplayName(), entity.level().getServer(), entityiterator),
																"/photon fx photon:aircombo_finisher entity @s 0 0 0 0 0 0 1 1 1 0 false true");
													}
												}
												if (entityiterator instanceof LivingEntity leVictim) {
													leVictim.invulnerableTime = 0;
												}
												// ===== ИСПРАВЛЕННЫЙ УРОН =====
												if (Mth.nextInt(RandomSource.create(), 1, 100) <= entity.getData(SinsModVariables.PLAYER_VARIABLES).INDCritChance) {
													entityiterator.hurt(playerDamage,
															(float) ((entity instanceof LivingEntity _le && _le.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _le.getAttribute(Attributes.ATTACK_DAMAGE).getValue() : 0) * (1 - armor / 100)
																	* (1.1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).INDCritDamage * 0.01)));
												} else {
													entityiterator.hurt(playerDamage,
															(float) ((entity instanceof LivingEntity _le && _le.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _le.getAttribute(Attributes.ATTACK_DAMAGE).getValue() : 0) * (1 - armor / 100)));
												}
												if (hits < 3) {
													entityiterator.setDeltaMovement(0, 0.15, 0);
													entityiterator.hurtMarked = true;
													entityiterator.hasImpulse = true;
												}
												continue;
											}
										}
										// 2. Проверка ALT
										boolean isRushing = entity.getPersistentData().getBoolean("AltKeyHeld");
										if (isRushing && !entity.getPersistentData().getBoolean("InAirCombo")) {
											boolean enemyAttacking = entityiterator.getPersistentData().getBoolean("Attacking");
											boolean enemyAlt = entityiterator.getPersistentData().getBoolean("AltKeyHeld");
											if (enemyAlt && enemyAttacking) {
												// КЛИНЧ В ВОЗДУХЕ
												entity.setOnGround(false);
												entityiterator.setOnGround(false);
												entity.teleportTo(entity.getX(), entity.getY() + 0.5, entity.getZ());
												entityiterator.teleportTo(entityiterator.getX(), entityiterator.getY() + 0.5, entityiterator.getZ());
												entity.setDeltaMovement(0, 1.0, 0);
												entity.hurtMarked = true;
												entity.hasImpulse = true;
												if (entity instanceof ServerPlayer sp) {
													sp.connection.send(new ClientboundSetEntityMotionPacket(sp));
												}
												entityiterator.setDeltaMovement(0, 1.0, 0);
												entityiterator.hurtMarked = true;
												entityiterator.hasImpulse = true;
												entity.getPersistentData().putBoolean("InAirCombo", true);
												entity.getPersistentData().putInt("AirComboHits", 0);
												entity.getPersistentData().putInt("AirComboTimer", 15);
												entity.getPersistentData().putString("AirComboTarget", entityiterator.getStringUUID());
												entityiterator.getPersistentData().putBoolean("InAirCombo", true);
												entityiterator.getPersistentData().putInt("AirComboHits", 0);
												entityiterator.getPersistentData().putInt("AirComboTimer", 15);
												entityiterator.getPersistentData().putString("AirComboTarget", entity.getStringUUID());
												continue;
											} else {
												// НАЧАЛО AIR COMBO
												entity.setOnGround(false);
												entityiterator.setOnGround(false);
												entity.teleportTo(entity.getX(), entity.getY() + 0.5, entity.getZ());
												entityiterator.teleportTo(entityiterator.getX(), entityiterator.getY() + 0.5, entityiterator.getZ());
												entity.setDeltaMovement(0, 1.0, 0);
												entity.hurtMarked = true;
												entity.hasImpulse = true;
												if (entity instanceof ServerPlayer sp) {
													sp.connection.send(new ClientboundSetEntityMotionPacket(sp));
												}
												entityiterator.setDeltaMovement(0, 1.0, 0);
												entityiterator.hurtMarked = true;
												entityiterator.hasImpulse = true;
												entity.getPersistentData().putBoolean("InAirCombo", true);
												entity.getPersistentData().putInt("AirComboHits", 0);
												entity.getPersistentData().putInt("AirComboTimer", 15);
												entity.getPersistentData().putString("AirComboTarget", entityiterator.getStringUUID());
												entityiterator.getPersistentData().putBoolean("InAirCombo", true);
												entityiterator.getPersistentData().putBoolean("AirComboVictim", true);
												entityiterator.getPersistentData().putInt("AirComboTimer", 15);
												if (entity instanceof Player) {
													if (!entity.level().isClientSide()) {
														String[] starterAnims = {"sins:attackexctenderaircombo", "sins:attackextenderaircombotype2", "sins:attackextenderaircombotype3"};
														String randomAnim = starterAnims[Mth.nextInt(RandomSource.create(), 0, 2)];
														PacketDistributor.sendToPlayersInDimension((ServerLevel) entity.level(), new PlayPlayerAnimationMessage(entity.getId(), randomAnim, true, true));
													}
												}
												if (!entity.level().isClientSide() && entity.getServer() != null) {
													entity.getServer().getCommands().performPrefixedCommand(
															new CommandSourceStack(CommandSource.NULL, entityiterator.position(), entityiterator.getRotationVector(), entity.level() instanceof ServerLevel ? (ServerLevel) entity.level() : null, 4,
																	entityiterator.getName().getString(), entityiterator.getDisplayName(), entity.level().getServer(), entityiterator),
															"/photon fx photon:aircombo_start entity @s 0 0 0 0 0 0 1 1 1 0 false true");
												}
											}
										}
										// 3. Обычный урон - ИСПРАВЛЕНО
										if (Mth.nextInt(RandomSource.create(), 1, 100) <= entity.getData(SinsModVariables.PLAYER_VARIABLES).INDCritChance) {
											entityiterator.hurt(playerDamage,
													(float) ((entity instanceof LivingEntity _livingEntity68 && _livingEntity68.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE)
															? _livingEntity68.getAttribute(Attributes.ATTACK_DAMAGE).getValue()
															: 0) * (1 - armor / 100) * (1.1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).INDCritDamage * 0.01)));
										} else {
											entityiterator.hurt(playerDamage,
													(float) ((entity instanceof LivingEntity _livingEntity71 && _livingEntity71.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE)
															? _livingEntity71.getAttribute(Attributes.ATTACK_DAMAGE).getValue()
															: 0) * (1 - armor / 100)));
										}
									}
								}
							}
						}
					}
					if (entity.getPersistentData().getDouble("AttackWindow") >= swing) {
						entity.getPersistentData().putBoolean("Attacking", false);
						entity.getPersistentData().putBoolean("ClickParry", false);
						entity.getPersistentData().putDouble("AttackWindow", 0);
						if (!world.isClientSide()) {
							if (entity instanceof net.minecraft.world.entity.player.Player _p) {
								net.neoforged.neoforge.network.PacketDistributor.sendToPlayersTrackingEntityAndSelf(_p, new net.mcreator.sins.network.SetAnimSpeedPayload(_p.getId(), false, 1.0, ""));
							}
						}
						entity.getPersistentData().putBoolean("ClickParryTrue", false);
					}
				}
				for (Entity entityiterator : world.getEntities(entity, new AABB((entity.getX() - radiusproj), (entity.getY() + yLow), (entity.getZ() - radiusproj), (entity.getX() + radiusproj), (entity.getY() + 2.2), (entity.getZ() + radiusproj)))) {
					if (entity.getPersistentData().getDouble("ParryBuffer") > 0) {
						if (entityiterator instanceof Projectile) {
							if (entityiterator instanceof Arrow) {
								if (!(entityiterator.getPersistentData().getString("LastParriedById")).equals(entity.getStringUUID())
										|| !(entityiterator.getPersistentData().getDouble("LastParriedParryID") == entity.getPersistentData().getDouble("ParryID"))) {
									if (!((entityiterator instanceof TraceableEntity _traceableEntity ? _traceableEntity.getOwner() : null) == entity)) {
										if (!world.isClientSide()) {
											entityiterator.push(((entityiterator.getX() - entity.getX()) / 2), (((entityiterator.getY() + 0.05) - entity.getY()) / 7), ((entityiterator.getZ() - entity.getZ()) / 2));
										}
										{
											Entity _ent = entity;
											if (!_ent.level().isClientSide() && _ent.getServer() != null) {
												_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(),
														_ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4, _ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent),
														"/photon fx photon:parrydef entity @s 0 0 0 0 0 0 0.5 0.5 0.5 0 false true");
											}
										}
										if (entityiterator instanceof Projectile _projectile)
											_projectile.setOwner(entity);
										if (entityiterator instanceof AbstractArrow _abstractArrow)
											_abstractArrow.pickup = AbstractArrow.Pickup.DISALLOWED;
										entityiterator.getPersistentData().putString("LastParriedById", (entity.getStringUUID()));
										entityiterator.getPersistentData().putDouble("LastParriedParryID", (entity.getPersistentData().getDouble("ParryID")));
									}
								}
							}
						}
					}
				}
			}
		}
	}
}