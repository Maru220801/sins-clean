package net.mcreator.sins.procedures;

import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;

public class RadiantDashProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (world == null || entity == null)
			return;
		if (!(entity instanceof Player player))
			return;

		Skill skill = SkillRegistry.getByStringId("radiant_dash");
		if (skill == null)
			return;

		int level = skill.getLevel(player);
		if (level <= 0)
			return;

		// DASH DISTANCE: 5 -> 20
		double dashDistance = 5.0 + (20.0 - 5.0) * ((level - 1.0) / 14.0);

		// Длительность рывка в тиках
		int dashTicks = 6;

		// Скорость рывка
		double dashSpeed = dashDistance / dashTicks;

		Vec3 look = entity.getLookAngle().normalize();
		entity.getPersistentData().putBoolean("RadiantDashActive", true);
		entity.getPersistentData().putInt("RadiantDashTicksLeft", dashTicks);
		entity.getPersistentData().putDouble("RadiantDashDirX", look.x);
		entity.getPersistentData().putDouble("RadiantDashDirY", 0);
		entity.getPersistentData().putDouble("RadiantDashDirZ", look.z);
		entity.getPersistentData().putDouble("RadiantDashSpeed", dashSpeed);
		entity.getPersistentData().putDouble("RadiantDashLevel", level);
		entity.getPersistentData().putBoolean("RadiantDashHitMode", true);
	}
}