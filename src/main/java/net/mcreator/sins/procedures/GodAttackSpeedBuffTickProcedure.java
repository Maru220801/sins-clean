package net.mcreator.sins.procedures;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@EventBusSubscriber
public class GodAttackSpeedBuffTickProcedure {
	private static final ResourceLocation DIVINE_ATTACK_SPEED_ID = ResourceLocation.parse("sins:godless_divine_attack_speed");

	@SubscribeEvent
	public static void onEntityTick(EntityTickEvent.Pre event) {
		if (event.getEntity() != null) {
			execute(event.getEntity());
		}
	}

	public static void execute(Entity entity) {
		if (!(entity instanceof LivingEntity living))
			return;

		double time = entity.getPersistentData().getDouble("GodBuffAttackSpeedTime");
		if (time <= 0) {
			removeAttackSpeedBuff(living);
			return;
		}

		entity.getPersistentData().putDouble("GodBuffAttackSpeedTime", time - 1);

		if (time - 1 <= 0) {
			removeAttackSpeedBuff(living);
		}
	}

	public static void removeAttackSpeedBuff(LivingEntity living) {
		AttributeInstance attribute = living.getAttribute(Attributes.ATTACK_SPEED);
		if (attribute == null)
			return;

		if (attribute.getModifier(DIVINE_ATTACK_SPEED_ID) != null) {
			attribute.removeModifier(DIVINE_ATTACK_SPEED_ID);
		}
	}
}