package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

import net.mcreator.sins.network.SinsModVariables;

public class BoundSlot10ReleasedProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;

		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).PressedBoundSlot10) {
			ReleaseBoundSkillProcedure.execute(world, entity, 10);
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.PressedBoundSlot10 = false;
				_vars.markSyncDirty();
			}
		}
	}
}