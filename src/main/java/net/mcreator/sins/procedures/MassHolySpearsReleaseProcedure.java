package net.mcreator.sins.procedures;

import net.minecraft.world.entity.Entity;

public class MassHolySpearsReleaseProcedure {
    public static void execute(Entity entity) {
        if (entity == null)
            return;

        entity.getPersistentData().putInt("MassHolySpearsHoldTicks", 0);
        entity.getPersistentData().putInt("MassHolySpearsCount", 0);
    }
}