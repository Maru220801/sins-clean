package net.mcreator.sins.client;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.client.renderer.AbyssTentacleRenderer;
import net.mcreator.sins.init.SinsModCustomEntities;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = SinsMod.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class SinsModCustomRenderers {

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(SinsModCustomEntities.ABYSS_TENTACLE.get(), AbyssTentacleRenderer::new);
        SinsMod.LOGGER.info("[Tentacles] Registered entity renderer");
    }
}