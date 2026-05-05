package net.mcreator.sins.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import net.mcreator.sins.SinsMod;
import net.mcreator.sins.client.renderer.FairyDreveswordGeoRenderer;
import net.mcreator.sins.client.renderer.FairyDreveswordShardGeoRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(modid = SinsMod.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class SinsCustomEntities {

    public static final DeferredRegister<EntityType<?>> ENTITIES =
        DeferredRegister.create(Registries.ENTITY_TYPE, SinsMod.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<HellfireEntity>> HELLFIRE =
        ENTITIES.register("hellfire", () ->
            EntityType.Builder.<HellfireEntity>of(HellfireEntity::new, MobCategory.MISC)
                .sized(0.5f, 0.5f).clientTrackingRange(64).updateInterval(1)
                .build("sins:hellfire"));

    public static final DeferredHolder<EntityType<?>, EntityType<GehennaOrbProjectileEntity>> GEHENNA_ORB_PROJECTILE =
        ENTITIES.register("gehenna_orb_projectile", () ->
            EntityType.Builder.<GehennaOrbProjectileEntity>of(GehennaOrbProjectileEntity::new, MobCategory.MISC)
                .sized(0.5f, 0.5f).clientTrackingRange(64).updateInterval(1)
                .build("sins:gehenna_orb_projectile"));

    public static final DeferredHolder<EntityType<?>, EntityType<PurpleFlameOrbProjectileEntity>> PURPLE_ORB =
        ENTITIES.register("purple_orb", () ->
            EntityType.Builder.<PurpleFlameOrbProjectileEntity>of(PurpleFlameOrbProjectileEntity::new, MobCategory.MISC)
                .sized(0.3f, 0.3f).clientTrackingRange(64).updateInterval(1)
                .build("sins:purple_orb"));

    public static final DeferredHolder<EntityType<?>, EntityType<KamiChigiriProjectileEntity>> KAMI_CHIGIRI =
        ENTITIES.register("kami_chigiri", () ->
            EntityType.Builder.<KamiChigiriProjectileEntity>of(KamiChigiriProjectileEntity::new, MobCategory.MISC)
                .sized(1.5f, 1.0f).clientTrackingRange(64).updateInterval(1)
                .build("sins:kami_chigiri"));

    public static final DeferredHolder<EntityType<?>, EntityType<SupernovaProjectileEntity>> SUPERNOVA =
        ENTITIES.register("supernova", () ->
            EntityType.Builder.<SupernovaProjectileEntity>of(SupernovaProjectileEntity::new, MobCategory.MISC)
                .sized(1.0f, 1.0f).clientTrackingRange(128).updateInterval(1)
                .build("sins:supernova"));

    public static final DeferredHolder<EntityType<?>, EntityType<ApocalypseMeteorEntity>> APOCALYPSE_METEOR =
        ENTITIES.register("apocalypse_meteor", () ->
            EntityType.Builder.<ApocalypseMeteorEntity>of(ApocalypseMeteorEntity::new, MobCategory.MISC)
                .sized(1.5f, 1.5f).clientTrackingRange(128).updateInterval(1)
                .build("sins:apocalypse_meteor"));

    public static final DeferredHolder<EntityType<?>, EntityType<HellfireBirdEntity>> HELLFIRE_BIRD =
        ENTITIES.register("hellfire_bird", () ->
            EntityType.Builder.<HellfireBirdEntity>of(HellfireBirdEntity::new, MobCategory.MISC)
                .sized(0.6f, 0.6f).clientTrackingRange(64).updateInterval(1)
                .build("sins:hellfire_bird"));

    // Drevesword
    public static final DeferredHolder<EntityType<?>, EntityType<FairyDreveswordEntity>> FAIRY_SPEAR =
        ENTITIES.register("fairy_spear", () ->
            EntityType.Builder.<FairyDreveswordEntity>of(FairyDreveswordEntity::new, MobCategory.MISC)
                .sized(0.75f, 0.75f).clientTrackingRange(64).updateInterval(1)
                .build("sins:fairy_spear"));

    // Drevesword Shard
    public static final DeferredHolder<EntityType<?>, EntityType<FairyDreveswordShardEntity>> FAIRY_SPEAR_SHARD =
        ENTITIES.register("fairy_spear_shard", () ->
            EntityType.Builder.<FairyDreveswordShardEntity>of(FairyDreveswordShardEntity::new, MobCategory.MISC)
                .sized(0.25f, 0.25f).clientTrackingRange(64).updateInterval(1)
                .build("sins:fairy_spear_shard"));

    public static void register(IEventBus bus) {
        ENTITIES.register(bus);
    }

    @EventBusSubscriber(modid = SinsMod.MODID, bus = EventBusSubscriber.Bus.MOD)
    public static class CommonEntityEvents {
        @SubscribeEvent
        public static void registerAttributes(EntityAttributeCreationEvent event) {
            event.put(FAIRY_SPEAR.get(), FairyDreveswordEntity.createAttributes().build());
            event.put(FAIRY_SPEAR_SHARD.get(), FairyDreveswordShardEntity.createAttributes().build());
        }
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(HELLFIRE.get(), EmptyRenderer::new);
        event.registerEntityRenderer(GEHENNA_ORB_PROJECTILE.get(), EmptyRenderer::new);
        event.registerEntityRenderer(PURPLE_ORB.get(), EmptyRenderer::new);
        event.registerEntityRenderer(KAMI_CHIGIRI.get(), EmptyRenderer::new);
        event.registerEntityRenderer(SUPERNOVA.get(), EmptyRenderer::new);
        event.registerEntityRenderer(APOCALYPSE_METEOR.get(), EmptyRenderer::new);
        event.registerEntityRenderer(HELLFIRE_BIRD.get(), EmptyRenderer::new);
        event.registerEntityRenderer(FAIRY_SPEAR.get(), FairyDreveswordGeoRenderer::new);
        event.registerEntityRenderer(FAIRY_SPEAR_SHARD.get(), FairyDreveswordShardGeoRenderer::new);
    }

    public static class EmptyRenderer<T extends Entity> extends EntityRenderer<T> {
        public EmptyRenderer(EntityRendererProvider.Context context) { super(context); }

        @Override
        public void render(T entity, float yaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        }

        @Override
        public ResourceLocation getTextureLocation(T entity) {
            return ResourceLocation.withDefaultNamespace("textures/misc/white.png");
        }
    }
}
