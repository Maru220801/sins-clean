package net.mcreator.sins.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.fairyforest.FairyForestManager;
import net.mcreator.sins.fairyforest.FairyForestSavedData;

@EventBusSubscriber(modid = SinsMod.MODID)
public class FairyForestCommands {

	@SubscribeEvent
	public static void onRegisterCommands(RegisterCommandsEvent event) {
		register(event.getDispatcher());
	}

	public static void register(CommandDispatcher<CommandSourceStack> d) {
		d.register(Commands.literal("sinsforest")
			.requires(s -> s.hasPermission(2))

			.then(Commands.literal("center")
				.then(Commands.argument("x", IntegerArgumentType.integer())
				.then(Commands.argument("y", IntegerArgumentType.integer())
				.then(Commands.argument("z", IntegerArgumentType.integer())
				.then(Commands.argument("radius", IntegerArgumentType.integer(64))
					.executes(ctx -> {
						if (!(ctx.getSource().getLevel() instanceof ServerLevel level)) return 0;

						int x = IntegerArgumentType.getInteger(ctx, "x");
						int y = IntegerArgumentType.getInteger(ctx, "y");
						int z = IntegerArgumentType.getInteger(ctx, "z");
						int radius = IntegerArgumentType.getInteger(ctx, "radius");

						FairyForestManager.setCenter(level, x, y, z, radius);
						ctx.getSource().sendSuccess(() -> Component.literal(
							"Fairy Forest center set to " + x + " " + y + " " + z + ", radius=" + radius
						), false);
						return 1;
					}))))))

			.then(Commands.literal("wheel")
				.executes(ctx -> {
					if (!(ctx.getSource().getEntity() instanceof ServerPlayer player)) return 0;
					if (!(player.level() instanceof ServerLevel level)) return 0;

					FairyForestManager.openWheel(player, level);
					return 1;
				})
			)

			.then(Commands.literal("king")
				.then(Commands.literal("set")
					.then(Commands.argument("player", EntityArgument.player())
						.executes(ctx -> {
							if (!(ctx.getSource().getLevel() instanceof ServerLevel level)) return 0;

							ServerPlayer player = EntityArgument.getPlayer(ctx, "player");
							FairyForestManager.setFairyKing(level, player);

							ctx.getSource().sendSuccess(() -> Component.literal(
								"Fairy King set to " + player.getName().getString()
							), false);
							return 1;
						})
					)
				)
				.then(Commands.literal("clear")
					.executes(ctx -> {
						if (!(ctx.getSource().getLevel() instanceof ServerLevel level)) return 0;

						FairyForestManager.clearFairyKing(level);
						ctx.getSource().sendSuccess(() -> Component.literal("Fairy King cleared"), false);
						return 1;
					})
				)
			)

			.then(Commands.literal("bp")
				.then(Commands.literal("set")
					.then(Commands.argument("amount", DoubleArgumentType.doubleArg(0.0))
						.executes(ctx -> {
							if (!(ctx.getSource().getLevel() instanceof ServerLevel level)) return 0;

							double amount = DoubleArgumentType.getDouble(ctx, "amount");
							FairyForestManager.setCachedKingBP(level, amount);

							ctx.getSource().sendSuccess(() -> Component.literal(
								"Fairy Forest cached BP set to " + amount
							), false);
							return 1;
						})
					)
				)
			)

			.then(Commands.literal("fountain")
				.then(Commands.literal("drain")
					.then(Commands.argument("amount", DoubleArgumentType.doubleArg(0.0))
						.executes(ctx -> {
							if (!(ctx.getSource().getLevel() instanceof ServerLevel level)) return 0;
							double amount = DoubleArgumentType.getDouble(ctx, "amount");
							FairyForestManager.damageFountain(level, amount);
							ctx.getSource().sendSuccess(() -> Component.literal("Fountain -" + amount), false);
							return 1;
						})
					)
				)
				.then(Commands.literal("refill")
					.then(Commands.argument("amount", DoubleArgumentType.doubleArg(0.0))
						.executes(ctx -> {
							if (!(ctx.getSource().getLevel() instanceof ServerLevel level)) return 0;
							double amount = DoubleArgumentType.getDouble(ctx, "amount");
							FairyForestManager.refillFountain(level, amount);
							ctx.getSource().sendSuccess(() -> Component.literal("Fountain +" + amount), false);
							return 1;
						})
					)
				)
			)

			.then(Commands.literal("blood")
				.then(Commands.literal("add")
					.then(Commands.argument("amount", DoubleArgumentType.doubleArg(0.0))
						.executes(ctx -> {
							if (!(ctx.getSource().getLevel() instanceof ServerLevel level)) return 0;
							double amount = DoubleArgumentType.getDouble(ctx, "amount");
							FairyForestManager.addBloodNourishment(level, amount);
							ctx.getSource().sendSuccess(() -> Component.literal("Blood nourishment +" + amount), false);
							return 1;
						})
					)
				)
			)

			.then(Commands.literal("core")
				.then(Commands.literal("damage")
					.then(Commands.argument("amount", DoubleArgumentType.doubleArg(0.0))
						.executes(ctx -> {
							if (!(ctx.getSource().getLevel() instanceof ServerLevel level)) return 0;

							double amount = DoubleArgumentType.getDouble(ctx, "amount");
							FairyForestManager.damageTreeCore(level, amount);

							ctx.getSource().sendSuccess(() -> Component.literal(
								"Tree core damaged by " + amount
							), false);
							return 1;
						})
					)
				)
			)

			.then(Commands.literal("corruption")
				.then(Commands.literal("add")
					.then(Commands.argument("amount", DoubleArgumentType.doubleArg(0.0))
						.executes(ctx -> {
							if (!(ctx.getSource().getLevel() instanceof ServerLevel level)) return 0;

							double amount = DoubleArgumentType.getDouble(ctx, "amount");
							FairyForestManager.addCorruption(level, amount);

							ctx.getSource().sendSuccess(() -> Component.literal(
								"Corruption +" + amount
							), false);
							return 1;
						})
					)
				)
				.then(Commands.literal("reduce")
					.then(Commands.argument("amount", DoubleArgumentType.doubleArg(0.0))
						.executes(ctx -> {
							if (!(ctx.getSource().getLevel() instanceof ServerLevel level)) return 0;

							double amount = DoubleArgumentType.getDouble(ctx, "amount");
							FairyForestManager.reduceCorruption(level, amount);

							ctx.getSource().sendSuccess(() -> Component.literal(
								"Corruption -" + amount
							), false);
							return 1;
						})
					)
				)
			)

			.then(Commands.literal("pulse")
				.then(Commands.argument("times", IntegerArgumentType.integer(1, 1000))
					.executes(ctx -> {
						if (!(ctx.getSource().getLevel() instanceof ServerLevel level)) return 0;

						int times = IntegerArgumentType.getInteger(ctx, "times");
						FairyForestManager.debugPulse(level, times);

						ctx.getSource().sendSuccess(() -> Component.literal(
							"Forest pulse x" + times
						), false);
						return 1;
					})
				)
			)

			.then(Commands.literal("debug")
				.executes(ctx -> {
					if (!(ctx.getSource().getLevel() instanceof ServerLevel level)) return 0;

					FairyForestSavedData data = FairyForestSavedData.get(level);

					ctx.getSource().sendSuccess(() -> Component.literal(
						"Planted=" + data.forestPlanted +
						" Source=" + FairyForestManager.getSourceState(data) +
						" King=" + data.fairyKingName +
						" Online=" + data.kingOnline +
						" BP=" + (int) data.cachedKingBP +
						" Fountain=" + (int) data.fountainFluidCurrent + "/" + (int) data.fountainFluidMax +
						" Blood=" + (int) data.bloodNourishment +
						" Forest=" + (int) data.forestLevelCurrent + "/" + (int) data.forestLevelTarget +
						" Tree=" + (int) data.treeLevelCurrent + "/" + (int) data.treeLevelTarget +
						" FTier=" + data.forestTierCurrent +
						" TTier=" + data.treeTierCurrent +
						" Core=" + (int) data.treeCoreHealth + "/" + (int) data.treeCoreMaxHealth +
						" Access=" + FairyForestManager.getAccessModeName(data.accessMode) +
						" SanctuarySealed=" + data.sanctuarySealed +
						" CentralPaused=" + data.centralGrowthPaused +
						" ForestPaused=" + data.forestGrowthPaused +
						" Corruption=" + (int) data.corruption +
						" Vitality=" + (int) data.vitality +
						" Queue=" + data.regrowQueue.size() +
						" OuterTasks=" + data.growingOuterTrees.size() +
						" Destroyed=" + data.treeDestroyed +
						" Center=" + data.centerX + "," + data.centerY + "," + data.centerZ +
						" Radius=" + data.radiusBlocks
					), false);

					return 1;
				})
			)
		);
	}
}