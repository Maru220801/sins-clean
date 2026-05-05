package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class UpIntelegentProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint >= 1) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.INDMagicPower = entity.getData(SinsModVariables.PLAYER_VARIABLES).INDMagicPower + 1;
				_vars.MagicPower = entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower + 0.5;
				_vars.INDManaRegen = entity.getData(SinsModVariables.PLAYER_VARIABLES).INDManaRegen + 2.5;
				_vars.SkillPoint = entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint - 1;
				_vars.markSyncDirty();
			}
		}
	}
}