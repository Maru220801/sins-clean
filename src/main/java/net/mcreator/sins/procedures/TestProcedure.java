package net.mcreator.sins.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

public class TestProcedure {
	public static Entity execute(Entity entity) {
		if (entity == null)
			return null;
		if (entity instanceof Player) {
			return entity;
		}
		return entity;
	}
}