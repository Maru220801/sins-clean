package net.mcreator.sins.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.procedures.CurseEffectsProcedure;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class CommandmentGraceCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("sins")
            .then(Commands.literal("commandment")
                .requires(source -> source.hasPermission(2))
                .then(Commands.argument("id", IntegerArgumentType.integer(0, 10))
                    .executes(ctx -> {
                        int id = IntegerArgumentType.getInteger(ctx, "id");
                        return setCommandment(ctx.getSource(), id);
                    })
                )
            )
        );

        dispatcher.register(Commands.literal("sins")
            .then(Commands.literal("grace")
                .requires(source -> source.hasPermission(2))
                .then(Commands.argument("id", IntegerArgumentType.integer(0, 4))
                    .executes(ctx -> {
                        int id = IntegerArgumentType.getInteger(ctx, "id");
                        return setGrace(ctx.getSource(), id);
                    })
                )
            )
        );
    }

    private static int setCommandment(CommandSourceStack source, int id) {
        if (source.getEntity() instanceof ServerPlayer player) {
            var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
            vars.Commandment = id;
            vars.markSyncDirty();
            player.setData(SinsModVariables.PLAYER_VARIABLES, vars);

            CurseEffectsProcedure.applyAllCurseEffects(player);

            if (id == 0) {
                source.sendSuccess(() -> Component.literal("§cЗаповедь убрана"), false);
            } else {
                String name = getCommandmentName(id);
                source.sendSuccess(() -> Component.literal("§4Получена заповедь: " + name + " §7(+175% к статам)"), false);
            }
            return 1;
        }
        source.sendFailure(Component.literal("§cТолько для игроков!"));
        return 0;
    }

    private static int setGrace(CommandSourceStack source, int id) {
        if (source.getEntity() instanceof ServerPlayer player) {
            var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
            vars.Grace = id;
            vars.markSyncDirty();
            player.setData(SinsModVariables.PLAYER_VARIABLES, vars);

            CurseEffectsProcedure.applyAllCurseEffects(player);

            if (id == 0) {
                source.sendSuccess(() -> Component.literal("§eМилость убрана"), false);
            } else {
                String name = getGraceName(id);
                source.sendSuccess(() -> Component.literal("§6Получена милость: " + name + " §7(+200% к статам)"), false);
            }
            return 1;
        }
        source.sendFailure(Component.literal("§cТолько для игроков!"));
        return 0;
    }

    private static String getCommandmentName(int id) {
        return switch (id) {
            case 1 -> "Благочестие";
            case 2 -> "Любовь";
            case 3 -> "Вера";
            case 4 -> "Правда";
            case 5 -> "Миролюбие";
            case 6 -> "Бескорыстие";
            case 7 -> "Умеренность";
            case 8 -> "Целомудрие";
            case 9 -> "Терпение";
            case 10 -> "Покой";
            default -> "Неизвестно";
        };
    }

    private static String getGraceName(int id) {
        return switch (id) {
            case 1 -> "Торнадо";
            case 2 -> "Океан";
            case 3 -> "Вспышка";
            case 4 -> "Солнечный Свет";
            default -> "Неизвестно";
        };
    }
}