package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

public class BlueDemonFirstUsloviieProighryvaniiaProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		return entity.getDeltaMovement().x() <= 0.1 && entity.getDeltaMovement().z() <= 0.1;
	}
}