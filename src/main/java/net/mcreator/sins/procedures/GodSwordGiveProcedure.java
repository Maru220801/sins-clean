package net.mcreator.sins.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.sins.skills.SkillRegistry;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.init.SinsModMobEffects;

public class GodSwordGiveProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		int level = 0;
		if (entity instanceof Player player) {
			Skill skill = SkillRegistry.getByStringId("god_light_sword");
			if (skill != null) {
				level = skill.getLevel(player);
			}
		}
		entity.getPersistentData().putDouble("godlightbladelevel", level);
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(SinsModMobEffects.GODLIGHTBLADE, (int) (600 + entity.getData(SinsModVariables.PLAYER_VARIABLES).MagicPower), (int) (entity.getPersistentData().getDouble("godlightbladelevel") - 1)));
	}
}