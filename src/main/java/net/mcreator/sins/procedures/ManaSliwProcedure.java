package net.mcreator.sins.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.init.SinsModMobEffects;

public class ManaSliwProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;

		SinsModVariables.PlayerVariables vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);

		// ═══════════════════════════════════════════════════════════
		// ManaMoreMax (обновляем только если реально изменилось)
		// ═══════════════════════════════════════════════════════════
		boolean newManaMoreMax = vars.Minmana > vars.max_mana;
		if (vars.ManaMoreMax != newManaMoreMax) {
			vars.ManaMoreMax = newManaMoreMax;
			vars.markSyncDirty();
		}

		// ═══════════════════════════════════════════════════════════
		// Регенерация маны (не в бою, RegenMana=true, не в присяде, cooldown<=0)
		// ═══════════════════════════════════════════════════════════
		boolean inCombat = (entity instanceof LivingEntity liv && liv.hasEffect(SinsModMobEffects.COMBAT_EF));

		if (!inCombat
				&& vars.RegenMana
				&& !entity.isShiftKeyDown()
				&& vars.cooldownmana <= 0) {

			// Если мана выше максимума — ничего не делаем (как было)
			if (!vars.ManaMoreMax) {

				// ═══════════════════════════════════════════════════════════
				// НОВАЯ ФОРМУЛА (как ты просил):
				// Minmana + 1 + INDManaRegen
				// + ManaFlow x2 (как у тебя было)
				// ═══════════════════════════════════════════════════════════
				double regen = 1.0 + vars.INDManaRegen / 10;

				if (vars.ManaFlow == 1) {
					regen *= 2.0;
				}

				// Партиклы регена
				spawnManaParticles(entity);

				// Применение с ограничением до max_mana
				double newMana = vars.Minmana + regen;
				if (newMana >= vars.max_mana) {
					vars.Minmana = vars.max_mana;
				} else {
					vars.Minmana = newMana;
				}

				// СДЕЛАТЬ "РАЗ В СЕКУНДУ":
				// если execute() вызывается каждый тик, то 20 тиков = 1 сек.
				vars.cooldownmana = 0;

				vars.markSyncDirty();
			}
		}
	}

	// ═══════════════════════════════════════════════════════════
	// Партиклы регенерации маны
	// ═══════════════════════════════════════════════════════════
	private static void spawnManaParticles(Entity entity) {
		if (!entity.level().isClientSide() && entity.getServer() != null) {
			entity.getServer().getCommands().performPrefixedCommand(
				new CommandSourceStack(
					CommandSource.NULL,
					entity.position(),
					entity.getRotationVector(),
					entity.level() instanceof ServerLevel ? (ServerLevel) entity.level() : null,
					4,
					entity.getName().getString(),
					entity.getDisplayName(),
					entity.level().getServer(),
					entity
				),
				"/photon fx photon:manareg entity @s 0 0 0 0 0 0 0 true true"
			);
		}
	}
}