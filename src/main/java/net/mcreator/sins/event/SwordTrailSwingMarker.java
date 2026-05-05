package net.mcreator.sins.events;

import net.mcreator.sins.init.SinsModMobEffects;
import net.mcreator.sins.network.SwordTrailSyncPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = "sins", bus = EventBusSubscriber.Bus.GAME)
public final class SwordTrailSwingMarker {
    private SwordTrailSwingMarker() {}

    private static final int MARK_TICKS = 5;

    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        if (event.getEntity().level().isClientSide()) return;

        if (event.getEntity() instanceof ServerPlayer player) {
            boolean hasEffect = player.hasEffect(SinsModMobEffects.SWORDBLACKFLAME);
            boolean wasActive = player.getPersistentData().getBoolean("SwordTrailActive");

            // Проверяем: игрок машет И в руке меч
            ItemStack mainHand = player.getMainHandItem();
            boolean holdsSword = !mainHand.isEmpty() && mainHand.getItem() instanceof SwordItem;

            if (player.swinging && holdsSword) {
                MobEffectInstance cur = player.getEffect(SinsModMobEffects.SWORDBLACKFLAME);
                if (cur == null || cur.getDuration() < 2) {
                    player.addEffect(new MobEffectInstance(
                            SinsModMobEffects.SWORDBLACKFLAME,
                            MARK_TICKS, 0,
                            false, false, false
                    ));
                    hasEffect = true;
                }
            }

            if (hasEffect != wasActive) {
                player.getPersistentData().putBoolean("SwordTrailActive", hasEffect);
                PacketDistributor.sendToPlayersTrackingEntityAndSelf(
                        player,
                        new SwordTrailSyncPayload(player.getId(), hasEffect)
                );
            }
        }
    }
}