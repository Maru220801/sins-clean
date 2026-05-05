package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class MagicPowerProcedure {
    public static void execute(Entity entity) {
        if (entity == null) return;
        
        SinsModVariables.PlayerVariables vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
        
        if (vars.SkillPoint < 1) return;
        
        // Одинаковый лимит для всех
        int maxLevel = 100;
        
        if (vars.INDMagicPower >= maxLevel) return;
        
        vars.INDMagicPower += 1;
        vars.MagicPower += 1;
        vars.SkillPoint -= 1;
        vars.markSyncDirty();
    }
}