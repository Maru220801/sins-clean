package net.mcreator.sins.client;

import org.lwjgl.glfw.GLFW;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;

import net.mcreator.sins.network.KeyBindSkillMessage;

@EventBusSubscriber(value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class BoundSkillKeyMappings {
	public static final KeyMapping BOUND_SLOT_1 = new KeyMapping("key.sins.bound_slot_1", GLFW.GLFW_KEY_1, "key.categories.sins.bound");
	public static final KeyMapping BOUND_SLOT_2 = new KeyMapping("key.sins.bound_slot_2", GLFW.GLFW_KEY_2, "key.categories.sins.bound");
	public static final KeyMapping BOUND_SLOT_3 = new KeyMapping("key.sins.bound_slot_3", GLFW.GLFW_KEY_3, "key.categories.sins.bound");
	public static final KeyMapping BOUND_SLOT_4 = new KeyMapping("key.sins.bound_slot_4", GLFW.GLFW_KEY_4, "key.categories.sins.bound");
	public static final KeyMapping BOUND_SLOT_5 = new KeyMapping("key.sins.bound_slot_5", GLFW.GLFW_KEY_5, "key.categories.sins.bound");
	public static final KeyMapping BOUND_SLOT_6 = new KeyMapping("key.sins.bound_slot_6", GLFW.GLFW_KEY_6, "key.categories.sins.bound");
	public static final KeyMapping BOUND_SLOT_7 = new KeyMapping("key.sins.bound_slot_7", GLFW.GLFW_KEY_7, "key.categories.sins.bound");
	public static final KeyMapping BOUND_SLOT_8 = new KeyMapping("key.sins.bound_slot_8", GLFW.GLFW_KEY_8, "key.categories.sins.bound");
	public static final KeyMapping BOUND_SLOT_9 = new KeyMapping("key.sins.bound_slot_9", GLFW.GLFW_KEY_9, "key.categories.sins.bound");
	public static final KeyMapping BOUND_SLOT_10 = new KeyMapping("key.sins.bound_slot_10", GLFW.GLFW_KEY_0, "key.categories.sins.bound");

	private static boolean old1 = false;
	private static boolean old2 = false;
	private static boolean old3 = false;
	private static boolean old4 = false;
	private static boolean old5 = false;
	private static boolean old6 = false;
	private static boolean old7 = false;
	private static boolean old8 = false;
	private static boolean old9 = false;
	private static boolean old10 = false;

	private static long last1 = 0;
	private static long last2 = 0;
	private static long last3 = 0;
	private static long last4 = 0;
	private static long last5 = 0;
	private static long last6 = 0;
	private static long last7 = 0;
	private static long last8 = 0;
	private static long last9 = 0;
	private static long last10 = 0;

	@SubscribeEvent
	public static void registerKeys(RegisterKeyMappingsEvent event) {
		event.register(BOUND_SLOT_1);
		event.register(BOUND_SLOT_2);
		event.register(BOUND_SLOT_3);
		event.register(BOUND_SLOT_4);
		event.register(BOUND_SLOT_5);
		event.register(BOUND_SLOT_6);
		event.register(BOUND_SLOT_7);
		event.register(BOUND_SLOT_8);
		event.register(BOUND_SLOT_9);
		event.register(BOUND_SLOT_10);
	}

	@EventBusSubscriber(value = Dist.CLIENT)
	public static class RuntimeHandler {
		@SubscribeEvent
		public static void clientTick(ClientTickEvent.Post event) {
			Minecraft mc = Minecraft.getInstance();
			if (mc.player == null)
				return;
			if (mc.screen != null)
				return;

			handleKey(BOUND_SLOT_1, 0, 1, old1, last1);
			old1 = BOUND_SLOT_1.isDown();
			if (BOUND_SLOT_1.isDown() && !old1) last1 = System.currentTimeMillis();

			handleKey(BOUND_SLOT_2, 2, 3, old2, last2);
			old2 = BOUND_SLOT_2.isDown();
			if (BOUND_SLOT_2.isDown() && !old2) last2 = System.currentTimeMillis();

			handleKey(BOUND_SLOT_3, 4, 5, old3, last3);
			old3 = BOUND_SLOT_3.isDown();
			if (BOUND_SLOT_3.isDown() && !old3) last3 = System.currentTimeMillis();

			handleKey(BOUND_SLOT_4, 6, 7, old4, last4);
			old4 = BOUND_SLOT_4.isDown();
			if (BOUND_SLOT_4.isDown() && !old4) last4 = System.currentTimeMillis();

			handleKey(BOUND_SLOT_5, 8, 9, old5, last5);
			old5 = BOUND_SLOT_5.isDown();
			if (BOUND_SLOT_5.isDown() && !old5) last5 = System.currentTimeMillis();

			handleKey(BOUND_SLOT_6, 10, 11, old6, last6);
			old6 = BOUND_SLOT_6.isDown();
			if (BOUND_SLOT_6.isDown() && !old6) last6 = System.currentTimeMillis();

			handleKey(BOUND_SLOT_7, 12, 13, old7, last7);
			old7 = BOUND_SLOT_7.isDown();
			if (BOUND_SLOT_7.isDown() && !old7) last7 = System.currentTimeMillis();

			handleKey(BOUND_SLOT_8, 14, 15, old8, last8);
			old8 = BOUND_SLOT_8.isDown();
			if (BOUND_SLOT_8.isDown() && !old8) last8 = System.currentTimeMillis();

			handleKey(BOUND_SLOT_9, 16, 17, old9, last9);
			old9 = BOUND_SLOT_9.isDown();
			if (BOUND_SLOT_9.isDown() && !old9) last9 = System.currentTimeMillis();

			handleKey(BOUND_SLOT_10, 18, 19, old10, last10);
			old10 = BOUND_SLOT_10.isDown();
			if (BOUND_SLOT_10.isDown() && !old10) last10 = System.currentTimeMillis();
		}

		private static void handleKey(KeyMapping key, int pressType, int releaseType, boolean oldState, long lastPress) {
			Minecraft mc = Minecraft.getInstance();
			boolean down = key.isDown();

			if (down && !oldState) {
				PacketDistributor.sendToServer(new KeyBindSkillMessage(pressType, 0));
				KeyBindSkillMessage.pressAction(mc.player, pressType, 0);
			} else if (!down && oldState) {
				int dt = (int) (System.currentTimeMillis() - lastPress);
				PacketDistributor.sendToServer(new KeyBindSkillMessage(releaseType, dt));
				KeyBindSkillMessage.pressAction(mc.player, releaseType, dt);
			}
		}
	}
}