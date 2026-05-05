package net.mcreator.sins.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.init.SinsModFairyForestContent;

@EventBusSubscriber(modid = SinsMod.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class FairyForestPinkLiquidClient {

	@SubscribeEvent
	public static void onClientSetup(FMLClientSetupEvent event) {
		event.enqueueWork(() -> {
			ItemBlockRenderTypes.setRenderLayer(SinsModFairyForestContent.FOUNTAIN_PINK_LIQUID.get(), RenderType.translucent());
		});
	}

	@SubscribeEvent
	public static void registerBlockColors(RegisterColorHandlersEvent.Block event) {
		event.register((state, level, pos, tintIndex) -> {
			if (tintIndex == 0) {
				return 0xFF4FA8; // красно-розовая вода
			}
			return 0xFFFFFFFF;
		}, SinsModFairyForestContent.FOUNTAIN_PINK_LIQUID.get());
	}
}