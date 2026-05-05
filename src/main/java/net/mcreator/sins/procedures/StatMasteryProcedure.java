package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class StatMasteryProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint >= 2) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Health < 30) {
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.Health = entity.getData(SinsModVariables.PLAYER_VARIABLES).Health + 1;
					_vars.SkillPoint = entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint - 2;
					_vars.markSyncDirty();
				}
			}
		}
	}
}