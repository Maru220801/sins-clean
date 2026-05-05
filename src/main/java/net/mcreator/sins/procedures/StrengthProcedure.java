package net.mcreator.sins.procedures;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class StrengthProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint >= 1) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Giant == 0) {
				if (entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint >= 1) {
					{
						SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
						_vars.INDStrenge = entity.getData(SinsModVariables.PLAYER_VARIABLES).INDStrenge + 1;
						_vars.Strength = entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength + 1;
						_vars.markSyncDirty();
					}
					if (1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).StrengthAttack <= 25) {
						{
							SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
							_vars.INDStrengeAttack = entity.getData(SinsModVariables.PLAYER_VARIABLES).INDStrengeAttack + 1;
							_vars.StrengthAttack = entity.getData(SinsModVariables.PLAYER_VARIABLES).StrengthAttack + 0.096;
							_vars.markSyncDirty();
						}
						if (entity instanceof LivingEntity _livingEntity0 && _livingEntity0.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
							_livingEntity0.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue((1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).StrengthAttack));
					}
					{
						SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
						_vars.SkillPoint = entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint - 1;
						_vars.markSyncDirty();
					}
				}
			}
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Giant == 1) {
				if (entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint >= 1) {
					{
						SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
						_vars.INDStrenge = entity.getData(SinsModVariables.PLAYER_VARIABLES).INDStrenge + 1;
						_vars.Strength = entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength + 0.2;
						_vars.markSyncDirty();
					}
					if (1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).StrengthAttack <= 35) {
						{
							SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
							_vars.INDStrengeAttack = entity.getData(SinsModVariables.PLAYER_VARIABLES).INDStrengeAttack + 1;
							_vars.StrengthAttack = entity.getData(SinsModVariables.PLAYER_VARIABLES).StrengthAttack + 0.136;
							_vars.markSyncDirty();
						}
						if (entity instanceof LivingEntity _livingEntity1 && _livingEntity1.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE))
							_livingEntity1.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue((1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).StrengthAttack));
					}
					{
						SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
						_vars.SkillPoint = entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint - 1;
						_vars.markSyncDirty();
					}
				}
			}
		}
	}
}