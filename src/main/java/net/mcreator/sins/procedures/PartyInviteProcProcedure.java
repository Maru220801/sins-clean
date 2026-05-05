package net.mcreator.sins.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.CommandSourceStack;

import net.mcreator.sins.network.SinsModVariables;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.context.CommandContext;

public class PartyInviteProcProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).In_party == true) {
			if ((commandParameterEntity(arguments, "playername")).getData(SinsModVariables.PLAYER_VARIABLES).In_party == false) {
				if ((commandParameterEntity(arguments, "playername")).getData(SinsModVariables.PLAYER_VARIABLES).has_invite == false) {
					{
						SinsModVariables.PlayerVariables _vars = (commandParameterEntity(arguments, "playername")).getData(SinsModVariables.PLAYER_VARIABLES);
						_vars.has_invite = true;
						_vars.markSyncDirty();
					}
					(commandParameterEntity(arguments, "playername")).getPersistentData().putString("waitingparty", entity.getData(SinsModVariables.PLAYER_VARIABLES).PartyName);
					if (entity instanceof Player _player && !_player.level().isClientSide())
						_player.displayClientMessage(Component.literal("Player has been invited"), false);
					if ((commandParameterEntity(arguments, "playername")) instanceof Player _player && !_player.level().isClientSide())
						_player.displayClientMessage(Component.literal(("Have you been invited to a party "
								+ (entity instanceof LivingEntity _teamEnt && _teamEnt.level().getScoreboard().getPlayersTeam(_teamEnt instanceof Player _pl ? _pl.getGameProfile().getName() : _teamEnt.getStringUUID()) != null
										? _teamEnt.level().getScoreboard().getPlayersTeam(_teamEnt instanceof Player _pl ? _pl.getGameProfile().getName() : _teamEnt.getStringUUID()).getName()
										: ""))),
								false);
				} else {
					if ((commandParameterEntity(arguments, "playername")) instanceof Player _player && !_player.level().isClientSide())
						_player.displayClientMessage(Component.literal("Player has been invited another party"), false);
				}
			} else {
				if ((commandParameterEntity(arguments, "playername")) instanceof Player _player && !_player.level().isClientSide())
					_player.displayClientMessage(Component.literal("Player join another party"), false);
			}
		} else {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("You don't have a party"), false);
		}
	}

	private static Entity commandParameterEntity(CommandContext<CommandSourceStack> arguments, String parameter) {
		try {
			return EntityArgument.getEntity(arguments, parameter);
		} catch (CommandSyntaxException e) {
			e.printStackTrace();
			return null;
		}
	}
}