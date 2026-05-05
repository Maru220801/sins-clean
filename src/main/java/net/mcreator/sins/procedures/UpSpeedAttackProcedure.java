package net.mcreator.sins.procedures;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class UpSpeedAttackProcedure {
    public static void execute(Entity entity) {
        if (entity == null) return;
        
        SinsModVariables.PlayerVariables vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
        
        if (vars.SkillPoint < 1) return;
        
        int maxLevel = (vars.Giant == 1) ? 50 : 100;
        
        if (vars.INDSpeedAttack >= maxLevel) return;
        
        vars.INDSpeedAttack += 1;
        vars.SpeedAttack += 0.05;
        vars.SkillPoint -= 1;
        vars.markSyncDirty();
        
        if (entity instanceof LivingEntity living && living.getAttributes().hasAttribute(Attributes.ATTACK_SPEED)) {
            living.getAttribute(Attributes.ATTACK_SPEED).setBaseValue(4 + vars.SpeedAttack);
        }
    }
}