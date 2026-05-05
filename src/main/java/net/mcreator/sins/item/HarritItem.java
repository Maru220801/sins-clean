package net.mcreator.sins.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.InteractionHand;

import net.mcreator.sins.procedures.HarritPriShchielchkiePKMProcedure;
import net.mcreator.sins.procedures.HarritPriPriekrashchieniiIspolzovaniiaProcedure;
import net.mcreator.sins.procedures.HarritKazhdyiTikVRukieProcedure;
import net.mcreator.sins.procedures.HarritKazhdyiTikVInvientarieProcedure;

public class HarritItem extends Item {
	public HarritItem() {
		super(new Item.Properties().stacksTo(1));
	}

	@Override
	public UseAnim getUseAnimation(ItemStack itemstack) {
		return UseAnim.BOW;
	}

	@Override
	public int getUseDuration(ItemStack itemstack, LivingEntity livingEntity) {
		return 72000;
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level world, Player entity, InteractionHand hand) {
		InteractionResultHolder<ItemStack> ar = super.use(world, entity, hand);
		entity.startUsingItem(hand);
		HarritPriShchielchkiePKMProcedure.execute(world, entity);
		return ar;
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack retval = super.finishUsingItem(itemstack, world, entity);
		double x = entity.getX();
		double y = entity.getY();
		double z = entity.getZ();
		HarritPriPriekrashchieniiIspolzovaniiaProcedure.execute(entity);
		return retval;
	}

	@Override
	public void inventoryTick(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
		super.inventoryTick(itemstack, world, entity, slot, selected);
		if (selected)
			HarritKazhdyiTikVRukieProcedure.execute(entity);
		HarritKazhdyiTikVInvientarieProcedure.execute(entity, itemstack);
	}
}