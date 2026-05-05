package net.mcreator.sins.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionHand;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.init.SinsModItems;

import javax.annotation.Nullable;

@EventBusSubscriber
public class StartProcedure {
	@SubscribeEvent
	public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Human <= 0) {
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Demon <= 0) {
				if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Giant <= 0) {
					if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Fairy <= 0) {
						if (entity.getData(SinsModVariables.PLAYER_VARIABLES).Godless <= 0) {
							if (!hasEntityInInventory(entity, new ItemStack(SinsModItems.UNLOCK_RACE_MAGIC.get()))) {
								if (entity instanceof LivingEntity _entity) {
									ItemStack _setstack1 = new ItemStack(SinsModItems.UNLOCK_RACE_MAGIC.get()).copy();
									_setstack1.setCount(1);
									_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack1);
									if (_entity instanceof Player _player)
										_player.getInventory().setChanged();
								}
							}
						}
					}
				}
			}
		}
	}

	private static boolean hasEntityInInventory(Entity entity, ItemStack itemstack) {
		if (entity instanceof Player player)
			return player.getInventory().contains(stack -> !stack.isEmpty() && ItemStack.isSameItem(stack, itemstack));
		return false;
	}
}