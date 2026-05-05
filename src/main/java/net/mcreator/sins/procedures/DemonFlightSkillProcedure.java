package net.mcreator.sins.procedures;

import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;

public class DemonFlightSkillProcedure {

    /**
     * Вызывается при прокачке скилла разблокировки полёта для демона.
     * Например: onUse или onUpgrade скилла "demon_flight_unlock"
     */
    public static void unlock(LevelAccessor world, Entity entity) {
        if (world == null || entity == null) return;
        if (world.isClientSide()) return;
        if (!(entity instanceof Player player)) return;

        var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);

        if (vars.Demon < 1) {
            player.displayClientMessage(
                Component.literal("§cТолько демоны могут разблокировать этот полёт."), true
            );
            return;
        }

        if (vars.DemonUnlockFly >= 1) {
            player.displayClientMessage(
                Component.literal("§eПолёт уже разблокирован."), true
            );
            return;
        }

        vars.DemonUnlockFly = 1;
        vars.markSyncDirty();

        player.displayClientMessage(
            Component.literal("§5✦ Полёт демона разблокирован!"), true
        );
    }

    /**
     * Блокировка полёта (при потере расы или наказании)
     */
    public static void lock(LevelAccessor world, Entity entity) {
        if (world == null || entity == null) return;
        if (world.isClientSide()) return;
        if (!(entity instanceof Player player)) return;

        var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
        vars.DemonUnlockFly = 0;
        vars.markSyncDirty();

        player.displayClientMessage(
            Component.literal("§cПолёт демона заблокирован."), true
        );
    }

    /**
     * Проверка — может ли демон летать
     */
    public static boolean canFly(Entity entity) {
        if (entity == null) return false;
        var vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
        return vars.Demon >= 1 && vars.DemonUnlockFly >= 1;
    }
}