package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

import net.mcreator.sins.skills.SkillBinder;

public class HoldBoundSkillProcedure {
	public static void execute(LevelAccessor world, Entity entity, double slot) {
		if (entity == null) return;
		SkillBinder.handleHold(world, entity, (int) slot);
	}
}