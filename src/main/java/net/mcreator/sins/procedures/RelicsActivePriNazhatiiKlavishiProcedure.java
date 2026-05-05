package net.mcreator.sins.procedures;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.mcreator.sins.entity.CloneManager;

public class RelicsActivePriNazhatiiKlavishiProcedure {
    
    public static void execute(LevelAccessor world, Entity entity) {
        if (entity == null) return;
        if (world.isClientSide()) return;
        if (!(entity instanceof ServerPlayer player)) return;

        // Shift + клавиша = отозвать клона
        if (player.isShiftKeyDown()) {
            int before = CloneManager.getCloneCount(player);
            
            if (before == 0) {
                player.displayClientMessage(
                    net.minecraft.network.chat.Component.literal("§cНет активных клонов"),
                    true
                );
                return;
            }

            CloneManager.dismissOneClone(player);
            
            int after = CloneManager.getCloneCount(player);
            String cdInfo = CloneManager.getCooldownInfo(player);
            player.displayClientMessage(
                net.minecraft.network.chat.Component.literal(
                    "§eКлон отозван (" + after + "/" + CloneManager.MAX_CLONES + ")" + cdInfo
                ),
                true
            );
        } 
        // Просто клавиша = создать клона
        else {
            SpawnPlayerCloneProcedure.execute(world, entity);
        }
    }
}