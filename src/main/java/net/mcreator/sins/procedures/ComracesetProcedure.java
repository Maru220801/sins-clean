package net.mcreator.sins.procedures;

import virtuoel.pehkui.api.ScaleType;
import virtuoel.pehkui.api.ScaleRegistries;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.SinsMod;

public class ComracesetProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (Mth.nextInt(RandomSource.create(), 1, 5) == 1) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.Demon = 0;
				_vars.Giant = 0;
				_vars.FairyWings = 0;
				_vars.GodlessWings = 0;
				_vars.Godless = 0;
				_vars.markSyncDirty();
			}
			for (final ScaleType type : ScaleRegistries.SCALE_TYPES.values()) {
				type.getScaleData(entity).setPersistence(type.getScaleData(entity).getPersistence());
				type.getScaleData(entity).resetScale();
			}
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.Fairy = 0;
				_vars.Human = 0;
				_vars.markSyncDirty();
			}
			SinsMod.queueServerWork(1, () -> {
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.Human = entity.getData(SinsModVariables.PLAYER_VARIABLES).Human + 1;
					_vars.markSyncDirty();
				}
			});
		} else if (Mth.nextInt(RandomSource.create(), 1, 5) == 2) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.Human = 0;
				_vars.Giant = 0;
				_vars.GodlessWings = 0;
				_vars.markSyncDirty();
			}
			for (final ScaleType type : ScaleRegistries.SCALE_TYPES.values()) {
				type.getScaleData(entity).setPersistence(type.getScaleData(entity).getPersistence());
				type.getScaleData(entity).resetScale();
			}
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.Godless = 0;
				_vars.FairyWings = 0;
				_vars.Fairy = 0;
				_vars.Demon = 0;
				_vars.markSyncDirty();
			}
			SinsMod.queueServerWork(1, () -> {
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.Demon = entity.getData(SinsModVariables.PLAYER_VARIABLES).Demon + 1;
					_vars.DemonMark = Mth.nextInt(RandomSource.create(), 1, 5);
					_vars.markSyncDirty();
				}
			});
		} else if (Mth.nextInt(RandomSource.create(), 1, 5) == 3) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.Human = 0;
				_vars.Demon = 0;
				_vars.GodlessWings = 0;
				_vars.markSyncDirty();
			}
			for (final ScaleType type : ScaleRegistries.SCALE_TYPES.values()) {
				type.getScaleData(entity).setPersistence(type.getScaleData(entity).getPersistence());
				type.getScaleData(entity).resetScale();
			}
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.FairyWings = 0;
				_vars.Giant = 0;
				_vars.Fairy = 0;
				_vars.Godless = 0;
				_vars.markSyncDirty();
			}
			SinsMod.queueServerWork(1, () -> {
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.Godless = entity.getData(SinsModVariables.PLAYER_VARIABLES).Godless + 1;
					_vars.GodlessWings = Mth.nextInt(RandomSource.create(), 1, 4);
					_vars.markSyncDirty();
				}
			});
		} else if (Mth.nextInt(RandomSource.create(), 1, 5) == 4) {
			SinsMod.queueServerWork(1, () -> {
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.Fairy = entity.getData(SinsModVariables.PLAYER_VARIABLES).Fairy + 1;
					_vars.FairyWings = Mth.nextInt(RandomSource.create(), 1, 7);
					_vars.markSyncDirty();
				}
			});
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.Godless = 0;
				_vars.Human = 0;
				_vars.FairyWings = 0;
				_vars.markSyncDirty();
			}
			for (final ScaleType type : ScaleRegistries.SCALE_TYPES.values()) {
				type.getScaleData(entity).setPersistence(type.getScaleData(entity).getPersistence());
				type.getScaleData(entity).resetScale();
			}
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.GodlessWings = 0;
				_vars.Demon = 0;
				_vars.Giant = 0;
				_vars.Fairy = 0;
				_vars.markSyncDirty();
			}
		} else {
			SinsMod.queueServerWork(1, () -> {
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.Giant = entity.getData(SinsModVariables.PLAYER_VARIABLES).Giant + 1;
					_vars.markSyncDirty();
				}
				GiantSizeProcedure.execute(entity);
			});
			for (final ScaleType type : ScaleRegistries.SCALE_TYPES.values()) {
				type.getScaleData(entity).setPersistence(type.getScaleData(entity).getPersistence());
				type.getScaleData(entity).resetScale();
			}
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.Fairy = 0;
				_vars.Godless = 0;
				_vars.FairyWings = 0;
				_vars.GodlessWings = 0;
				_vars.Human = 0;
				_vars.Giant = 0;
				_vars.Demon = 0;
				_vars.markSyncDirty();
			}
		}
	}
}