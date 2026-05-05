package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

/**
 * onHold процедура для Soul Drain.
 * Пустая — вся логика тикается автоматически в SoulDrainManager.tick()
 */
public class SoulDrainHoldProcedure {

    public static void execute(LevelAccessor world, Entity entity) {
        // Логика дуэли обрабатывается в SoulDrainManager.tick()
        // Этот метод намеренно пустой
    }
}