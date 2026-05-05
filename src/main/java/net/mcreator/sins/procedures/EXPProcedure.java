package net.mcreator.sins.procedures;

import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.network.chat.Component;

import net.mcreator.sins.network.SinsModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class EXPProcedure {
    @SubscribeEvent
    public static void onEntityDeath(LivingDeathEvent event) {
        if (event.getEntity() != null) {
            execute(event, event.getEntity(), event.getSource().getEntity());
        }
    }

    public static void execute(Entity entity, Entity sourceentity) {
        execute(null, entity, sourceentity);
    }

    private static void execute(@Nullable Event event, Entity entity, Entity sourceentity) {
        if (entity == null || sourceentity == null)
            return;
        
        // Базовый опыт
        double rnumber = Mth.nextDouble(RandomSource.create(), 1, 3);
        
        // ═══════════════════════════════════════════════════════════
        // Определяем кто получает опыт (игрок или владелец питомца)
        // ═══════════════════════════════════════════════════════════
        
        Entity expReceiver = null;
        
        if (sourceentity instanceof Player) {
            expReceiver = sourceentity;
        } else if (sourceentity instanceof TamableAnimal tameable && tameable.isTame()) {
            expReceiver = tameable.getOwner();
        }
        
        // Если нет получателя опыта — выходим
        if (expReceiver == null) return;
        
        // Только за убийство не-животных
        if (!(entity instanceof LivingEntity) || entity instanceof Animal) return;
        
        SinsModVariables.PlayerVariables vars = expReceiver.getData(SinsModVariables.PLAYER_VARIABLES);
        
        // ═══════════════════════════════════════════════════════════
        // TALENT: x2 опыт
        // ═══════════════════════════════════════════════════════════
        
        double finalExp = rnumber;
        
        if (vars.Talent == 1) {
            finalExp *= 2;
        }
        
        // ═══════════════════════════════════════════════════════════
        // Начисляем опыт
        // ═══════════════════════════════════════════════════════════
        
        if (vars.EXPLEVELUP > vars.EXP + finalExp) {
            // Ещё не достигли лимита — просто добавляем
            vars.EXP = vars.EXP + finalExp;
            vars.markSyncDirty();
        } else {
            // Достигли лимита — устанавливаем максимум
            vars.EXP = vars.EXPLEVELUP;
            vars.markSyncDirty();
            
            if (expReceiver instanceof Player player && !player.level().isClientSide()) {
                player.displayClientMessage(Component.literal("You need to meditate to raise your level."), true);
            }
        }
    }
}