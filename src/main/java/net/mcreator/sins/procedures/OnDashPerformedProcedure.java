package net.mcreator.sins.procedures;

import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class OnDashPerformedProcedure {
    public static void execute(Entity entity) {
        if (!(entity instanceof LivingEntity living)) return;

        var vars = living.getData(SinsModVariables.PLAYER_VARIABLES);
        int style = (int) vars.DashStyle;

        // Phase: только 3 тика i-frames (было 6)
        living.getPersistentData().putInt("sins_dash_ticks", 3);

        // Impact: удар при столкновении
        if (style == 2 && vars.INDImpact >= 1) {
            living.getPersistentData().putInt("sins_impact_ticks", 6);
            living.getPersistentData().putBoolean("sins_impact_hit", false);
        }

        // Blitz: +50% attack speed на 2 сек
        if (style == 3 && vars.INDBlitz >= 1) {
            living.getPersistentData().putInt("sins_blitz_ticks", 30);
        }
    }
}