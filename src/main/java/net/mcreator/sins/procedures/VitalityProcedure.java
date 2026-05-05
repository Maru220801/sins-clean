package net.mcreator.sins.procedures;

import virtuoel.pehkui.api.ScaleTypes;
import virtuoel.pehkui.api.ScaleOperations;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class VitalityProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint >= 1) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Giant == 0) {
				if (entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint >= 1) {
					if (1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans <= 3) {
						{
							SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
							_vars.INDresist = entity.getData(SinsModVariables.PLAYER_VARIABLES).INDresist + 1;
							_vars.Resistans = entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans + 0.004;
							_vars.markSyncDirty();
						}
						ScaleTypes.DEFENSE.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.DEFENSE.getScaleData(entity).getTargetScale(), (1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans)));
					}
				}
				if (entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint >= 1) {
					if ((entity instanceof LivingEntity _livingEntity1 && _livingEntity1.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity1.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0) + 2.048 <= 1024) {
						{
							SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
							_vars.Health = entity.getData(SinsModVariables.PLAYER_VARIABLES).Health + 2.048;
							_vars.markSyncDirty();
						}
						if (entity instanceof LivingEntity _livingEntity2 && _livingEntity2.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
							_livingEntity2.getAttribute(Attributes.MAX_HEALTH).setBaseValue((20 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Health));
					}
				}
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.SkillPoint = entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint - 1;
					_vars.markSyncDirty();
				}
			}
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Giant == 1) {
				if (entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint >= 1) {
					if ((entity instanceof LivingEntity _livingEntity3 && _livingEntity3.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity3.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0) + 2.56 <= 1024) {
						{
							SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
							_vars.INDHealth = entity.getData(SinsModVariables.PLAYER_VARIABLES).INDHealth + 1;
							_vars.Health = entity.getData(SinsModVariables.PLAYER_VARIABLES).Health + 2.56;
							_vars.markSyncDirty();
						}
						if (entity instanceof LivingEntity _livingEntity4 && _livingEntity4.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
							_livingEntity4.getAttribute(Attributes.MAX_HEALTH).setBaseValue((20 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Health));
					}
				}
				if (entity.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint >= 1) {
					if (1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans + 0.0075 <= 4) {
						{
							SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
							_vars.INDresist = entity.getData(SinsModVariables.PLAYER_VARIABLES).INDresist + 1;
							_vars.markSyncDirty();
						}
						ScaleTypes.DEFENSE.getScaleData(entity).setTargetScale((float) ScaleOperations.SET.applyAsDouble(ScaleTypes.DEFENSE.getScaleData(entity).getTargetScale(), (1 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans)));
						{
							SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
							_vars.Resistans = entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans + 0.0075;
							_vars.markSyncDirty();
						}
					}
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