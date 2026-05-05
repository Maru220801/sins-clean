package net.mcreator.sins.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.frenzy.SinsFrenzySystem;
import net.mcreator.sins.network.SinsModVariables;

@EventBusSubscriber(modid = SinsMod.MODID)
public class SinsCommands {

	@SubscribeEvent
	public static void onRegisterCommands(RegisterCommandsEvent event) {
		register(event.getDispatcher());
	}

	public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register(
			Commands.literal("sins")
				.requires(src -> src.hasPermission(2))

				.then(Commands.literal("demon")
					.then(Commands.argument("player", EntityArgument.player())
						.then(Commands.argument("value", IntegerArgumentType.integer(0, 1))
							.executes(ctx -> {
								ServerPlayer p = EntityArgument.getPlayer(ctx, "player");
								int v = IntegerArgumentType.getInteger(ctx, "value");
								SinsModVariables.PlayerVariables vars = p.getData(SinsModVariables.PLAYER_VARIABLES);
								vars.Demon = v;
								vars.markSyncDirty();
								ctx.getSource().sendSuccess(() -> Component.literal("Demon set to " + v), false);
								return 1;
							})
						)
					)
				)

				.then(Commands.literal("meditation")
					.then(Commands.argument("player", EntityArgument.player())
						.then(Commands.argument("value", IntegerArgumentType.integer(0))
							.executes(ctx -> {
								ServerPlayer p = EntityArgument.getPlayer(ctx, "player");
								int v = IntegerArgumentType.getInteger(ctx, "value");
								SinsModVariables.PlayerVariables vars = p.getData(SinsModVariables.PLAYER_VARIABLES);
								vars.Meditation = v;
								vars.markSyncDirty();
								ctx.getSource().sendSuccess(() -> Component.literal("Meditation set to " + v), false);
								return 1;
							})
						)
					)
				)

				.then(Commands.literal("cooldown")
					.then(Commands.literal("clear")
						.then(Commands.argument("player", EntityArgument.player())
							.executes(ctx -> {
								ServerPlayer p = EntityArgument.getPlayer(ctx, "player");
								SinsModVariables.PlayerVariables vars = p.getData(SinsModVariables.PLAYER_VARIABLES);
								vars.DmCd = 0;
								vars.markSyncDirty();
								ctx.getSource().sendSuccess(() -> Component.literal("DmCd cleared."), false);
								return 1;
							})
						)
					)
					.then(Commands.literal("set")
						.then(Commands.argument("player", EntityArgument.player())
							.then(Commands.argument("seconds", IntegerArgumentType.integer(0))
								.executes(ctx -> {
									ServerPlayer p = EntityArgument.getPlayer(ctx, "player");
									int sec = IntegerArgumentType.getInteger(ctx, "seconds");
									SinsModVariables.PlayerVariables vars = p.getData(SinsModVariables.PLAYER_VARIABLES);
									vars.DmCd = (long) sec * 20L;
									vars.markSyncDirty();
									ctx.getSource().sendSuccess(() -> Component.literal("DmCd set to: " + sec + "s"), false);
									return 1;
								})
							)
						)
					)
				)

				.then(Commands.literal("mark")
					.then(Commands.literal("stage")
						.then(Commands.argument("player", EntityArgument.player())
							.then(Commands.argument("value", IntegerArgumentType.integer(0, 4))
								.executes(ctx -> {
									ServerPlayer p = EntityArgument.getPlayer(ctx, "player");
									int st = IntegerArgumentType.getInteger(ctx, "value");
									SinsModVariables.PlayerVariables vars = p.getData(SinsModVariables.PLAYER_VARIABLES);
									vars.DmStage = st;
									vars.markSyncDirty();
									ctx.getSource().sendSuccess(() -> Component.literal("DmStage set to: " + st), false);
									return 1;
								})
							)
						)
					)

					.then(Commands.literal("type")
						.then(Commands.literal("set")
							.then(Commands.argument("player", EntityArgument.player())
								.then(Commands.argument("value", IntegerArgumentType.integer(1, 5))
									.executes(ctx -> {
										ServerPlayer p = EntityArgument.getPlayer(ctx, "player");
										int type = IntegerArgumentType.getInteger(ctx, "value");
										SinsModVariables.PlayerVariables vars = p.getData(SinsModVariables.PLAYER_VARIABLES);
										vars.DmVisualType = type;
										vars.markSyncDirty();
										ctx.getSource().sendSuccess(() -> Component.literal("DmVisualType set to: " + type), false);
										return 1;
									})
								)
							)
						)
					)

					.then(Commands.literal("exp")
						.then(Commands.literal("set")
							.then(Commands.argument("player", EntityArgument.player())
								.then(Commands.argument("amount", IntegerArgumentType.integer(0))
									.executes(ctx -> {
										ServerPlayer p = EntityArgument.getPlayer(ctx, "player");
										int amount = IntegerArgumentType.getInteger(ctx, "amount");
										SinsModVariables.PlayerVariables vars = p.getData(SinsModVariables.PLAYER_VARIABLES);
										vars.DmEXP = amount;
										vars.markSyncDirty();
										ctx.getSource().sendSuccess(() -> Component.literal("DmEXP set to: " + amount), false);
										return 1;
									})
								)
							)
						)
						.then(Commands.literal("add")
							.then(Commands.argument("player", EntityArgument.player())
								.then(Commands.argument("amount", IntegerArgumentType.integer(0))
									.executes(ctx -> {
										ServerPlayer p = EntityArgument.getPlayer(ctx, "player");
										int amount = IntegerArgumentType.getInteger(ctx, "amount");
										SinsModVariables.PlayerVariables vars = p.getData(SinsModVariables.PLAYER_VARIABLES);
										vars.DmEXP += amount;
										vars.markSyncDirty();
										ctx.getSource().sendSuccess(() -> Component.literal("DmEXP added: " + amount), false);
										return 1;
									})
								)
							)
						)
					)
				)

				.then(Commands.literal("frenzy")
					.then(Commands.literal("start")
						.then(Commands.argument("player", EntityArgument.player())
							.executes(ctx -> {
								ServerPlayer p = EntityArgument.getPlayer(ctx, "player");
								SinsFrenzySystem.forceStartFrenzy(p);
								ctx.getSource().sendSuccess(() -> Component.literal("Frenzy forced."), false);
								return 1;
							})
						)
					)
				)
		);
	}
}