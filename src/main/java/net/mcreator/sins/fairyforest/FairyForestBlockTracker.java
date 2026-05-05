package net.mcreator.sins.fairyforest;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.init.SinsModFairyForestContent;

@EventBusSubscriber(modid = SinsMod.MODID)
public class FairyForestBlockTracker {

	@SubscribeEvent
	public static void onBreak(BlockEvent.BreakEvent event) {
		if (!(event.getLevel() instanceof ServerLevel level)) return;
		if (level.dimension() != net.minecraft.world.level.Level.OVERWORLD) return;

		BlockPos pos = event.getPos();
		BlockState state = event.getState();

		if (!FairyForestManager.isInsideForest(level, pos)) return;

		boolean fountain = FairyForestManager.isFountainBlock(level, pos, state);
		boolean core = FairyForestManager.isCoreBlock(level, pos, state);
		boolean regrowable = FairyForestManager.isRegrowableBlock(state);

		if (!fountain && !core && !regrowable) return;

		FairyForestManager.queueRegrowBlock(level, pos, state, core || fountain, true);

		if (fountain) {
			if (state.is(SinsModFairyForestContent.FOUNTAIN_CHALICE.get())) {
				FairyForestManager.damageFountain(level, 300.0);
			} else if (state.is(SinsModFairyForestContent.FOUNTAIN_PINK_LIQUID.get())) {
				FairyForestManager.damageFountain(level, 140.0);
			}
			FairyForestManager.addCorruption(level, 4.0);
			return;
		}

		if (core) {
			FairyForestManager.damageTreeCore(level, 8.0);
			FairyForestManager.addCorruption(level, 1.0);
		} else {
			FairyForestManager.addCorruption(level, 0.15);
		}
	}
}