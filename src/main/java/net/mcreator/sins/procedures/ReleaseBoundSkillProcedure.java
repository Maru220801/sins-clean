package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

import net.mcreator.sins.skills.SkillBinder;
import net.mcreator.sins.skills.SkillCastingManager;

public class ReleaseBoundSkillProcedure {
	public static void execute(LevelAccessor world, Entity entity, double slot) {
		if (entity == null) return;
		SkillCastingManager.onRelease(entity);
		SkillBinder.handleRelease(world, entity, (int) slot);
	}
}