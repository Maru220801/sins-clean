package net.mcreator.sins.mark;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import net.minecraft.server.level.ServerPlayer;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.network.SinsModVariables;

@EventBusSubscriber(modid = SinsMod.MODID)
public class SinsDemonMarkDeathHandler {

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        // Только на сервере
        if (event.getEntity().level().isClientSide()) return;
        
        if (!(event.getEntity() instanceof ServerPlayer newPlayer)) return;
        if (!(event.getOriginal() instanceof ServerPlayer oldPlayer)) return;
        
        // Только при смерти, не при возврате из Энда
        if (!event.isWasDeath()) return;

        // Копируем данные из старого игрока для корректного сброса
        copyBuffDataForReset(oldPlayer, newPlayer);
        
        // Получаем переменные нового игрока
        SinsModVariables.PlayerVariables v = newPlayer.getData(SinsModVariables.PLAYER_VARIABLES);
        
        // Принудительный сброс всех баффов
        SinsDemonMarkBuffSystem.forceResetOnDeath(newPlayer, v);
        
        SinsMod.LOGGER.debug("DemonMark buffs reset on death for player: {}", newPlayer.getName().getString());
    }
    
    /**
     * Копирует данные о баффах из старого игрока в нового для корректного сброса
     */
    private static void copyBuffDataForReset(ServerPlayer oldPlayer, ServerPlayer newPlayer) {
        String[] keys = {
            "sins_mark_magic_base",
            "sins_mark_mana_base", 
            "sins_mark_mreg_base",
            "sins_mark_buff_active",
            "sins_mark_last_magic_mult",
            "sins_mark_last_mana_mult",
            "sins_mark_last_mreg_mult"
        };
        
        for (String key : keys) {
            if (oldPlayer.getPersistentData().contains(key)) {
                // Копируем разные типы данных
                if (key.equals("sins_mark_buff_active")) {
                    newPlayer.getPersistentData().putBoolean(key, 
                        oldPlayer.getPersistentData().getBoolean(key));
                } else {
                    newPlayer.getPersistentData().putDouble(key, 
                        oldPlayer.getPersistentData().getDouble(key));
                }
            }
        }
    }
    
    /**
     * Дополнительный обработчик респавна для надёжности
     */
    @SubscribeEvent
    public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (event.getEntity().level().isClientSide()) return;
        if (!(event.getEntity() instanceof ServerPlayer sp)) return;
        
        // Не обрабатываем возврат из Энда
        if (event.isEndConquered()) return;
        
        SinsModVariables.PlayerVariables v = sp.getData(SinsModVariables.PLAYER_VARIABLES);
        
        // Проверяем — если флаг баффов активен, но метки нет, принудительно сбрасываем
        boolean buffActive = sp.getPersistentData().getBoolean("sins_mark_buff_active");
        boolean shouldHaveBuffs = ((int) v.Demon == 1) && v.DmStage > 0 && v.DmCd <= 0 && v.DemonMark > 0;
        
        if (buffActive && !shouldHaveBuffs) {
            SinsDemonMarkBuffSystem.forceResetOnDeath(sp, v);
            SinsMod.LOGGER.debug("DemonMark buffs force-reset on respawn for player: {}", sp.getName().getString());
        }
    }
}