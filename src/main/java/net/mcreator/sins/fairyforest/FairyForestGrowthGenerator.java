package net.mcreator.sins.fairyforest;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;

import java.util.Iterator;
import java.util.concurrent.ThreadLocalRandom;

public class FairyForestGrowthGenerator {

	private static final ThreadLocalRandom RNG = ThreadLocalRandom.current();

	private static final int BRANCH_SLOT_COUNT = 10;

	// Центральное древо — листва растёт быстро
	private static final int MAX_LEAVES_PER_TICK = 80;

	// Внешний лес
	private static final int OUTER_TREE_LEAVES_PER_TICK = 26;
	private static final int MAX_WOOD_PER_TICK = 10;

	private static final double BASE_TREE_HEIGHT = 58.0;
	private static final double TREE_HEIGHT_PER_LEVEL = 0.16;
	private static final int BASE_TRUNK_RADIUS = 10;
	private static final int MAX_TRUNK_RADIUS_BONUS = 33;
	private static final double TRUNK_RADIUS_PER_LEVEL = 30.0;

	// Стили внешних деревьев
	private static final int STYLE_TALL_STRAIGHT = 0;
	private static final int STYLE_LEANING = 1;
	private static final int STYLE_ROOTED_WIDE = 2;
	private static final int STYLE_CHERRY_BLOOM = 3;
	private static final int STYLE_OLD_BENT = 4;
	private static final int STYLE_DENSE_FOREST = 5;
	private static final int STYLE_STUMP = 6;

public static void tickCentralTree(ServerLevel level, FairyForestSavedData d, long now) {
	if (d.treeDestroyed) return;
	if (d.treeTierCurrent <= 0) return;
	if (!FairyForestManager.isChunkLoaded(level, d.centerX, d.centerZ)) return;

	BlockState log = FairyForestManager.getPreferredLogState();
	BlockState leaves = FairyForestManager.getPreferredCentralLeavesState();

	double progress = Mth.clamp(d.treeLevelCurrent / 1000.0, 0.0, 1.0);
	double growthSpeed = centralGrowthSpeedFactor(d);

	int targetHeight = getPlannedTreeHeight(d);
	int targetBaseRadius = desiredTrunkBaseRadius(d);
	int targetTopRadius = Math.max(5, targetBaseRadius - 6);
	int targetInnerRadius = desiredInnerBaseRadius(d);
	int targetHollowHeight = desiredHollowHeight(d);
	int targetEntranceWidth = desiredEntranceWidth(d);
	int targetEntranceHeight = desiredEntranceHeight(d);
	int targetEntranceDepth = targetBaseRadius + 16;

	int targetRootCount = 10 + d.treeTierCurrent + Mth.clamp((int) (d.treeLevelCurrent / 180.0), 0, 7);
	int targetBranchCount = Math.min(BRANCH_SLOT_COUNT, 7 + d.treeTierCurrent + Mth.clamp((int) (d.treeLevelCurrent / 180.0), 0, 5));
	int targetBranchReach = desiredBranchReach(d);

	int targetCrownRadius = desiredCrownRadius(d);
	int targetCrownThickness = getPlannedCrownThickness(d);

	int trunkLayersPerTick = Math.min(MAX_WOOD_PER_TICK, Math.max(2, Mth.floor(growthSpeed * 3.2)));

	for (int i = 0; i < trunkLayersPerTick; i++) {
		if (d.centralTrunkBuiltHeight >= targetHeight) break;
		int y = d.centerY + d.centralTrunkBuiltHeight;
		buildCentralTrunkLayerOrganic(level, d, y, targetHeight, targetBaseRadius, targetTopRadius, targetInnerRadius, targetHollowHeight, log);
		d.centralTrunkBuiltHeight++;
	}

	if (d.centralTrunkBuiltHeight > 0) {
		int refinePasses = Math.min(8, 2 + (int) Math.floor(growthSpeed * 1.5));
		for (int i = 0; i < refinePasses; i++) {
			int layer = d.centralTrunkRefineCursor % Math.max(1, d.centralTrunkBuiltHeight);
			int y = d.centerY + layer;
			refineCentralTrunkLayer(level, d, y, targetHeight, targetBaseRadius, targetTopRadius, targetInnerRadius, targetHollowHeight, log);
			d.centralTrunkRefineCursor++;
		}
	}

	if (progress >= 0.12 && d.centralInteriorCarvedHeight < Math.min(targetHollowHeight, Math.max(0, d.centralTrunkBuiltHeight - 3))) {
		int interiorPasses = Math.max(2, Mth.floor(growthSpeed * 1.6));
		for (int i = 0; i < interiorPasses; i++) {
			if (d.centralInteriorCarvedHeight >= Math.min(targetHollowHeight, Math.max(0, d.centralTrunkBuiltHeight - 3))) break;
			carveInteriorLayer(level, d, d.centerY + 1 + d.centralInteriorCarvedHeight, targetHollowHeight, targetInnerRadius);
			d.centralInteriorCarvedHeight++;
		}
	}

	if (progress >= 0.22 && d.centralInteriorCarvedHeight >= Math.min(targetEntranceHeight, targetHollowHeight)) {
		int entranceSlicesPerTick = Math.max(2, Mth.floor(growthSpeed * 1.5));
		for (int i = 0; i < entranceSlicesPerTick; i++) {
			if (d.centralEntranceCarvedDepth >= targetEntranceDepth) break;
			carveEntranceSlice(level, d, d.centralEntranceCarvedDepth, targetEntranceWidth, targetEntranceHeight);
			d.centralEntranceCarvedDepth++;
		}
		shapeInnerFloor(level, d, targetInnerRadius);
		maintainEntranceClear(level, d, targetEntranceWidth, targetEntranceHeight, targetEntranceDepth);
	}

	if (progress >= 0.08 && d.centralTrunkBuiltHeight >= Math.max(10, targetHeight / 5)) {
		int rootSegmentsPerTick = Math.max(3, Mth.floor(growthSpeed * 1.8));
		for (int i = 0; i < rootSegmentsPerTick; i++) {
			if (d.centralRootIndex >= targetRootCount) break;
			int rootLength = desiredRootLength(d, d.centralRootIndex);
			buildRootSegmentOrganic(level, d, d.centralRootIndex, d.centralRootStep, rootLength, targetBaseRadius, now, log);
			trySpawnSecondaryCentralRoot(level, d, d.centralRootIndex, d.centralRootStep, rootLength, targetBaseRadius, now, log);
			d.centralRootStep++;
			if (d.centralRootStep > rootLength) {
				d.centralRootStep = 0;
				d.centralRootIndex++;
			}
		}
	}

	if (progress >= 0.30 && d.centralTrunkBuiltHeight >= targetHeight / 2) {
		int shoulderPasses = Math.max(2, Mth.floor(growthSpeed));
		for (int i = 0; i < shoulderPasses; i++) {
			placeUpperTrunkShoulder(level, d, targetHeight, targetBaseRadius, log);
		}
	}

	if (progress >= 0.36 && d.centralTrunkBuiltHeight >= (targetHeight * 2) / 3) {
		int branchSegmentsPerTick = Math.max(3, Mth.floor(growthSpeed * 1.7));
		for (int i = 0; i < branchSegmentsPerTick; i++) {
			if (d.centralBranchIndex >= targetBranchCount) break;
			int branchLength = desiredBranchLength(d, targetBranchReach, d.centralBranchIndex);
			buildBranchSegmentOrganic(level, d, d.centralBranchIndex, d.centralBranchStep, branchLength, targetHeight, targetBaseRadius, targetCrownThickness, now, log);
			tryBuildSecondaryBranchOrganic(level, d, d.centralBranchIndex, d.centralBranchStep, branchLength, targetHeight, targetBaseRadius, now, log);
			d.centralBranchStep++;
			if (d.centralBranchStep > branchLength) {
				d.centralBranchStep = 0;
				d.centralBranchIndex++;
			}
		}
	}

	boolean trunkDone = d.centralTrunkBuiltHeight >= targetHeight;
	boolean branchesDone = d.centralBranchIndex >= targetBranchCount;
	boolean allowLeavesNow = trunkDone && branchesDone;

	if (allowLeavesNow && progress >= 0.52) {
		placeCentralLeavesTick(level, d, targetHeight, targetCrownRadius, targetCrownThickness, now, leaves);
		placeUpperTransitionLeaves(level, d, targetHeight, targetBaseRadius, targetCrownRadius, targetCrownThickness, leaves);
		placeBridgeLeaves(level, d, targetHeight, targetBaseRadius, targetCrownRadius, leaves);
	}

	if (allowLeavesNow && progress >= 0.76) {
		pruneLowerCrownTick(level, d, targetHeight, targetCrownRadius, targetCrownThickness);
		maintainEntranceClear(level, d, targetEntranceWidth, targetEntranceHeight, targetEntranceDepth);
	}
}

	private static void placeCentralLeavesTick(ServerLevel level, FairyForestSavedData d, int targetHeight, int crownRadius, int crownThickness, long now, BlockState leaves) {
		int crownY = d.centerY + targetHeight + 5;
		int placed = 0;

		for (int attempt = 0; attempt < 320 && placed < MAX_LEAVES_PER_TICK; attempt++) {
			double angle = RNG.nextDouble() * Math.PI * 2.0;
			double radialNorm = RNG.nextDouble();

			// Более живая форма: плотнее центр, рванее край
			double radial = crownRadius * Math.sqrt(radialNorm) * 0.96;
			int dx = Mth.floor(Math.cos(angle) * radial);
			int dz = Mth.floor(Math.sin(angle) * radial);

			int dy;
			if (RNG.nextFloat() < 0.50f) {
				dy = RNG.nextInt(-crownThickness / 2, crownThickness + 1);
			} else {
				dy = RNG.nextInt(-crownThickness, crownThickness + 1);
			}

			int x = d.centerX + dx;
			int y = crownY + dy;
			int z = d.centerZ + dz;

			if (!FairyForestManager.isChunkLoaded(level, x, z)) continue;

			BlockPos pos = new BlockPos(x, y, z);
			BlockState current = level.getBlockState(pos);
			if (!canReplaceForLeaves(current)) continue;
			if (!hasAdjacentSupport(level, pos)) continue;

			level.setBlock(pos, leaves, 3);
			placed++;
			d.centralCrownBlobCount++;

			// Быстрый дополнительный рост рядом, но без жирных blob-кусков
			if (placed < MAX_LEAVES_PER_TICK && RNG.nextFloat() < 0.24f) {
				BlockPos extra = pos.offset(
					RNG.nextInt(-1, 2),
					RNG.nextInt(-1, 2),
					RNG.nextInt(-1, 2)
				);

				if (!extra.equals(pos) && FairyForestManager.isChunkLoaded(level, extra.getX(), extra.getZ())) {
					BlockState extraState = level.getBlockState(extra);
					if (canReplaceForLeaves(extraState) && hasAdjacentSupport(level, extra)) {
						level.setBlock(extra, leaves, 3);
						placed++;
						d.centralCrownBlobCount++;
					}
				}
			}

			// Свисающие края
			if (placed < MAX_LEAVES_PER_TICK && RNG.nextFloat() < 0.14f) {
				placeCentralLeafDrip(level, pos, leaves);
			}
		}
	}

	private static void placeCentralLeafDrip(ServerLevel level, BlockPos from, BlockState leaves) {
		int length = 1 + RNG.nextInt(3);
		BlockPos cursor = from.below();
		for (int i = 0; i < length; i++) {
			if (!FairyForestManager.isChunkLoaded(level, cursor.getX(), cursor.getZ())) break;
			BlockState current = level.getBlockState(cursor);
			if (!canReplaceForLeaves(current)) break;
			level.setBlock(cursor, leaves, 3);
			cursor = cursor.below();
		}
	}

	private static boolean hasAdjacentSupport(ServerLevel level, BlockPos pos) {
		for (int dx = -1; dx <= 1; dx++) {
			for (int dy = -1; dy <= 1; dy++) {
				for (int dz = -1; dz <= 1; dz++) {
					if (dx == 0 && dy == 0 && dz == 0) continue;
					BlockState neighbor = level.getBlockState(pos.offset(dx, dy, dz));
					if (neighbor.is(BlockTags.LOGS) || neighbor.is(BlockTags.LEAVES)) {
						return true;
					}
				}
			}
		}
		return false;
	}

	private static void pruneLowerCrownTick(ServerLevel level, FairyForestSavedData d, int targetHeight, int crownRadius, int crownThickness) {
		int crownY = d.centerY + targetHeight + 5;
		int minY = crownY - crownThickness - 2;
		int maxY = crownY;
		int pruned = 0;

		for (int attempt = 0; attempt < 8 && pruned < 4; attempt++) {
			int y = minY + RNG.nextInt(maxY - minY + 1);
			double rel = (y - minY) / (double) Math.max(1, maxY - minY);
			double bowlRadius = crownRadius * (0.08 + rel * 0.14);

			double angle = RNG.nextDouble() * Math.PI * 2.0;
			double dist = RNG.nextDouble() * bowlRadius;

			int dx = Mth.floor(Math.cos(angle) * dist);
			int dz = Mth.floor(Math.sin(angle) * dist);

			BlockPos pos = new BlockPos(d.centerX + dx, y, d.centerZ + dz);

			if (!FairyForestManager.isChunkLoaded(level, pos.getX(), pos.getZ())) continue;

			BlockState state = level.getBlockState(pos);
			if (state.is(BlockTags.LEAVES)) {
				level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
				pruned++;
			}
		}
	}

	private static void trySpawnSecondaryCentralRoot(ServerLevel level, FairyForestSavedData d, int rootIndex, int step, int length, int baseRadius, long now, BlockState log) {
		if (step < 3) return;
		if (step >= length - 2) return;
		if (step % 5 != 0) return;
		if (RNG.nextFloat() > 0.18f) return;

		double angle = (Math.PI * 2.0 * rootIndex) / Math.max(1, 8 + rootIndex % 3 + d.treeTierCurrent) + ((rootIndex % 2 == 0) ? 0.14 : -0.12);
		double sideAngle = angle + (RNG.nextBoolean() ? 0.72 : -0.72);
		double t = step / (double) Math.max(1, length);

		double px = d.centerX + Math.cos(angle) * (baseRadius * 0.6 + step);
		double py = d.centerY + 1 + Math.sin(t * Math.PI) * 0.7 - t * 1.4;
		double pz = d.centerZ + Math.sin(angle) * (baseRadius * 0.6 + step);

		int branchLen = 2 + RNG.nextInt(3);
		for (int i = 0; i < branchLen; i++) {
			double bx = px + Math.cos(sideAngle) * i;
			double by = py - i * 0.35;
			double bz = pz + Math.sin(sideAngle) * i;
			placeLogBlob(level, bx, by, bz, 1, 1, 1, log);
		}
	}

	public static void tickOuterForest(ServerLevel level, FairyForestSavedData d, long now) {
		if (d.forestTierCurrent <= 0) return;
		if (d.centralTrunkBuiltHeight < Math.max(12, getPlannedTreeHeight(d) - 4)) return;
		if (d.centralBranchIndex < Math.max(1, Math.min(3, 6 + d.treeTierCurrent))) return;
		if (d.centralCrownBlobCount < Math.max(18, desiredCrownLeafCount(d) / 10)) return;

		processGrowingOuterTrees(level, d, now);

		double forestPower = Mth.clamp(d.forestLevelCurrent / 1000.0, 0.0, 1.0);
		if (forestPower <= 0.0) return;

		int maxQueuedTrees = 28 + d.forestTierCurrent * 18;
		if (d.growingOuterTrees.size() >= maxQueuedTrees) return;

		int sanctumRadius = FairyForestManager.getSanctuaryClearingRadius(d);
		double unlockedRadius = sanctumRadius + (d.radiusBlocks - sanctumRadius) * Math.sqrt(forestPower);
		double sacredGroveRadius = Math.min(unlockedRadius, sanctumRadius + 120.0);

		int spawnAttempts = 4 + d.forestTierCurrent + (forestPower >= 0.78 ? 2 : 1);
		for (int i = 0; i < spawnAttempts; i++) {
			if (d.growingOuterTrees.size() >= maxQueuedTrees) break;

			double angle = RNG.nextDouble() * Math.PI * 2.0;
			double minR = sanctumRadius + 12.0;
			double maxR = Math.max(minR + 2.0, unlockedRadius);

			double r = minR + Math.sqrt(RNG.nextDouble()) * (maxR - minR);

			int x = d.centerX + Mth.floor(Math.cos(angle) * r);
			int z = d.centerZ + Mth.floor(Math.sin(angle) * r);

			if (!FairyForestManager.isChunkLoaded(level, x, z)) continue;

			double dx = x - d.centerX;
			double dz = z - d.centerZ;
			double dist = Math.sqrt(dx * dx + dz * dz);

			// Не растим деревья в святой поляне
			if (dist < sanctumRadius) continue;
			if (FairyForestManager.isInsideSanctuaryClearing(d, new BlockPos(x, d.centerY, z))) continue;
			if (isInsideEntranceGlade(d, x, z, desiredTrunkBaseRadius(d))) continue;

			int sx = FairyForestManager.floorSector(x, d.centerX);
			int sz = FairyForestManager.floorSector(z, d.centerZ);
			FairyForestSavedData.SectorState sector = d.getOrCreateSector(sx, sz);
			if (sector.tierCurrent <= 0) continue;
			if (sector.corrupted) continue;

			int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
			BlockPos ground = new BlockPos(x, y - 1, z);
			BlockPos trunkBase = ground.above();

			BlockState groundState = level.getBlockState(ground);
			if (!isValidGround(groundState)) continue;

			boolean sacredZone = dist < sacredGroveRadius;
			double localSizeFactor = Mth.clamp((dist - sanctumRadius) / Math.max(8.0, unlockedRadius - sanctumRadius), 0.0, 1.0);

			int plannedTrunkWidth = estimatePlannedTrunkWidth(d.cachedKingBP);
			int minSpacing = (sacredZone ? 9 : 8) + plannedTrunkWidth * 2 + Mth.floor(forestPower * 3.0);

			if (hasNearbyGrowingOuterTree(d, x, z, minSpacing + 2)) continue;

			FairyForestSavedData.GrowingOuterTree task = createOuterTreeTask(d, trunkBase, sector.tierCurrent, forestPower, localSizeFactor, sacredZone, sx, sz);
			if (task != null) d.growingOuterTrees.add(task);

			// Иногда добавляем лесные детали рядом
			if (RNG.nextFloat() < 0.22f) {
				spawnForestFloorDecoration(level, d, trunkBase);
			}
		}
	}

	private static double centralGrowthSpeedFactor(FairyForestSavedData d) {
		double norm = Mth.clamp(d.treeLevelTarget / 1000.0, 0.0, 1.0);
		double sourceBonus = FairyForestManager.hasRealFountain(d) ? 0.45 : (d.bloodNourishment > 0.0 ? 0.20 : 0.0);
		return Mth.clamp(1.60 + norm * 2.20 + sourceBonus, 1.20, 5.50);
	}

	private static void buildCentralTrunkLayerOrganic(ServerLevel level, FairyForestSavedData d, int y, int targetHeight, int baseRadius, int topRadius, int innerRadius, int hollowHeight, BlockState log) {
		double t = (y - d.centerY) / (double) Math.max(1, targetHeight);
		double outer = Mth.lerp((float) t, baseRadius, topRadius);
		outer += (1.0 - t) * 4.1;
		outer += Math.sin(t * Math.PI * 2.3) * 0.55;

		double inner = 0.0;
		if (y <= d.centerY + hollowHeight) {
			double innerT = (y - d.centerY) / (double) Math.max(1, hollowHeight);
			inner = Mth.lerp((float) innerT, innerRadius, Math.max(3, innerRadius - 3));
		}

		int r = Mth.ceil(outer + 3.0);
		for (int dx = -r; dx <= r; dx++) {
			for (int dz = -r; dz <= r; dz++) {
				double dist = Math.sqrt(dx * dx + dz * dz);
				double n = coordNoise(d.centerX + dx, y, d.centerZ + dz) * 1.0;
				double edgeNoise = noise01(d.centerX + dx * 2, y + 17, d.centerZ + dz * 2);
				double shellOuter = outer + n;
				double shellInner = Math.max(0.0, inner - 0.35 + n * 0.12);

				if (t >= 0.92 && dist >= shellOuter - 1.1 && edgeNoise > 0.82) {
					shellOuter += 0.85;
				}

				if (dist <= shellOuter && dist >= shellInner) {
					setWood(level, new BlockPos(d.centerX + dx, y, d.centerZ + dz), log);
					if (t >= 0.94 && dist >= shellOuter - 1.0 && edgeNoise > 0.90 && y < d.centerY + targetHeight + 2) {
						trySetSoft(level, new BlockPos(d.centerX + dx, y + 1, d.centerZ + dz), log);
					}
				}
			}
		}
	}

	private static void refineCentralTrunkLayer(ServerLevel level, FairyForestSavedData d, int y, int targetHeight, int baseRadius, int topRadius, int innerRadius, int hollowHeight, BlockState log) {
		double t = (y - d.centerY) / (double) Math.max(1, targetHeight);
		double outer = Mth.lerp((float) t, baseRadius, topRadius);
		outer += (1.0 - t) * 4.1;
		outer += Math.sin(t * Math.PI * 2.3) * 0.55;

		double inner = 0.0;
		if (y <= d.centerY + hollowHeight) {
			double innerT = (y - d.centerY) / (double) Math.max(1, hollowHeight);
			inner = Mth.lerp((float) innerT, innerRadius, Math.max(3, innerRadius - 3));
		}

		int r = Mth.ceil(outer + 2.0);
		for (int dx = -r; dx <= r; dx++) {
			for (int dz = -r; dz <= r; dz++) {
				double dist = Math.sqrt(dx * dx + dz * dz);
				double n = coordNoise(d.centerX + dx, y, d.centerZ + dz) * 1.0;
				double edgeNoise = noise01(d.centerX + dx * 2, y + 17, d.centerZ + dz * 2);
				double shellOuter = outer + n;
				double shellInner = Math.max(0.0, inner - 0.35 + n * 0.12);

				if (t >= 0.92 && dist >= shellOuter - 1.1 && edgeNoise > 0.82) {
					shellOuter += 0.85;
				}

				if (dist <= shellOuter && dist >= shellInner) {
					setWood(level, new BlockPos(d.centerX + dx, y, d.centerZ + dz), log);
				}
			}
		}
	}

	private static void carveInteriorLayer(ServerLevel level, FairyForestSavedData d, int y, int hollowHeight, int innerRadius) {
		double innerT = (y - d.centerY) / (double) Math.max(1, hollowHeight);
		double inner = Mth.lerp((float) innerT, innerRadius - 0.2f, Math.max(3, innerRadius - 3));

		int r = Mth.ceil(inner + 1.0);
		for (int dx = -r; dx <= r; dx++) {
			for (int dz = -r; dz <= r; dz++) {
				double dist = Math.sqrt(dx * dx + dz * dz);
				double n = coordNoise(d.centerX + dx, y, d.centerZ + dz) * 0.25;
				if (dist <= inner + n) {
					clearInteriorBlock(level, new BlockPos(d.centerX + dx, y, d.centerZ + dz));
				}
			}
		}
	}

	private static void carveEntranceSlice(ServerLevel level, FairyForestSavedData d, int depth, int entranceWidth, int entranceHeight) {
		for (int y = d.centerY + 1; y <= d.centerY + entranceHeight; y++) {
			int relY = y - d.centerY;
			double widthHere = (entranceWidth / 2.0) + 1.5 - Math.pow(relY / (double) Math.max(1, entranceHeight), 1.5) * 1.35;
			for (int dx = -entranceWidth - 1; dx <= entranceWidth + 1; dx++) {
				double n = coordNoise(d.centerX + dx, y, d.centerZ + depth) * 0.35;
				if (Math.abs(dx) <= widthHere + n) {
					clearInteriorBlock(level, new BlockPos(d.centerX + dx, y, d.centerZ + depth));
				}
			}
		}
	}

	private static void maintainEntranceClear(ServerLevel level, FairyForestSavedData d, int entranceWidth, int entranceHeight, int entranceDepth) {
		int clearDepthLimit = entranceDepth + 3;
		for (int y = d.centerY + 1; y <= d.centerY + entranceHeight + 3; y++) {
			for (int dz = 0; dz <= clearDepthLimit; dz++) {
				double width = (entranceWidth / 2.0) + 2.5 - (dz / (double) Math.max(1, entranceDepth + 3));
				for (int dx = -entranceWidth - 3; dx <= entranceWidth + 3; dx++) {
					if (Math.abs(dx) <= width) {
						BlockPos pos = new BlockPos(d.centerX + dx, y, d.centerZ + dz);
						if (d.sanctuarySealBlocks != null && d.sanctuarySealBlocks.contains(pos.asLong())) continue;
						BlockState state = level.getBlockState(pos);
						if (state.is(BlockTags.LEAVES) || state.is(BlockTags.LOGS)) {
							level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
						}
					}
				}
			}
		}
	}

	private static void shapeInnerFloor(ServerLevel level, FairyForestSavedData d, int innerBaseRadius) {
		int y = d.centerY;
		for (int dx = -innerBaseRadius; dx <= innerBaseRadius; dx++) {
			for (int dz = -innerBaseRadius; dz <= innerBaseRadius; dz++) {
				if (Math.abs(dx) <= 1 && Math.abs(dz) <= 1) continue;
				double dist = Math.sqrt(dx * dx + dz * dz);
				if (dist > innerBaseRadius - 0.7) continue;

				BlockPos floorPos = new BlockPos(d.centerX + dx, y, d.centerZ + dz);
				BlockState state = level.getBlockState(floorPos);
				if (canReplaceFloor(state)) {
					if (coordNoise(floorPos.getX(), y, floorPos.getZ()) > -0.10) {
						level.setBlock(floorPos, Blocks.MOSS_BLOCK.defaultBlockState(), 3);
					} else {
						level.setBlock(floorPos, Blocks.ROOTED_DIRT.defaultBlockState(), 3);
					}
				}

				BlockPos above = floorPos.above();
				if (level.isEmptyBlock(above) && coordNoise(above.getX(), above.getY(), above.getZ()) > 0.74) {
					level.setBlock(above, FairyForestManager.getPreferredSanctumPlant(), 3);
				}
			}
		}
	}

	private static void buildRootSegmentOrganic(ServerLevel level, FairyForestSavedData d, int rootIndex, int step, int length, int baseRadius, long now, BlockState log) {
		double angle = (Math.PI * 2.0 * rootIndex) / Math.max(1, 8 + rootIndex % 3 + d.treeTierCurrent) + ((rootIndex % 2 == 0) ? 0.14 : -0.12);
		double dirX = Math.cos(angle);
		double dirZ = Math.sin(angle);
		double t = step / (double) Math.max(1, length);

		double side = (noise01(rootIndex * 31 + step, d.centerY + 7, (int) now + 3) - 0.5) * 1.4;
		double px = d.centerX + dirX * (baseRadius * 0.6 + step) - dirZ * side;
		double py = d.centerY + 1 + Math.sin(t * Math.PI) * 1.0 - t * 2.6 + (noise01(rootIndex * 9, step + d.centerY, d.centerZ) - 0.5) * 0.6;
		double pz = d.centerZ + dirZ * (baseRadius * 0.6 + step) + dirX * side;

		int rx = Math.max(1, Mth.floor((1.0 - t) * (baseRadius * 0.25 + 3.5)));
		int ry = Math.max(1, Mth.floor((1.0 - t) * 2.2) + 1);
		placeLogBlob(level, px, py, pz, rx + 1, ry, rx + 1, log);
	}

	private static void buildBranchSegmentOrganic(ServerLevel level, FairyForestSavedData d, int branchIndex, int branchStep, int branchLength, int targetHeight, int baseRadius, int crownThickness, long now, BlockState log) {
		double angle = (Math.PI * 2.0 * branchIndex) / BRANCH_SLOT_COUNT + ((branchIndex % 2 == 0) ? 0.16 : -0.10);
		double dirX = Math.cos(angle);
		double dirZ = Math.sin(angle);
		int startY = d.centerY + targetHeight - Math.max(8, crownThickness / 2 + 3);
		double t = branchStep / (double) Math.max(1, branchLength);

		double sway = (noise01(branchIndex * 19, branchStep + startY, (int) now + 17) - 0.5) * 2.2;
		double px = d.centerX + dirX * (baseRadius * 0.72 + branchStep) - dirZ * sway;
		double py = startY + t * (5.6 + crownThickness * 0.36) + Math.sin(t * Math.PI) * 1.3 + (noise01(branchIndex * 41, branchStep, d.centerZ) - 0.5) * 0.8;
		double pz = d.centerZ + dirZ * (baseRadius * 0.72 + branchStep) + dirX * sway;

		int rad = Math.max(1, Mth.floor((1.0 - t) * 3.2) + 1);
		placeLogBlob(level, px, py, pz, rad + 1, Math.max(1, rad / 2 + 1), rad + 1, log);
	}

	private static void processGrowingOuterTrees(ServerLevel level, FairyForestSavedData d, long now) {
		int maxAdvance = 5 + d.forestTierCurrent * 2 + Mth.clamp((int) (d.forestLevelCurrent / 220.0), 0, 5);
		Iterator<FairyForestSavedData.GrowingOuterTree> it = d.growingOuterTrees.iterator();
		int advanced = 0;

		while (it.hasNext() && advanced < maxAdvance) {
			FairyForestSavedData.GrowingOuterTree task = it.next();
			if (!FairyForestManager.isChunkLoaded(level, task.x, task.z)) continue;

			long interval = task.sacredZone ? 2L : 3L;
			if (now - task.lastGrowTick < interval) continue;

			advanceOuterTree(level, task);
			task.lastGrowTick = now;
			advanced++;

			if (task.stage >= totalStages(task)) {
				// После завершения иногда создаём лесной декор вокруг
				if (!task.isStump && RNG.nextFloat() < 0.35f) {
					spawnForestFloorDecoration(level, d, new BlockPos(task.x, task.y, task.z));
				}
				it.remove();
			}
		}
	}

	private static void advanceOuterTree(ServerLevel level, FairyForestSavedData.GrowingOuterTree task) {
		BlockState log = getBlockStateFromId(task.woodId, Blocks.CHERRY_LOG.defaultBlockState(), false);
		BlockState leaves = getBlockStateFromId(task.leavesId, Blocks.CHERRY_LEAVES.defaultBlockState(), true);

		if (task.isStump) {
			advanceStump(level, task, log, leaves);
			return;
		}

		// Сначала корни / основание
		int rootStages = Math.max(2, task.rootSpread);
		if (task.stage < rootStages) {
			placeOuterRoots(level, task, log, task.stage);
			task.stage++;
			return;
		}

		int trunkStage = task.stage - rootStages;
		if (trunkStage < task.targetHeight) {
			placeOuterTrunkLayerOrganic(level, task, log, trunkStage);
			task.stage++;
			return;
		}

		int leafStage = trunkStage - task.targetHeight;
		int totalLeafStages = task.canopyRadius * 2 + task.extraLobes + 8;

		if (leafStage < totalLeafStages) {
			placeOuterTreeLeafTick(level, task, leaves);
			if (task.hasVines && RNG.nextFloat() < 0.12f) {
				placeVineFromCanopy(level, task);
			}
			task.stage++;
			return;
		}

		task.stage = totalStages(task);
	}

	private static void advanceStump(ServerLevel level, FairyForestSavedData.GrowingOuterTree task, BlockState log, BlockState leaves) {
		int stumpHeight = Math.max(2, task.targetHeight / 3);

		if (task.stage < stumpHeight) {
			placeOuterTrunkLayerOrganic(level, task, log, task.stage);
			task.stage++;
			return;
		}

		int rel = task.stage - stumpHeight;
		if (rel < 6) {
			placeStumpTopDecoration(level, task, leaves);
			task.stage++;
			return;
		}

		task.stage = totalStages(task);
	}

	private static void placeOuterRoots(ServerLevel level, FairyForestSavedData.GrowingOuterTree task, BlockState log, int stage) {
		int rootCount = Math.max(3, task.rootSpread + 1);
		double centerX = task.x + (task.trunkWidth - 1) / 2.0;
		double centerZ = task.z + (task.trunkWidth - 1) / 2.0;

		for (int i = 0; i < rootCount; i++) {
			double angle = (Math.PI * 2.0 * i) / rootCount + (stage * 0.11);
			int len = 2 + task.rootSpread;
			for (int s = 0; s <= len; s++) {
				double t = s / (double) Math.max(1, len);
				int x = Mth.floor(centerX + Math.cos(angle) * s);
				int y = task.y + (s == 0 ? 0 : (t < 0.35 ? 0 : -1));
				int z = Mth.floor(centerZ + Math.sin(angle) * s);
				placeLogBlob(level, x, y, z, Math.max(1, task.trunkWidth / 2), 1, Math.max(1, task.trunkWidth / 2), log);
			}
		}
	}

private static void placeOuterTrunkLayerOrganic(ServerLevel level, FairyForestSavedData.GrowingOuterTree task, BlockState log, int layer) {
	int width = task.trunkWidth;

	int shiftX = 0;
	int shiftZ = 0;

	if (task.treeStyle == STYLE_LEANING || task.treeStyle == STYLE_OLD_BENT) {
		int every = task.treeStyle == STYLE_OLD_BENT ? 2 : 3;
		shiftX = (layer / every) * task.leanX;
		shiftZ = (layer / every) * task.leanZ;

		if (task.treeStyle == STYLE_OLD_BENT && layer > task.bendStart) {
			shiftX += (layer - task.bendStart) / 3 * task.leanX;
			shiftZ += (layer - task.bendStart) / 3 * task.leanZ;
		}
	}

	int y = task.y + layer;
	int baseX = task.x + shiftX;
	int baseZ = task.z + shiftZ;

	// Более толстое основание у сильных деревьев
	int bonusBulge = 0;
	if (task.trunkWidth >= 3 && layer < 4) bonusBulge = 1;
	if ((task.treeStyle == STYLE_ROOTED_WIDE || task.treeStyle == STYLE_OLD_BENT) && layer < 3) bonusBulge = 1;

	for (int dx = -bonusBulge; dx < width + bonusBulge; dx++) {
		for (int dz = -bonusBulge; dz < width + bonusBulge; dz++) {
			boolean insideMain = dx >= 0 && dz >= 0 && dx < width && dz < width;
			boolean edge = dx <= 0 || dz <= 0 || dx >= width - 1 || dz >= width - 1;

			if (!insideMain && bonusBulge > 0) {
				double cx = (width - 1) * 0.5;
				double cz = (width - 1) * 0.5;
				double dist = Math.sqrt((dx - cx) * (dx - cx) + (dz - cz) * (dz - cz));
				if (dist > width * 0.9 + 0.8) continue;
				if (RNG.nextFloat() < 0.35f) continue;
			}

			if (insideMain && !edge && layer > 1 && noise01(baseX + dx, y, baseZ + dz) < 0.42) continue;

			setWood(level, new BlockPos(baseX + dx, y, baseZ + dz), log);
		}
	}

	// Небольшие плечи/ветвевые выступы
	if ((task.treeStyle == STYLE_ROOTED_WIDE || task.treeStyle == STYLE_OLD_BENT || task.treeStyle == STYLE_DENSE_FOREST) && layer > 2 && layer < task.targetHeight - 2 && RNG.nextFloat() < 0.12f) {
		int side = RNG.nextInt(4);
		BlockPos extra;
		switch (side) {
			case 0 -> extra = new BlockPos(baseX - 1, y, baseZ + RNG.nextInt(0, width));
			case 1 -> extra = new BlockPos(baseX + width, y, baseZ + RNG.nextInt(0, width));
			case 2 -> extra = new BlockPos(baseX + RNG.nextInt(0, width), y, baseZ - 1);
			default -> extra = new BlockPos(baseX + RNG.nextInt(0, width), y, baseZ + width);
		}
		trySetSoft(level, extra, log);
	}
}

private static void placeOuterTreeLeafTick(ServerLevel level, FairyForestSavedData.GrowingOuterTree task, BlockState leaves) {
	int topY = task.y + task.targetHeight;
	int placed = 0;

	int stylePlaced = switch (task.treeStyle) {
		case STYLE_DENSE_FOREST -> OUTER_TREE_LEAVES_PER_TICK + 16;
		case STYLE_CHERRY_BLOOM -> OUTER_TREE_LEAVES_PER_TICK + 14;
		case STYLE_TALL_STRAIGHT -> OUTER_TREE_LEAVES_PER_TICK + 6;
		case STYLE_STUMP -> 6;
		default -> OUTER_TREE_LEAVES_PER_TICK + 10;
	};

	double centerX = task.x + (task.trunkWidth - 1) / 2.0 + task.crownOffsetX;
	double centerZ = task.z + (task.trunkWidth - 1) / 2.0 + task.crownOffsetZ;

	for (int attempt = 0; attempt < 260 && placed < stylePlaced; attempt++) {
		double angle = RNG.nextDouble() * Math.PI * 2.0;

		double radiusMul;
		int dySpread;
		switch (task.treeStyle) {
			case STYLE_TALL_STRAIGHT -> {
				radiusMul = 0.92;
				dySpread = task.canopyThickness + 4;
			}
			case STYLE_DENSE_FOREST -> {
				radiusMul = 1.10;
				dySpread = task.canopyThickness + 2;
			}
			case STYLE_CHERRY_BLOOM -> {
				radiusMul = 1.18;
				dySpread = task.canopyThickness + 3;
			}
			case STYLE_ROOTED_WIDE -> {
				radiusMul = 1.12;
				dySpread = task.canopyThickness + 3;
			}
			case STYLE_OLD_BENT -> {
				radiusMul = 1.05;
				dySpread = task.canopyThickness + 4;
			}
			default -> {
				radiusMul = 1.0;
				dySpread = task.canopyThickness + 3;
			}
		}

		double radial = task.canopyRadius * Math.sqrt(RNG.nextDouble()) * radiusMul;
		int dy = RNG.nextInt(-dySpread, dySpread + 1);

		int x = Mth.floor(centerX + Math.cos(angle) * radial);
		int y = topY + dy;
		int z = Mth.floor(centerZ + Math.sin(angle) * radial);

		if (!FairyForestManager.isChunkLoaded(level, x, z)) continue;

		BlockPos pos = new BlockPos(x, y, z);
		BlockState current = level.getBlockState(pos);
		if (!canReplaceForLeaves(current)) continue;
		if (!hasAdjacentSupport(level, pos)) continue;

		level.setBlock(pos, leaves, 3);
		placed++;

		// Уплотнение листвы — чтобы не было голых слоёв
		if (placed < stylePlaced && RNG.nextFloat() < 0.42f) {
			BlockPos extra = pos.offset(
				RNG.nextInt(-1, 2),
				RNG.nextInt(-1, 2),
				RNG.nextInt(-1, 2)
			);
			if (!extra.equals(pos) && FairyForestManager.isChunkLoaded(level, extra.getX(), extra.getZ())) {
				BlockState extraState = level.getBlockState(extra);
				if (canReplaceForLeaves(extraState) && hasAdjacentSupport(level, extra)) {
					level.setBlock(extra, leaves, 3);
					placed++;
				}
			}
		}

		// Свесы листвы для более живой формы
		if ((task.treeStyle == STYLE_CHERRY_BLOOM || task.treeStyle == STYLE_OLD_BENT || task.treeStyle == STYLE_DENSE_FOREST || task.treeStyle == STYLE_ROOTED_WIDE) && RNG.nextFloat() < 0.12f) {
			placeOuterLeafDrip(level, pos, leaves);
		}
	}
}

	private static void placeOuterLeafDrip(ServerLevel level, BlockPos from, BlockState leaves) {
		int length = 1 + RNG.nextInt(3);
		BlockPos cursor = from.below();
		for (int i = 0; i < length; i++) {
			if (!FairyForestManager.isChunkLoaded(level, cursor.getX(), cursor.getZ())) break;
			BlockState current = level.getBlockState(cursor);
			if (!canReplaceForLeaves(current)) break;
			level.setBlock(cursor, leaves, 3);
			cursor = cursor.below();
		}
	}

	private static void placeStumpTopDecoration(ServerLevel level, FairyForestSavedData.GrowingOuterTree task, BlockState leaves) {
		int topY = task.y + Math.max(2, task.targetHeight / 3);
		int baseX = task.x;
		int baseZ = task.z;

		if (RNG.nextFloat() < 0.60f) {
			BlockPos moss = new BlockPos(baseX, topY, baseZ);
			if (level.isEmptyBlock(moss) || canReplaceForLeaves(level.getBlockState(moss))) {
				level.setBlock(moss, leaves, 3);
			}
		}

		if (RNG.nextFloat() < 0.45f) {
			BlockPos carpet = new BlockPos(baseX, topY - 1, baseZ);
			BlockState floor = level.getBlockState(carpet);
			if (floor.is(BlockTags.LOGS) || floor.is(Blocks.MOSS_BLOCK)) {
				trySetSoft(level, carpet.above(), FairyForestManager.getPreferredGrovePlant());
			}
		}
	}

	private static void placeVineFromCanopy(ServerLevel level, FairyForestSavedData.GrowingOuterTree task) {
		double centerX = task.x + (task.trunkWidth - 1) / 2.0 + task.crownOffsetX;
		double centerZ = task.z + (task.trunkWidth - 1) / 2.0 + task.crownOffsetZ;
		int topY = task.y + task.targetHeight + task.canopyThickness;

		double angle = RNG.nextDouble() * Math.PI * 2.0;
		double radial = task.canopyRadius * (0.7 + RNG.nextDouble() * 0.4);

		int x = Mth.floor(centerX + Math.cos(angle) * radial);
		int z = Mth.floor(centerZ + Math.sin(angle) * radial);
		int y = topY - RNG.nextInt(0, 3);

		BlockPos anchor = new BlockPos(x, y, z);
		if (!FairyForestManager.isChunkLoaded(level, x, z)) return;
		if (!level.getBlockState(anchor).is(BlockTags.LEAVES)) return;

		Direction dir = switch (RNG.nextInt(4)) {
			case 0 -> Direction.NORTH;
			case 1 -> Direction.SOUTH;
			case 2 -> Direction.WEST;
			default -> Direction.EAST;
		};

		int length = 2 + RNG.nextInt(5);
		BlockPos cursor = anchor.below();
		for (int i = 0; i < length; i++) {
			if (!FairyForestManager.isChunkLoaded(level, cursor.getX(), cursor.getZ())) break;
			BlockState cur = level.getBlockState(cursor);
			if (!cur.isAir()) break;

			BlockState vine = Blocks.VINE.defaultBlockState();
			if (vine.hasProperty(VineBlock.NORTH)) vine = vine.setValue(VineBlock.NORTH, dir == Direction.NORTH);
			if (vine.hasProperty(VineBlock.SOUTH)) vine = vine.setValue(VineBlock.SOUTH, dir == Direction.SOUTH);
			if (vine.hasProperty(VineBlock.WEST)) vine = vine.setValue(VineBlock.WEST, dir == Direction.WEST);
			if (vine.hasProperty(VineBlock.EAST)) vine = vine.setValue(VineBlock.EAST, dir == Direction.EAST);

			level.setBlock(cursor, vine, 3);
			cursor = cursor.below();
		}
	}

private static FairyForestSavedData.GrowingOuterTree createOuterTreeTask(FairyForestSavedData d, BlockPos base, int tier, double forestPower, double sizeFactor, boolean sacredZone, int sx, int sz) {
	FairyForestSavedData.GrowingOuterTree task = new FairyForestSavedData.GrowingOuterTree();

	task.x = base.getX();
	task.y = base.getY();
	task.z = base.getZ();
	task.sacredZone = sacredZone;
	task.sectorX = sx;
	task.sectorZ = sz;
	task.lastGrowTick = 0L;

	int distBonus = Mth.floor(sizeFactor * 4.0);
	int powerBonus = Mth.floor(forestPower * 4.0);

	// Сильный король = толще деревья
	task.trunkWidth = rollTrunkWidth(d.cachedKingBP);
	if (d.cachedKingBP >= 30000.0 && RNG.nextFloat() < 0.30f) task.trunkWidth++;
	if (d.cachedKingBP >= 50000.0 && RNG.nextFloat() < 0.25f) task.trunkWidth++;

	int styleRoll = RNG.nextInt(100);
	if (styleRoll < 12) task.treeStyle = STYLE_TALL_STRAIGHT;
	else if (styleRoll < 27) task.treeStyle = STYLE_LEANING;
	else if (styleRoll < 42) task.treeStyle = STYLE_ROOTED_WIDE;
	else if (styleRoll < 58) task.treeStyle = STYLE_CHERRY_BLOOM;
	else if (styleRoll < 72) task.treeStyle = STYLE_OLD_BENT;
	else if (styleRoll < 92) task.treeStyle = STYLE_DENSE_FOREST;
	else task.treeStyle = STYLE_STUMP;

	if (sacredZone && RNG.nextFloat() < 0.45f) {
		task.treeStyle = STYLE_CHERRY_BLOOM;
	}

	task.isStump = task.treeStyle == STYLE_STUMP;
	task.rootSpread = 2 + RNG.nextInt(4);
	task.hasVines = (task.treeStyle == STYLE_OLD_BENT || task.treeStyle == STYLE_DENSE_FOREST || task.treeStyle == STYLE_ROOTED_WIDE) && RNG.nextFloat() < 0.32f;
	task.leanX = RNG.nextInt(-1, 2);
	task.leanZ = RNG.nextInt(-1, 2);
	task.bendStart = 3 + RNG.nextInt(5);
	task.crownOffsetX = RNG.nextInt(-2, 3);
	task.crownOffsetZ = RNG.nextInt(-2, 3);

	if ((task.treeStyle == STYLE_LEANING || task.treeStyle == STYLE_OLD_BENT) && task.leanX == 0 && task.leanZ == 0) {
		task.leanX = RNG.nextBoolean() ? 1 : -1;
	}

	switch (task.treeStyle) {
		case STYLE_TALL_STRAIGHT -> {
			task.woodId = keyOf(Blocks.BIRCH_LOG);
			task.leavesId = keyOf(Blocks.BIRCH_LEAVES);
			task.targetHeight = 17 + distBonus + powerBonus + RNG.nextInt(5);
			task.canopyRadius = 6 + distBonus;
			task.canopyThickness = 5 + Math.min(2, powerBonus / 2);
			task.extraLobes = 4 + RNG.nextInt(3);
		}
		case STYLE_LEANING -> {
			task.woodId = keyOf(Blocks.OAK_LOG);
			task.leavesId = keyOf(Blocks.OAK_LEAVES);
			task.targetHeight = 14 + distBonus + powerBonus + RNG.nextInt(4);
			task.canopyRadius = 7 + distBonus;
			task.canopyThickness = 5 + Math.min(2, powerBonus / 2);
			task.extraLobes = 5 + RNG.nextInt(3);
		}
		case STYLE_ROOTED_WIDE -> {
			task.woodId = sacredZone ? keyOf(Blocks.CHERRY_LOG) : keyOf(Blocks.DARK_OAK_LOG);
			task.leavesId = sacredZone ? keyOf(Blocks.CHERRY_LEAVES) : keyOf(Blocks.DARK_OAK_LEAVES);
			task.targetHeight = 13 + distBonus + powerBonus + RNG.nextInt(4);
			task.canopyRadius = 9 + distBonus;
			task.canopyThickness = 6 + Math.min(3, powerBonus / 2);
			task.extraLobes = 6 + RNG.nextInt(4);
			task.trunkWidth = Math.max(task.trunkWidth, 2);
		}
		case STYLE_CHERRY_BLOOM -> {
			task.woodId = keyOf(Blocks.CHERRY_LOG);
			task.leavesId = keyOf(Blocks.CHERRY_LEAVES);
			task.targetHeight = 12 + distBonus + powerBonus + RNG.nextInt(4);
			task.canopyRadius = 10 + distBonus;
			task.canopyThickness = 6 + Math.min(3, powerBonus / 2);
			task.extraLobes = 7 + RNG.nextInt(5);
		}
		case STYLE_OLD_BENT -> {
			task.woodId = keyOf(Blocks.DARK_OAK_LOG);
			task.leavesId = keyOf(Blocks.DARK_OAK_LEAVES);
			task.targetHeight = 14 + distBonus + powerBonus + RNG.nextInt(5);
			task.canopyRadius = 8 + distBonus;
			task.canopyThickness = 6 + Math.min(3, powerBonus / 2);
			task.extraLobes = 6 + RNG.nextInt(4);
		}
		case STYLE_DENSE_FOREST -> {
			task.woodId = keyOf(Blocks.OAK_LOG);
			task.leavesId = keyOf(Blocks.OAK_LEAVES);
			task.targetHeight = 11 + distBonus + powerBonus + RNG.nextInt(4);
			task.canopyRadius = 9 + distBonus;
			task.canopyThickness = 6 + Math.min(3, powerBonus / 2);
			task.extraLobes = 8 + RNG.nextInt(4);
		}
		case STYLE_STUMP -> {
			task.woodId = sacredZone ? keyOf(Blocks.CHERRY_LOG) : keyOf(Blocks.OAK_LOG);
			task.leavesId = sacredZone ? keyOf(Blocks.CHERRY_LEAVES) : keyOf(Blocks.OAK_LEAVES);
			task.targetHeight = 3 + RNG.nextInt(3);
			task.canopyRadius = 2;
			task.canopyThickness = 1;
			task.extraLobes = 2;
			task.hasVines = RNG.nextFloat() < 0.25f;
			task.rootSpread = 1 + RNG.nextInt(2);
		}
	}

	task.targetHeight += heightBonusFromWidth(task.trunkWidth);
	task.canopyRadius += canopyBonusFromWidth(task.trunkWidth);
	task.canopyThickness += thicknessBonusFromWidth(task.trunkWidth);

	return task;
}

	private static String keyOf(Block block) {
		return BuiltInRegistries.BLOCK.getKey(block).toString();
	}

	private static void spawnForestFloorDecoration(ServerLevel level, FairyForestSavedData d, BlockPos around) {
		for (int i = 0; i < 5; i++) {
			int x = around.getX() + RNG.nextInt(-4, 5);
			int z = around.getZ() + RNG.nextInt(-4, 5);
			if (!FairyForestManager.isChunkLoaded(level, x, z)) continue;

			int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
			BlockPos ground = new BlockPos(x, y - 1, z);
			BlockPos place = ground.above();

			if (FairyForestManager.isInsideSanctuaryClearing(d, place)) continue;

			BlockState groundState = level.getBlockState(ground);
			if (!isValidGround(groundState)) continue;
			if (!level.getBlockState(place).isAir()) continue;

			float roll = RNG.nextFloat();
			if (roll < 0.18f) {
				level.setBlock(place, Blocks.MOSS_CARPET.defaultBlockState(), 3);
			} else if (roll < 0.34f) {
				level.setBlock(place, Blocks.PINK_PETALS.defaultBlockState(), 3);
			} else if (roll < 0.50f) {
				level.setBlock(place, Blocks.SHORT_GRASS.defaultBlockState(), 3);
			} else if (roll < 0.63f) {
				level.setBlock(place, Blocks.FERN.defaultBlockState(), 3);
			} else if (roll < 0.72f) {
				level.setBlock(ground, Blocks.MOSS_BLOCK.defaultBlockState(), 3);
			}
		}
	}

	private static BlockState getBlockStateFromId(String id, BlockState fallback, boolean leafPersistent) {
		try {
			Block block = BuiltInRegistries.BLOCK.get(ResourceLocation.parse(id));
			BlockState state = block.defaultBlockState();
			if (state.isAir()) state = fallback;
			if (leafPersistent && state.hasProperty(LeavesBlock.PERSISTENT)) state = state.setValue(LeavesBlock.PERSISTENT, true);
			return state;
		} catch (Exception ignored) {
			BlockState state = fallback;
			if (leafPersistent && state.hasProperty(LeavesBlock.PERSISTENT)) state = state.setValue(LeavesBlock.PERSISTENT, true);
			return state;
		}
	}

	private static void setWood(ServerLevel level, BlockPos pos, BlockState state) {
		BlockState current = level.getBlockState(pos);
		if (canReplaceForWood(current)) level.setBlock(pos, state, 3);
	}

	private static void trySetSoft(ServerLevel level, BlockPos pos, BlockState state) {
		BlockState current = level.getBlockState(pos);
		if (current.isAir() || current.is(BlockTags.LEAVES) || current.is(Blocks.SHORT_GRASS) || current.is(Blocks.TALL_GRASS) || current.is(Blocks.FERN) || current.is(Blocks.LARGE_FERN) || current.is(Blocks.PINK_PETALS) || current.is(Blocks.MOSS_CARPET)) {
			level.setBlock(pos, state, 3);
		}
	}

	private static void clearInteriorBlock(ServerLevel level, BlockPos pos) {
		BlockState state = level.getBlockState(pos);
		if (state.isAir()) return;
		if (state.is(Blocks.BEDROCK)) return;
		if (state.is(Blocks.BARRIER)) return;
		level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
	}

	private static boolean hasNearbyGrowingOuterTree(FairyForestSavedData d, int x, int z, int radius) {
		int radiusSq = radius * radius;
		for (FairyForestSavedData.GrowingOuterTree task : d.growingOuterTrees) {
			int dx = task.x - x;
			int dz = task.z - z;
			if (dx * dx + dz * dz <= radiusSq) return true;
		}
		return false;
	}

	private static boolean isInsideEntranceGlade(FairyForestSavedData d, int x, int z, int baseOuterRadius) {
		int relX = x - d.centerX;
		int relZ = z - d.centerZ;
		if (relZ < baseOuterRadius + 2) return false;
		if (relZ > baseOuterRadius + 26) return false;
		double t = (relZ - (baseOuterRadius + 2)) / 26.0;
		int width = Mth.floor((baseOuterRadius + 9) * (1.0 - t * 0.35));
		return Math.abs(relX) <= width;
	}

	private static boolean isValidGround(BlockState state) {
		return state.is(Blocks.GRASS_BLOCK) || state.is(Blocks.DIRT) || state.is(Blocks.COARSE_DIRT) || state.is(Blocks.ROOTED_DIRT) || state.is(Blocks.MOSS_BLOCK) || state.is(Blocks.PODZOL);
	}

	private static boolean canReplaceForWood(BlockState state) {
		return state.isAir() || state.is(BlockTags.LEAVES) || state.is(Blocks.SHORT_GRASS) || state.is(Blocks.TALL_GRASS) || state.is(Blocks.FERN) || state.is(Blocks.LARGE_FERN) || state.is(Blocks.VINE) || state.is(Blocks.PINK_PETALS) || state.is(Blocks.MOSS_CARPET) || state.is(Blocks.GRASS_BLOCK) || state.is(Blocks.DIRT) || state.is(Blocks.COARSE_DIRT) || state.is(Blocks.ROOTED_DIRT) || state.is(Blocks.MOSS_BLOCK) || state.is(Blocks.PODZOL) || state.is(Blocks.WATER);
	}

	private static boolean canReplaceForLeaves(BlockState state) {
		return state.isAir() || state.is(Blocks.SHORT_GRASS) || state.is(Blocks.TALL_GRASS) || state.is(Blocks.FERN) || state.is(Blocks.LARGE_FERN) || state.is(Blocks.VINE) || state.is(Blocks.PINK_PETALS) || state.is(Blocks.MOSS_CARPET);
	}

	private static boolean canReplaceFloor(BlockState state) {
		return state.isAir() || state.is(Blocks.GRASS_BLOCK) || state.is(Blocks.DIRT) || state.is(Blocks.COARSE_DIRT) || state.is(Blocks.ROOTED_DIRT) || state.is(Blocks.MOSS_BLOCK) || state.is(Blocks.PODZOL) || state.is(Blocks.SHORT_GRASS) || state.is(Blocks.TALL_GRASS) || state.is(Blocks.FERN) || state.is(Blocks.LARGE_FERN) || state.is(Blocks.PINK_PETALS) || state.is(Blocks.MOSS_CARPET);
	}

	private static double coordNoise(int x, int y, int z) {
		long n = x * 341873128712L ^ y * 132897987541L ^ z * 42317861L;
		n = (n << 13) ^ n;
		long nn = (n * (n * n * 15731L + 789221L) + 1376312589L) & 0x7fffffffL;
		return (nn / 1073741824.0) - 1.0;
	}

	private static double noise01(int x, int y, int z) {
		return (coordNoise(x, y, z) + 1.0) * 0.5;
	}

	public static int getPlannedTreeHeight(FairyForestSavedData d) {
		return (int) BASE_TREE_HEIGHT + Mth.floor(d.treeLevelCurrent * TREE_HEIGHT_PER_LEVEL);
	}

	private static int desiredTrunkBaseRadius(FairyForestSavedData d) {
		return BASE_TRUNK_RADIUS + Mth.clamp((int) (d.treeLevelCurrent / TRUNK_RADIUS_PER_LEVEL), 0, MAX_TRUNK_RADIUS_BONUS);
	}

	private static int desiredInnerBaseRadius(FairyForestSavedData d) {
		return Math.max(5, desiredTrunkBaseRadius(d) - 8);
	}

	private static int desiredHollowHeight(FairyForestSavedData d) {
		return 22 + Mth.floor(getPlannedTreeHeight(d) * 0.62);
	}

	private static int desiredEntranceWidth(FairyForestSavedData d) {
		return Mth.clamp(desiredInnerBaseRadius(d) + 6, 12, 26);
	}

	private static int desiredEntranceHeight(FairyForestSavedData d) {
		return 16 + Mth.clamp(desiredTrunkBaseRadius(d) / 2, 0, 16);
	}

	private static int desiredRootLength(FairyForestSavedData d, int rootIndex) {
		return desiredTrunkBaseRadius(d) + 14 + (rootIndex % 4) + d.treeTierCurrent * 4;
	}

	private static int desiredBranchReach(FairyForestSavedData d) {
		return 18 + Mth.floor(d.treeLevelCurrent * 0.05);
	}

	private static int desiredBranchLength(FairyForestSavedData d, int baseReach, int branchIndex) {
		return baseReach + (branchIndex % 4) + d.treeTierCurrent + 2;
	}

	private static int desiredCrownRadius(FairyForestSavedData d) {
		return 30 + Mth.floor(d.treeLevelCurrent * 0.08);
	}

	public static int getPlannedCrownThickness(FairyForestSavedData d) {
		return 18 + Mth.floor(d.treeLevelCurrent * 0.028);
	}

	private static int desiredCrownLeafCount(FairyForestSavedData d) {
		return 220 + Mth.floor(d.treeLevelCurrent * 0.70);
	}

	private static int rollTrunkWidth(double bp) {
		if (bp < 10000.0) return 1;
		if (bp < 20000.0) return RNG.nextFloat() < 0.30f ? 2 : 1;
		if (bp < 30000.0) return 2;
		if (bp < 40000.0) return RNG.nextFloat() < 0.35f ? 3 : 2;
		if (bp < 50000.0) {
			int roll = RNG.nextInt(100);
			if (roll < 20) return 4;
			if (roll < 70) return 3;
			return 2;
		}
		int roll = RNG.nextInt(100);
		if (roll < 15) return 5;
		if (roll < 55) return 4;
		return 3;
	}

	private static int heightBonusFromWidth(int width) {
		if (width <= 1) return 0;
		if (width == 2) return 4;
		if (width == 3) return 8;
		if (width == 4) return 12;
		return 16;
	}

	private static int canopyBonusFromWidth(int width) {
		if (width <= 1) return 0;
		if (width == 2) return 2;
		if (width == 3) return 4;
		if (width == 4) return 6;
		return 8;
	}

	private static int thicknessBonusFromWidth(int width) {
		if (width <= 1) return 0;
		if (width == 2) return 1;
		if (width == 3) return 2;
		if (width == 4) return 2;
		return 3;
	}

	private static int estimatePlannedTrunkWidth(double bp) {
		if (bp < 10000.0) return 1;
		if (bp < 20000.0) return 2;
		if (bp < 30000.0) return 2;
		if (bp < 40000.0) return 3;
		if (bp < 50000.0) return 4;
		return 5;
	}
		private static int totalStages(FairyForestSavedData.GrowingOuterTree task) {
		if (task.isStump) {
			int stumpHeight = Math.max(2, task.targetHeight / 3);
			return stumpHeight + 6;
		}

		int rootStages = Math.max(2, task.rootSpread);
		int leafStages = task.canopyRadius * 2 + task.extraLobes + 8;
		return rootStages + task.targetHeight + leafStages;
	}

	private static void placeLogBlob(ServerLevel level, double cx, double cy, double cz, int rx, int ry, int rz, BlockState log) {
		int minX = Mth.floor(cx - rx);
		int maxX = Mth.floor(cx + rx);
		int minY = Mth.floor(cy - ry);
		int maxY = Mth.floor(cy + ry);
		int minZ = Mth.floor(cz - rz);
		int maxZ = Mth.floor(cz + rz);

		for (int x = minX; x <= maxX; x++) {
			for (int y = minY; y <= maxY; y++) {
				for (int z = minZ; z <= maxZ; z++) {
					double nx = (x - cx) / Math.max(1.0, rx);
					double ny = (y - cy) / Math.max(1.0, ry);
					double nz = (z - cz) / Math.max(1.0, rz);
					double dist = nx * nx + ny * ny + nz * nz;
					if (dist <= 1.0 + coordNoise(x, y, z) * 0.08) {
						setWood(level, new BlockPos(x, y, z), log);
					}
				}
			}
		}
	}
private static void placeUpperTrunkShoulder(ServerLevel level, FairyForestSavedData d, int targetHeight, int baseRadius, BlockState log) {
	int y = d.centerY + Math.max(8, targetHeight - 18 + RNG.nextInt(10));
	double angle = RNG.nextDouble() * Math.PI * 2.0;
	double radius = Math.max(3.0, baseRadius * 0.72);

	double px = d.centerX + Math.cos(angle) * radius;
	double pz = d.centerZ + Math.sin(angle) * radius;

	placeLogBlob(level, px, y, pz, 2, 1, 2, log);
}

private static void tryBuildSecondaryBranchOrganic(ServerLevel level, FairyForestSavedData d, int branchIndex, int branchStep, int branchLength, int targetHeight, int baseRadius, long now, BlockState log) {
	if (branchStep < 4) return;
	if (branchStep >= branchLength - 2) return;
	if (branchStep % 4 != 0) return;
	if (RNG.nextFloat() > 0.16f) return;

	double angle = (Math.PI * 2.0 * branchIndex) / BRANCH_SLOT_COUNT + ((branchIndex % 2 == 0) ? 0.16 : -0.10);
	double sideAngle = angle + (RNG.nextBoolean() ? 0.65 : -0.65);

	int startY = d.centerY + targetHeight - 10;
	double px = d.centerX + Math.cos(angle) * (baseRadius * 0.72 + branchStep);
	double py = startY + branchStep * 0.20;
	double pz = d.centerZ + Math.sin(angle) * (baseRadius * 0.72 + branchStep);

	int subLength = 2 + RNG.nextInt(4);
	for (int i = 0; i < subLength; i++) {
		double bx = px + Math.cos(sideAngle) * i;
		double by = py + i * 0.35;
		double bz = pz + Math.sin(sideAngle) * i;
		placeLogBlob(level, bx, by, bz, 1, 1, 1, log);
	}
}

private static void placeUpperTransitionLeaves(ServerLevel level, FairyForestSavedData d, int targetHeight, int baseRadius, int crownRadius, int crownThickness, BlockState leaves) {
	int placed = 0;
	int transitionYMin = d.centerY + targetHeight - Math.max(16, crownThickness);
	int transitionYMax = d.centerY + targetHeight - 3;

	for (int attempt = 0; attempt < 120 && placed < 34; attempt++) {
		int y = RNG.nextInt(transitionYMin, transitionYMax + 1);

		double angle = RNG.nextDouble() * Math.PI * 2.0;
		double radial = (baseRadius * 0.65) + RNG.nextDouble() * Math.max(3.0, crownRadius * 0.35);

		int x = d.centerX + Mth.floor(Math.cos(angle) * radial);
		int z = d.centerZ + Mth.floor(Math.sin(angle) * radial);

		if (!FairyForestManager.isChunkLoaded(level, x, z)) continue;

		BlockPos pos = new BlockPos(x, y, z);
		BlockState current = level.getBlockState(pos);
		if (!canReplaceForLeaves(current)) continue;
		if (!hasAdjacentSupport(level, pos)) continue;

		level.setBlock(pos, leaves, 3);
		placed++;

		if (RNG.nextFloat() < 0.18f) {
			placeCentralLeafDrip(level, pos, leaves);
		}
	}
}

private static void placeBridgeLeaves(ServerLevel level, FairyForestSavedData d, int targetHeight, int baseRadius, int crownRadius, BlockState leaves) {
	int topY = d.centerY + targetHeight - 6;
	int placed = 0;

	for (int attempt = 0; attempt < 100 && placed < 24; attempt++) {
		double angle = RNG.nextDouble() * Math.PI * 2.0;
		double radial = baseRadius * 0.75 + RNG.nextDouble() * Math.max(4.0, crownRadius * 0.22);

		int x = d.centerX + Mth.floor(Math.cos(angle) * radial);
		int y = topY + RNG.nextInt(-6, 4);
		int z = d.centerZ + Mth.floor(Math.sin(angle) * radial);

		if (!FairyForestManager.isChunkLoaded(level, x, z)) continue;

		BlockPos pos = new BlockPos(x, y, z);
		BlockState current = level.getBlockState(pos);
		if (!canReplaceForLeaves(current)) continue;
		if (!hasAdjacentSupport(level, pos)) continue;

		level.setBlock(pos, leaves, 3);
		placed++;
	}
}
}