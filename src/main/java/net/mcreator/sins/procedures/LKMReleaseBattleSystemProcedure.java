package net.mcreator.sins.procedures;

import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.nbt.CompoundTag;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.network.PlayPlayerAnimationMessage;
import net.mcreator.sins.init.SinsModMobEffects;
import net.mcreator.sins.init.SinsModItems;
import net.mcreator.sins.entity.ChastiefolEntity;

import java.util.Comparator;

public class LKMReleaseBattleSystemProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double swingF = 0;
		double swing = 0;
		double locaps = 0;
		double pb = 0;
		if (!(entity == null)) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Fairy == 1) {
				{
					final Vec3 _center = new Vec3(x, y, z);
					for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(1024 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
						if (!(entityiterator.getPersistentData().getString("ChastiefolState")).equals("Heal")) {
							if (entityiterator instanceof ChastiefolEntity) {
								if ((entityiterator.getPersistentData().getString("ChastiefolUUID")).equals(entity.getStringUUID())) {
									entityiterator.setDeltaMovement(new Vec3((entity.getLookAngle().x * 3), (entity.getLookAngle().y * 3), (entity.getLookAngle().z * 3)));
									entityiterator.getPersistentData().putDouble("AttackTime", 0);
									entityiterator.getPersistentData().putString("ChastiefolState", "Attack");
								}
							}
						}
					}
				}
			}
			if (!net.mcreator.sins.skills.SkillCastingManager.isCasting(entity)) {
				if (entity.getPersistentData().getBoolean("Parry") == false) {
					if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() instanceof SwordItem || entity instanceof LivingEntity _livEnt15 && _livEnt15.hasEffect(SinsModMobEffects.GODLIGHTBLADE)
							&& (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Blocks.AIR.asItem()) {
						if (entity.getPersistentData().getBoolean("Attacking") == false) {
							if (entity.getPersistentData().getDouble("AttackWaiting") <= 0) {
								if (entity.getPersistentData().getDouble("StaggerTime") <= 0) {
									entity.getPersistentData().putDouble("AttackID", (entity.getPersistentData().getDouble("AttackID") + 1));
									entity.getPersistentData().putDouble("ParryID", (entity.getPersistentData().getDouble("ParryID") + 1));
									locaps = entity instanceof LivingEntity _livingEntity25 && _livingEntity25.getAttributes().hasAttribute(Attributes.ATTACK_SPEED) ? _livingEntity25.getAttribute(Attributes.ATTACK_SPEED).getValue() : 0;
									entity.getPersistentData().putDouble("aps", Math.max(0.1, locaps));
									swingF = 32 / entity.getPersistentData().getDouble("aps");
									swing = Math.floor(swingF);
									pb = Math.floor(swingF * 0.5);
									pb = Math.max(5, pb);
									pb = Math.min(10, pb);
									entity.getPersistentData().putDouble("ParryBuffer", pb);
									if (swingF > swing) {
										swing = swing + 1;
									}
									swing = Math.max(1, swing);
									entity.getPersistentData().putDouble("AttackSwing", swing);
									entity.getPersistentData().putDouble("AttackWaiting", (entity.getPersistentData().getDouble("AttackSwing")));
									entity.getPersistentData().putDouble("AttackWindow", 0);
									entity.getPersistentData().putBoolean("HitUsed", false);
									entity.getPersistentData().putBoolean("ClickParry", true);
									entity.getPersistentData().putBoolean("Attacking", true);
									if (entity.getPersistentData().getDouble("AttackCount") == 0) {
										if (!world.isClientSide()) {
											if (entity instanceof net.minecraft.world.entity.player.Player _p) {
												String animId = "sins:attackswiperightleft";
												double base = 1.6;
												var inst = _p.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED);
												double aps = inst != null ? inst.getValue() : base;
												double mult = java.lang.Math.max(0.25, java.lang.Math.min(3.0, aps / base));
												net.neoforged.neoforge.network.PacketDistributor.sendToPlayersTrackingEntityAndSelf(_p, new net.mcreator.sins.network.SetAnimSpeedPayload(_p.getId(), true, mult, animId));
											}
										}
										entity.getPersistentData().putDouble("AttackCount", 1);
										if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == SinsModItems.GALANSICKLE.get()) {
											if (entity instanceof Player) {
												if (entity.level().isClientSide()) {
													CompoundTag data = entity.getPersistentData();
													data.putString("PlayerCurrentAnimation", "sins:galansicklefrontright");
													data.putBoolean("OverrideCurrentAnimation", true);
													data.putBoolean("FirstPersonAnimation", true);
												} else {
													PacketDistributor.sendToPlayersInDimension((ServerLevel) entity.level(), new PlayPlayerAnimationMessage(entity.getId(), "sins:galansicklefrontright", true, true));
												}
											}
										} else {
											if (entity instanceof Player) {
												if (entity.level().isClientSide()) {
													CompoundTag data = entity.getPersistentData();
													data.putString("PlayerCurrentAnimation", "sins:attackswipeleftright");
													data.putBoolean("OverrideCurrentAnimation", true);
													data.putBoolean("FirstPersonAnimation", true);
												} else {
													PacketDistributor.sendToPlayersInDimension((ServerLevel) entity.level(), new PlayPlayerAnimationMessage(entity.getId(), "sins:attackswipeleftright", true, true));
												}
											}
										}
									} else if (entity.getPersistentData().getDouble("AttackCount") == 1) {
										if (!world.isClientSide()) {
											if (entity instanceof net.minecraft.world.entity.player.Player _p) {
												String animId = "sins:attackswipeleftright";
												double base = 1.6;
												var inst = _p.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_SPEED);
												double aps = inst != null ? inst.getValue() : base;
												double mult = java.lang.Math.max(0.25, java.lang.Math.min(3.0, aps / base));
												net.neoforged.neoforge.network.PacketDistributor.sendToPlayersTrackingEntityAndSelf(_p, new net.mcreator.sins.network.SetAnimSpeedPayload(_p.getId(), true, mult, animId));
											}
										}
										entity.getPersistentData().putDouble("AttackCount", 0);
										if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == SinsModItems.GALANSICKLE.get()) {
											if (entity instanceof Player) {
												if (entity.level().isClientSide()) {
													CompoundTag data = entity.getPersistentData();
													data.putString("PlayerCurrentAnimation", "sins:galansicklefrontleft");
													data.putBoolean("OverrideCurrentAnimation", true);
													data.putBoolean("FirstPersonAnimation", true);
												} else {
													PacketDistributor.sendToPlayersInDimension((ServerLevel) entity.level(), new PlayPlayerAnimationMessage(entity.getId(), "sins:galansicklefrontleft", true, true));
												}
											}
										} else {
											if (entity instanceof Player) {
												if (entity.level().isClientSide()) {
													CompoundTag data = entity.getPersistentData();
													data.putString("PlayerCurrentAnimation", "sins:attackswiperightleft");
													data.putBoolean("OverrideCurrentAnimation", true);
													data.putBoolean("FirstPersonAnimation", true);
												} else {
													PacketDistributor.sendToPlayersInDimension((ServerLevel) entity.level(), new PlayPlayerAnimationMessage(entity.getId(), "sins:attackswiperightleft", true, true));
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
		}
	}
}