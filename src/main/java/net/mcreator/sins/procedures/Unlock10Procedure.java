package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class Unlock10Procedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint >= 5) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Unlock10 <= 2) {
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.Unlock10 = entity.getData(SinsModVariables.PLAYER_VARIABLES).Unlock10 + 1;
					_vars.SkillPoint = entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint - 5;
					_vars.markSyncDirty();
				}
			}
		}
	}
}