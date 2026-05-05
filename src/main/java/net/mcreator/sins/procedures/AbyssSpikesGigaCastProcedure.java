package net.mcreator.sins.procedures;

import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;

public class AbyssSpikesGigaCastProcedure {

    public static void execute(LevelAccessor world, Entity entity) {
        if (!(entity instanceof ServerPlayer player)) return;

        var v = player.getData(SinsModVariables.PLAYER_VARIABLES);
        if (!v.AbyssTentaclesActive) return; // только если включен основной режим

        LivingEntity target = AbyssTentaclesTickProcedure.findNearestEnemy(world, player, 10.0);
        if (target == null) return;

        AbyssTentaclesTickProcedure.startGigaVolley(player, target);
    }
}