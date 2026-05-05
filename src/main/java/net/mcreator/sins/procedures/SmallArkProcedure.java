package net.mcreator.sins.procedures;

import net.mcreator.sins.entity.SmallKovchegEntity;
import net.mcreator.sins.init.SinsModEntities;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;

public class SmallArkProcedure {
	public static void execute(LevelAccessor world, Entity caster) {
		if (caster == null || caster.level().isClientSide())
			return;
		if (!(world instanceof ServerLevel serverLevel))
			return;

		int level = getSkillLevel(caster, "small_ark");

		LivingEntity target;
		boolean allyMode;

		if (caster.isShiftKeyDown() && caster instanceof LivingEntity self) {
			target = self;
			allyMode = true;
		} else {
			target = SmallArkTargetingProcedure.getLookTarget(caster, 20);
			if (target == null)
				return;
			allyMode = isSameParty(caster, target);
		}

		removeOldArkOnTarget(serverLevel, target);

		SmallKovchegEntity ark = new SmallKovchegEntity(SinsModEntities.SMALL_KOVCHEG.get(), serverLevel);
		ark.setPos(target.getX(), target.getY(), target.getZ());
		ark.getPersistentData().putInt("ArkLevel", level);
		ark.getPersistentData().putString("ArkOwnerUUID", caster.getStringUUID());
		ark.getPersistentData().putString("ArkTargetUUID", target.getStringUUID());
		ark.getPersistentData().putBoolean("ArkAllyMode", allyMode);
		ark.getPersistentData().putInt("ArkLife", allyMode ? 300 : 200);

		float maxHealth = 80.0f + level * 15.0f;
		if (ark.getAttribute(Attributes.MAX_HEALTH) != null) {
			ark.getAttribute(Attributes.MAX_HEALTH).setBaseValue(maxHealth);
		}
		ark.setHealth(maxHealth);

		if (allyMode) {
			caster.getPersistentData().putBoolean("SmallArkHolding", true);
		}

		serverLevel.addFreshEntity(ark);
	}

	private static void removeOldArkOnTarget(ServerLevel level, LivingEntity target) {
		String targetUuid = target.getStringUUID();

		for (SmallKovchegEntity ark : level.getEntitiesOfClass(SmallKovchegEntity.class, target.getBoundingBox().inflate(64))) {
			if (targetUuid.equals(ark.getPersistentData().getString("ArkTargetUUID"))) {
				ark.discard();
			}
		}
	}

	private static boolean isSameParty(Entity source, Entity target) {
		if (!(source instanceof LivingEntity sourceLiving) || !(target instanceof LivingEntity targetLiving))
			return false;

		String teamA = getTeamName(sourceLiving);
		String teamB = getTeamName(targetLiving);
		return !teamA.isEmpty() && teamA.equals(teamB);
	}

	private static String getTeamName(LivingEntity entity) {
		return entity.level().getScoreboard().getPlayersTeam(entity instanceof Player player ? player.getGameProfile().getName() : entity.getStringUUID()) != null
				? entity.level().getScoreboard().getPlayersTeam(entity instanceof Player player ? player.getGameProfile().getName() : entity.getStringUUID()).getName()
				: "";
	}

	private static int getSkillLevel(Entity entity, String skillId) {
		if (entity instanceof Player player) {
			Skill skill = SkillRegistry.getByStringId(skillId);
			if (skill != null)
				return skill.getLevel(player);
		}
		return 1;
	}
}