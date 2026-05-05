package net.mcreator.sins.item;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

import net.mcreator.sins.fairyforest.FairyForestManager;

public class FountainChaliceSourceItem extends Item {
	public FountainChaliceSourceItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		if (!(context.getLevel() instanceof ServerLevel level)) {
			return InteractionResult.SUCCESS;
		}
		if (!(context.getPlayer() instanceof ServerPlayer player)) {
			return InteractionResult.FAIL;
		}

		if (FairyForestManager.placeSourceBack(level, context.getClickedPos(), player)) {
			if (!player.getAbilities().instabuild) {
				context.getItemInHand().shrink(1);
			}
			player.displayClientMessage(Component.literal("Ты вернул бокал с Источником на постамент."), false);
			return InteractionResult.SUCCESS;
		}

		return InteractionResult.FAIL;
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);

		if (!(level instanceof ServerLevel serverLevel) || !(player instanceof ServerPlayer serverPlayer)) {
			return InteractionResultHolder.success(stack);
		}

		if (FairyForestManager.drinkSourceFromItem(serverLevel, serverPlayer)) {
			if (!serverPlayer.getAbilities().instabuild) {
				stack.shrink(1);
			}
			serverPlayer.displayClientMessage(Component.literal("Ты выпил Источник Молодости из бокала."), false);
			return InteractionResultHolder.success(stack);
		}

		serverPlayer.displayClientMessage(Component.literal("Ты не можешь выпить Источник."), true);
		return InteractionResultHolder.fail(stack);
	}
}