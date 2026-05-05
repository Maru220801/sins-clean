package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

public class ChastiefolUsloviieProighryvaniiaProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		if ((entity.getPersistentData().getString("ChastiefolUUID")).equals("Attack")) {
			return true;
		}
		return false;
	}
}