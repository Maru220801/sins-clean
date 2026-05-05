package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class Unlock4Procedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint >= 25) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Unlock4 <= 2) {
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.Unlock4 = entity.getData(SinsModVariables.PLAYER_VARIABLES).Unlock4 + 1;
					_vars.SkillPoint = entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint - 25;
					_vars.markSyncDirty();
				}
			}
		}
	}
}