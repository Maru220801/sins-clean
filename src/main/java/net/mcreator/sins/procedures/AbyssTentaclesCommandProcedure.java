package net.mcreator.sins.procedures;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;

public class AbyssTentaclesCommandProcedure {

    public static void execute(LevelAccessor world, Entity entity) {
        if (world == null || entity == null) return;
        if (!(entity instanceof ServerPlayer player)) return;

        LivingEntity target = AbyssTentaclesTickProcedure.findNearestEnemy(world, player, 8.0);
        if (target == null) return;

        AbyssTentaclesTickProcedure.triggerTentacleAttack(player, target, true);
    }
}