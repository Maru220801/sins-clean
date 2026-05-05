package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

import net.mcreator.sins.skills.SkillCastingManager;

public class UseBoundSkillProcedure {
	public static void execute(LevelAccessor world, Entity entity, double slot) {
		if (entity == null) return;
		SkillCastingManager.tryUse(world, entity, (int) slot);
	}
}