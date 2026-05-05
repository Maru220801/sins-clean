package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.commands.arguments.MessageArgument;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.CommandSourceStack;

import net.mcreator.sins.network.SinsModVariables;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.context.CommandContext;

public class ComMagicSetProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments) {
		{
			SinsModVariables.PlayerVariables _vars = (commandParameterEntity(arguments, "name")).getData(SinsModVariables.PLAYER_VARIABLES);
			_vars.MagicType = commandParameterMessage(arguments, "SetMagic");
			_vars.markSyncDirty();
		}
	}

	private static String commandParameterMessage(CommandContext<CommandSourceStack> arguments, String parameter) {
		try {
			return MessageArgument.getMessage(arguments, parameter).getString();
		} catch (CommandSyntaxException e) {
			e.printStackTrace();
			return "";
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