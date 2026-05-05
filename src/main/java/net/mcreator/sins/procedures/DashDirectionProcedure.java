package net.mcreator.sins.procedures;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

public class DashDirectionProcedure {
	public static void execute(Entity entity, String direction) {
		if (entity == null)
			return;
		
		if (direction == null || direction.isEmpty()) {
			direction = "forward";
		}
		
		if (entity instanceof ServerPlayer serverPlayer) {
			serverPlayer.getServer().getCommands().performPrefixedCommand(
					serverPlayer.createCommandSourceStack(), 
					"sins_dash " + direction
			);
		}
	}
}