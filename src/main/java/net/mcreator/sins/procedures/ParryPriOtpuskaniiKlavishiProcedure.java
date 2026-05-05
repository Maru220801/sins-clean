package net.mcreator.sins.procedures;

import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.nbt.CompoundTag;

import net.mcreator.sins.network.PlayPlayerAnimationMessage;

public class ParryPriOtpuskaniiKlavishiProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (((LivingEntity) entity).getAttribute(Attributes.ATTACK_SPEED).getModifier(ResourceLocation.parse(("sins:" + "parrystunattackspeed").toLowerCase(java.util.Locale.ENGLISH))) != null) {
			((LivingEntity) entity).getAttribute(Attributes.ATTACK_SPEED).removeModifier(ResourceLocation.parse(("sins:" + "parrystunattackspeed").toLowerCase(java.util.Locale.ENGLISH)));
		}
		if (((LivingEntity) entity).getAttribute(Attributes.MOVEMENT_SPEED).getModifier(ResourceLocation.parse(("sins:" + "parrystunmovspeed").toLowerCase(java.util.Locale.ENGLISH))) != null) {
			((LivingEntity) entity).getAttribute(Attributes.MOVEMENT_SPEED).removeModifier(ResourceLocation.parse(("sins:" + "parrystunmovspeed").toLowerCase(java.util.Locale.ENGLISH)));
		}
		entity.getPersistentData().putBoolean("Parry", false);
		entity.getPersistentData().putDouble("parrytickanimation", 1000);
		if (entity instanceof Player) {
			if (entity.level().isClientSide()) {
				CompoundTag data = entity.getPersistentData();
				data.putString("PlayerCurrentAnimation", "sins:parrydown");
				data.putBoolean("OverrideCurrentAnimation", true);
				data.putBoolean("FirstPersonAnimation", true);
			} else {
				PacketDistributor.sendToPlayersInDimension((ServerLevel) entity.level(), new PlayPlayerAnimationMessage(entity.getId(), "sins:parrydown", true, true));
			}
		}
	}
}