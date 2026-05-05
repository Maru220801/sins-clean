package net.mcreator.sins.procedures;

import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.nbt.CompoundTag;

import net.mcreator.sins.network.PlayPlayerAnimationMessage;
import net.mcreator.sins.init.SinsModMobEffects;
import net.mcreator.sins.SinsMod;

import javax.annotation.Nullable;

@EventBusSubscriber
public class ParryDisableAttakingProcedure {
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
		if (entity.getPersistentData().getBoolean("Parry") == true) {
			if (!((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() instanceof SwordItem
					|| entity instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(SinsModMobEffects.GODLIGHTBLADE) && (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Blocks.AIR.asItem())) {
				entity.getPersistentData().putBoolean("Parry", false);
			}
			if (entity.getPersistentData().getDouble("parrytickanimation") >= 1) {
				entity.getPersistentData().putDouble("parrytickanimation", (entity.getPersistentData().getDouble("parrytickanimation") - 1));
			}
			if (entity.getPersistentData().getDouble("parrytickanimation") == 0) {
				if (!(entity instanceof Player ? entity.getPersistentData().getString("PlayerCurrentAnimation").equals("sins:parryactstart") : false)) {
					if (!(entity instanceof Player ? entity.getPersistentData().getString("PlayerCurrentAnimation").equals("sins:parrydown") : false)) {
						if (!(entity instanceof Player ? entity.getPersistentData().getString("PlayerCurrentAnimation").equals("sins:parrydef") : false)) {
							if (entity instanceof Player) {
								if (entity.level().isClientSide()) {
									CompoundTag data = entity.getPersistentData();
									data.putString("PlayerCurrentAnimation", "sins:parryact");
									data.putBoolean("OverrideCurrentAnimation", true);
									data.putBoolean("FirstPersonAnimation", true);
								} else {
									PacketDistributor.sendToPlayersInDimension((ServerLevel) entity.level(), new PlayPlayerAnimationMessage(entity.getId(), "sins:parryact", true, true));
								}
							}
						}
					}
				}
			}
			if (entity instanceof Player ? entity.getPersistentData().getString("PlayerCurrentAnimation").equals("sins:parrydef") : false) {
				if (!(entity instanceof Player ? entity.getPersistentData().getString("PlayerCurrentAnimation").equals("sins:parrydown") : false)) {
					if (!(entity instanceof Player ? entity.getPersistentData().getString("PlayerCurrentAnimation").equals("sins:parryactstart") : false)) {
						SinsMod.queueServerWork(4, () -> {
							if (!(entity == null)) {
								entity.getPersistentData().putDouble("parrytickanimation", 0);
								if (entity instanceof Player) {
									if (entity.level().isClientSide()) {
										CompoundTag data = entity.getPersistentData();
										data.putString("PlayerCurrentAnimation", "sins:parryact");
										data.putBoolean("OverrideCurrentAnimation", true);
										data.putBoolean("FirstPersonAnimation", true);
									} else {
										PacketDistributor.sendToPlayersInDimension((ServerLevel) entity.level(), new PlayPlayerAnimationMessage(entity.getId(), "sins:parryact", true, true));
									}
								}
							}
						});
					}
				}
			}
		}
	}
}