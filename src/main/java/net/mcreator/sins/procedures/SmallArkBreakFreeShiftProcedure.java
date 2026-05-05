package net.mcreator.sins.procedures;

import net.mcreator.sins.entity.SmallKovchegEntity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class SmallArkBreakFreeShiftProcedure {
	public static void execute(Entity entity) {
		if (!(entity instanceof LivingEntity living))
			return;
		if (!entity.isShiftKeyDown())
			return;

		for (SmallKovchegEntity ark : entity.level().getEntitiesOfClass(SmallKovchegEntity.class, entity.getBoundingBox().inflate(3))) {
			if (!entity.getStringUUID().equals(ark.getPersistentData().getString("ArkTargetUUID")))
				continue;
			if (!ark.getPersistentData().getBoolean("ArkAllyMode"))
				continue;

			ark.discard();
		}
	}
}