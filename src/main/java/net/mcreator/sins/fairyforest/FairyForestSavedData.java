package net.mcreator.sins.fairyforest;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.LongTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FairyForestSavedData extends SavedData {
	public static final String DATA_NAME = "sins_fairy_forest";

	public boolean forestPlanted = false;

	public String fairyKingUuid = "";
	public String fairyKingName = "";
	public double cachedKingBP = 0.0;
	public boolean kingOnline = false;

	public boolean treeDestroyed = false;

	public int centerX = 0;
	public int centerY = 90;
	public int centerZ = 0;
	public int radiusBlocks = 320;

	public int forestTierCurrent = 0;
	public int forestTierTarget = 0;
	public double forestLevelCurrent = 0.0;
	public double forestLevelTarget = 0.0;

	public int treeTierCurrent = 0;
	public int treeTierTarget = 0;
	public double treeLevelCurrent = 0.0;
	public double treeLevelTarget = 0.0;

	public double corruption = 0.0;
	public double vitality = 1000.0;

	public double treeCoreHealth = 1000.0;
	public double treeCoreMaxHealth = 1000.0;

	public boolean fountainPresent = false;
	public boolean fountainConsumed = false;
	public double fountainFluidCurrent = 0.0;
	public double fountainFluidMax = 1000.0;
	public double bloodNourishment = 0.0;

	// Только 2 режима доступа
	public int accessMode = 0;
	public boolean sanctuarySealed = false;

	// Раздельная пауза роста
	public boolean centralGrowthPaused = false;
	public boolean forestGrowthPaused = false;

	public double barrierEnergyCurrent = 0.0;
	public double barrierEnergyMax = 0.0;
	public boolean barrierCollapsed = false;
	public long barrierCollapsedUntil = 0L;
	public long barrierLastManaDrainTick = 0L;

	public long lastGlobalUpdateTick = 0L;

	public int centralTrunkBuiltHeight = 0;
	public int centralTrunkRefineCursor = 0;
	public int centralInteriorCarvedHeight = 0;
	public int centralEntranceCarvedDepth = 0;
	public int centralRootIndex = 0;
	public int centralRootStep = 0;
	public int centralBranchIndex = 0;
	public int centralBranchStep = 0;
	public int centralCrownBlobCount = 0;

	public int sanctuarySealProgress = 0;
	public int sanctuarySealMaxProgress = 5;
	public long sanctuarySealLastAnimTick = 0L;
	public int sanctuarySealCursor = 0;

	public final LongOpenHashSet sanctuarySealBlocks = new LongOpenHashSet();
	public final Map<Long, SectorState> sectors = new HashMap<>();
	public final List<RegrowTask> regrowQueue = new ArrayList<>();
	public final LongOpenHashSet regrowPositions = new LongOpenHashSet();
	public final List<GrowingOuterTree> growingOuterTrees = new ArrayList<>();

	public transient List<BlockPos> cachedSealCandidates = null;
	public transient int cachedSealHash = 0;

	public static FairyForestSavedData load(CompoundTag tag, HolderLookup.Provider lookupProvider) {
		FairyForestSavedData data = new FairyForestSavedData();
		data.read(tag, lookupProvider);
		return data;
	}

	public void read(CompoundTag tag, HolderLookup.Provider lookupProvider) {
		forestPlanted = tag.getBoolean("ForestPlanted");
		fairyKingUuid = tag.getString("FairyKingUuid");
		fairyKingName = tag.getString("FairyKingName");
		cachedKingBP = tag.getDouble("CachedKingBP");
		kingOnline = tag.getBoolean("KingOnline");
		treeDestroyed = tag.getBoolean("TreeDestroyed");
		centerX = tag.getInt("CenterX");
		centerY = tag.getInt("CenterY");
		centerZ = tag.getInt("CenterZ");
		radiusBlocks = tag.getInt("RadiusBlocks");
		forestTierCurrent = tag.getInt("ForestTierCurrent");
		forestTierTarget = tag.getInt("ForestTierTarget");
		forestLevelCurrent = tag.getDouble("ForestLevelCurrent");
		forestLevelTarget = tag.getDouble("ForestLevelTarget");
		treeTierCurrent = tag.getInt("TreeTierCurrent");
		treeTierTarget = tag.getInt("TreeTierTarget");
		treeLevelCurrent = tag.getDouble("TreeLevelCurrent");
		treeLevelTarget = tag.getDouble("TreeLevelTarget");
		corruption = tag.getDouble("Corruption");
		vitality = tag.getDouble("Vitality");
		treeCoreHealth = tag.getDouble("TreeCoreHealth");
		treeCoreMaxHealth = tag.getDouble("TreeCoreMaxHealth");
		fountainPresent = tag.getBoolean("FountainPresent");
		fountainConsumed = tag.getBoolean("FountainConsumed");
		fountainFluidCurrent = tag.getDouble("FountainFluidCurrent");
		fountainFluidMax = tag.getDouble("FountainFluidMax");
		bloodNourishment = tag.getDouble("BloodNourishment");

		accessMode = tag.getInt("AccessMode");
		sanctuarySealed = tag.getBoolean("SanctuarySealed");

		centralGrowthPaused = tag.getBoolean("CentralGrowthPaused");
		forestGrowthPaused = tag.getBoolean("ForestGrowthPaused");

		barrierEnergyCurrent = tag.getDouble("BarrierEnergyCurrent");
		barrierEnergyMax = tag.getDouble("BarrierEnergyMax");
		barrierCollapsed = tag.getBoolean("BarrierCollapsed");
		barrierCollapsedUntil = tag.getLong("BarrierCollapsedUntil");
		barrierLastManaDrainTick = tag.getLong("BarrierLastManaDrainTick");
		lastGlobalUpdateTick = tag.getLong("LastGlobalUpdateTick");

		centralTrunkBuiltHeight = tag.getInt("CentralTrunkBuiltHeight");
		centralTrunkRefineCursor = tag.getInt("CentralTrunkRefineCursor");
		centralInteriorCarvedHeight = tag.getInt("CentralInteriorCarvedHeight");
		centralEntranceCarvedDepth = tag.getInt("CentralEntranceCarvedDepth");
		centralRootIndex = tag.getInt("CentralRootIndex");
		centralRootStep = tag.getInt("CentralRootStep");
		centralBranchIndex = tag.getInt("CentralBranchIndex");
		centralBranchStep = tag.getInt("CentralBranchStep");
		centralCrownBlobCount = tag.getInt("CentralCrownBlobCount");

		sanctuarySealProgress = tag.getInt("SanctuarySealProgress");
		sanctuarySealMaxProgress = tag.getInt("SanctuarySealMaxProgress");
		sanctuarySealLastAnimTick = tag.getLong("SanctuarySealLastAnimTick");
		sanctuarySealCursor = tag.getInt("SanctuarySealCursor");

		sanctuarySealBlocks.clear();
		ListTag sealList = tag.getList("SanctuarySealBlocks", Tag.TAG_LONG);
		for (int i = 0; i < sealList.size(); i++) {
			Tag t = sealList.get(i);
			if (t instanceof LongTag lt) sanctuarySealBlocks.add(lt.getAsLong());
		}

		sectors.clear();
		ListTag sectorList = tag.getList("Sectors", Tag.TAG_COMPOUND);
		for (int i = 0; i < sectorList.size(); i++) {
			CompoundTag s = sectorList.getCompound(i);
			SectorState st = SectorState.fromTag(s);
			sectors.put(packSector(st.sx, st.sz), st);
		}

		regrowQueue.clear();
		regrowPositions.clear();
		ListTag regrowList = tag.getList("RegrowQueue", Tag.TAG_COMPOUND);
		for (int i = 0; i < regrowList.size(); i++) {
			RegrowTask task = RegrowTask.fromTag(regrowList.getCompound(i));
			regrowQueue.add(task);
			regrowPositions.add(BlockPos.asLong(task.x, task.y, task.z));
		}

		growingOuterTrees.clear();
		ListTag growingList = tag.getList("GrowingOuterTrees", Tag.TAG_COMPOUND);
		for (int i = 0; i < growingList.size(); i++) {
			growingOuterTrees.add(GrowingOuterTree.fromTag(growingList.getCompound(i)));
		}
	}

	@Override
	public CompoundTag save(CompoundTag tag, HolderLookup.Provider lookupProvider) {
		tag.putBoolean("ForestPlanted", forestPlanted);
		tag.putString("FairyKingUuid", fairyKingUuid);
		tag.putString("FairyKingName", fairyKingName);
		tag.putDouble("CachedKingBP", cachedKingBP);
		tag.putBoolean("KingOnline", kingOnline);
		tag.putBoolean("TreeDestroyed", treeDestroyed);
		tag.putInt("CenterX", centerX);
		tag.putInt("CenterY", centerY);
		tag.putInt("CenterZ", centerZ);
		tag.putInt("RadiusBlocks", radiusBlocks);
		tag.putInt("ForestTierCurrent", forestTierCurrent);
		tag.putInt("ForestTierTarget", forestTierTarget);
		tag.putDouble("ForestLevelCurrent", forestLevelCurrent);
		tag.putDouble("ForestLevelTarget", forestLevelTarget);
		tag.putInt("TreeTierCurrent", treeTierCurrent);
		tag.putInt("TreeTierTarget", treeTierTarget);
		tag.putDouble("TreeLevelCurrent", treeLevelCurrent);
		tag.putDouble("TreeLevelTarget", treeLevelTarget);
		tag.putDouble("Corruption", corruption);
		tag.putDouble("Vitality", vitality);
		tag.putDouble("TreeCoreHealth", treeCoreHealth);
		tag.putDouble("TreeCoreMaxHealth", treeCoreMaxHealth);
		tag.putBoolean("FountainPresent", fountainPresent);
		tag.putBoolean("FountainConsumed", fountainConsumed);
		tag.putDouble("FountainFluidCurrent", fountainFluidCurrent);
		tag.putDouble("FountainFluidMax", fountainFluidMax);
		tag.putDouble("BloodNourishment", bloodNourishment);

		tag.putInt("AccessMode", accessMode);
		tag.putBoolean("SanctuarySealed", sanctuarySealed);

		tag.putBoolean("CentralGrowthPaused", centralGrowthPaused);
		tag.putBoolean("ForestGrowthPaused", forestGrowthPaused);

		tag.putDouble("BarrierEnergyCurrent", barrierEnergyCurrent);
		tag.putDouble("BarrierEnergyMax", barrierEnergyMax);
		tag.putBoolean("BarrierCollapsed", barrierCollapsed);
		tag.putLong("BarrierCollapsedUntil", barrierCollapsedUntil);
		tag.putLong("BarrierLastManaDrainTick", barrierLastManaDrainTick);
		tag.putLong("LastGlobalUpdateTick", lastGlobalUpdateTick);

		tag.putInt("CentralTrunkBuiltHeight", centralTrunkBuiltHeight);
		tag.putInt("CentralTrunkRefineCursor", centralTrunkRefineCursor);
		tag.putInt("CentralInteriorCarvedHeight", centralInteriorCarvedHeight);
		tag.putInt("CentralEntranceCarvedDepth", centralEntranceCarvedDepth);
		tag.putInt("CentralRootIndex", centralRootIndex);
		tag.putInt("CentralRootStep", centralRootStep);
		tag.putInt("CentralBranchIndex", centralBranchIndex);
		tag.putInt("CentralBranchStep", centralBranchStep);
		tag.putInt("CentralCrownBlobCount", centralCrownBlobCount);

		tag.putInt("SanctuarySealProgress", sanctuarySealProgress);
		tag.putInt("SanctuarySealMaxProgress", sanctuarySealMaxProgress);
		tag.putLong("SanctuarySealLastAnimTick", sanctuarySealLastAnimTick);
		tag.putInt("SanctuarySealCursor", sanctuarySealCursor);

		ListTag sealList = new ListTag();
		for (long p : sanctuarySealBlocks) sealList.add(LongTag.valueOf(p));
		tag.put("SanctuarySealBlocks", sealList);

		ListTag sectorList = new ListTag();
		for (SectorState st : sectors.values()) sectorList.add(st.toTag());
		tag.put("Sectors", sectorList);

		ListTag regrowList = new ListTag();
		for (RegrowTask task : regrowQueue) regrowList.add(task.toTag());
		tag.put("RegrowQueue", regrowList);

		ListTag growingList = new ListTag();
		for (GrowingOuterTree task : growingOuterTrees) growingList.add(task.toTag());
		tag.put("GrowingOuterTrees", growingList);

		return tag;
	}

	public void resetGrowthProgress() {
		centralTrunkBuiltHeight = 0;
		centralTrunkRefineCursor = 0;
		centralInteriorCarvedHeight = 0;
		centralEntranceCarvedDepth = 0;
		centralRootIndex = 0;
		centralRootStep = 0;
		centralBranchIndex = 0;
		centralBranchStep = 0;
		centralCrownBlobCount = 0;

		sanctuarySealProgress = 0;
		sanctuarySealMaxProgress = 5;
		sanctuarySealLastAnimTick = 0L;
		sanctuarySealCursor = 0;

		sanctuarySealBlocks.clear();
		sectors.clear();
		regrowQueue.clear();
		regrowPositions.clear();
		growingOuterTrees.clear();

		barrierEnergyCurrent = 0.0;
		barrierEnergyMax = 0.0;
		barrierCollapsed = false;
		barrierCollapsedUntil = 0L;
		barrierLastManaDrainTick = 0L;

		cachedSealCandidates = null;
		cachedSealHash = 0;
	}

	public boolean addRegrowTask(RegrowTask task) {
		long pos = BlockPos.asLong(task.x, task.y, task.z);
		if (regrowPositions.contains(pos)) return false;
		regrowQueue.add(task);
		regrowPositions.add(pos);
		return true;
	}

	public void removeRegrowTask(RegrowTask task) {
		regrowPositions.remove(BlockPos.asLong(task.x, task.y, task.z));
	}

	public boolean hasRegrowTaskAt(BlockPos pos) {
		return regrowPositions.contains(pos.asLong());
	}

	public void cleanupEmptySectors() {
		sectors.entrySet().removeIf(e -> {
			SectorState s = e.getValue();
			return s.tierCurrent == 0 && s.tierTarget == 0 && s.damage == 0.0 && !s.corrupted;
		});
	}

	public void markDirtySync() {
		this.setDirty();
	}

	public static FairyForestSavedData get(LevelAccessor world) {
		if (world instanceof ServerLevel serverLevel) {
			ServerLevel overworld = serverLevel.getServer().getLevel(Level.OVERWORLD);
			if (overworld == null) return new FairyForestSavedData();
			return overworld.getDataStorage().computeIfAbsent(
				new SavedData.Factory<>(FairyForestSavedData::new, FairyForestSavedData::load),
				DATA_NAME
			);
		}
		return new FairyForestSavedData();
	}

	public SectorState getOrCreateSector(int sx, int sz) {
		long key = packSector(sx, sz);
		return sectors.computeIfAbsent(key, k -> new SectorState(sx, sz));
	}

	public static long packSector(int sx, int sz) {
		return (((long) sx) << 32) ^ (sz & 0xffffffffL);
	}

	public static class SectorState {
		public int sx;
		public int sz;
		public int tierCurrent = 0;
		public int tierTarget = 0;
		public double damage = 0.0;
		public double fertility = 1.0;
		public boolean corrupted = false;
		public long regenBlockedUntil = 0L;
		public long lastUpdateTick = 0L;

		public SectorState(int sx, int sz) {
			this.sx = sx;
			this.sz = sz;
		}

		public CompoundTag toTag() {
			CompoundTag t = new CompoundTag();
			t.putInt("SX", sx);
			t.putInt("SZ", sz);
			t.putInt("TierCurrent", tierCurrent);
			t.putInt("TierTarget", tierTarget);
			t.putDouble("Damage", damage);
			t.putDouble("Fertility", fertility);
			t.putBoolean("Corrupted", corrupted);
			t.putLong("RegenBlockedUntil", regenBlockedUntil);
			t.putLong("LastUpdateTick", lastUpdateTick);
			return t;
		}

		public static SectorState fromTag(CompoundTag t) {
			SectorState s = new SectorState(t.getInt("SX"), t.getInt("SZ"));
			s.tierCurrent = t.getInt("TierCurrent");
			s.tierTarget = t.getInt("TierTarget");
			s.damage = t.getDouble("Damage");
			s.fertility = t.getDouble("Fertility");
			s.corrupted = t.getBoolean("Corrupted");
			s.regenBlockedUntil = t.getLong("RegenBlockedUntil");
			s.lastUpdateTick = t.getLong("LastUpdateTick");
			return s;
		}
	}

	public static class RegrowTask {
		public int x;
		public int y;
		public int z;
		public String blockId = "minecraft:air";
		public long restoreAtTick = 0L;
		public boolean coreBlock = false;
		public boolean fromTree = false;
		public int sectorX = 0;
		public int sectorZ = 0;

		public CompoundTag toTag() {
			CompoundTag t = new CompoundTag();
			t.putInt("X", x);
			t.putInt("Y", y);
			t.putInt("Z", z);
			t.putString("BlockId", blockId);
			t.putLong("RestoreAtTick", restoreAtTick);
			t.putBoolean("CoreBlock", coreBlock);
			t.putBoolean("FromTree", fromTree);
			t.putInt("SectorX", sectorX);
			t.putInt("SectorZ", sectorZ);
			return t;
		}

		public static RegrowTask fromTag(CompoundTag t) {
			RegrowTask r = new RegrowTask();
			r.x = t.getInt("X");
			r.y = t.getInt("Y");
			r.z = t.getInt("Z");
			r.blockId = t.getString("BlockId");
			r.restoreAtTick = t.getLong("RestoreAtTick");
			r.coreBlock = t.getBoolean("CoreBlock");
			r.fromTree = t.getBoolean("FromTree");
			r.sectorX = t.getInt("SectorX");
			r.sectorZ = t.getInt("SectorZ");
			return r;
		}
	}

	public static class GrowingOuterTree {
		public int x;
		public int y;
		public int z;
		public String woodId = "minecraft:cherry_log";
		public String leavesId = "minecraft:cherry_leaves";
		public int trunkWidth = 1;
		public int targetHeight = 8;
		public int canopyRadius = 4;
		public int canopyThickness = 3;
		public int extraLobes = 1;
		public int stage = 0;
		public int sectorX = 0;
		public int sectorZ = 0;
		public boolean sacredZone = false;
		public long lastGrowTick = 0L;

		// Новые поля под разнообразие леса
		public int treeStyle = 0;
		public int leanX = 0;
		public int leanZ = 0;
		public int bendStart = 0;
		public int rootSpread = 0;
		public boolean hasVines = false;
		public boolean isStump = false;
		public int crownOffsetX = 0;
		public int crownOffsetZ = 0;

		public CompoundTag toTag() {
			CompoundTag t = new CompoundTag();
			t.putInt("X", x);
			t.putInt("Y", y);
			t.putInt("Z", z);
			t.putString("WoodId", woodId);
			t.putString("LeavesId", leavesId);
			t.putInt("TrunkWidth", trunkWidth);
			t.putInt("TargetHeight", targetHeight);
			t.putInt("CanopyRadius", canopyRadius);
			t.putInt("CanopyThickness", canopyThickness);
			t.putInt("ExtraLobes", extraLobes);
			t.putInt("Stage", stage);
			t.putInt("SectorX", sectorX);
			t.putInt("SectorZ", sectorZ);
			t.putBoolean("SacredZone", sacredZone);
			t.putLong("LastGrowTick", lastGrowTick);

			t.putInt("TreeStyle", treeStyle);
			t.putInt("LeanX", leanX);
			t.putInt("LeanZ", leanZ);
			t.putInt("BendStart", bendStart);
			t.putInt("RootSpread", rootSpread);
			t.putBoolean("HasVines", hasVines);
			t.putBoolean("IsStump", isStump);
			t.putInt("CrownOffsetX", crownOffsetX);
			t.putInt("CrownOffsetZ", crownOffsetZ);
			return t;
		}

		public static GrowingOuterTree fromTag(CompoundTag t) {
			GrowingOuterTree g = new GrowingOuterTree();
			g.x = t.getInt("X");
			g.y = t.getInt("Y");
			g.z = t.getInt("Z");
			g.woodId = t.getString("WoodId");
			g.leavesId = t.getString("LeavesId");
			g.trunkWidth = t.getInt("TrunkWidth");
			g.targetHeight = t.getInt("TargetHeight");
			g.canopyRadius = t.getInt("CanopyRadius");
			g.canopyThickness = t.getInt("CanopyThickness");
			g.extraLobes = t.getInt("ExtraLobes");
			g.stage = t.getInt("Stage");
			g.sectorX = t.getInt("SectorX");
			g.sectorZ = t.getInt("SectorZ");
			g.sacredZone = t.getBoolean("SacredZone");
			g.lastGrowTick = t.getLong("LastGrowTick");

			g.treeStyle = t.getInt("TreeStyle");
			g.leanX = t.getInt("LeanX");
			g.leanZ = t.getInt("LeanZ");
			g.bendStart = t.getInt("BendStart");
			g.rootSpread = t.getInt("RootSpread");
			g.hasVines = t.getBoolean("HasVines");
			g.isStump = t.getBoolean("IsStump");
			g.crownOffsetX = t.getInt("CrownOffsetX");
			g.crownOffsetZ = t.getInt("CrownOffsetZ");
			return g;
		}
	}
}