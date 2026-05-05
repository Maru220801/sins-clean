package net.mcreator.sins.procedures;

import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class DoubleJumpProcedure {
    
    // Вызывается при попытке прыжка в воздухе
    public static boolean canDoubleJump(Entity entity) {
        if (!(entity instanceof Player player)) return false;
        
        var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
        return vars.INDDoubleJump >= 1 && vars.DoubleJumpAvailable > 0;
    }
    
    // Выполняет двойной прыжок
    public static void execute(Entity entity) {
        if (!(entity instanceof Player player)) return;
        
        var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
        
        if (vars.INDDoubleJump < 1 || vars.DoubleJumpAvailable <= 0) return;
        
        // Выполняем прыжок
        Vec3 motion = player.getDeltaMovement();
        player.setDeltaMovement(motion.x, 0.5, motion.z); // Импульс вверх
        player.hasImpulse = true;
        player.fallDistance = 0; // Сброс урона от падения
        
        // Уменьшаем доступные прыжки
        vars.DoubleJumpAvailable -= 1;
        vars.markSyncDirty();
    }
    
    // Сброс прыжков при приземлении
    public static void resetOnGround(Entity entity) {
        if (!(entity instanceof Player player)) return;
        
        var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
        
        if (vars.INDDoubleJump >= 1) {
            vars.DoubleJumpAvailable = 1; // 1 дополнительный прыжок
            vars.markSyncDirty();
        }
    }
}