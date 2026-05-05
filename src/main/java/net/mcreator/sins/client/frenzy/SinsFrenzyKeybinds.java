package net.mcreator.sins.client.frenzy;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

import net.mcreator.sins.SinsMod;

@EventBusSubscriber(modid = SinsMod.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class SinsFrenzyKeybinds {
	public static KeyMapping MARK_HOLD;

	@SubscribeEvent
	public static void registerKeys(RegisterKeyMappingsEvent event) {
		MARK_HOLD = new KeyMapping(
				"key.sins.mark_hold",
				GLFW.GLFW_KEY_G,
				"key.categories.sins"
		);
		event.register(MARK_HOLD);
	}
}