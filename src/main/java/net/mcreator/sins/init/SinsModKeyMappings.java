/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.sins.init;

import org.lwjgl.glfw.GLFW;

import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;

import net.mcreator.sins.network.*;

@EventBusSubscriber(Dist.CLIENT)
public class SinsModKeyMappings {
	public static final KeyMapping MANA_REGEN = new KeyMapping("key.sins.mana_regen", GLFW.GLFW_KEY_C, "key.categories.misc") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				PacketDistributor.sendToServer(new ManaRegenMessage(0, 0));
				ManaRegenMessage.pressAction(Minecraft.getInstance().player, 0, 0);
				MANA_REGEN_LASTPRESS = System.currentTimeMillis();
			} else if (isDownOld != isDown && !isDown) {
				int dt = (int) (System.currentTimeMillis() - MANA_REGEN_LASTPRESS);
				PacketDistributor.sendToServer(new ManaRegenMessage(1, dt));
				ManaRegenMessage.pressAction(Minecraft.getInstance().player, 1, dt);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping DEMON_MARK_ACTIVE = new KeyMapping("key.sins.demon_mark_active", GLFW.GLFW_KEY_B, "key.categories.misc") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				PacketDistributor.sendToServer(new DemonMarkActiveMessage(0, 0));
				DemonMarkActiveMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping DEMON_MARK_STAGE_UP = new KeyMapping("key.sins.demon_mark_stage_up", GLFW.GLFW_KEY_X, "key.categories.misc");
	public static final KeyMapping BUFFED = new KeyMapping("key.sins.buffed", GLFW.GLFW_KEY_C, "key.categories.misc") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				PacketDistributor.sendToServer(new BuffedMessage(0, 0));
				BuffedMessage.pressAction(Minecraft.getInstance().player, 0, 0);
				BUFFED_LASTPRESS = System.currentTimeMillis();
			} else if (isDownOld != isDown && !isDown) {
				int dt = (int) (System.currentTimeMillis() - BUFFED_LASTPRESS);
				PacketDistributor.sendToServer(new BuffedMessage(1, dt));
				BuffedMessage.pressAction(Minecraft.getInstance().player, 1, dt);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping RELICS_SWAP = new KeyMapping("key.sins.relics_swap", GLFW.GLFW_KEY_G, "key.categories.misc") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				PacketDistributor.sendToServer(new RelicsSwapMessage(0, 0));
				RelicsSwapMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping ABILITIES = new KeyMapping("key.sins.abilities", GLFW.GLFW_KEY_M, "key.categories.misc") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				PacketDistributor.sendToServer(new AbilitiesMessage(0, 0));
				AbilitiesMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping MODES_SK_1 = new KeyMapping("key.sins.modes_sk_1", GLFW.GLFW_KEY_Z, "key.categories.misc") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				PacketDistributor.sendToServer(new ModesSK1Message(0, 0));
				ModesSK1Message.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping MODES_SK_2 = new KeyMapping("key.sins.modes_sk_2", GLFW.GLFW_KEY_X, "key.categories.misc");
	public static final KeyMapping MODES_SK_3 = new KeyMapping("key.sins.modes_sk_3", GLFW.GLFW_KEY_Z, "key.categories.misc");
	public static final KeyMapping MEDITATION = new KeyMapping("key.sins.meditation", GLFW.GLFW_KEY_R, "key.categories.misc") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				PacketDistributor.sendToServer(new MeditationMessage(0, 0));
				MeditationMessage.pressAction(Minecraft.getInstance().player, 0, 0);
				MEDITATION_LASTPRESS = System.currentTimeMillis();
			} else if (isDownOld != isDown && !isDown) {
				int dt = (int) (System.currentTimeMillis() - MEDITATION_LASTPRESS);
				PacketDistributor.sendToServer(new MeditationMessage(1, dt));
				MeditationMessage.pressAction(Minecraft.getInstance().player, 1, dt);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping MANA_BURST = new KeyMapping("key.sins.mana_burst", GLFW.GLFW_KEY_V, "key.categories.misc") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				PacketDistributor.sendToServer(new ManaBurstMessage(0, 0));
				ManaBurstMessage.pressAction(Minecraft.getInstance().player, 0, 0);
				MANA_BURST_LASTPRESS = System.currentTimeMillis();
			} else if (isDownOld != isDown && !isDown) {
				int dt = (int) (System.currentTimeMillis() - MANA_BURST_LASTPRESS);
				PacketDistributor.sendToServer(new ManaBurstMessage(1, dt));
				ManaBurstMessage.pressAction(Minecraft.getInstance().player, 1, dt);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping PARRY = new KeyMapping("key.sins.parry", GLFW.GLFW_KEY_V, "key.categories.misc") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				PacketDistributor.sendToServer(new ParryMessage(0, 0));
				ParryMessage.pressAction(Minecraft.getInstance().player, 0, 0);
				PARRY_LASTPRESS = System.currentTimeMillis();
			} else if (isDownOld != isDown && !isDown) {
				int dt = (int) (System.currentTimeMillis() - PARRY_LASTPRESS);
				PacketDistributor.sendToServer(new ParryMessage(1, dt));
				ParryMessage.pressAction(Minecraft.getInstance().player, 1, dt);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping DASH_DIRECTION_BUTTON = new KeyMapping("key.sins.dash_direction_button", GLFW.GLFW_KEY_Z, "key.categories.misc") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				PacketDistributor.sendToServer(new DashDirectionButtonMessage(0, 0));
				DashDirectionButtonMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping AIR_COMBO = new KeyMapping("key.sins.air_combo", GLFW.GLFW_KEY_Z, "key.categories.misc") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				PacketDistributor.sendToServer(new AirComboMessage(0, 0));
				AirComboMessage.pressAction(Minecraft.getInstance().player, 0, 0);
				AIR_COMBO_LASTPRESS = System.currentTimeMillis();
			} else if (isDownOld != isDown && !isDown) {
				int dt = (int) (System.currentTimeMillis() - AIR_COMBO_LASTPRESS);
				PacketDistributor.sendToServer(new AirComboMessage(1, dt));
				AirComboMessage.pressAction(Minecraft.getInstance().player, 1, dt);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping RELICS_ACTIVE = new KeyMapping("key.sins.relics_active", GLFW.GLFW_KEY_UNKNOWN, "key.categories.misc") {
		private boolean isDownOld = false;

		@Override
		public void setDown(boolean isDown) {
			super.setDown(isDown);
			if (isDownOld != isDown && isDown) {
				PacketDistributor.sendToServer(new RelicsActiveMessage(0, 0));
				RelicsActiveMessage.pressAction(Minecraft.getInstance().player, 0, 0);
			}
			isDownOld = isDown;
		}
	};
	public static final KeyMapping KEY_BIND_SKILL = new KeyMapping("key.sins.key_bind_skill", GLFW.GLFW_KEY_1, "key.categories.misc");
	private static long MANA_REGEN_LASTPRESS = 0;
	private static long BUFFED_LASTPRESS = 0;
	private static long MEDITATION_LASTPRESS = 0;
	private static long MANA_BURST_LASTPRESS = 0;
	private static long PARRY_LASTPRESS = 0;
	private static long AIR_COMBO_LASTPRESS = 0;

	@SubscribeEvent
	public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
		event.register(MANA_REGEN);
		event.register(DEMON_MARK_ACTIVE);
		event.register(DEMON_MARK_STAGE_UP);
		event.register(BUFFED);
		event.register(RELICS_SWAP);
		event.register(ABILITIES);
		event.register(MODES_SK_1);
		event.register(MODES_SK_2);
		event.register(MODES_SK_3);
		event.register(MEDITATION);
		event.register(MANA_BURST);
		event.register(PARRY);
		event.register(DASH_DIRECTION_BUTTON);
		event.register(AIR_COMBO);
		event.register(RELICS_ACTIVE);
		event.register(KEY_BIND_SKILL);
	}

	@EventBusSubscriber(Dist.CLIENT)
	public static class KeyEventListener {
		@SubscribeEvent
		public static void onClientTick(ClientTickEvent.Post event) {
			if (Minecraft.getInstance().screen == null) {
				MANA_REGEN.consumeClick();
				DEMON_MARK_ACTIVE.consumeClick();
				BUFFED.consumeClick();
				RELICS_SWAP.consumeClick();
				ABILITIES.consumeClick();
				MODES_SK_1.consumeClick();
				MEDITATION.consumeClick();
				MANA_BURST.consumeClick();
				PARRY.consumeClick();
				DASH_DIRECTION_BUTTON.consumeClick();
				AIR_COMBO.consumeClick();
				RELICS_ACTIVE.consumeClick();
			}
		}
	}
}