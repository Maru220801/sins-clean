package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.CommandSourceStack;

import net.mcreator.sins.network.SinsModVariables;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.DoubleArgumentType;

public class ComSkillPointProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments) {
		{
			SinsModVariables.PlayerVariables _vars = (commandParameterEntity(arguments, "name")).getData(SinsModVariables.PLAYER_VARIABLES);
			_vars.SkillPoint = DoubleArgumentType.getDouble(arguments, "SkPoint");
			_vars.markSyncDirty();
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