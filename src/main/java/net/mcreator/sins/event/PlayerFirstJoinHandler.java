package net.mcreator.sins.event;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.procedures.CurseEffectsProcedure;
import net.mcreator.sins.procedures.CurseGeneratorProcedure;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

@EventBusSubscriber
public class PlayerFirstJoinHandler {

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);

            // Генерируем проклятия только один раз
            if (!vars.CursesGenerated) {
                CurseGeneratorProcedure.generate(player);
                CurseEffectsProcedure.applyAllCurseEffects(player);
            }

            // Восстанавливаем все атрибуты из сохранённых переменных
            applyAllAttributes(player, vars);
        }
    }

    @SubscribeEvent
    public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
            CurseEffectsProcedure.applyAllCurseEffects(player);
            applyAllAttributes(player, vars);
        }
    }

    @SubscribeEvent
    public static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
            CurseEffectsProcedure.applyAllCurseEffects(player);
            applyAllAttributes(player, vars);
        }
    }

    private static void applyAllAttributes(ServerPlayer player, SinsModVariables.PlayerVariables vars) {
        // MAX HEALTH
        if (player.getAttributes().hasAttribute(Attributes.MAX_HEALTH)) {
            player.getAttribute(Attributes.MAX_HEALTH).setBaseValue(20 + vars.Health);
        }

        // MOVEMENT SPEED
        if (player.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED)) {
            player.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.1 + vars.Speed);
        }

        // ATTACK DAMAGE (Strength)
        if (player.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE)) {
            player.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(1.0 + vars.Strength);
        }

        // ATTACK SPEED
        if (player.getAttributes().hasAttribute(Attributes.ATTACK_SPEED)) {
            double newSpeed = 4.0 * (1 + vars.INDSpeedAttack * 0.02);
            player.getAttribute(Attributes.ATTACK_SPEED).setBaseValue(newSpeed);
        }

        // Восстанавливаем доступные дэши
        if (vars.AvailableDashes < vars.INDDash) {
            vars.AvailableDashes = vars.INDDash;
        }
        if (vars.AvailableDashes < 1) {
            vars.AvailableDashes = 1;
        }

        // Восстанавливаем двойной прыжок
        if (vars.INDDoubleJump > 0) {
            vars.DoubleJumpAvailable = 1;
        }

        vars.markSyncDirty();
        player.setData(SinsModVariables.PLAYER_VARIABLES, vars);
    }
}