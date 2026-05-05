package net.mcreator.sins.client.photon;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiEvent;

import net.mcreator.sins.SinsMod;

@EventBusSubscriber(modid = SinsMod.MODID, value = Dist.CLIENT)
public class PlayerLightBladePhotonClientHooks {

	@SubscribeEvent
	public static void onRenderGui(RenderGuiEvent.Post event) {
		PlayerLightBladePhotonLayer.onClientFrame();
	}
}