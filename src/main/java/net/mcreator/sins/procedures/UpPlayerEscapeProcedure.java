package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import net.mcreator.sins.network.SinsModVariables;

public class UpPlayerEscapeProcedure {
    public static void execute(Entity entity) {
        if (entity == null) return;
        if (!(entity instanceof ServerPlayer sp)) return;
        
        SinsModVariables.PlayerVariables vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
        
        int cost = 5;
        double maxEscape = 10.0;  // Максимум 10%
        double increment = 0.5;   // +0.5% за прокачку
        
        if (vars.SkillPoint < cost) {
            sp.displayClientMessage(Component.literal("§cNot enough Skill Points! Need " + cost), true);
            return;
        }
        
        if (vars.INDplayerescape >= maxEscape) {
            sp.displayClientMessage(Component.literal("§cEvasion is maxed out! (10%)"), true);
            return;
        }
        
        vars.INDplayerescape += increment;
        vars.SkillPoint -= cost;
        vars.markSyncDirty();
        
        String escapePercent = String.format("%.1f", vars.INDplayerescape);
        sp.displayClientMessage(
                Component.literal("§aEvasion upgraded! §7(-" + cost + " SP) §aChance: " + escapePercent + "%"),
                false
        );
    }
}