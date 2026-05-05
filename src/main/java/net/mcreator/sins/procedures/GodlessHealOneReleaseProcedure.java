package net.mcreator.sins.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.network.SinsModVariables;

public class GodlessHealOneReleaseProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		entity.getPersistentData().putBoolean("Heal", false);
		if (entity instanceof Player player) {
			var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
			Skill.SkillCooldownData.setCooldown(vars, "godless_heal_1", 260);
			vars.markSyncDirty();
		}
	}
}