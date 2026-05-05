package net.mcreator.sins.procedures;

import net.mcreator.sins.AbyssTentacleModes;
import net.mcreator.sins.AbyssTentacleStats;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;

import java.util.Comparator;
import java.util.List;

public class AbyssTenImpaleProcedure {

    public static void execute(LevelAccessor world, Entity entity) {
        if (!(world instanceof ServerLevel level)) return;
        if (!(entity instanceof ServerPlayer player)) return;

        // target-based impale (как ты попросил вернуть)
        float reach = AbyssTentacleStats.getRange(player) * player.getScale();
        AABB box = player.getBoundingBox().inflate(reach);

        List<LivingEntity> targets = level.getEntitiesOfClass(
            LivingEntity.class,
            box,
            e -> e != player && e.isAlive() && e.isPickable()
        );

        if (targets.isEmpty()) return;

        targets.sort(Comparator.comparingDouble(e -> e.distanceTo(player)));
        LivingEntity target = targets.get(0);

        AbyssTentacleModes.set(player, AbyssTentacleModes.IMPALE, 60, target.getId());
    }
}