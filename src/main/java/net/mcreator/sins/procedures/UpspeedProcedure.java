package net.mcreator.sins.procedures;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class UpspeedProcedure {
    public static void execute(Entity entity) {
        if (entity == null) return;
        
        SinsModVariables.PlayerVariables vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
        
        if (vars.SkillPoint < 1) return;
        
        int maxLevel = (vars.Giant == 1) ? 10 : 30;
        
        if (vars.IndSpeed >= maxLevel) return;
        
        vars.IndSpeed += 1;
        vars.Speed += 0.01;
        vars.SkillPoint -= 1;
        vars.markSyncDirty();
        
        if (entity instanceof LivingEntity living && living.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED)) {
            living.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.1 + vars.Speed);
        }
    }
}