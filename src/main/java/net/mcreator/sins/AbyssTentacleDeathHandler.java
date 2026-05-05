package net.mcreator.sins;

import net.mcreator.sins.network.SinsModVariables;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

@EventBusSubscriber(modid = SinsMod.MODID)
public class AbyssTentacleDeathHandler {

    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (!(player.level() instanceof ServerLevel level)) return;

        // полностью чистим систему щупалец
        AbyssTentaclePersistent.clear(player);
        AbyssTentacleModes.clear(player);

        var v = player.getData(SinsModVariables.PLAYER_VARIABLES);
        v.AbyssTentaclesActive = false;
        v.markSyncDirty();
    }
}