package net.mcreator.sins.procedures;

import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.sins.network.SinsModVariables;

import java.util.ArrayList;

public class PartyLeaveProcProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).In_party == true) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).PartyLeader == true) {
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.PartyName = "";
					_vars.markSyncDirty();
				}
				if (entity instanceof Player _player && !_player.level().isClientSide())
					_player.displayClientMessage(Component.literal("Party disband"), false);
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.In_party = false;
					_vars.PartyLeader = false;
					_vars.markSyncDirty();
				}
				for (Entity entityiterator : new ArrayList<>(world.players())) {
					if ((entity.getData(SinsModVariables.PLAYER_VARIABLES).PartyName).equals(entityiterator.getData(SinsModVariables.PLAYER_VARIABLES).PartyName)) {
						{
							SinsModVariables.PlayerVariables _vars = entityiterator.getData(SinsModVariables.PLAYER_VARIABLES);
							_vars.PartyName = "";
							_vars.markSyncDirty();
						}
						if (world instanceof Level _level) {
							PlayerTeam _pt = _level.getScoreboard()
									.getPlayerTeam((entity instanceof LivingEntity _teamEnt && _teamEnt.level().getScoreboard().getPlayersTeam(_teamEnt instanceof Player _pl ? _pl.getGameProfile().getName() : _teamEnt.getStringUUID()) != null
											? _teamEnt.level().getScoreboard().getPlayersTeam(_teamEnt instanceof Player _pl ? _pl.getGameProfile().getName() : _teamEnt.getStringUUID()).getName()
											: ""));
							if (_pt != null)
								_level.getScoreboard().removePlayerTeam(_pt);
						}
					}
				}
			} else {
				if (entity instanceof Player _player && !_player.level().isClientSide())
					_player.displayClientMessage(Component.literal("Leave form party"), false);
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.PartyName = "";
					_vars.In_party = false;
					_vars.PartyLeader = false;
					_vars.markSyncDirty();
				}
				{
					Entity _entityTeam = entity;
					PlayerTeam _pt = _entityTeam.level().getScoreboard()
							.getPlayerTeam((entity instanceof LivingEntity _teamEnt && _teamEnt.level().getScoreboard().getPlayersTeam(_teamEnt instanceof Player _pl ? _pl.getGameProfile().getName() : _teamEnt.getStringUUID()) != null
									? _teamEnt.level().getScoreboard().getPlayersTeam(_teamEnt instanceof Player _pl ? _pl.getGameProfile().getName() : _teamEnt.getStringUUID()).getName()
									: ""));
					if (_pt != null)
						_entityTeam.level().getScoreboard().removePlayerFromTeam(_entityTeam.getStringUUID(), _pt);
				}
			}
		} else {
			if (entity instanceof Player _player && !_player.level().isClientSide())
				_player.displayClientMessage(Component.literal("You don't have a party"), false);
		}
	}
}