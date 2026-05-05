package net.mcreator.sins.procedures;

import net.mcreator.sins.AbyssTentacleModes;
import net.mcreator.sins.AbyssTentaclePersistent;
import net.mcreator.sins.AbyssTentacleStats;
import net.mcreator.sins.entity.AbyssTentacleEntity;
import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;

import java.util.List;

public class AbyssTentaclesToggleProcedure {

    public static void execute(LevelAccessor world, Entity entity) {
        if (!(world instanceof ServerLevel level)) return;
        if (!(entity instanceof ServerPlayer player)) return;

        var v = player.getData(SinsModVariables.PLAYER_VARIABLES);

        if (!v.AbyssTentaclesActive) {
            // ВАЖНО: сначала чистим всё старое
            AbyssTentaclePersistent.clear(player);
            AbyssTentacleModes.clear(player);
            despawnTentacles(level, player);

            v.AbyssTentaclesActive = true;
            v.markSyncDirty();

            int count = AbyssTentacleStats.getTentacleCount(player);
            double maxHp = AbyssTentacleStats.getTentacleMaxHp(player);

            AbyssTentaclePersistent.initHp(player, count, maxHp);
            spawnTentacles(level, player, count);

        } else {
            disable(entity);
        }
    }

    public static void disable(Entity entity) {
        if (!(entity instanceof ServerPlayer player)) return;
        if (!(player.level() instanceof ServerLevel level)) return;

        var v = player.getData(SinsModVariables.PLAYER_VARIABLES);
        v.AbyssTentaclesActive = false;
        v.markSyncDirty();

        AbyssTentacleModes.clear(player);
        AbyssTentaclePersistent.clear(player);
        despawnTentacles(level, player);
    }

    public static void spawnTentacles(ServerLevel level, ServerPlayer player, int count) {
        despawnTentacles(level, player);

        for (int i = 0; i < count; i++) {
            AbyssTentacleEntity tentacle = new AbyssTentacleEntity(level, player, i, count);
            level.addFreshEntity(tentacle);
        }
    }

    public static void despawnTentacles(ServerLevel level, Entity owner) {
        AABB box = owner.getBoundingBox().inflate(96.0);
        List<AbyssTentacleEntity> tentacles = level.getEntitiesOfClass(
            AbyssTentacleEntity.class,
            box,
            t -> t.getOwner() == owner
        );

        for (AbyssTentacleEntity t : tentacles) {
            t.discard();
        }
    }

    public static List<AbyssTentacleEntity> getTentacles(ServerLevel level, Entity owner) {
        AABB box = owner.getBoundingBox().inflate(96.0);
        return level.getEntitiesOfClass(
            AbyssTentacleEntity.class,
            box,
            t -> t.getOwner() == owner
        );
    }
}