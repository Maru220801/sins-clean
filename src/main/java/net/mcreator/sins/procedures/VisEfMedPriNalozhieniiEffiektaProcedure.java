package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.sins.network.SinsModVariables;

public class VisEfMedPriNalozhieniiEffiektaProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Giant == 1) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Meditation <= 10) {
				{
					Entity _ent = entity;
					if (!_ent.level().isClientSide() && _ent.getServer() != null) {
						_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
								_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:meditation entity @s 0 -3.3 0 0 0 0 2 2 2 0 true true");
					}
				}
			}
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Meditation >= 10 && entity.getData(SinsModVariables.PLAYER_VARIABLES).Meditation < 20) {
				{
					Entity _ent = entity;
					if (!_ent.level().isClientSide() && _ent.getServer() != null) {
						_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
								_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:meditation2 entity @s 0 -3.3 0 0 0 0 2 2 2 0 true true");
					}
				}
			}
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Meditation >= 20) {
				{
					Entity _ent = entity;
					if (!_ent.level().isClientSide() && _ent.getServer() != null) {
						_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
								_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:meditation3 entity @s 0 -3.3 0 0 0 0 2 2 2 0 true true");
					}
				}
			}
		} else if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Giant == 0) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Meditation <= 10) {
				{
					Entity _ent = entity;
					if (!_ent.level().isClientSide() && _ent.getServer() != null) {
						_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
								_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:meditation entity @s 0 -0.8 0 0 0 0 0 true false");
					}
				}
			}
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Meditation >= 10 && entity.getData(SinsModVariables.PLAYER_VARIABLES).Meditation < 20) {
				{
					Entity _ent = entity;
					if (!_ent.level().isClientSide() && _ent.getServer() != null) {
						_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
								_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:meditation2 entity @s 0 -0.8 0 0 0 0 0 true false");
					}
				}
			}
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Meditation >= 20) {
				{
					Entity _ent = entity;
					if (!_ent.level().isClientSide() && _ent.getServer() != null) {
						_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
								_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:meditation3 entity @s 0 -0.8 0 0 0 0 0 true false");
					}
				}
			}
		}
	}
}