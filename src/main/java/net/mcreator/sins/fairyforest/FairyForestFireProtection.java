package net.mcreator.sins.fairyforest;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import net.mcreator.sins.SinsMod;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@EventBusSubscriber(modid = SinsMod.MODID)
public class FairyForestFireProtection {

	private static final Map<String, Set<Long>> TRACKED_FIRE = new HashMap<>();

	@SubscribeEvent
	public static void onPlace(BlockEvent.EntityPlaceEvent event) {
		if (!(event.getLevel() instanceof ServerLevel level)) return;
		if (level.dimension() != net.minecraft.world.level.Level.OVERWORLD) return;

		BlockPos pos = event.getPos();
		BlockState state = event.getPlacedBlock();

		if (!FairyForestManager.isInsideForest(level, pos)) return;

		if (state.is(Blocks.FIRE) || state.is(Blocks.SOUL_FIRE)) {
			captureThreatenedBlocksAroundFire(level, pos);
			event.setCanceled(true);
			level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
			trackNearby(level, pos, 2, 2);
		}
	}

	@SubscribeEvent
	public static void onLightningJoin(EntityJoinLevelEvent event) {
		if (event.getLevel().isClientSide()) return;
		if (!(event.getLevel() instanceof ServerLevel level)) return;
		if (level.dimension() != net.minecraft.world.level.Level.OVERWORLD) return;
		if (!(event.getEntity() instanceof LightningBolt lightning)) return;

		BlockPos strikePos = lightning.blockPosition();
		if (!FairyForestManager.isInsideForest(level, strikePos)) return;

		captureThreatenedArea(level, strikePos, 3, 4);
		extinguishDirectArea(level, strikePos, 4, 6);
		trackNearby(level, strikePos, 4, 6);
	}

	@SubscribeEvent
	public static void onLevelTick(LevelTickEvent.Post event) {
		if (!(event.getLevel() instanceof ServerLevel level)) return;
		if (level.dimension() != net.minecraft.world.level.Level.OVERWORLD) return;

		FairyForestSavedData d = FairyForestSavedData.get(level);
		if (!d.forestPlanted) return;

		long gameTime = level.getGameTime();

		// часто, но только по реальным очагам
		if (gameTime % 2L == 0L) {
			processTrackedFire(level, 96);
		}

		// очень редкий резервный локальный контроль только рядом с игроками внутри леса
		if (gameTime % 20L == 0L) {
			for (Player player : level.players()) {
				if (!FairyForestManager.isInsideForest(level, player.blockPosition())) continue;
				scanSmallArea(level, player.blockPosition(), 8, 6);
			}
		}
	}

	private static void processTrackedFire(ServerLevel level, int maxPositions) {
		Set<Long> tracked = TRACKED_FIRE.get(key(level));
		if (tracked == null || tracked.isEmpty()) return;

		ArrayList<Long> processed = new ArrayList<>();
		ArrayList<Long> toAdd = new ArrayList<>();

		int done = 0;

		for (long packed : tracked) {
			if (done >= maxPositions) break;
			done++;

			BlockPos center = BlockPos.of(packed);
			boolean foundAny = false;

			for (int dx = -1; dx <= 1; dx++) {
				for (int dy = -1; dy <= 1; dy++) {
					for (int dz = -1; dz <= 1; dz++) {
						BlockPos pos = center.offset(dx, dy, dz);
						if (!FairyForestManager.isInsideForest(level, pos)) continue;

						BlockState state = level.getBlockState(pos);
						if (state.is(Blocks.FIRE) || state.is(Blocks.SOUL_FIRE)) {
							foundAny = true;
							captureThreatenedBlocksAroundFire(level, pos);
							level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
							toAdd.add(pos.asLong());
						}
					}
				}
			}

			processed.add(packed);

			if (foundAny) {
				trackNearbyList(toAdd, center, 2, 2);
			}
		}

		tracked.removeAll(processed);
		tracked.addAll(toAdd);

		if (tracked.isEmpty()) {
			TRACKED_FIRE.remove(key(level));
		}
	}

	private static void scanSmallArea(ServerLevel level, BlockPos center, int radiusXZ, int radiusY) {
		for (int dx = -radiusXZ; dx <= radiusXZ; dx++) {
			for (int dz = -radiusXZ; dz <= radiusXZ; dz++) {
				for (int dy = -radiusY; dy <= radiusY; dy++) {
					BlockPos pos = center.offset(dx, dy, dz);
					if (!FairyForestManager.isInsideForest(level, pos)) continue;

					BlockState state = level.getBlockState(pos);
					if (state.is(Blocks.FIRE) || state.is(Blocks.SOUL_FIRE)) {
						captureThreatenedBlocksAroundFire(level, pos);
						level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
						trackNearby(level, pos, 2, 2);
					}
				}
			}
		}
	}

	private static void captureThreatenedBlocksAroundFire(ServerLevel level, BlockPos firePos) {
		for (int dx = -1; dx <= 1; dx++) {
			for (int dz = -1; dz <= 1; dz++) {
				for (int dy = -1; dy <= 1; dy++) {
					BlockPos pos = firePos.offset(dx, dy, dz);
					if (!FairyForestManager.isInsideForest(level, pos)) continue;

					BlockState state = level.getBlockState(pos);
					if (state.isAir()) continue;
					if (state.is(Blocks.FIRE) || state.is(Blocks.SOUL_FIRE)) continue;
					if (state.is(Blocks.WATER)) continue;

					boolean core = FairyForestManager.isCoreBlock(level, pos, state);
					boolean regrowable = FairyForestManager.isRegrowableBlock(state);

					if (core || regrowable) {
						FairyForestManager.queueRegrowBlock(level, pos, state, core, true);
					}
				}
			}
		}
	}

	private static void captureThreatenedArea(ServerLevel level, BlockPos center, int radiusXZ, int radiusY) {
		for (int dx = -radiusXZ; dx <= radiusXZ; dx++) {
			for (int dz = -radiusXZ; dz <= radiusXZ; dz++) {
				for (int dy = -radiusY; dy <= radiusY; dy++) {
					BlockPos pos = center.offset(dx, dy, dz);
					if (!FairyForestManager.isInsideForest(level, pos)) continue;

					BlockState state = level.getBlockState(pos);
					if (state.isAir()) continue;
					if (state.is(Blocks.FIRE) || state.is(Blocks.SOUL_FIRE)) continue;
					if (state.is(Blocks.WATER)) continue;

					boolean core = FairyForestManager.isCoreBlock(level, pos, state);
					boolean regrowable = FairyForestManager.isRegrowableBlock(state);

					if (core || regrowable) {
						FairyForestManager.queueRegrowBlock(level, pos, state, core, true);
					}
				}
			}
		}
	}

	private static void extinguishDirectArea(ServerLevel level, BlockPos center, int radiusXZ, int radiusY) {
		for (int dx = -radiusXZ; dx <= radiusXZ; dx++) {
			for (int dz = -radiusXZ; dz <= radiusXZ; dz++) {
				for (int dy = -radiusY; dy <= radiusY; dy++) {
					BlockPos pos = center.offset(dx, dy, dz);
					if (!FairyForestManager.isInsideForest(level, pos)) continue;

					BlockState state = level.getBlockState(pos);
					if (state.is(Blocks.FIRE) || state.is(Blocks.SOUL_FIRE)) {
						captureThreatenedBlocksAroundFire(level, pos);
						level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
					}
				}
			}
		}
	}

	private static void trackNearby(ServerLevel level, BlockPos center, int radiusXZ, int radiusY) {
		Set<Long> tracked = TRACKED_FIRE.computeIfAbsent(key(level), k -> new HashSet<>());
		for (int dx = -radiusXZ; dx <= radiusXZ; dx++) {
			for (int dz = -radiusXZ; dz <= radiusXZ; dz++) {
				for (int dy = -radiusY; dy <= radiusY; dy++) {
					tracked.add(center.offset(dx, dy, dz).asLong());
				}
			}
		}
	}

	private static void trackNearbyList(ArrayList<Long> list, BlockPos center, int radiusXZ, int radiusY) {
		for (int dx = -radiusXZ; dx <= radiusXZ; dx++) {
			for (int dz = -radiusXZ; dz <= radiusXZ; dz++) {
				for (int dy = -radiusY; dy <= radiusY; dy++) {
					list.add(center.offset(dx, dy, dz).asLong());
				}
			}
		}
	}

	private static String key(ServerLevel level) {
		return level.dimension().location().toString();
	}
}