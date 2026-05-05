package net.mcreator.sins.client;

import net.mcreator.sins.client.gui.SkillTreeScreen;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = "sins", value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class SkillTreeKeyHandler {

    public static final KeyMapping SKILL_TREE_KEY = new KeyMapping(
            "key.sins.skill_tree",
            GLFW.GLFW_KEY_K,
            "key.categories.sins"
    );

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(SKILL_TREE_KEY);
        // FLIGHT_KEY регистрируется в KeyBindings.java, не здесь
    }

    @EventBusSubscriber(modid = "sins", value = Dist.CLIENT, bus = EventBusSubscriber.Bus.GAME)
    public static class KeyListener {

        @SubscribeEvent
        public static void onClientTick(ClientTickEvent.Post event) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null) return;

            if (SKILL_TREE_KEY.consumeClick()) {
                if (mc.screen == null) {
                    mc.setScreen(new SkillTreeScreen());
                }
            }
        }
    }
}