package net.mcreator.sins.event;

import net.mcreator.sins.procedures.CurseEffectsProcedure;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;

@EventBusSubscriber
public class CurseKillHandler {

    @SubscribeEvent
    public static void onEntityKilled(LivingDeathEvent event) {
        // Проверяем, что убийца - игрок
        if (event.getSource().getEntity() instanceof Player player) {
            // Hungry Gambit - восстановление голода при убийстве
            CurseEffectsProcedure.onKillRestoreHunger(player);
        }
    }
}