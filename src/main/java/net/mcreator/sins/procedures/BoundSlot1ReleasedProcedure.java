package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

import net.mcreator.sins.network.SinsModVariables;

public class BoundSlot1ReleasedProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;

		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).PressedBoundSlot1) {
			ReleaseBoundSkillProcedure.execute(world, entity, 1);
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.PressedBoundSlot1 = false;
				_vars.markSyncDirty();
			}
		}
	}
}