package net.mcreator.sins.procedures;

import virtuoel.pehkui.api.ScaleType;
import virtuoel.pehkui.api.ScaleRegistries;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.init.SinsModItems;
import net.mcreator.sins.SinsMod;

public class RandomRaceProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Giant == 0) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Godless == 0) {
				if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Fairy == 0) {
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Human == 0) {
						if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Demon == 0) {
							if (Mth.nextInt(RandomSource.create(), 1, 4) == 1) {
								{
									SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
									_vars.Demon = 0;
									_vars.FairyWings = 0;
									_vars.GodlessWings = 0;
									_vars.Giant = 0;
									_vars.Godless = 0;
									_vars.Fairy = 0;
									_vars.Human = 0;
									_vars.DemonMark = 0;
									_vars.MagicType = "Ice";
									_vars.markSyncDirty();
								}
								for (final ScaleType type : ScaleRegistries.SCALE_TYPES.values()) {
									type.getScaleData(entity).setPersistence(type.getScaleData(entity).getPersistence());
									type.getScaleData(entity).resetScale();
								}
								SinsMod.queueServerWork(1, () -> {
									{
										SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
										_vars.Human = entity.getData(SinsModVariables.PLAYER_VARIABLES).Human + 1;
										_vars.markSyncDirty();
									}
								});
							} else if (Mth.nextInt(RandomSource.create(), 1, 4) == 2) {
								{
									SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
									_vars.Human = 0;
									_vars.FairyWings = 0;
									_vars.Giant = 0;
									_vars.Godless = 0;
									_vars.Fairy = 0;
									_vars.GodlessWings = 0;
									_vars.Demon = 0;
									_vars.DemonMark = 0;
									_vars.markSyncDirty();
								}
								for (final ScaleType type : ScaleRegistries.SCALE_TYPES.values()) {
									type.getScaleData(entity).setPersistence(type.getScaleData(entity).getPersistence());
									type.getScaleData(entity).resetScale();
								}
								SinsMod.queueServerWork(1, () -> {
									{
										SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
										_vars.Demon = entity.getData(SinsModVariables.PLAYER_VARIABLES).Demon + 1;
										_vars.DemonMark = Mth.nextInt(RandomSource.create(), 1, 5);
										_vars.markSyncDirty();
									}
								});
							} else if (Mth.nextInt(RandomSource.create(), 1, 4) == 3) {
								{
									SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
									_vars.Human = 0;
									_vars.FairyWings = 0;
									_vars.Demon = 0;
									_vars.GodlessWings = 0;
									_vars.Giant = 0;
									_vars.DemonMark = 0;
									_vars.Fairy = 0;
									_vars.Godless = 0;
									_vars.markSyncDirty();
								}
								for (final ScaleType type : ScaleRegistries.SCALE_TYPES.values()) {
									type.getScaleData(entity).setPersistence(type.getScaleData(entity).getPersistence());
									type.getScaleData(entity).resetScale();
								}
								SinsMod.queueServerWork(1, () -> {
									{
										SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
										_vars.Godless = entity.getData(SinsModVariables.PLAYER_VARIABLES).Godless + 1;
										_vars.GodlessWings = Mth.nextInt(RandomSource.create(), 1, 4);
										_vars.markSyncDirty();
									}
								});
							} else if (Mth.nextInt(RandomSource.create(), 1, 4) == 4) {
								SinsMod.queueServerWork(1, () -> {
									{
										SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
										_vars.Fairy = entity.getData(SinsModVariables.PLAYER_VARIABLES).Fairy + 1;
										_vars.FairyWings = Mth.nextInt(RandomSource.create(), 1, 6);
										_vars.markSyncDirty();
									}
									if (entity instanceof Player _player) {
										_player.getAbilities().mayfly = true;
										_player.onUpdateAbilities();
									}
								});
								{
									SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
									_vars.Godless = 0;
									_vars.GodlessWings = 0;
									_vars.Human = 0;
									_vars.FairyWings = 0;
									_vars.Demon = 0;
									_vars.DemonMark = 0;
									_vars.Giant = 0;
									_vars.Fairy = 0;
									_vars.markSyncDirty();
								}
								for (final ScaleType type : ScaleRegistries.SCALE_TYPES.values()) {
									type.getScaleData(entity).setPersistence(type.getScaleData(entity).getPersistence());
									type.getScaleData(entity).resetScale();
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
								{
									SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
									_vars.Fairy = 0;
									_vars.Godless = 0;
									_vars.FairyWings = 0;
									_vars.GodlessWings = 0;
									_vars.DemonMark = 0;
									_vars.Human = 0;
									_vars.Giant = 0;
									_vars.Demon = 0;
									_vars.markSyncDirty();
								}
								for (final ScaleType type : ScaleRegistries.SCALE_TYPES.values()) {
									type.getScaleData(entity).setPersistence(type.getScaleData(entity).getPersistence());
									type.getScaleData(entity).resetScale();
								}
							}
							if (entity.getData(SinsModVariables.PLAYER_VARIABLES).max_mana <= 0) {
								if (Mth.nextInt(RandomSource.create(), 1, 5) == 1) {
									{
										SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
										_vars.max_mana = 1000;
										_vars.markSyncDirty();
									}
								} else if (Mth.nextInt(RandomSource.create(), 1, 5) == 2) {
									{
										SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
										_vars.max_mana = 900;
										_vars.markSyncDirty();
									}
								} else if (Mth.nextInt(RandomSource.create(), 1, 5) == 3) {
									{
										SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
										_vars.max_mana = 800;
										_vars.markSyncDirty();
									}
								} else if (Mth.nextInt(RandomSource.create(), 1, 5) == 4) {
									{
										SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
										_vars.max_mana = 700;
										_vars.markSyncDirty();
									}
								} else if (Mth.nextInt(RandomSource.create(), 1, 5) == 5) {
									{
										SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
										_vars.max_mana = 600;
										_vars.markSyncDirty();
									}
								} else {
									{
										SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
										_vars.max_mana = 500;
										_vars.markSyncDirty();
									}
								}
								if (entity instanceof Player _player) {
									ItemStack _stktoremove = new ItemStack(SinsModItems.UNLOCK_RACE_MAGIC.get());
									_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
								}
							}
							if (entity instanceof Player _player) {
								ItemStack _stktoremove = new ItemStack(SinsModItems.UNLOCK_RACE_MAGIC.get());
								_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
							}
						}
					}
				}
			}
		}
	}
}