package net.mcreator.sins.events;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.procedures.HellfireEffectsManager;
import net.mcreator.sins.procedures.PurpleFlameEffectsManager;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingHealEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = SinsMod.MODID)
public class HellfireEventHandler {

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        Level level = player.level();

        if (!level.isClientSide) {
            HellfireEffectsManager.tickPlayer(level, player);
        }
    }

    @SubscribeEvent
    public static void onLivingTick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof LivingEntity living)) return;
        if (living.level().isClientSide) return;

        HellfireEffectsManager.tickWoundsCurse(living);
        HellfireEffectsManager.tickHellfireBurn(living);

        // ✅ НОВОЕ
        PurpleFlameEffectsManager.tickPurpleBurn(living);
        PurpleFlameEffectsManager.tickPurpleCurse(living);
    }

    @SubscribeEvent
    public static void onLivingDamage(LivingDamageEvent.Post event) {
        LivingEntity target = event.getEntity();
        if (target.level().isClientSide) return;

        var source = event.getSource();
        if (source.getEntity() instanceof LivingEntity attacker) {
            HellfireEffectsManager.onPlayerDamaged((Level) target.level(), target, attacker);
        }
    }

    @SubscribeEvent
    public static void onLivingHeal(LivingHealEvent event) {
        LivingEntity entity = event.getEntity();

        if (HellfireEffectsManager.shouldBlockHeal(entity)
                || PurpleFlameEffectsManager.shouldBlockHeal(entity)) {
            event.setCanceled(true);
        }
    }
}