package net.mcreator.sins.fairyforest;

import it.unimi.dsi.fastutil.longs.LongIterator;
import net.mcreator.sins.init.SinsModFairyForestContent;
import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class FairyForestManager {

	public static final int UPDATE_INTERVAL_TICKS = 20;
	public static final int SECTOR_SIZE = 32;
	public static final int MAX_RESTORE_PER_TICK = 12;
	public static final int ACTIVE_PLAYER_RADIUS = 320;
	public static final int DEFAULT_FOREST_RADIUS = 320;
	public static final int SECTOR_CLEANUP_INTERVAL = 20 * 60 * 5;

	public static final int ACCESS_OPEN = 0;
	public static final int ACCESS_CLOSED = 1;

	public static final int ACTION_SET_OPEN = 1;
	public static final int ACTION_SET_CLOSED = 2;
	public static final int ACTION_TOGGLE_SANCTUARY = 3;
	public static final int ACTION_TOGGLE_CENTRAL_GROWTH = 4;
	public static final int ACTION_TOGGLE_FOREST_GROWTH = 5;

	private static final int SEAL_BUILD_BLOCKS_PER_TICK = 24;
	private static final int SEAL_REMOVE_BLOCKS_PER_TICK = 120;
	private static final int SEAL_MAINTAIN_BLOCKS_PER_TICK = 96;
	private static final int SEAL_ANIM_STEP_TICKS = 3;

	public static int tierFromLevel(double level) {
		if (level < 150.0) return 0;
		if (level < 350.0) return 1;
		if (level < 600.0) return 2;
		if (level < 850.0) return 3;
		return 4;
	}

	public static FairyForestSavedData data(ServerLevel level) {
		return FairyForestSavedData.get(level);
	}

	public static boolean plantSeed(ServerLevel level, BlockPos groundPos) {
		if (level.dimension() != Level.OVERWORLD) return false;
		if (!isValidSeedGround(level.getBlockState(groundPos))) return false;

		setCenter(level, groundPos.getX(), groundPos.getY() + 1, groundPos.getZ(), DEFAULT_FOREST_RADIUS);

		FairyForestSavedData d = data(level);
		d.forestPlanted = true;

		d.fountainPresent = true;
		d.fountainConsumed = false;
		d.fountainFluidMax = 1000.0;
		d.fountainFluidCurrent = d.fountainFluidMax;

		d.bloodNourishment = 0.0;
		d.treeDestroyed = false;

		d.treeCoreMaxHealth = computeCoreMaxHealth(d);
		d.treeCoreHealth = d.treeCoreMaxHealth;

		d.accessMode = ACCESS_OPEN;
		d.sanctuarySealed = false;
		d.centralGrowthPaused = false;
		d.forestGrowthPaused = false;

		d.sanctuarySealProgress = 0;
		d.sanctuarySealMaxProgress = 5;
		d.sanctuarySealBlocks.clear();
		d.sanctuarySealCursor = 0;

		syncSourceStructure(level, d);
		d.markDirtySync();
		return true;
	}

	public static void setCenter(ServerLevel level, int x, int y, int z, int radius) {
		FairyForestSavedData d = data(level);

		int safeRadius = Math.max(64, radius);
		boolean changed = d.centerX != x || d.centerY != y || d.centerZ != z || d.radiusBlocks != safeRadius;

		d.centerX = x;
		d.centerY = y;
		d.centerZ = z;
		d.radiusBlocks = safeRadius;
		d.forestPlanted = true;

		if (changed) {
			d.resetGrowthProgress();

			d.treeDestroyed = false;
			d.fountainPresent = true;
			d.fountainConsumed = false;
			d.fountainFluidMax = 1000.0;
			d.fountainFluidCurrent = d.fountainFluidMax;
			d.bloodNourishment = 0.0;

			d.treeCoreMaxHealth = computeCoreMaxHealth(d);
			d.treeCoreHealth = d.treeCoreMaxHealth;

			d.accessMode = ACCESS_OPEN;
			d.sanctuarySealed = false;
			d.centralGrowthPaused = false;
			d.forestGrowthPaused = false;

			d.sanctuarySealProgress = 0;
			d.sanctuarySealMaxProgress = 5;
			d.sanctuarySealBlocks.clear();
			d.sanctuarySealCursor = 0;
		}

		syncSourceStructure(level, d);
		d.markDirtySync();
	}

	public static void setFairyKing(ServerLevel level, ServerPlayer king) {
		FairyForestSavedData d = data(level);
		d.fairyKingUuid = king.getUUID().toString();
		d.fairyKingName = king.getName().getString();

		double liveBP = computeServerBattlePower(king);
		if (liveBP > 0.0 || d.cachedKingBP <= 0.0) d.cachedKingBP = liveBP;

		d.kingOnline = true;
		d.markDirtySync();
	}

	public static void clearFairyKing(ServerLevel level) {
		FairyForestSavedData d = data(level);
		d.fairyKingUuid = "";
		d.fairyKingName = "";
		d.cachedKingBP = 0.0;
		d.kingOnline = false;
		d.markDirtySync();
	}

	public static void setCachedKingBP(ServerLevel level, double amount) {
		FairyForestSavedData d = data(level);
		d.cachedKingBP = Math.max(0.0, amount);
		d.markDirtySync();
	}

	public static boolean isForestKing(ServerPlayer player, ServerLevel level) {
		FairyForestSavedData d = data(level);
		return d.fairyKingUuid != null && !d.fairyKingUuid.isEmpty() && d.fairyKingUuid.equals(player.getUUID().toString());
	}

	public static void openWheel(ServerPlayer player, ServerLevel level) {
		if (!isForestKing(player, level)) return;
		FairyForestKingMenuNetworking.sendMenu(player, level);
	}

	public static void applyWheelAction(ServerPlayer player, int actionId) {
		if (!(player.level() instanceof ServerLevel level)) return;
		if (!isForestKing(player, level)) return;

		FairyForestSavedData d = data(level);

		switch (actionId) {
			case ACTION_SET_OPEN -> d.accessMode = ACCESS_OPEN;
			case ACTION_SET_CLOSED -> d.accessMode = ACCESS_CLOSED;
			case ACTION_TOGGLE_SANCTUARY -> d.sanctuarySealed = !d.sanctuarySealed;
			case ACTION_TOGGLE_CENTRAL_GROWTH -> d.centralGrowthPaused = !d.centralGrowthPaused;
			case ACTION_TOGGLE_FOREST_GROWTH -> d.forestGrowthPaused = !d.forestGrowthPaused;
			default -> {
				return;
			}
		}

		d.markDirtySync();
	}

	public static boolean takeSourceFromChalice(ServerLevel level, BlockPos pos, ServerPlayer player) {
		FairyForestSavedData d = data(level);
		if (!d.forestPlanted) return false;
		if (pos.getX() != d.centerX || pos.getY() != d.centerY || pos.getZ() != d.centerZ) return false;
		if (!hasRealFountain(d)) return false;

		ItemStack stack = new ItemStack(SinsModFairyForestContent.FOUNTAIN_SOURCE_ITEM.get());
		if (!player.getInventory().add(stack)) {
			player.drop(stack, false);
		}

		d.fountainPresent = false;
		d.fountainConsumed = false;
		d.fountainFluidCurrent = 0.0;

		syncSourceStructure(level, d);
		d.markDirtySync();
		return true;
	}

	public static boolean placeSourceBack(ServerLevel level, BlockPos pos, ServerPlayer player) {
		FairyForestSavedData d = data(level);
		if (!d.forestPlanted) return false;

		if (Math.abs(pos.getX() - d.centerX) > 2 || Math.abs(pos.getZ() - d.centerZ) > 2) return false;
		if (Math.abs(pos.getY() - d.centerY) > 1) return false;

		d.fountainPresent = true;
		d.fountainConsumed = false;
		d.fountainFluidCurrent = d.fountainFluidMax;
		d.bloodNourishment = 0.0;
		d.treeDestroyed = false;

		syncSourceStructure(level, d);
		d.markDirtySync();
		return true;
	}

	public static boolean drinkSourceFromItem(ServerLevel level, ServerPlayer player) {
		FairyForestSavedData d = data(level);

		if (isFairyPlayer(player)) return false;

		SinsModVariables.PlayerVariables vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
		if (vars.fontainimmortal >= 1.0) return false;

		vars.fontainimmortal = 1.0;
		vars.markSyncDirty();

		if (d.forestPlanted) {
			d.fountainPresent = false;
			d.fountainConsumed = true;
			d.fountainFluidCurrent = 0.0;
			syncSourceStructure(level, d);
			d.markDirtySync();
		}

		return true;
	}

	public static boolean feedTreeWithBlood(ServerLevel level, BlockPos pos, ServerPlayer player) {
		FairyForestSavedData d = data(level);
		if (!d.forestPlanted) return false;
		if (pos.getX() != d.centerX || pos.getY() != d.centerY || pos.getZ() != d.centerZ) return false;
		if (hasRealFountain(d)) return false;

		SinsModVariables.PlayerVariables vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
		if (vars.fontainimmortal < 1.0) return false;
		if (player.getHealth() <= 2.5f) return false;

		player.setHealth(Math.max(1.0f, player.getHealth() - 2.0f));

		d.bloodNourishment = Mth.clamp(d.bloodNourishment + 150.0, 0.0, 1000.0);
		if (d.treeCoreHealth <= 0.0) d.treeCoreHealth = Math.min(computeCoreMaxHealth(d), 120.0);
		d.treeDestroyed = false;

		syncSourceStructure(level, d);
		d.markDirtySync();
		return true;
	}

	public static void damageFountain(ServerLevel level, double amount) {
		FairyForestSavedData d = data(level);
		if (!d.forestPlanted) return;

		d.fountainFluidCurrent = Mth.clamp(d.fountainFluidCurrent - Math.max(0.0, amount), 0.0, d.fountainFluidMax);
		if (d.fountainFluidCurrent <= 0.0) {
			d.fountainFluidCurrent = 0.0;
			d.fountainPresent = false;
		}

		syncSourceStructure(level, d);
		d.markDirtySync();
	}

	public static void refillFountain(ServerLevel level, double amount) {
		FairyForestSavedData d = data(level);
		if (!d.forestPlanted) return;

		d.fountainPresent = true;
		d.fountainConsumed = false;
		d.fountainFluidCurrent = Mth.clamp(d.fountainFluidCurrent + Math.max(0.0, amount), 0.0, d.fountainFluidMax);

		syncSourceStructure(level, d);
		d.markDirtySync();
	}

	public static void addBloodNourishment(ServerLevel level, double amount) {
		FairyForestSavedData d = data(level);
		d.bloodNourishment = Mth.clamp(d.bloodNourishment + Math.max(0.0, amount), 0.0, 1000.0);
		if (d.bloodNourishment > 0.0) {
			d.treeDestroyed = false;
			if (d.treeCoreHealth <= 0.0) d.treeCoreHealth = Math.min(computeCoreMaxHealth(d), 120.0);
		}
		d.markDirtySync();
	}

	public static void tick(ServerLevel level) {
		FairyForestSavedData d = data(level);
		long now = level.getGameTime();

		if (d.forestPlanted && isChunkLoaded(level, d.centerX, d.centerZ)) {
			if (tickSanctuarySeal(level, d, now)) d.markDirtySync();
		}

		if (now - d.lastGlobalUpdateTick < UPDATE_INTERVAL_TICKS) return;
		d.lastGlobalUpdateTick = now;

		if (!d.forestPlanted) {
			d.markDirtySync();
			return;
		}

		updateKingState(level, d);
		updateTargets(d);
		updateCurrentLevels(d);
		updateTreeCore(d);
		updateSectors(d, now);
		processRegrowQueue(level, d, now);

		if (now % SECTOR_CLEANUP_INTERVAL == 0) {
			d.cleanupEmptySectors();
		}

		if (isChunkLoaded(level, d.centerX, d.centerZ)) {
			syncSourceStructure(level, d);

			if (hasNearbyPlayer(level, d.centerX, d.centerY, d.centerZ, ACTIVE_PLAYER_RADIUS)) {
				if (!d.centralGrowthPaused) {
					FairyForestGrowthGenerator.tickCentralTree(level, d, now);
				}
				if (!d.forestGrowthPaused) {
					FairyForestGrowthGenerator.tickOuterForest(level, d, now);
				}
			}
		}

		d.markDirtySync();
	}

	public static void debugPulse(ServerLevel level, int times) {
		FairyForestSavedData d = data(level);
		if (!d.forestPlanted) return;

		long now = level.getGameTime();

		for (int i = 0; i < times; i++) {
			updateKingState(level, d);
			updateTargets(d);
			updateCurrentLevels(d);
			updateTreeCore(d);
			updateSectors(d, now + i);
			processRegrowQueue(level, d, now + i);

			if (isChunkLoaded(level, d.centerX, d.centerZ)) {
				syncSourceStructure(level, d);
				if (!d.centralGrowthPaused) {
					FairyForestGrowthGenerator.tickCentralTree(level, d, now + i);
				}
				if (!d.forestGrowthPaused) {
					FairyForestGrowthGenerator.tickOuterForest(level, d, now + i);
				}
			}
		}

		d.markDirtySync();
	}

	private static boolean tickSanctuarySeal(ServerLevel level, FairyForestSavedData d, long now) {
		boolean changed = false;

		d.sanctuarySealMaxProgress = 5;

		if (now - d.sanctuarySealLastAnimTick >= SEAL_ANIM_STEP_TICKS) {
			d.sanctuarySealLastAnimTick = now;
			if (d.sanctuarySealed) {
				if (d.sanctuarySealProgress < d.sanctuarySealMaxProgress) {
					d.sanctuarySealProgress++;
					changed = true;
				}
			} else if (d.sanctuarySealProgress > 0) {
				d.sanctuarySealProgress--;
				changed = true;
			}
		}

		if (!d.sanctuarySealed && d.sanctuarySealBlocks.isEmpty() && d.sanctuarySealProgress == 0) {
			return changed;
		}

		BlockState log = getPreferredLogState();

		int targetHeight = plannedSealTargetHeight(d);
		int baseRadius = plannedTrunkBaseRadiusForSeal(d);
		int topRadius = Math.max(5, baseRadius - 6);
		int innerRadius = plannedInnerBaseRadiusForSeal(d);
		int hollowHeight = plannedHollowHeightForSeal(d);
		int entranceWidth = plannedEntranceWidthForSeal(d);
		int entranceHeight = plannedEntranceHeightForSeal(d);
		int entranceDepth = plannedEntranceDepthForSeal(d);

		if (!d.sanctuarySealed) {
			List<BlockPos> removalCandidates = new ArrayList<>();
			LongIterator itCollect = d.sanctuarySealBlocks.iterator();
			while (itCollect.hasNext()) {
				long packed = itCollect.nextLong();
				BlockPos pos = BlockPos.of(packed);
				if (!isChunkLoaded(level, pos.getX(), pos.getZ())) continue;
				removalCandidates.add(pos);
			}

			removalCandidates.sort((a, b) -> {
				int aDepth = a.getZ() - d.centerZ;
				int bDepth = b.getZ() - d.centerZ;
				int aLayer = Math.min(aDepth, Math.max(0, entranceDepth - aDepth));
				int bLayer = Math.min(bDepth, Math.max(0, entranceDepth - bDepth));
				if (aLayer != bLayer) return Integer.compare(aLayer, bLayer);
				int byHeight = Integer.compare(b.getY(), a.getY());
				if (byHeight != 0) return byHeight;
				int aDist = Math.abs(a.getX() - d.centerX);
				int bDist = Math.abs(b.getX() - d.centerX);
				return Integer.compare(aDist, bDist);
			});

			int removeBudget = SEAL_REMOVE_BLOCKS_PER_TICK;
			if (removeBudget <= 0) return changed;

			int removed = 0;
			int left = 0;
			int right = Math.max(0, removalCandidates.size() - 1);
			while (left <= right && removed < removeBudget) {
				BlockPos first = removalCandidates.get(left++);
				if (removeSealBlock(level, d, first, log)) {
					removed++;
					changed = true;
				}
				if (removed >= removeBudget) break;
				if (left <= right) {
					BlockPos second = removalCandidates.get(right--);
					if (removeSealBlock(level, d, second, log)) {
						removed++;
						changed = true;
					}
				}
			}

			return changed;
		}

		int want = (d.sanctuarySealProgress >= d.sanctuarySealMaxProgress)
			? SEAL_MAINTAIN_BLOCKS_PER_TICK
			: SEAL_BUILD_BLOCKS_PER_TICK;

		int hash = Objects.hash(targetHeight, baseRadius, entranceWidth, entranceHeight, entranceDepth);
		if (d.cachedSealCandidates == null || d.cachedSealHash != hash) {
			d.cachedSealCandidates = computeSealCandidates(d, targetHeight, baseRadius, topRadius, innerRadius, hollowHeight, entranceWidth, entranceHeight, entranceDepth);
			d.cachedSealHash = hash;
		}

		List<BlockPos> candidates = d.cachedSealCandidates;
		if (candidates.isEmpty()) return changed;

		int start = Math.floorMod(d.sanctuarySealCursor, candidates.size());
		int placed = 0;
		for (int i = 0; i < candidates.size() && placed < want; i++) {
			BlockPos pos = candidates.get((start + i) % candidates.size());
			if (!isChunkLoaded(level, pos.getX(), pos.getZ())) continue;

			BlockState cur = level.getBlockState(pos);
			if (cur.is(log.getBlock())) {
				d.sanctuarySealBlocks.add(pos.asLong());
				continue;
			}
			if (!isReplaceableForSeal(cur)) continue;

			level.setBlock(pos, log, 3);
			d.sanctuarySealBlocks.add(pos.asLong());
			FairyForestBarrierPhotonHooks.spawnSanctuarySeal(level, Vec3.atCenterOf(pos));
			placed++;
			changed = true;
		}

		d.sanctuarySealCursor = (start + placed + 1) % Math.max(1, candidates.size());
		return changed;
	}

	private static List<BlockPos> computeSealCandidates(FairyForestSavedData d, int targetHeight, int baseRadius, int topRadius, int innerRadius, int hollowHeight, int entranceWidth, int entranceHeight, int entranceDepth) {
		List<BlockPos> candidates = new ArrayList<>();
		int maxDx = Mth.ceil(baseRadius + 6.0);

		for (int y = d.centerY + 1; y <= d.centerY + entranceHeight + 3; y++) {
			int relY = y - d.centerY;

			for (int dz = 0; dz <= entranceDepth + 3; dz++) {
				for (int dx = -maxDx; dx <= maxDx; dx++) {
					if (!isInsidePlannedEntranceClearVolume(dx, relY, dz, entranceWidth, entranceHeight, entranceDepth)) continue;
					if (!wouldBeCentralTrunkWoodForSeal(d, dx, relY, dz, targetHeight, baseRadius, topRadius, innerRadius, hollowHeight)) continue;

					candidates.add(new BlockPos(d.centerX + dx, y, d.centerZ + dz));
				}
			}
		}

		candidates.sort((a, b) -> {
			int byDepth = Integer.compare(b.getZ(), a.getZ());
			if (byDepth != 0) return byDepth;
			int aDist = Math.abs(a.getX() - d.centerX);
			int bDist = Math.abs(b.getX() - d.centerX);
			if (aDist != bDist) return Integer.compare(aDist, bDist);
			return Integer.compare(b.getY(), a.getY());
		});

		return candidates;
	}

	private static int plannedSealTargetHeight(FairyForestSavedData d) {
		return 58 + Mth.floor(d.treeLevelCurrent * 0.16);
	}

	private static int plannedTrunkBaseRadiusForSeal(FairyForestSavedData d) {
		return 10 + Mth.clamp((int) (d.treeLevelCurrent / 30.0), 0, 33);
	}

	private static int plannedInnerBaseRadiusForSeal(FairyForestSavedData d) {
		return Math.max(5, plannedTrunkBaseRadiusForSeal(d) - 8);
	}

	private static int plannedHollowHeightForSeal(FairyForestSavedData d) {
		return 22 + Mth.floor(plannedSealTargetHeight(d) * 0.62);
	}

	private static int plannedEntranceWidthForSeal(FairyForestSavedData d) {
		return Mth.clamp(plannedInnerBaseRadiusForSeal(d) + 6, 12, 26);
	}

	private static int plannedEntranceHeightForSeal(FairyForestSavedData d) {
		return 16 + Mth.clamp(plannedTrunkBaseRadiusForSeal(d) / 2, 0, 16);
	}

	private static int plannedEntranceDepthForSeal(FairyForestSavedData d) {
		return plannedTrunkBaseRadiusForSeal(d) + 16;
	}

	private static boolean removeSealBlock(ServerLevel level, FairyForestSavedData d, BlockPos pos, BlockState log) {
		BlockState cur = level.getBlockState(pos);
		boolean changed = false;
		if (cur.is(log.getBlock()) || cur.is(BlockTags.LEAVES)) {
			level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
			FairyForestBarrierPhotonHooks.spawnSanctuaryUnseal(level, Vec3.atCenterOf(pos));
			changed = true;
		}
		d.sanctuarySealBlocks.remove(pos.asLong());
		return changed;
	}

	private static boolean isInsidePlannedEntranceClearVolume(int dx, int relY, int dz, int entranceWidth, int entranceHeight, int entranceDepth) {
		if (relY < 1 || relY > entranceHeight + 3) return false;
		if (dz < 0 || dz > entranceDepth + 3) return false;

		double width = (entranceWidth / 2.0) + 2.5 - (dz / (double) Math.max(1, entranceDepth + 3));
		if (Math.abs(dx) > width) return false;

		if (relY <= entranceHeight) {
			double widthHere = (entranceWidth / 2.0) + 1.5 - Math.pow(relY / (double) Math.max(1, entranceHeight), 1.5) * 1.35;
			if (Math.abs(dx) <= widthHere) return true;
		}

		return true;
	}

	private static boolean wouldBeCentralTrunkWoodForSeal(FairyForestSavedData d, int dx, int relY, int dz, int targetHeight, int baseRadius, int topRadius, int innerRadius, int hollowHeight) {
		int y = d.centerY + relY;
		double t = (y - d.centerY) / (double) Math.max(1, targetHeight);
		double outer = Mth.lerp((float) t, baseRadius, topRadius);
		outer += (1.0 - t) * 4.1;
		outer += Math.sin(t * Math.PI * 2.3) * 0.55;

		double inner = 0.0;
		if (y <= d.centerY + hollowHeight) {
			double innerT = (y - d.centerY) / (double) Math.max(1, hollowHeight);
			inner = Mth.lerp((float) innerT, innerRadius, Math.max(3, innerRadius - 3));
		}

		double dist = Math.sqrt(dx * dx + dz * dz);
		double n = sealCoordNoise(d.centerX + dx, y, d.centerZ + dz) * 1.0;
		double shellOuter = outer + n + 0.75;
		double shellInner = Math.max(0.0, inner - 0.55 + n * 0.12);

		return dist <= shellOuter && dist >= shellInner;
	}

	private static double sealCoordNoise(int x, int y, int z) {
		long n = x * 341873128712L ^ y * 132897987541L ^ z * 42317861L;
		n = (n << 13) ^ n;
		long nn = (n * (n * n * 15731L + 789221L) + 1376312589L) & 0x7fffffffL;
		return (nn / 1073741824.0) - 1.0;
	}

	private static boolean isReplaceableForSeal(BlockState state) {
		return state.isAir()
			|| state.is(BlockTags.LEAVES)
			|| state.is(Blocks.VINE)
			|| state.is(Blocks.SHORT_GRASS)
			|| state.is(Blocks.TALL_GRASS)
			|| state.is(Blocks.FERN)
			|| state.is(Blocks.LARGE_FERN)
			|| state.is(Blocks.PINK_PETALS)
			|| state.is(Blocks.MOSS_CARPET)
			|| state.is(Blocks.WATER)
			|| state.is(BlockTags.FLOWERS)
			|| state.is(Blocks.CAVE_AIR)
			|| state.is(Blocks.VOID_AIR);
	}

	private static void updateKingState(ServerLevel level, FairyForestSavedData d) {
		d.kingOnline = false;

		if (d.fairyKingUuid == null || d.fairyKingUuid.isEmpty()) return;

		try {
			UUID id = UUID.fromString(d.fairyKingUuid);
			ServerPlayer king = level.getServer().getPlayerList().getPlayer(id);
			if (king != null) {
				d.kingOnline = true;
				d.fairyKingName = king.getName().getString();

				double liveBP = computeServerBattlePower(king);
				if (liveBP > 0.0 || d.cachedKingBP <= 0.0) d.cachedKingBP = liveBP;
			}
		} catch (Exception ignored) {}
	}

	private static void updateTargets(FairyForestSavedData d) {
		if (!d.forestPlanted) {
			d.treeLevelTarget = 0.0;
			d.forestLevelTarget = 0.0;
			return;
		}

		double bp = Math.max(0.0, d.cachedKingBP);
		double kingNorm = 0.0;
		if (bp > 0.0) {
			kingNorm = Mth.clamp(Math.log10(bp + 1.0) / Math.log10(40000.0 + 1.0), 0.0, 1.0);
		}

		if (hasRealFountain(d)) {
			double lifeNorm = d.fountainFluidCurrent / Math.max(1.0, d.fountainFluidMax);

			double baseForest = 170.0 * lifeNorm;
			double baseTree = 140.0 * lifeNorm;

			double forestBonus = 830.0 * lifeNorm * kingNorm;
			double treeBonus = 860.0 * lifeNorm * Math.pow(kingNorm, 1.05);

			d.forestLevelTarget = Mth.clamp(baseForest + forestBonus, 0.0, 1000.0);
			d.treeLevelTarget = Mth.clamp(baseTree + treeBonus, 0.0, 1000.0);
			return;
		}

		if (d.bloodNourishment > 0.0) {
			double bloodNorm = Mth.clamp(d.bloodNourishment / 1000.0, 0.0, 1.0);

			double baseForest = 90.0 * bloodNorm;
			double baseTree = 80.0 * bloodNorm;

			double forestBonus = 520.0 * bloodNorm * kingNorm;
			double treeBonus = 560.0 * bloodNorm * Math.pow(kingNorm, 1.02);

			d.forestLevelTarget = Mth.clamp(baseForest + forestBonus, 0.0, 750.0);
			d.treeLevelTarget = Mth.clamp(baseTree + treeBonus, 0.0, 720.0);

			d.bloodNourishment = Math.max(0.0, d.bloodNourishment - 0.05);
			return;
		}

		if (d.kingOnline || d.cachedKingBP > 0.0) {
			d.forestLevelTarget = Mth.clamp(70.0 + 130.0 * kingNorm, 0.0, 250.0);
			d.treeLevelTarget = Math.min(d.treeLevelCurrent, 60.0 + 90.0 * kingNorm);
			return;
		}

		d.forestLevelTarget = 0.0;
		d.treeLevelTarget = 0.0;
	}

	private static void updateCurrentLevels(FairyForestSavedData d) {
		double power = Mth.clamp(Math.max(d.forestLevelTarget, d.treeLevelTarget) / 1000.0, 0.0, 1.0);

		double forestStep = 1.6 + power * 1.8;
		double treeStep = 1.3 + power * 1.4;

		d.forestLevelCurrent = approach(d.forestLevelCurrent, d.forestLevelTarget, forestStep);
		d.treeLevelCurrent = approach(d.treeLevelCurrent, d.treeLevelTarget, treeStep);

		d.forestTierTarget = tierFromLevel(d.forestLevelTarget);
		d.forestTierCurrent = tierFromLevel(d.forestLevelCurrent);

		d.treeTierTarget = tierFromLevel(d.treeLevelTarget);
		d.treeTierCurrent = tierFromLevel(d.treeLevelCurrent);

		d.vitality = Mth.clamp(d.forestLevelCurrent - d.corruption, 0.0, 1000.0);
	}

	private static void updateTreeCore(FairyForestSavedData d) {
		d.treeCoreMaxHealth = computeCoreMaxHealth(d);

		if (hasRealFountain(d)) {
			d.treeCoreHealth = Math.min(d.treeCoreMaxHealth, d.treeCoreHealth + 6.0);
			d.treeDestroyed = false;
		} else if (d.bloodNourishment > 0.0) {
			d.treeCoreHealth = Math.min(d.treeCoreMaxHealth, d.treeCoreHealth + 1.4);
			if (d.treeCoreHealth > 0.0) d.treeDestroyed = false;
		} else if (d.kingOnline || d.cachedKingBP > 0.0) {
			if (d.treeCoreHealth < 80.0) d.treeCoreHealth = Math.min(80.0, d.treeCoreHealth + 0.25);
		}

		if (d.treeCoreHealth > d.treeCoreMaxHealth) d.treeCoreHealth = d.treeCoreMaxHealth;

		if (d.treeCoreHealth <= 0.0) {
			d.treeCoreHealth = 0.0;
			d.treeDestroyed = true;
		}
	}

	private static void updateSectors(FairyForestSavedData d, long now) {
		for (FairyForestSavedData.SectorState s : d.sectors.values()) {
			s.lastUpdateTick = now;

			double wx = d.centerX + (s.sx * SECTOR_SIZE) + SECTOR_SIZE / 2.0;
			double wz = d.centerZ + (s.sz * SECTOR_SIZE) + SECTOR_SIZE / 2.0;

			double dx = wx - d.centerX;
			double dz = wz - d.centerZ;
			double dist = Math.sqrt(dx * dx + dz * dz);

			double norm = d.radiusBlocks <= 0 ? 1.0 : dist / d.radiusBlocks;
			int baseTier = d.forestTierCurrent;

			if (norm > 1.0) s.tierTarget = 0;
			else if (norm > 0.80) s.tierTarget = Math.max(0, baseTier - 2);
			else if (norm > 0.45) s.tierTarget = Math.max(0, baseTier - 1);
			else s.tierTarget = baseTier;

			if (s.corrupted) s.tierTarget = Math.max(0, s.tierTarget - 1);

			if (s.damage > 0.0) s.damage = Math.max(0.0, s.damage - (hasLifeSource(d) ? 0.8 : 0.2));

			if (s.tierCurrent < s.tierTarget) s.tierCurrent++;
			else if (s.tierCurrent > s.tierTarget) s.tierCurrent--;
		}
	}

	public static int getSanctuaryClearingRadius(FairyForestSavedData d) {
		return desiredSanctumRadius(d);
	}

	public static boolean isInsideSanctuaryClearing(FairyForestSavedData d, BlockPos pos) {
		int dx = pos.getX() - d.centerX;
		int dz = pos.getZ() - d.centerZ;
		int r = getSanctuaryClearingRadius(d);
		return dx * dx + dz * dz <= r * r;
	}

	private static void processRegrowQueue(ServerLevel level, FairyForestSavedData d, long now) {
		int restoreCap = MAX_RESTORE_PER_TICK;
		if (hasRealFountain(d)) restoreCap += 36;
		else if (d.bloodNourishment > 0.0) restoreCap += 10;

		int restored = 0;

		Iterator<FairyForestSavedData.RegrowTask> it = d.regrowQueue.iterator();
		while (it.hasNext() && restored < restoreCap) {
			FairyForestSavedData.RegrowTask task = it.next();

			if (task.restoreAtTick > now) continue;
			if (!isChunkLoaded(level, task.x, task.z)) continue;

			FairyForestSavedData.SectorState sector = d.getOrCreateSector(task.sectorX, task.sectorZ);

			if (sector.corrupted) continue;
			if (sector.regenBlockedUntil > now && !hasLifeSource(d)) continue;
			if (d.treeDestroyed && task.fromTree && !hasLifeSource(d)) continue;

			BlockPos pos = new BlockPos(task.x, task.y, task.z);

			// В священной поляне НЕ восстанавливаем обычную растительность/лес,
			// но core/source должны оставаться живыми
			if (isInsideSanctuaryClearing(d, pos) && !task.coreBlock) {
				it.remove();
				d.removeRegrowTask(task);
				continue;
			}

			BlockState current = level.getBlockState(pos);
			if (!isReplaceableForRegrow(current)) {
				it.remove();
				d.removeRegrowTask(task);
				continue;
			}

			Block block = BuiltInRegistries.BLOCK.get(ResourceLocation.parse(task.blockId));
			if (block == null || block.defaultBlockState().isAir()) {
				it.remove();
				d.removeRegrowTask(task);
				continue;
			}

			BlockState state = block.defaultBlockState();
			if (state.hasProperty(LeavesBlock.PERSISTENT)) state = state.setValue(LeavesBlock.PERSISTENT, true);

			level.setBlock(pos, state, 3);

			if (task.coreBlock) {
				d.treeCoreHealth = Math.min(d.treeCoreMaxHealth, d.treeCoreHealth + (hasRealFountain(d) ? 3.0 : 1.0));
				if (d.treeCoreHealth > 0.0) d.treeDestroyed = false;
			}

			it.remove();
			d.removeRegrowTask(task);
			restored++;
		}
	}

	public static void syncSourceStructure(ServerLevel level, FairyForestSavedData d) {
		if (!d.forestPlanted) return;
		if (!isChunkLoaded(level, d.centerX, d.centerZ)) return;

		BlockPos cupPos = new BlockPos(d.centerX, d.centerY, d.centerZ);
		BlockState ringState = hasRealFountain(d)
			? SinsModFairyForestContent.FOUNTAIN_PINK_LIQUID.get().defaultBlockState()
			: Blocks.WATER.defaultBlockState();

		for (int dx = -2; dx <= 2; dx++) {
			for (int dz = -2; dz <= 2; dz++) {
				BlockPos basinPos = new BlockPos(d.centerX + dx, d.centerY - 1, d.centerZ + dz);
				level.setBlock(basinPos, ringState, 3);
			}
		}

		if (hasRealFountain(d)) {
			BlockState cupState = level.getBlockState(cupPos);
			if (cupState.isAir()
				|| cupState.is(Blocks.SHORT_GRASS)
				|| cupState.is(Blocks.TALL_GRASS)
				|| cupState.is(Blocks.FERN)
				|| cupState.is(Blocks.LARGE_FERN)
				|| cupState.is(BlockTags.LEAVES)
				|| cupState.is(BlockTags.LOGS)
				|| cupState.is(Blocks.PINK_PETALS)
				|| cupState.is(Blocks.MOSS_CARPET)
				|| cupState.is(Blocks.WATER)
				|| cupState.is(SinsModFairyForestContent.FOUNTAIN_CHALICE.get())) {
				level.setBlock(cupPos, SinsModFairyForestContent.FOUNTAIN_CHALICE.get().defaultBlockState(), 3);
			}
		} else {
			BlockState cupState = level.getBlockState(cupPos);
			if (cupState.is(SinsModFairyForestContent.FOUNTAIN_CHALICE.get())) {
				level.setBlock(cupPos, Blocks.AIR.defaultBlockState(), 3);
			}
		}
	}

	public static void damageTreeCore(ServerLevel level, double amount) {
		FairyForestSavedData d = data(level);
		d.treeCoreHealth -= Math.max(0.0, amount);
		if (d.treeCoreHealth <= 0.0) {
			d.treeCoreHealth = 0.0;
			d.treeDestroyed = true;
		}
		d.markDirtySync();
	}

	public static void addCorruption(ServerLevel level, double amount) {
		FairyForestSavedData d = data(level);
		d.corruption = Mth.clamp(d.corruption + Math.max(0.0, amount), 0.0, 1000.0);
		d.markDirtySync();
	}

	public static void reduceCorruption(ServerLevel level, double amount) {
		FairyForestSavedData d = data(level);
		d.corruption = Mth.clamp(d.corruption - Math.max(0.0, amount), 0.0, 1000.0);
		d.markDirtySync();
	}

	public static boolean isInsideForest(ServerLevel level, BlockPos pos) {
		FairyForestSavedData d = data(level);
		if (!d.forestPlanted) return false;
		double dx = pos.getX() - d.centerX;
		double dz = pos.getZ() - d.centerZ;
		return dx * dx + dz * dz <= (double) d.radiusBlocks * d.radiusBlocks;
	}

	public static boolean hasForestAccess(ServerPlayer player, ServerLevel level) {
		FairyForestSavedData d = data(level);
		if (isFairyPlayer(player)) return true;
		return d.accessMode == ACCESS_OPEN;
	}

	public static boolean hasLifeSource(ServerLevel level) {
		return hasLifeSource(data(level));
	}

	public static boolean hasLifeSource(FairyForestSavedData d) {
		return d.forestPlanted && (hasRealFountain(d) || d.bloodNourishment > 0.0);
	}

	public static boolean hasRealFountain(FairyForestSavedData d) {
		return d.forestPlanted && d.fountainPresent && d.fountainFluidCurrent > 0.0;
	}

	public static String getSourceState(FairyForestSavedData d) {
		if (!d.forestPlanted) return "None";
		if (hasRealFountain(d)) return "Present";
		if (d.bloodNourishment > 0.0) return "SupportedByBlood";
		if (d.fountainConsumed) return "Consumed";
		return "CarriedAwayOrMissing";
	}

	public static boolean isCoreBlock(ServerLevel level, BlockPos pos, BlockState state) {
		FairyForestSavedData d = data(level);
		if (!d.forestPlanted) return false;

		if (state.is(Blocks.CHERRY_LOG)) {
			int coreRadius = 4 + Mth.clamp((int) (d.treeLevelCurrent / 150.0), 0, 5);
			int maxCoreY = d.centerY + Math.max(16, Math.min(36, d.centralTrunkBuiltHeight / 2 + 12));

			if (pos.getY() < d.centerY || pos.getY() > maxCoreY) return false;

			double dx = pos.getX() - d.centerX;
			double dz = pos.getZ() - d.centerZ;
			double dist2 = dx * dx + dz * dz;
			return dist2 <= (double) coreRadius * coreRadius;
		}

		return false;
	}

	public static boolean isFountainBlock(ServerLevel level, BlockPos pos, BlockState state) {
		FairyForestSavedData d = data(level);
		if (!d.forestPlanted) return false;

		if (state.is(SinsModFairyForestContent.FOUNTAIN_CHALICE.get())) {
			return pos.getX() == d.centerX && pos.getY() == d.centerY && pos.getZ() == d.centerZ;
		}

		if (state.is(SinsModFairyForestContent.FOUNTAIN_PINK_LIQUID.get())) {
			return Math.abs(pos.getX() - d.centerX) <= 2
				&& Math.abs(pos.getZ() - d.centerZ) <= 2
				&& pos.getY() == d.centerY - 1;
		}

		return false;
	}

	public static boolean isRegrowableBlock(BlockState state) {
		return state.is(BlockTags.LOGS)
			|| state.is(BlockTags.LEAVES)
			|| state.is(Blocks.PINK_PETALS)
			|| state.is(Blocks.MOSS_BLOCK)
			|| state.is(Blocks.MOSS_CARPET)
			|| state.is(Blocks.SHORT_GRASS)
			|| state.is(Blocks.TALL_GRASS)
			|| state.is(Blocks.FERN)
			|| state.is(Blocks.LARGE_FERN)
			|| state.is(SinsModFairyForestContent.FOUNTAIN_CHALICE.get())
			|| state.is(SinsModFairyForestContent.FOUNTAIN_PINK_LIQUID.get());
	}

	public static void queueRegrowBlock(ServerLevel level, BlockPos pos, BlockState oldState, boolean coreBlock, boolean fromTree) {
		if (oldState == null || oldState.isAir()) return;

		FairyForestSavedData d = data(level);
		if (d.hasRegrowTaskAt(pos)) return;

		boolean isLeaves = oldState.is(BlockTags.LEAVES);

		long delay;
		if (hasRealFountain(d)) {
			delay = coreBlock ? 20L * 4L : (isLeaves ? 10L : 20L);
		} else if (d.bloodNourishment > 0.0) {
			delay = coreBlock ? 20L * 18L : (isLeaves ? 20L * 2L : 20L * 6L);
		} else {
			delay = coreBlock ? 20L * 120L : (isLeaves ? 20L * 10L : 20L * 30L);
		}

		FairyForestSavedData.RegrowTask task = new FairyForestSavedData.RegrowTask();
		task.x = pos.getX();
		task.y = pos.getY();
		task.z = pos.getZ();
		task.blockId = BuiltInRegistries.BLOCK.getKey(oldState.getBlock()).toString();
		task.restoreAtTick = level.getGameTime() + delay;
		task.coreBlock = coreBlock;
		task.fromTree = fromTree;
		task.sectorX = floorSector(pos.getX(), d.centerX);
		task.sectorZ = floorSector(pos.getZ(), d.centerZ);

		d.addRegrowTask(task);

		FairyForestSavedData.SectorState s = d.getOrCreateSector(task.sectorX, task.sectorZ);
		s.damage += coreBlock ? 20.0 : 5.0;
		s.regenBlockedUntil = level.getGameTime() + (hasRealFountain(d) ? 20L : 20L * 5L);

		d.markDirtySync();
	}

	public static int floorSector(int blockCoord, int centerCoord) {
		return Mth.floor((blockCoord - centerCoord) / (double) SECTOR_SIZE);
	}

	public static BlockState getPreferredLogState() {
		return Blocks.CHERRY_LOG.defaultBlockState();
	}

	public static BlockState getPreferredCentralLeavesState() {
		BlockState leaves = Blocks.CHERRY_LEAVES.defaultBlockState();
		if (leaves.hasProperty(LeavesBlock.PERSISTENT)) leaves = leaves.setValue(LeavesBlock.PERSISTENT, true);
		return leaves;
	}

	public static BlockState getPreferredSacredLeavesState() {
		BlockState leaves = Blocks.CHERRY_LEAVES.defaultBlockState();
		if (leaves.hasProperty(LeavesBlock.PERSISTENT)) leaves = leaves.setValue(LeavesBlock.PERSISTENT, true);
		return leaves;
	}

	public static BlockState getPreferredSanctumPlant() {
		return Blocks.MOSS_CARPET.defaultBlockState();
	}

	public static BlockState getPreferredGrovePlant() {
		return Blocks.PINK_PETALS.defaultBlockState();
	}

	public static boolean isChunkLoaded(ServerLevel level, int x, int z) {
		return level.hasChunk(x >> 4, z >> 4);
	}

	public static boolean isFairyPlayer(Player player) {
		return player.getData(SinsModVariables.PLAYER_VARIABLES).Fairy == 1.0;
	}

	public static boolean hasFountainImmortality(Player player) {
		return player.getData(SinsModVariables.PLAYER_VARIABLES).fontainimmortal == 1.0;
	}

	public static String getAccessModeName(int mode) {
		return switch (mode) {
			case ACCESS_OPEN -> "Открыт";
			case ACCESS_CLOSED -> "Закрыт";
			default -> "Неизвестно";
		};
	}

	private static boolean isValidSeedGround(BlockState state) {
		return state.is(Blocks.GRASS_BLOCK)
			|| state.is(Blocks.DIRT)
			|| state.is(Blocks.COARSE_DIRT)
			|| state.is(Blocks.ROOTED_DIRT)
			|| state.is(Blocks.MOSS_BLOCK)
			|| state.is(Blocks.PODZOL);
	}

	private static boolean hasNearbyPlayer(ServerLevel level, int x, int y, int z, int radius) {
		double radiusSq = (double) radius * radius;
		for (ServerPlayer player : level.players()) {
			if (player == null || player.isSpectator()) continue;
			double dx = player.getX() - x;
			double dy = player.getY() - y;
			double dz = player.getZ() - z;
			if (dx * dx + dy * dy + dz * dz <= radiusSq) return true;
		}
		return false;
	}

	private static double computeCoreMaxHealth(FairyForestSavedData d) {
		double sourceLevel = Math.max(d.treeLevelCurrent, d.treeLevelTarget);
		return 500.0 + sourceLevel * 2.0;
	}

	private static double computeServerBattlePower(ServerPlayer player) {
		SinsModVariables.PlayerVariables vars = player.getData(SinsModVariables.PLAYER_VARIABLES);

		double bp = Math.round(
			vars.max_mana
				+ vars.Resistans * 100.0
				+ vars.Strength * 100.0
				+ vars.Health * 100.0
				+ vars.Speed * 100.0
				+ vars.Level * 100.0
				+ vars.Intelegent * 100.0
		);

		if (vars.BP != bp) {
			vars.BP = bp;
			vars.markSyncDirty();
		}

		return bp;
	}

	private static boolean isReplaceableForRegrow(BlockState state) {
		return state.isAir()
			|| state.is(Blocks.SHORT_GRASS)
			|| state.is(Blocks.TALL_GRASS)
			|| state.is(Blocks.FERN)
			|| state.is(Blocks.LARGE_FERN)
			|| state.is(Blocks.VINE)
			|| state.is(BlockTags.FLOWERS)
			|| state.is(BlockTags.LEAVES)
			|| state.is(Blocks.PINK_PETALS)
			|| state.is(Blocks.MOSS_CARPET)
			|| state.is(Blocks.WATER);
	}

	private static double approach(double cur, double target, double maxStep) {
		double d = target - cur;
		if (Math.abs(d) <= maxStep) return target;
		return cur + Math.signum(d) * maxStep;
	}

	private static int desiredTrunkBaseRadius(FairyForestSavedData d) {
		return 10 + Mth.clamp((int) (d.treeLevelCurrent / 30.0), 0, 33);
	}

	private static int desiredSanctumRadius(FairyForestSavedData d) {
		return desiredTrunkBaseRadius(d) + 18 + d.treeTierCurrent * 4;
	}
}