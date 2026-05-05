package net.mcreator.sins.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.procedures.CurseEffectsProcedure;
import net.mcreator.sins.procedures.CurseGeneratorProcedure;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@EventBusSubscriber
public class RandomCursesCommand {

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        register(event.getDispatcher());
        CommandmentGraceCommand.register(event.getDispatcher());
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("sins")
            .then(Commands.literal("randomcurses")
                .requires(source -> source.hasPermission(2))
                .executes(RandomCursesCommand::execute)
            )
        );

        dispatcher.register(Commands.literal("sins")
            .then(Commands.literal("reapply")
                .requires(source -> source.hasPermission(2))
                .executes(RandomCursesCommand::reapply)
            )
        );

        dispatcher.register(Commands.literal("sins")
            .then(Commands.literal("clear")
                .requires(source -> source.hasPermission(2))
                .executes(RandomCursesCommand::clearAll)
            )
        );
    }

    private static int execute(CommandContext<CommandSourceStack> context) {
        CommandSourceStack source = context.getSource();

        if (source.getEntity() instanceof ServerPlayer player) {
            CurseGeneratorProcedure.regenerate(player);
            CurseEffectsProcedure.applyAllCurseEffects(player);

            var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);

            StringBuilder msg = new StringBuilder("§6Сгенерировано:\n");

            msg.append("§cПроклятия: ");
            boolean hasCurse = false;
            double[] curses = {vars.Curse1, vars.Curse2, vars.Curse3, vars.Curse4, vars.Curse5};
            for (double c : curses) {
                if (c > 0) {
                    if (hasCurse) msg.append(", ");
                    msg.append(CurseGeneratorProcedure.getCurseName((int) c));
                    hasCurse = true;
                }
            }
            if (!hasCurse) msg.append("Нет");

            msg.append("\n§aБлагословения: ");
            boolean hasBlessing = false;
            double[] blessings = {vars.Blessing1, vars.Blessing2, vars.Blessing3, vars.Blessing4, vars.Blessing5};
            for (double b : blessings) {
                if (b > 0) {
                    if (hasBlessing) msg.append(", ");
                    msg.append(CurseGeneratorProcedure.getBlessingName((int) b));
                    hasBlessing = true;
                }
            }
            if (!hasBlessing) msg.append("Нет");

            msg.append("\n§7Нейтральные: ");
            boolean hasNeutral = false;
            double[] neutrals = {vars.Neutral1, vars.Neutral2};
            for (double n : neutrals) {
                if (n > 0) {
                    if (hasNeutral) msg.append(", ");
                    msg.append(CurseGeneratorProcedure.getNeutralName((int) n));
                    hasNeutral = true;
                }
            }
            if (!hasNeutral) msg.append("Нет");

            source.sendSuccess(() -> Component.literal(msg.toString()), false);
            return 1;
        }

        source.sendFailure(Component.literal("§cТолько для игроков!"));
        return 0;
    }

    private static int reapply(CommandContext<CommandSourceStack> context) {
        CommandSourceStack source = context.getSource();

        if (source.getEntity() instanceof ServerPlayer player) {
            CurseEffectsProcedure.applyAllCurseEffects(player);
            source.sendSuccess(() -> Component.literal("§aЭффекты проклятий применены заново!"), false);
            return 1;
        }

        source.sendFailure(Component.literal("§cТолько для игроков!"));
        return 0;
    }

    private static int clearAll(CommandContext<CommandSourceStack> context) {
        CommandSourceStack source = context.getSource();

        if (source.getEntity() instanceof ServerPlayer player) {
            var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);

            vars.Curse1 = vars.Curse2 = vars.Curse3 = vars.Curse4 = vars.Curse5 = 0;
            vars.Blessing1 = vars.Blessing2 = vars.Blessing3 = vars.Blessing4 = vars.Blessing5 = 0;
            vars.Neutral1 = vars.Neutral2 = 0;
            vars.Commandment = 0;
            vars.Grace = 0;
            vars.Giant = 0;
            vars.CursesGenerated = false;

            vars.markSyncDirty();
            player.setData(SinsModVariables.PLAYER_VARIABLES, vars);

            CurseEffectsProcedure.applyAllCurseEffects(player);

            source.sendSuccess(() -> Component.literal("§cВсе проклятия, благословения, заповеди и милости убраны!"), false);
            return 1;
        }

        source.sendFailure(Component.literal("§cТолько для игроков!"));
        return 0;
    }
}