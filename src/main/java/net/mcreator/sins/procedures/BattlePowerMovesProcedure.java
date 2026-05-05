package net.mcreator.sins.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.sins.network.SinsModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class BattlePowerMovesProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 >= 501
				|| entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 <= 2000) {
			{
				Entity _ent = entity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
							_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:BP501 entity @s 0 0 0 0 0 0 0 false false");
				}
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 >= 2001
				|| entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 <= 4000) {
			{
				Entity _ent = entity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
							_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:BP2001 entity @s 0 0 0 0 0 0 0 false false");
				}
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 >= 4001
				|| entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 <= 5000) {
			{
				Entity _ent = entity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
							_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:BP4001 entity @s 0 0 0 0 0 0 0 false false");
				}
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 >= 5001
				|| entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 <= 6000) {
			{
				Entity _ent = entity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
							_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:BP5001 entity @s 0 0 0 0 0 0 0 false false");
				}
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 >= 6001
				|| entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 <= 8000) {
			{
				Entity _ent = entity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
							_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:BP6001 entity @s 0 0 0 0 0 0 0 false false");
				}
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 >= 8001
				|| entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 <= 10000) {
			{
				Entity _ent = entity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
							_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:BP8001 entity @s 0 0 0 0 0 0 0 false false");
				}
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 >= 10001
				|| entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 <= 13000) {
			{
				Entity _ent = entity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
							_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:BP10001 entity @s 0 0 0 0 0 0 0 false false");
				}
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 >= 13001
				|| entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 <= 15000) {
			{
				Entity _ent = entity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
							_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:BP13001 entity @s 0 0 0 0 0 0 0 false false");
				}
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 >= 15001
				|| entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 <= 18500) {
			{
				Entity _ent = entity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
							_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:BP15001 entity @s 0 0 0 0 0 0 0 false false");
				}
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 >= 18501
				|| entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 <= 20000) {
			{
				Entity _ent = entity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
							_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:BP18501 entity @s 0 0 0 0 0 0 0 false false");
				}
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 >= 20001
				|| entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 <= 30000) {
			{
				Entity _ent = entity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
							_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:BP20001 entity @s 0 0 0 0 0 0 0 false false");
				}
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
				+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 >= 30001
				|| entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana + entity.getData(SinsModVariables.PLAYER_VARIABLES).Resistans * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Strength * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).Health * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Speed * 100 + entity.getData(SinsModVariables.PLAYER_VARIABLES).Level * 100
						+ entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower * 100 <= 50000) {
			{
				Entity _ent = entity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
							_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:BP30001 entity @s 0 0 0 0 0 0 0 false false");
				}
			}
		}
	}
}