package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class SunActiveProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint >= 5) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Sun <= 5 && entity.getData(SinsModVariables.PLAYER_VARIABLES).Sun + 1 != 6) {
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.Sun = entity.getData(SinsModVariables.PLAYER_VARIABLES).Sun + 1;
					_vars.SkillPoint = entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint - 5;
					_vars.markSyncDirty();
				}
			}
		}
	}
}