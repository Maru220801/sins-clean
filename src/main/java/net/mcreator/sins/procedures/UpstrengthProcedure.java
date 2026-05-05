package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class UpstrengthProcedure {
    public static void execute(Entity entity) {
        if (entity == null) return;
        
        SinsModVariables.PlayerVariables vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
        
        if (vars.SkillPoint < 1) return;
        
        // Giant получает больше силы
        int maxLevel = (vars.Giant == 1) ? 150 : 100;
        
        if (vars.INDStrenge >= maxLevel) return;
        
        vars.INDStrenge += 1;
        vars.Strength += 1;
        vars.SkillPoint -= 1;
        vars.markSyncDirty();
    }
}