package net.mcreator.sins.events;

import net.mcreator.sins.network.DashTrailSyncPayload;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.core.Holder;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = "sins", bus = EventBusSubscriber.Bus.GAME)
public final class DashTrailSyncMarker {
    private DashTrailSyncMarker() {}

    private static final ResourceLocation DASH_TRAIL_ID =
            ResourceLocation.fromNamespaceAndPath("sins", "dashtrail");
    private static final ResourceKey<MobEffect> DASH_TRAIL_KEY =
            ResourceKey.create(Registries.MOB_EFFECT, DASH_TRAIL_ID);

    private static Holder<MobEffect> DASH_TRAIL_HOLDER = null;
    private static boolean RESOLVED = false;

    private static Holder<MobEffect> getHolder() {
        if (!RESOLVED) {
            RESOLVED = true;
            DASH_TRAIL_HOLDER = BuiltInRegistries.MOB_EFFECT.getHolder(DASH_TRAIL_KEY).orElse(null);
        }
        return DASH_TRAIL_HOLDER;
    }

    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        if (event.getEntity().level().isClientSide()) return;

        if (event.getEntity() instanceof ServerPlayer player) {
            Holder<MobEffect> holder = getHolder();
            boolean hasEffect = holder != null && player.hasEffect(holder);
            boolean wasActive = player.getPersistentData().getBoolean("DashTrailActive");

            if (hasEffect != wasActive) {
                player.getPersistentData().putBoolean("DashTrailActive", hasEffect);
                PacketDistributor.sendToPlayersTrackingEntityAndSelf(
                        player,
                        new DashTrailSyncPayload(player.getId(), hasEffect)
                );
            }
        }
    }
}