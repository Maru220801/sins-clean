package net.mcreator.sins.events;

import net.mcreator.sins.FlightState;
import net.mcreator.sins.init.SinsModMobEffects;
import net.mcreator.sins.network.FlightTrailSyncPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = "sins", bus = EventBusSubscriber.Bus.GAME)
public final class FlightTrailMarker {
    private FlightTrailMarker() {}

    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        if (event.getEntity().level().isClientSide()) return;
        if (!(event.getEntity() instanceof ServerPlayer player)) return;

        boolean isFlying = FlightState.isFlying(player.getUUID());
        boolean isBoosting = FlightState.isBoosting(player.getUUID());
        boolean wasActive = player.getPersistentData().getBoolean("FlightTrailActive");

        // Трейл активен когда бустим ИЛИ скорость высокая
        boolean shouldBeActive = false;

        if (isFlying && isBoosting) {
            shouldBeActive = true;
        } else if (isFlying) {
            double hSpeed = player.getDeltaMovement().horizontalDistance();
            if (hSpeed > 0.8) {
                shouldBeActive = true;
            }
        }

        if (shouldBeActive != wasActive) {
            player.getPersistentData().putBoolean("FlightTrailActive", shouldBeActive);

            PacketDistributor.sendToPlayersTrackingEntityAndSelf(
                    player,
                    new FlightTrailSyncPayload(player.getId(), shouldBeActive)
            );
        }

        // Эффект для системы
        if (shouldBeActive) {
            MobEffectInstance cur = player.getEffect(SinsModMobEffects.FLIGHT_TRAIL);
            if (cur == null || cur.getDuration() < 2) {
                player.addEffect(new MobEffectInstance(
                        SinsModMobEffects.FLIGHT_TRAIL,
                        5, 0, false, false, false
                ));
            }
        }
    }
}