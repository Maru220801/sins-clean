package net.mcreator.sins.procedures;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class DexterityProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint >= 1) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Giant == 0) {
				if (0.1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed <= 0.4) {
					{
						SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
						_vars.IndSpeed = entity.getData(SinsModVariables.PLAYER_VARIABLES).IndSpeed + 1;
						_vars.Speed = entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed + 0.002;
						_vars.markSyncDirty();
					}
					if (entity instanceof LivingEntity _livingEntity0 && _livingEntity0.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
						_livingEntity0.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue((0.1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed));
				}
				if (4 + entity.getData(SinsModVariables.PLAYER_VARIABLES).SpeedAttack <= 10) {
					{
						SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
						_vars.INDSpeedAttack = entity.getData(SinsModVariables.PLAYER_VARIABLES).INDSpeedAttack + 1;
						_vars.SpeedAttack = entity.getData(SinsModVariables.PLAYER_VARIABLES).SpeedAttack + 0.04;
						_vars.markSyncDirty();
					}
					if (entity instanceof LivingEntity _livingEntity1 && _livingEntity1.getAttributes().hasAttribute(Attributes.ATTACK_SPEED))
						_livingEntity1.getAttribute(Attributes.ATTACK_SPEED).setBaseValue((4 + entity.getData(SinsModVariables.PLAYER_VARIABLES).SpeedAttack));
				}
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.SkillPoint = entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint - 1;
					_vars.markSyncDirty();
				}
			}
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Giant == 1) {
				if (0.1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed <= 0.2) {
					{
						SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
						_vars.IndSpeed = entity.getData(SinsModVariables.PLAYER_VARIABLES).IndSpeed + 1;
						_vars.Speed = entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed + 0.0008;
						_vars.markSyncDirty();
					}
					if (entity instanceof LivingEntity _livingEntity2 && _livingEntity2.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
						_livingEntity2.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue((0.1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed));
				}
				if (4 + entity.getData(SinsModVariables.PLAYER_VARIABLES).SpeedAttack <= 6.5) {
					{
						SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
						_vars.INDSpeedAttack = entity.getData(SinsModVariables.PLAYER_VARIABLES).INDSpeedAttack + 1;
						_vars.SpeedAttack = entity.getData(SinsModVariables.PLAYER_VARIABLES).SpeedAttack + 0.02;
						_vars.markSyncDirty();
					}
					if (entity instanceof LivingEntity _livingEntity3 && _livingEntity3.getAttributes().hasAttribute(Attributes.ATTACK_SPEED))
						_livingEntity3.getAttribute(Attributes.ATTACK_SPEED).setBaseValue((4 + entity.getData(SinsModVariables.PLAYER_VARIABLES).SpeedAttack));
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