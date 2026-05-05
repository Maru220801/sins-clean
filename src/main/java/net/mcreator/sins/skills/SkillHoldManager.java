package net.mcreator.sins.skills;

import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SkillHoldManager {
	private static final Map<String, HoldData> SERVER_HOLDS = new ConcurrentHashMap<>();
	private static final Map<String, HoldData> CLIENT_HOLDS = new ConcurrentHashMap<>();

	private SkillHoldManager() {}

	private static Map<String, HoldData> map(Entity entity) {
		return entity.level().isClientSide() ? CLIENT_HOLDS : SERVER_HOLDS;
	}

	private static String getKey(Entity entity) {
		return entity.getUUID().toString();
	}

	public static boolean isHolding(Entity entity) {
		if (entity == null || !entity.isAlive()) return false;
		return map(entity).containsKey(getKey(entity));
	}

	public static String getHoldingSkillId(Entity entity) {
		if (entity == null) return null;
		HoldData d = map(entity).get(getKey(entity));
		return d != null ? d.skillId : null;
	}

	public static int getHoldingTicks(Entity entity) {
		if (entity == null) return 0;
		HoldData d = map(entity).get(getKey(entity));
		return d != null ? d.ticks : 0;
	}

	public static int getHoldingMaxTicks(Entity entity) {
		if (entity == null) return 0;
		HoldData d = map(entity).get(getKey(entity));
		return d != null ? d.maxTicks : 0;
	}

	public static Skill getHoldingSkill(Entity entity) {
		String id = getHoldingSkillId(entity);
		return id != null ? SkillRegistry.getByStringId(id) : null;
	}

	public static void startHold(Entity entity, Skill skill, int maxTicks) {
		if (entity == null || skill == null || !entity.isAlive()) return;
		map(entity).put(getKey(entity), new HoldData(skill.stringId(), Math.max(1, maxTicks)));
	}

	public static void stopHold(Entity entity) {
		if (entity == null) return;
		map(entity).remove(getKey(entity));
	}

	public static void tickHold(Entity entity) {
		if (entity == null || !entity.isAlive()) {
			if (entity != null) stopHold(entity);
			return;
		}
		if (!isHolding(entity)) return;

		HoldData data = map(entity).get(getKey(entity));
		if (data == null) return;

		Skill skill = SkillRegistry.getByStringId(data.skillId);
		if (skill == null) {
			stopHold(entity);
			return;
		}

		// MP=100 -> x3 скорость зарядки
		double holdSpeed = MagicScaling.holdChargeSpeedMultiplier(entity);
		data.progress += Math.max(0.0, holdSpeed);

		if (!skill.hasOvercharge()) {
			data.progress = Math.min(data.progress, data.maxTicks);
		}

		data.ticks = (int) Math.floor(data.progress);
		if (!skill.hasOvercharge() && data.ticks > data.maxTicks) {
			data.ticks = data.maxTicks;
		}

		if (entity.level().isClientSide()) return;
		if (!(entity instanceof Player player)) {
			stopHold(entity);
			return;
		}

		// Пер-тик мана:
		// 1) manaPerTick, если задан
		// 2) иначе manaCost как цена за тик для hold-скилла
		int baseTickCost = skill.getManaPerTick() > 0 ? skill.getManaPerTick() : skill.manaCost();
		int tickCost = MagicScaling.scaleManaCost(baseTickCost, player);

		if (tickCost > 0) {
			var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
			if (vars.Minmana < tickCost) {
				// Ключевой фикс: при обрыве по мане всё равно вызываем release
				breakHoldWithRelease(entity, skill);
				return;
			}
			vars.Minmana = Math.max(0, vars.Minmana - tickCost);
			vars.markSyncDirty();
		}
	}

	private static void breakHoldWithRelease(Entity entity, Skill skill) {
		if (entity == null || skill == null) {
			if (entity != null) stopHold(entity);
			return;
		}
		if (entity.level().isClientSide()) {
			stopHold(entity);
			return;
		}

		// release вызываем ДО stopHold, чтобы в контексте был корректный holdTicks
		if (isHolding(entity) && skill.stringId().equals(getHoldingSkillId(entity)) && skill.hasOnRelease()) {
			skill.release(entity.level(), entity);
		}
		stopHold(entity);
	}

	public static void cleanupEntity(Entity entity) {
		stopHold(entity);
	}

	public static void clearAll() {
		SERVER_HOLDS.clear();
		CLIENT_HOLDS.clear();
	}

	private static class HoldData {
		String skillId;
		int ticks;
		double progress;
		int maxTicks;

		HoldData(String skillId, int maxTicks) {
			this.skillId = skillId;
			this.maxTicks = maxTicks;
			this.ticks = 0;
			this.progress = 0.0;
		}
	}
}