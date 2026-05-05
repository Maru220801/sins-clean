package net.mcreator.sins.command;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;

import net.mcreator.sins.party.PartyUtils;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class SinsPartyCommand {
	public static LiteralArgumentBuilder<CommandSourceStack> register() {
		return Commands.literal("sinsparty")
			.then(Commands.literal("create")
				.executes(ctx -> {
					if (ctx.getSource().getEntity() instanceof ServerPlayer player) {
						return PartyUtils.createParty(player) != null ? 1 : 0;
					}
					return 0;
				}))
			.then(Commands.literal("invite")
				.then(Commands.argument("player", StringArgumentType.word())
					.executes(ctx -> {
						if (!(ctx.getSource().getEntity() instanceof ServerPlayer player))
							return 0;

						String name = StringArgumentType.getString(ctx, "player");
						ServerPlayer target = ctx.getSource().getServer().getPlayerList().getPlayerByName(name);
						if (target == null) {
							player.sendSystemMessage(Component.literal("Player not found."));
							return 0;
						}

						return PartyUtils.invite(player, target) ? 1 : 0;
					})))
			.then(Commands.literal("accept")
				.executes(ctx -> {
					if (ctx.getSource().getEntity() instanceof ServerPlayer player) {
						return PartyUtils.acceptInvite(player) ? 1 : 0;
					}
					return 0;
				}))
			.then(Commands.literal("decline")
				.executes(ctx -> {
					if (ctx.getSource().getEntity() instanceof ServerPlayer player) {
						return PartyUtils.declineInvite(player) ? 1 : 0;
					}
					return 0;
				}))
			.then(Commands.literal("leave")
				.executes(ctx -> {
					if (ctx.getSource().getEntity() instanceof ServerPlayer player) {
						return PartyUtils.leaveParty(player) ? 1 : 0;
					}
					return 0;
				}))
			.then(Commands.literal("disband")
				.executes(ctx -> {
					if (ctx.getSource().getEntity() instanceof ServerPlayer player) {
						return PartyUtils.disbandParty(player) ? 1 : 0;
					}
					return 0;
				}))
			.then(Commands.literal("kick")
				.then(Commands.argument("player", StringArgumentType.word())
					.executes(ctx -> {
						if (!(ctx.getSource().getEntity() instanceof ServerPlayer player))
							return 0;

						String name = StringArgumentType.getString(ctx, "player");
						ServerPlayer target = ctx.getSource().getServer().getPlayerList().getPlayerByName(name);
						if (target == null) {
							player.sendSystemMessage(Component.literal("Player not found."));
							return 0;
						}

						return PartyUtils.kick(player, target) ? 1 : 0;
					})));
	}
}