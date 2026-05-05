package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SmallArkCastProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		SmallArkProcedure.execute(world, entity);
	}
}