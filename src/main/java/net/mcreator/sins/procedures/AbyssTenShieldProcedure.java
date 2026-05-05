package net.mcreator.sins.procedures;

import net.mcreator.sins.AbyssTentacleModes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AbyssTenShieldProcedure {

    public static void execute(LevelAccessor world, Entity entity) {
        if (!(entity instanceof ServerPlayer player)) return;

        if (AbyssTentacleModes.SHIELD.equals(AbyssTentacleModes.get(player))) {
            AbyssTentacleModes.clear(player);
        } else {
            AbyssTentacleModes.set(player, AbyssTentacleModes.SHIELD, 60);
        }
    }
}