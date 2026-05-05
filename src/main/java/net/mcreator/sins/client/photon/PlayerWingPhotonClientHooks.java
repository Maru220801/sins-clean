package net.mcreator.sins.client.photon;

import net.mcreator.sins.SinsMod;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiEvent;

@EventBusSubscriber(modid = SinsMod.MODID, value = Dist.CLIENT)
public class PlayerWingPhotonClientHooks {

	@SubscribeEvent
	public static void onRenderGui(RenderGuiEvent.Post event) {
		PlayerWingPhotonLayer.onClientFrame();
	}
}