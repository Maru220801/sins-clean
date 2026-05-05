package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

import net.mcreator.sins.network.SinsModVariables;

public class BoundSlot3ReleasedProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;

		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).PressedBoundSlot3) {
			ReleaseBoundSkillProcedure.execute(world, entity, 3);
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.PressedBoundSlot3 = false;
				_vars.markSyncDirty();
			}
		}
	}
}