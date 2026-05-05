package net.mcreator.sins.init;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.entity.AbyssTentacleEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SinsModCustomEntities {

    public static final DeferredRegister<EntityType<?>> REGISTRY =
        DeferredRegister.create(Registries.ENTITY_TYPE, SinsMod.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<AbyssTentacleEntity>> ABYSS_TENTACLE =
        REGISTRY.register("abyss_tentacle", () ->
            EntityType.Builder.<AbyssTentacleEntity>of(AbyssTentacleEntity::new, MobCategory.MISC)
                .sized(0.5f, 0.5f)
                .clientTrackingRange(64)
                .updateInterval(1)
                .fireImmune()
                .build("abyss_tentacle")
        );

    public static void register(IEventBus bus) {
        REGISTRY.register(bus);
        SinsMod.LOGGER.info("[Tentacles] Registered custom entities");
    }
}