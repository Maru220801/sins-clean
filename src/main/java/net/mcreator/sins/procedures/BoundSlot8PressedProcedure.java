package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

import net.mcreator.sins.network.SinsModVariables;

public class BoundSlot8PressedProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;

		if (!entity.getData(SinsModVariables.PLAYER_VARIABLES).PressedBoundSlot8) {
			UseBoundSkillProcedure.execute(world, entity, 8);
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.PressedBoundSlot8 = true;
				_vars.markSyncDirty();
			}
		}
	}
}