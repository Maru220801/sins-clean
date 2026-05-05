package net.mcreator.sins;

import net.mcreator.sins.duel.SoulDrainManager;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingKnockBackEvent;

@EventBusSubscriber(modid = SinsMod.MODID)
public class SoulDrainProtectionHandler {

    // Неуязвимость к урону во время дуэли
    @SubscribeEvent
    public static void onLivingDamage(LivingDamageEvent.Pre event) {
        LivingEntity entity = event.getEntity();
        
        if (SoulDrainManager.get().isEntityInAnyDuel(entity)) {
            // Проверяем источник урона - разрешаем только урон от самой дуэли (magic от участника)
            var source = event.getSource();
            var attacker = source.getEntity();
            
            // Если урон от участника дуэли с этой сущностью - разрешаем (это финальный урон)
            // Иначе - блокируем
            if (attacker instanceof LivingEntity livingAttacker) {
                // Проверяем, являются ли они участниками одной дуэли
                var duel = SoulDrainManager.get().getDuelForVictim(entity.getId());
                if (duel != null && livingAttacker.getUUID().equals(duel.getDemonId())) {
                    // Это урон от кастера жертве после победы - разрешаем
                    return;
                }
                
                var duel2 = SoulDrainManager.get().getDuelForDemon(livingAttacker.getUUID());
                if (duel2 != null && duel2.getVictimEntityId() == entity.getId()) {
                    // Это урон от кастера жертве - разрешаем
                    return;
                }
            }
            
            // Блокируем весь внешний урон
            event.setNewDamage(0);
        }
    }

    // Иммунитет к откидыванию во время дуэли
    @SubscribeEvent
    public static void onKnockback(LivingKnockBackEvent event) {
        LivingEntity entity = event.getEntity();
        
        if (SoulDrainManager.get().isEntityInAnyDuel(entity)) {
            event.setCanceled(true);
        }
    }
}