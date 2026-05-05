package net.mcreator.sins.procedures;

import net.mcreator.sins.AbyssTentacleModes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class AbyssTenWalkProcedure {

    public static void execute(LevelAccessor world, Entity entity) {
        if (!(entity instanceof ServerPlayer player)) return;

        String mode = AbyssTentacleModes.get(player);

        if (AbyssTentacleModes.WALK.equals(mode)) {
            AbyssTentacleModes.clear(player);
        } else {
            AbyssTentacleModes.set(player, AbyssTentacleModes.WALK, 20 * 60); // 60 сек
        }
    }
}