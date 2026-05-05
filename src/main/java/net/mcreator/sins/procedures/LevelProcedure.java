package net.mcreator.sins.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.core.particles.SimpleParticleType;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.init.SinsModParticleTypes;

import javax.annotation.Nullable;

@EventBusSubscriber
public class LevelProcedure {
    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null)
            return;
        
        SinsModVariables.PlayerVariables vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);
        
        // Проверяем достаточно ли опыта для level up
        if (vars.EXP >= vars.EXPLEVELUP) {
            int oldLevel = (int) vars.Level;
            int newLevel = oldLevel + 1;
            
            // Повышаем уровень
            vars.Level = newLevel;
            
            // Показываем сообщение
            if (entity instanceof Player _player && !_player.level().isClientSide())
                _player.displayClientMessage(Component.literal("LEVEL UP!"), true);
            
            // Сбрасываем опыт и увеличиваем порог
            vars.EXP = 0;
            vars.EXPLEVELUP = vars.EXPLEVELUP + newLevel;
            
            // ═══════════════════════════════════════════════════════════
            // НАЧИСЛЕНИЕ SKILL POINTS
            // ═══════════════════════════════════════════════════════════
            
            int skillPointsGained = 0;
            boolean isMilestone = (newLevel % 5 == 0); // Уровни 5, 10, 15, 20...
            
            if (isMilestone) {
                // Milestone уровень: +5 SP
                skillPointsGained = 5;
                
                // Партиклы milestone
                if (world instanceof ServerLevel _level)
                    _level.sendParticles((SimpleParticleType) (SinsModParticleTypes.LEVEL_5_PAR.get()), x, y, z, 40, 1, 1, 1, 1);
            } else {
                // Обычный уровень: +2 SP
                skillPointsGained = 2;
                
                // Обычные партиклы
                if (world instanceof ServerLevel _level)
                    _level.sendParticles((SimpleParticleType) (SinsModParticleTypes.LEVEL_PAR.get()), x, y, z, 40, 1, 1, 1, 1);
            }
            
            // ═══════════════════════════════════════════════════════════
            // GENIUS: +2 SP каждые 5 уровней (дополнительно!)
            // ═══════════════════════════════════════════════════════════
            
            if (vars.Genius == 1 && newLevel % 5 == 0) {
                skillPointsGained += 2;
                
                // Показываем бонусное сообщение
                if (entity instanceof Player _player && !_player.level().isClientSide()) {
                    _player.displayClientMessage(Component.literal("§6[Genius] +2 Bonus Skill Points!"), false);
                }
            }
            
            // Применяем очки навыков
            vars.SkillPoint = vars.SkillPoint + skillPointsGained;
            
            // Синхронизируем
            vars.markSyncDirty();
        }
    }
}