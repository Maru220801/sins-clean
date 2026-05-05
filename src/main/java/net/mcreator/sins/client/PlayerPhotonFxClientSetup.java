package net.mcreator.sins.client;

import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.resources.PlayerSkin;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = "sins", bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class PlayerPhotonFxClientSetup {
    private PlayerPhotonFxClientSetup() {}

    @SubscribeEvent
    public static void addLayers(EntityRenderersEvent.AddLayers event) {
        PlayerRenderer wide = event.getSkin(PlayerSkin.Model.WIDE);
        if (wide != null) wide.addLayer(new PlayerRightItemPhotonFxLayer(wide));

        PlayerRenderer slim = event.getSkin(PlayerSkin.Model.SLIM);
        if (slim != null) slim.addLayer(new PlayerRightItemPhotonFxLayer(slim));
    }
}