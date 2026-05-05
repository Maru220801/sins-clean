package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@EventBusSubscriber
public class RadiantDashHitCooldownTickProcedure {
	@SubscribeEvent
	public static void onEntityTick(EntityTickEvent.Pre event) {
		if (event.getEntity() != null) {
			execute(event.getEntity());
		}
	}

	public static void execute(Entity entity) {
		if (entity == null)
			return;

		int cd = entity.getPersistentData().getInt("RadiantDashHitCooldown");
		if (cd > 0) {
			entity.getPersistentData().putInt("RadiantDashHitCooldown", cd - 1);
			if (cd - 1 <= 0) {
				entity.getPersistentData().putBoolean("RadiantDashJustHit", false);
			}
		}
	}
}