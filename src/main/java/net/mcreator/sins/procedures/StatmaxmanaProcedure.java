package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class StatmaxmanaProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint >= 1) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.max_mana = entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + 25;
				_vars.SkillPoint = entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint - 1;
				_vars.markSyncDirty();
			}
		}
	}
}