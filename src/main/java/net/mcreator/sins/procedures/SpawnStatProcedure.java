package net.mcreator.sins.procedures;

import virtuoel.pehkui.api.ScaleTypes;
import virtuoel.pehkui.api.ScaleOperations;

import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class SpawnStatProcedure {
	@SubscribeEvent
	public static void onPlayerRespawned(PlayerEvent.PlayerRespawnEvent event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		ScaleTypes.DEFENSE.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.DEFENSE.getScaleData(entity).getTargetScale(), (1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans)));
		if (entity instanceof LivingEntity _livingEntity1 && _livingEntity1.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
			_livingEntity1.getAttribute(Attributes.MAX_HEALTH).setBaseValue((20 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Health));
		if (entity instanceof LivingEntity _livingEntity2 && _livingEntity2.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
			_livingEntity2.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue((0.1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed));
		if (entity instanceof LivingEntity _livingEntity3 && _livingEntity3.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
			_livingEntity3.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue((1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).StrengthAttack));
		if (entity instanceof LivingEntity _livingEntity4 && _livingEntity4.getAttributes().hasAttribute(Attributes.ATTACK_SPEED))
			_livingEntity4.getAttribute(Attributes.ATTACK_SPEED).setBaseValue((4 + entity.getData(SinsModVariables.PLAYER_VARIABLES).SpeedAttack));
	}
}