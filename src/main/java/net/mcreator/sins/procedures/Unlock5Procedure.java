package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class Unlock5Procedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint >= 30) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Unlock5 <= 2) {
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.Unlock5 = entity.getData(SinsModVariables.PLAYER_VARIABLES).Unlock5 + 1;
					_vars.SkillPoint = entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint - 30;
					_vars.markSyncDirty();
				}
			}
		}
	}
}