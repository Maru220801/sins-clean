package net.mcreator.sins.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.init.SinsModMobEffects;

public class ManaBurstPriNazhatiiKlavishiProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (!(entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(SinsModMobEffects.DEMON_MARK_1))) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).ManaBurst >= 0) {
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana + entity.getData(SinsModVariables.PLAYER_VARIABLES).ManaBurst;
					_vars.ManaBurst = 0;
					_vars.markSyncDirty();
				}
				{
					Entity _ent = entity;
					if (!_ent.level().isClientSide() && _ent.getServer() != null) {
						_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
								_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:manaburst entity @s 0 0 0 0 0 0 1 true true");
					}
				}
			}
		} else {
			entity.getPersistentData().putBoolean("dmuppower", true);
			{
				Entity _ent = entity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
							_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:dmlosecontrol entity @s 0 0 0 0 0 0 1 true true");
				}
			}
			if (entity.isShiftKeyDown()) {
				if (entity.getData(SinsModVariables.PLAYER_VARIABLES).ManaBurst >= 0) {
					{
						SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
						_vars.Minmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).Minmana + entity.getData(SinsModVariables.PLAYER_VARIABLES).ManaBurst;
						_vars.ManaBurst = 0;
						_vars.markSyncDirty();
					}
					{
						Entity _ent = entity;
						if (!_ent.level().isClientSide() && _ent.getServer() != null) {
							_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
									_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "/photon fx photon:manaburst entity @s 0 0 0 0 0 0 1 true true");
						}
					}
				}
			}
		}
	}
}