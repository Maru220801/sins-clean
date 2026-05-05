package net.mcreator.sins.item;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;

import net.mcreator.sins.fairyforest.FairyForestManager;

public class FairyForestSeedItem extends Item {
	public FairyForestSeedItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		if (!(context.getLevel() instanceof ServerLevel level)) {
			return InteractionResult.SUCCESS;
		}

		if (context.getClickedFace() != net.minecraft.core.Direction.UP) {
			return InteractionResult.FAIL;
		}

		BlockPos groundPos = context.getClickedPos();
		Player player = context.getPlayer();

		if (!FairyForestManager.plantSeed(level, groundPos)) {
			return InteractionResult.FAIL;
		}

		if (player != null && !player.getAbilities().instabuild) {
			context.getItemInHand().shrink(1);
		}

		return InteractionResult.SUCCESS;
	}
}