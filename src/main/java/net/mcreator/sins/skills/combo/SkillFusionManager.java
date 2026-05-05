package net.mcreator.sins.skills.combo;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.procedures.PurpleHellfirePillarProcedure;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class SkillFusionManager {

	public enum Decision {
		PASS,      // обычная логика каста
		CONSUMED   // input поглощен комбо-системой
	}

	private static final String FIRST = "purple_orb";
	private static final String SECOND = "hellfire_pillar";
	private static final int WINDOW_TICKS = 60; // 3 секунды
	private static final Map<UUID, Pending> PENDING = new HashMap<>();

	private SkillFusionManager() {}

	public static Decision handleAttempt(LevelAccessor world, Entity entity, Skill attempted) {
		if (!(entity instanceof Player player) || attempted == null || world == null) return Decision.PASS;
		if (player.level().isClientSide()) return Decision.PASS;

		long now = player.level().getGameTime();
		UUID id = player.getUUID();

		Pending pending = PENDING.get(id);
		if (pending != null && now > pending.expireAtTick) {
			PENDING.remove(id);
			pending = null;
		}

		Skill orb = SkillRegistry.getByStringId(FIRST);
		Skill pillar = SkillRegistry.getByStringId(SECOND);
		if (orb == null || pillar == null) return Decision.PASS;
		if (orb.getLevel(player) <= 0 || pillar.getLevel(player) <= 0) return Decision.PASS;

		// Комбо-режим только с Shift, чтобы обычные касты не ломались
		boolean comboMode = player.isShiftKeyDown();

		// Шаг 2: purple_orb -> hellfire_pillar
		if (comboMode && pending != null && FIRST.equals(pending.firstSkillId) && SECOND.equals(attempted.stringId())) {
			if (!attempted.canUse(player)) {
				PENDING.remove(id);
				return Decision.CONSUMED;
			}

			consumeSkill(player, attempted); // второй скилл уходит в КД/ману, но не кастуется
			PurpleHellfirePillarProcedure.execute(world, player); // скрытый результирующий скилл
			PENDING.remove(id);
			return Decision.CONSUMED;
		}

		// Шаг 1: старт комбо с purple_orb
		if (comboMode && FIRST.equals(attempted.stringId())) {
			if (!attempted.canUse(player)) return Decision.CONSUMED;

			consumeSkill(player, attempted); // первый скилл уходит в КД/ману, но не кастуется
			PENDING.put(id, new Pending(FIRST, now + WINDOW_TICKS));
			return Decision.CONSUMED;
		}

		// Если игрок вышел из combo-mode, pending сбрасываем
		if (!comboMode && pending != null) {
			PENDING.remove(id);
		}

		return Decision.PASS;
	}

	private static void consumeSkill(Player player, Skill skill) {
		var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);

		int mana = skill.getEffectiveManaCost(player);
		int cd = skill.getEffectiveCooldownTicks(player);

		if (mana > 0) vars.Minmana = Math.max(0, vars.Minmana - mana);
		if (cd > 0) Skill.SkillCooldownData.setCooldown(vars, skill.stringId(), cd);

		vars.markSyncDirty();
	}

	public static void clear(Player player) {
		if (player == null) return;
		PENDING.remove(player.getUUID());
	}

	private static final class Pending {
		private final String firstSkillId;
		private final long expireAtTick;

		private Pending(String firstSkillId, long expireAtTick) {
			this.firstSkillId = firstSkillId;
			this.expireAtTick = expireAtTick;
		}
	}
}