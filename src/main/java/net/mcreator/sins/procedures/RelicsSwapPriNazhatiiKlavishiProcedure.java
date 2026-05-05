package net.mcreator.sins.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.init.SinsModItems;

public class RelicsSwapPriNazhatiiKlavishiProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == SinsModItems.RITTACORALBLADE.get()) {
			{
				SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
				_vars.RelicsSkill = entity.getData(SinsModVariables.PLAYER_VARIABLES).RelicsSkill + 1;
				_vars.markSyncDirty();
			}
			if (entity.getData(SinsModVariables.PLAYER_VARIABLES).RelicsSkill + 1 > 4) {
				{
					SinsModVariables.PlayerVariables _vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
					_vars.RelicsSkill = 1;
					_vars.markSyncDirty();
				}
			}
		}
	}
}