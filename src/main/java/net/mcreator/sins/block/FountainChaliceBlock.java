package net.mcreator.sins.block;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import net.mcreator.sins.fairyforest.FairyForestManager;

public class FountainChaliceBlock extends Block {
	public static final MapCodec<FountainChaliceBlock> CODEC = simpleCodec(FountainChaliceBlock::new);

	public FountainChaliceBlock(Properties properties) {
		super(properties);
	}

	@Override
	protected MapCodec<? extends Block> codec() {
		return CODEC;
	}

	@Override
	protected RenderShape getRenderShape(BlockState state) {
		return RenderShape.MODEL;
	}

	@Override
	protected boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) {
		return true;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
		if (!(level instanceof ServerLevel serverLevel) || !(player instanceof ServerPlayer serverPlayer)) {
			return InteractionResult.SUCCESS;
		}

		if (serverPlayer.isShiftKeyDown() && FairyForestManager.isForestKing(serverPlayer, serverLevel)) {
			FairyForestManager.openWheel(serverPlayer, serverLevel);
			return InteractionResult.SUCCESS;
		}

		if (FairyForestManager.takeSourceFromChalice(serverLevel, pos, serverPlayer)) {
			serverPlayer.displayClientMessage(Component.literal("Ты взял бокал с Источником."), false);
			return InteractionResult.SUCCESS;
		}

		serverPlayer.displayClientMessage(Component.literal("Бокал пуст."), true);
		return InteractionResult.SUCCESS;
	}
}