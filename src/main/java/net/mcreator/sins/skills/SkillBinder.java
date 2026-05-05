package net.mcreator.sins.skills;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SkillBinder {

	// Защита от двойного release в один и тот же тик (например авто-release по мане + отпускание кнопки)
	private static final Map<String, Long> LAST_RELEASE_TICK_SERVER = new ConcurrentHashMap<>();
	private static final Map<String, Long> LAST_RELEASE_TICK_CLIENT = new ConcurrentHashMap<>();

	public static void handleUse(LevelAccessor world, Entity entity, int slot) {
		if (entity == null) return;
		SkillCastingManager.tryUse(world, entity, slot);
	}

	public static void handleHold(LevelAccessor world, Entity entity, int slot) {
		if (entity == null) return;

		int skillId = getBoundSkillId(entity, slot);
		if (skillId == 0) return;

		Skill skill = SkillRegistry.getById(skillId);
		if (skill == null) return;

		if (SkillHoldManager.isHolding(entity)
			&& skill.stringId().equals(SkillHoldManager.getHoldingSkillId(entity))
			&& skill.hasOnHold()) {
			skill.hold(world, entity);
		}
	}

	public static void handleRelease(LevelAccessor world, Entity entity, int slot) {
		if (entity == null) return;

		// Если ничего не удерживаем — нечего релизить
		if (!SkillHoldManager.isHolding(entity)) return;

		String holdingId = SkillHoldManager.getHoldingSkillId(entity);
		if (holdingId == null || holdingId.isEmpty()) {
			SkillHoldManager.stopHold(entity);
			return;
		}

		// Важно: release только для того скилла, который привязан к отпущенному слоту
		int boundSkillId = getBoundSkillId(entity, slot);
		if (boundSkillId == 0) return;

		Skill releasedSlotSkill = SkillRegistry.getById(boundSkillId);
		if (releasedSlotSkill == null) return;

		// Отпустили не ту кнопку — ничего не делаем, текущий hold продолжается
		if (!holdingId.equals(releasedSlotSkill.stringId())) return;

		Skill holdingSkill = SkillRegistry.getByStringId(holdingId);
		if (holdingSkill == null) {
			SkillHoldManager.stopHold(entity);
			return;
		}

		// Дедупликация release в один тик
		if (isDuplicateReleaseThisTick(entity, holdingId)) {
			SkillHoldManager.stopHold(entity);
			return;
		}

		if (holdingSkill.hasOnRelease()) {
			holdingSkill.release(world, entity);
		}

		SkillHoldManager.stopHold(entity);
	}

	public static void cleanupEntity(Entity entity) {
		if (entity == null) return;
		String uuid = entity.getUUID().toString();
		LAST_RELEASE_TICK_SERVER.keySet().removeIf(k -> k.startsWith(uuid + "|"));
		LAST_RELEASE_TICK_CLIENT.keySet().removeIf(k -> k.startsWith(uuid + "|"));
		SkillHoldManager.cleanupEntity(entity);
	}

	private static boolean isDuplicateReleaseThisTick(Entity entity, String skillId) {
		long now = entity.level().getGameTime();
		String key = entity.getUUID() + "|" + skillId;

		Map<String, Long> map = entity.level().isClientSide() ? LAST_RELEASE_TICK_CLIENT : LAST_RELEASE_TICK_SERVER;
		Long last = map.get(key);

		if (last != null && last == now) {
			return true;
		}

		map.put(key, now);
		return false;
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