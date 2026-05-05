package net.mcreator.sins.procedures;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

public class UpStrengeAttackProcedure {
    public static void execute(Entity entity) {
        if (entity == null) return;
        
        SinsModVariables.PlayerVariables vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
        
        if (vars.SkillPoint < 1) return;
        
        // Giant получает бонус к урону, но меньше уровней? Или наоборот больше?
        // Пока оставляем одинаково для всех: 100 уровней
        int maxLevel = (vars.Giant == 1) ? 150 : 100;  // Giant может больше урона
        
        if (vars.INDStrengeAttack >= maxLevel) return;
        
        vars.INDStrengeAttack += 1;
        vars.StrengthAttack += 0.25;
        vars.SkillPoint -= 1;
        vars.markSyncDirty();
        
        if (entity instanceof LivingEntity living && living.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE)) {
            living.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(1 + vars.StrengthAttack);
        }
    }
}