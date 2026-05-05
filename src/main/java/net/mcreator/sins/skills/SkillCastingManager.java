package net.mcreator.sins.skills;

import net.mcreator.sins.skills.combo.SkillFusionManager;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;

public class SkillCastingManager {
	private static final String CASTING_ACTIVE = "SkillCastingActive";
	private static final String CASTING_SKILL_ID = "SkillCastingSkillId";
	private static final String CASTING_TOTAL = "SkillCastingTotal";
	private static final String CASTING_LEFT = "SkillCastingLeft";

	private SkillCastingManager() {}

	public static boolean isCasting(Entity entity) {
		return entity != null && entity.getPersistentData().getBoolean(CASTING_ACTIVE);
	}

	public static String getCastingSkillId(Entity entity) {
		if (entity == null) return "";
		return entity.getPersistentData().getString(CASTING_SKILL_ID);
	}

	public static int getCastingTotal(Entity entity) {
		if (entity == null) return 0;
		return entity.getPersistentData().getInt(CASTING_TOTAL);
	}

	public static int getCastingLeft(Entity entity) {
		if (entity == null) return 0;
		return entity.getPersistentData().getInt(CASTING_LEFT);
	}

	public static float getCastingProgress(Entity entity) {
		if (entity == null) return 0f;
		int total = getCastingTotal(entity);
		int left = getCastingLeft(entity);
		if (total <= 0) return 0f;
		return Math.max(0f, Math.min(1f, (total - left) / (float) total));
	}

	public static Skill getCastingSkill(Entity entity) {
		String id = getCastingSkillId(entity);
		if (id == null || id.isEmpty()) return null;
		return SkillRegistry.getByStringId(id);
	}

	public static boolean startCast(LevelAccessor world, Entity entity, Skill skill) {
		if (world == null || entity == null || skill == null) return false;
		if (!skill.hasCastTime()) return false;
		if (!skill.canUse(entity)) return false;
		if (isCasting(entity) || SkillHoldManager.isHolding(entity)) return false;

		int castTicks = skill.getEffectiveCastTimeTicks(entity);
		if (castTicks <= 0) return false;

		entity.getPersistentData().putBoolean(CASTING_ACTIVE, true);
		entity.getPersistentData().putString(CASTING_SKILL_ID, skill.stringId());
		entity.getPersistentData().putInt(CASTING_TOTAL, castTicks);
		entity.getPersistentData().putInt(CASTING_LEFT, castTicks);
		return true;
	}

	public static void cancelCast(Entity entity) {
		if (entity == null) return;
		entity.getPersistentData().putBoolean(CASTING_ACTIVE, false);
		entity.getPersistentData().putString(CASTING_SKILL_ID, "");
		entity.getPersistentData().putInt(CASTING_TOTAL, 0);
		entity.getPersistentData().putInt(CASTING_LEFT, 0);
	}

	public static void tick(LevelAccessor world, Entity entity) {
		if (world == null || entity == null || !entity.isAlive()) return;
		if (!isCasting(entity)) return;

		Skill skill = getCastingSkill(entity);
		if (skill == null) {
			cancelCast(entity);
			return;
		}

		int left = getCastingLeft(entity);
		if (left <= 0) {
			finishCast(world, entity, skill);
			return;
		}

		entity.getPersistentData().putInt(CASTING_LEFT, left - 1);
		if (left - 1 <= 0) {
			finishCast(world, entity, skill);
		}
	}

	private static void finishCast(LevelAccessor world, Entity entity, Skill skill) {
		cancelCast(entity);
		skill.use(world, entity);
	}

	public static void tryUse(LevelAccessor world, Entity entity, int slot) {
		if (world == null || entity == null) return;
		if (isCasting(entity)) return;

		int skillId = getBoundSkillId(entity, slot);
		if (skillId == 0) return;

		Skill skill = SkillRegistry.getById(skillId);
		if (skill == null) return;

		// Сначала базовая проверка (мана/КД/раса/уровень)
		if (!skill.canUse(entity)) return;

		// Потом fusion-слой (может поглотить input и дать скрытый результат)
		SkillFusionManager.Decision fusionDecision = SkillFusionManager.handleAttempt(world, entity, skill);
		if (fusionDecision == SkillFusionManager.Decision.CONSUMED) return;

		if (skill.hasCastTime()) {
			startCast(world, entity, skill);
			return;
		}

		if (skill.hasOnHold() || skill.hasOnRelease()) {
			if (!SkillHoldManager.isHolding(entity)) {
				SkillHoldManager.startHold(entity, skill, skill.maxHoldTicks());
			}
			if (skill.hasOnUse()) {
				skill.use(world, entity);
			}
			return;
		}

		skill.use(world, entity);
	}

	public static void onRelease(Entity entity) {
		if (entity == null) return;
		if (!isCasting(entity)) return;

		Skill skill = getCastingSkill(entity);
		if (skill != null && skill.interruptOnRelease()) {
			cancelCast(entity);
		}
	}

	public static void onDamage(Entity entity) {
		if (entity == null || !isCasting(entity)) return;

		Skill skill = getCastingSkill(entity);
		if (skill != null && skill.interruptOnDamage()) {
			cancelCast(entity);
		}
	}

	private static int getBoundSkillId(Entity entity, int slot) {
		var vars = entity.getData(net.mcreator.sins.network.SinsModVariables.PLAYER_VARIABLES);
		return switch (slot) {
			case 1 -> (int) vars.BoundSkillSlot1;
			case 2 -> (int) vars.BoundSkillSlot2;
			case 3 -> (int) vars.BoundSkillSlot3;
			case 4 -> (int) vars.BoundSkillSlot4;
			case 5 -> (int) vars.BoundSkillSlot5;
			case 6 -> (int) vars.BoundSkillSlot6;
			case 7 -> (int) vars.BoundSkillSlot7;
			case 8 -> (int) vars.BoundSkillSlot8;
			case 9 -> (int) vars.BoundSkillSlot9;
			case 10 -> (int) vars.BoundSkillSlot10;
			default -> 0;
		};
	}
}