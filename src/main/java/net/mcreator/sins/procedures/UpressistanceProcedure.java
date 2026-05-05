package net.mcreator.sins.procedures;

import virtuoel.pehkui.api.ScaleTypes;
import virtuoel.pehkui.api.ScaleOperations;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class UpressistanceProcedure {
    public static void execute(Entity entity) {
        if (entity == null) return;
        
        SinsModVariables.PlayerVariables vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
        
        if (vars.SkillPoint < 1) return;
        
        // Giant получает больше защиты
        int maxLevel = (vars.Giant == 1) ? 120 : 80;
        
        if (vars.INDresist >= maxLevel) return;
        
        vars.INDresist += 1;
        vars.Resistans += 0.025;
        vars.SkillPoint -= 1;
        vars.markSyncDirty();
        
        ScaleTypes.DEFENSE.getScaleData(entity).setTargetScale(
            (float) ScaleOperations.SET.applyAsDouble(
                ScaleTypes.DEFENSE.getScaleData(entity).getTargetScale(), 
                1 + vars.Resistans
            )
        );
    }
}