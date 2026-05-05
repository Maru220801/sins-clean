// src/main/java/net/mcreator/sins/procedures/PurpleOrbProcedure.java
package net.mcreator.sins.procedures;

import net.mcreator.sins.entity.PurpleFlameOrbProjectileEntity;
import net.mcreator.sins.skills.MagicScaling;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;

public class PurpleOrbProcedure {

	private static final int BASE_VOLLEY_PERIOD = 4; // часто
	private static final double H_RANGE = 5.0;

	// От чуть ниже центра тела до чуть выше головы
	private static final double Y_BELOW_CENTER = -0.25;
	private static final double Y_ABOVE_HEAD = 0.35;

	public static void executeHold(LevelAccessor world, Entity entity, int holdTicks) {
		if (!(entity instanceof Player player)) return;
		if (!(world instanceof Level level)) return;
		if (level.isClientSide) return;

		Skill skill = SkillRegistry.getByStringId("purple_orb");
		if (skill == null) return;
		int lvl = skill.getLevel(player);
		if (lvl <= 0) return;
		if (skill.getCooldown(player) > 0) return;

		double holdSpeed = MagicScaling.holdChargeSpeedMultiplier(player);
		int volleyPeriod = Math.max(1, (int) Math.round(BASE_VOLLEY_PERIOD / holdSpeed));
		if (holdTicks % volleyPeriod != 0) return;

		int count = 1 + level.random.nextInt(2);

		float damage = (float) ((2.8f + lvl * 0.5f) * MagicScaling.damageMultiplier(player));
		float knockback = (float) ((0.05f + lvl * 0.004f) * (1.0 + 0.003 * MagicScaling.getMagicPower(player)));

		double centerY = player.getY() + player.getBbHeight() * 0.5;
		double minY = centerY + Y_BELOW_CENTER;
		double maxY = player.getY() + player.getBbHeight() + Y_ABOVE_HEAD;

		for (int i = 0; i < count; i++) {
			double ox = (level.random.nextDouble() * 2.0 - 1.0) * H_RANGE;
			double oz = (level.random.nextDouble() * 2.0 - 1.0) * H_RANGE;
			double oy = minY + level.random.nextDouble() * (maxY - minY);

			Vec3 spawnPos = new Vec3(player.getX() + ox, oy, player.getZ() + oz);
			Vec3 spawnOffset = spawnPos.subtract(player.position().add(0, 1.0, 0));

			PurpleFlameOrbProjectileEntity orb =
				new PurpleFlameOrbProjectileEntity(level, player, damage, knockback, spawnOffset);

			level.addFreshEntity(orb);
		}
	}

	public static void executeRelease(LevelAccessor world, Entity entity) {
		// hold-skill logic only
	}
}