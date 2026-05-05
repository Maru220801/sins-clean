package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class Unlock3Procedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint >= 20) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Unlock3 <= 2) {
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.Unlock3 = entity.getData(SinsModVariables.PLAYER_VARIABLES).Unlock3 + 1;
					_vars.SkillPoint = entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint - 20;
					_vars.markSyncDirty();
				}
			}
		}
	}
}