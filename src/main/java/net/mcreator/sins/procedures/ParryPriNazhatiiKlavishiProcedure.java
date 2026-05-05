package net.mcreator.sins.procedures;

import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.nbt.CompoundTag;

import net.mcreator.sins.network.PlayPlayerAnimationMessage;

public class ParryPriNazhatiiKlavishiProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		AttributeModifier ModSpeedAttack = null;
		AttributeModifier ModSpeedMov = null;
		ModSpeedAttack = new AttributeModifier(ResourceLocation.parse(("sins:" + "parrystunattackspeed").toLowerCase(java.util.Locale.ENGLISH)), (double) (-300), AttributeModifier.Operation.ADD_VALUE);
		ModSpeedMov = new AttributeModifier(ResourceLocation.parse(("sins:" + "parrystunmovspeed").toLowerCase(java.util.Locale.ENGLISH)), (double) (-0.8), AttributeModifier.Operation.ADD_MULTIPLIED_BASE);
		if (entity instanceof Player) {
			if (entity.level().isClientSide()) {
				CompoundTag data = entity.getPersistentData();
				data.putString("PlayerCurrentAnimation", "sins:parryactstart");
				data.putBoolean("OverrideCurrentAnimation", true);
				data.putBoolean("FirstPersonAnimation", true);
			} else {
				PacketDistributor.sendToPlayersInDimension((ServerLevel) entity.level(), new PlayPlayerAnimationMessage(entity.getId(), "sins:parryactstart", true, true));
			}
		}
		if (((LivingEntity) entity).getAttribute(Attributes.ATTACK_SPEED).hasModifier(ModSpeedAttack.id())) {
			((LivingEntity) entity).getAttribute(Attributes.ATTACK_SPEED).removeModifier(ModSpeedAttack.id());
		}
		if (((LivingEntity) entity).getAttribute(Attributes.MOVEMENT_SPEED).hasModifier(ModSpeedMov.id())) {
			((LivingEntity) entity).getAttribute(Attributes.MOVEMENT_SPEED).removeModifier(ModSpeedMov.id());
		}
		if (entity.getPersistentData().getBoolean("Parry") == false) {
			entity.getPersistentData().putBoolean("Parry", true);
			if (!((LivingEntity) entity).getAttribute(Attributes.MOVEMENT_SPEED).hasModifier(ModSpeedMov.id())) {
				((LivingEntity) entity).getAttribute(Attributes.MOVEMENT_SPEED).addTransientModifier(ModSpeedMov);
			}
			if (!((LivingEntity) entity).getAttribute(Attributes.MOVEMENT_SPEED).hasModifier(ModSpeedAttack.id())) {
				((LivingEntity) entity).getAttribute(Attributes.ATTACK_SPEED).addTransientModifier(ModSpeedAttack);
			}
		}
		entity.getPersistentData().putDouble("parrytickanimation", 1);
	}
}