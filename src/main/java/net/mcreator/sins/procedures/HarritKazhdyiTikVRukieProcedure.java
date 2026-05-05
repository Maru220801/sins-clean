package net.mcreator.sins.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionHand;

import net.mcreator.sins.init.SinsModItems;

public class HarritKazhdyiTikVRukieProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == SinsModItems.HARRIT.get()) {
			if ((entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() == Blocks.CAVE_AIR.asItem()) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack4 = new ItemStack(SinsModItems.HARRIT.get()).copy();
					_setstack4.setCount(1);
					_entity.setItemInHand(InteractionHand.OFF_HAND, _setstack4);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
			}
		}
		if (!((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == SinsModItems.HARRIT.get())) {
			if (entity instanceof LivingEntity _entity) {
				ItemStack _setstack7 = new ItemStack(Blocks.AIR).copy();
				_setstack7.setCount(1);
				_entity.setItemInHand(InteractionHand.OFF_HAND, _setstack7);
				if (_entity instanceof Player _player)
					_player.getInventory().setChanged();
			}
		}
	}
}