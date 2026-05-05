package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SacredBarrierHoldProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null || entity.level().isClientSide()) return;

		// Важно: mana per tick уже списывается SkillHoldManager.
		entity.getPersistentData().putBoolean("SacredBarrierHolding", true);
	}
}