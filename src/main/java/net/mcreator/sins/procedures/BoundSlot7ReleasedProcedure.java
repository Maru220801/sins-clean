package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

import net.mcreator.sins.network.SinsModVariables;

public class BoundSlot7ReleasedProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;

		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).PressedBoundSlot7) {
			ReleaseBoundSkillProcedure.execute(world, entity, 7);
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.PressedBoundSlot7 = false;
				_vars.markSyncDirty();
			}
		}
	}
}