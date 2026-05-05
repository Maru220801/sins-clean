package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

public class SacredBarrierReleaseProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;

		entity.getPersistentData().putBoolean("SacredBarrierHolding", false);
	}
}