package net.mcreator.sins.procedures;

import net.mcreator.sins.skills.SkillCastingManager;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

@EventBusSubscriber
public class SkillCastingTickProcedure {
	@SubscribeEvent
	public static void onEntityTick(EntityTickEvent.Pre event) {
		if (event.getEntity() != null) {
			execute(event.getEntity().level(), event.getEntity());
		}
	}

	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null) return;
		SkillCastingManager.tick(world, entity);
	}
}