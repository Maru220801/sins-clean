package net.mcreator.sins.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class CountdownProcedure {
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
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).cooldownmana >= 0) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.cooldownmana = entity.getData(SinsModVariables.PLAYER_VARIABLES).cooldownmana - 0;
				_vars.markSyncDirty();
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).CDGS1 >= 0) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.CDGS1 = entity.getData(SinsModVariables.PLAYER_VARIABLES).CDGS1 - 1;
				_vars.markSyncDirty();
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS2 >= 0) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.CDS2 = entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS2 - 1;
				_vars.markSyncDirty();
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS3 >= 0) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.CDS3 = entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS3 - 1;
				_vars.markSyncDirty();
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS4 >= 0) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.CDS4 = entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS4 - 1;
				_vars.markSyncDirty();
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS5 >= 0) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.CDS5 = entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS5 - 1;
				_vars.markSyncDirty();
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS6 >= 0) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.CDS6 = entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS6 - 1;
				_vars.markSyncDirty();
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS7 >= 0) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.CDS7 = entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS7 - 1;
				_vars.markSyncDirty();
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS8 >= 0) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.CDS8 = entity.getData(SinsModVariables.PLAYER_VARIABLES).CDS8 - 1;
				_vars.markSyncDirty();
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).cooldownharrit >= 0) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.cooldownharrit = entity.getData(SinsModVariables.PLAYER_VARIABLES).cooldownharrit - 1;
				_vars.markSyncDirty();
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).COMP_CD1 >= 0) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.COMP_CD1 = entity.getData(SinsModVariables.PLAYER_VARIABLES).COMP_CD1 - 1;
				_vars.markSyncDirty();
			}
		}
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).COMP_CD2 >= 0) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.COMP_CD2 = entity.getData(SinsModVariables.PLAYER_VARIABLES).COMP_CD2 - 1;
				_vars.markSyncDirty();
			}
		}
	}
}