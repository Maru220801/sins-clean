package net.mcreator.sins.procedures;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class UpHealthProcedure {
    public static void execute(Entity entity) {
        if (entity == null) return;
        
        SinsModVariables.PlayerVariables vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
        
        if (vars.SkillPoint < 1) return;
        
        // Giant получает больше HP
        int maxLevel = (vars.Giant == 1) ? 750 : 500;
        int currentLevel = (int) (vars.Health / 2);
        
        if (currentLevel >= maxLevel) return;
        
        vars.Health += 2;
        vars.SkillPoint -= 1;
        vars.markSyncDirty();
        
        if (entity instanceof LivingEntity living && living.getAttributes().hasAttribute(Attributes.MAX_HEALTH)) {
            living.getAttribute(Attributes.MAX_HEALTH).setBaseValue(20 + vars.Health);
        }
    }
}