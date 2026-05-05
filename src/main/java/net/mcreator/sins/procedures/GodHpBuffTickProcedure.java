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
public class GodHpBuffTickProcedure {
	private static final ResourceLocation DIVINE_HP_ID = ResourceLocation.parse("sins:godless_divine_hp");

	@SubscribeEvent
	public static void onEntityTick(EntityTickEvent.Pre event) {
		if (event.getEntity() != null) {
			execute(event.getEntity());
		}
	}

	public static void execute(Entity entity) {
		if (!(entity instanceof LivingEntity living))
			return;

		double time = entity.getPersistentData().getDouble("GodBuffHpTime");
		if (time <= 0) {
			removeHpBuff(living);
			return;
		}

		entity.getPersistentData().putDouble("GodBuffHpTime", time - 1);

		if (time - 1 <= 0) {
			removeHpBuff(living);
		}
	}

	public static void removeHpBuff(LivingEntity living) {
		AttributeInstance attribute = living.getAttribute(Attributes.MAX_HEALTH);
		if (attribute == null)
			return;

		if (attribute.getModifier(DIVINE_HP_ID) != null) {
			attribute.removeModifier(DIVINE_HP_ID);
			if (living.getHealth() > living.getMaxHealth()) {
				living.setHealth(living.getMaxHealth());
			}
		}
	}
}