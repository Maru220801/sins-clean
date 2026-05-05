package net.mcreator.sins.fairyforest;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.fairyforest.FairyForestKingMenuPayloads.C2SAction;
import net.mcreator.sins.fairyforest.FairyForestKingMenuPayloads.C2SRequestMenu;
import net.mcreator.sins.fairyforest.FairyForestKingMenuPayloads.S2COpenMenu;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = SinsMod.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class FairyForestKingMenuClient {

	public static final String CATEGORY = "key.categories.sins";
	public static KeyMapping KEY_OPEN;

	private static boolean WHEEL_OPEN = false;
	private static S2COpenMenu LATEST = null;
	private static long LAST_CLICK_AT = 0L;

	private static final MenuItem[] ITEMS = new MenuItem[]{
		new MenuItem("Открыть лес", FairyForestManager.ACTION_SET_OPEN),
		new MenuItem("Закрыть лес", FairyForestManager.ACTION_SET_CLOSED),
		new MenuItem("Святилище", FairyForestManager.ACTION_TOGGLE_SANCTUARY),
		new MenuItem("Рост древа", FairyForestManager.ACTION_TOGGLE_CENTRAL_GROWTH),
		new MenuItem("Рост леса", FairyForestManager.ACTION_TOGGLE_FOREST_GROWTH),
	};

	public static void setLatestData(S2COpenMenu data) {
		LATEST = data;
	}

	@SubscribeEvent
	public static void registerKeys(RegisterKeyMappingsEvent event) {
		KEY_OPEN = new KeyMapping("key.sins.fairyforest_menu", GLFW.GLFW_KEY_R, CATEGORY);
		event.register(KEY_OPEN);
	}

	@EventBusSubscriber(modid = SinsMod.MODID, value = Dist.CLIENT)
	public static class Runtime {

		@SubscribeEvent
		public static void onKey(InputEvent.Key event) {
			if (KEY_OPEN == null) return;
			if (event.getAction() != GLFW.GLFW_PRESS) return;
			if (!KEY_OPEN.matches(event.getKey(), event.getScanCode())) return;

			Minecraft mc = Minecraft.getInstance();
			if (mc.player == null) return;
			if (mc.screen != null) return;

			setWheelOpen(!WHEEL_OPEN);
			if (WHEEL_OPEN) requestMenu();
		}

		@SubscribeEvent
		public static void onMouse(InputEvent.MouseButton.Pre event) {
			if (!WHEEL_OPEN) return;

			Minecraft mc = Minecraft.getInstance();
			if (mc.player == null) return;
			if (mc.screen != null) {
				setWheelOpen(false);
				return;
			}

			int button = event.getButton();
			if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT && button != GLFW.GLFW_MOUSE_BUTTON_RIGHT) return;
			event.setCanceled(true);
			if (event.getAction() != GLFW.GLFW_PRESS) return;

			if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
				setWheelOpen(false);
				return;
			}

			long now = System.currentTimeMillis();
			if (now - LAST_CLICK_AT < 120L) return;
			LAST_CLICK_AT = now;
			if (LATEST == null) return;

			int w = mc.getWindow().getGuiScaledWidth();
			int h = mc.getWindow().getGuiScaledHeight();
			double mx = mc.mouseHandler.xpos() * w / mc.getWindow().getScreenWidth();
			double my = mc.mouseHandler.ypos() * h / mc.getWindow().getScreenHeight();
			Selection sel = getSelection(mx, my, w, h);
			if (sel != null && sel.item != null) {
				PacketDistributor.sendToServer(new C2SAction(sel.item.actionId));
				setWheelOpen(false);
			}
		}

		@SubscribeEvent
		public static void onRenderGui(RenderGuiEvent.Post event) {
			if (!WHEEL_OPEN) return;
			Minecraft mc = Minecraft.getInstance();
			if (mc.player == null) return;
			if (mc.screen != null) {
				setWheelOpen(false);
				return;
			}

			GuiGraphics gg = event.getGuiGraphics();
			int w = mc.getWindow().getGuiScaledWidth();
			int h = mc.getWindow().getGuiScaledHeight();
			int cx = w / 2;
			int cy = h / 2;

			double mx = mc.mouseHandler.xpos() * w / mc.getWindow().getScreenWidth();
			double my = mc.mouseHandler.ypos() * h / mc.getWindow().getScreenHeight();

			gg.fill(0, 0, w, h, 0x7A05070A);
			drawCircleOutline(gg, cx, cy, 108, 0x55111111);
			drawLineDotted(gg, cx, cy, mx, my, 0xFF79FFA2);

			if (LATEST != null) {
				drawHeader(mc, gg, cx);
				drawStatsPanel(mc, gg, w, h);
			} else {
				gg.drawCenteredString(mc.font, "Загрузка данных леса...", cx, 18, 0xFFFFFFFF);
			}

			Selection selected = getSelection(mx, my, w, h);
			drawRing(mc, gg, cx, cy, selected);
			drawCenterPanel(mc, gg, cx, cy, selected);
			gg.drawCenteredString(mc.font, "ЛКМ: действие   ПКМ/R: закрыть", cx, h - 18, 0xFFCFCFCF);
		}

		private static void drawHeader(Minecraft mc, GuiGraphics gg, int cx) {
			String king = (LATEST.kingName() == null || LATEST.kingName().isEmpty()) ? "?" : LATEST.kingName();
			int kingColor = LATEST.kingOnline() ? 0xFF9DFF9D : 0xFFFFB0B0;
			gg.drawCenteredString(mc.font, "Король: " + king, cx, 12, kingColor);
			gg.drawCenteredString(mc.font, "Источник: " + LATEST.sourceState(), cx, 24, 0xFFE2E2E2);
			gg.drawCenteredString(mc.font, "Вход: " + FairyForestManager.getAccessModeName(LATEST.accessMode()), cx, 36, 0xFFD8D8D8);
			gg.drawCenteredString(mc.font,
				"Святилище: " + (LATEST.sanctuarySealed() ? "Запечатано" : "Открыто") + " (" + LATEST.sanctuarySealProgress() + "/5)",
				cx,
				48,
				LATEST.sanctuarySealed() ? 0xFFFF8A8A : 0xFF8AFFA7
			);
		}

		private static void drawStatsPanel(Minecraft mc, GuiGraphics gg, int w, int h) {
			if (LATEST == null) return;
			int x = 12;
			int y = h - 112;
			int width = 240;
			int height = 100;

			gg.fill(x, y, x + width, y + height, 0x7A000000);
			gg.drawString(mc.font, "Barrier: " + LATEST.barrierState(), x + 8, y + 8, LATEST.barrierCollapsed() ? 0xFFFF8A8A : 0xFF93EFFF, false);
			gg.drawString(mc.font, "Barrier Energy: " + LATEST.barrierEnergyCurrent() + "/" + LATEST.barrierEnergyMax(), x + 8, y + 20, 0xFFA9F9FF, false);
			gg.drawString(mc.font, "Source Shield: " + LATEST.sourceShieldState(), x + 8, y + 32, 0xFFBDE9FF, false);
			gg.drawString(mc.font, "Forest tier: " + LATEST.forestTier(), x + 8, y + 44, 0xFFE6E6E6, false);
			gg.drawString(mc.font, "Tree tier: " + LATEST.treeTier(), x + 8, y + 56, 0xFFE6E6E6, false);
			gg.drawString(mc.font, "Corruption: " + LATEST.corruption(), x + 120, y + 44, 0xFFFF9B9B, false);
			gg.drawString(mc.font, "Vitality: " + LATEST.vitality(), x + 120, y + 56, 0xFF98FFB1, false);
			gg.drawString(mc.font, "Core: " + LATEST.treeCoreHealth() + "/" + LATEST.treeCoreMaxHealth(), x + 8, y + 68, LATEST.treeDestroyed() ? 0xFFFF7070 : 0xFFFFE38D, false);
			gg.drawString(mc.font, "Рост древа: " + (LATEST.centralGrowthPaused() ? "Пауза" : "Активен"), x + 8, y + 80, 0xFFBDE9FF, false);
			gg.drawString(mc.font, "Рост леса: " + (LATEST.forestGrowthPaused() ? "Пауза" : "Активен"), x + 120, y + 80, 0xFFBDE9FF, false);
		}

		private static void drawCenterPanel(Minecraft mc, GuiGraphics gg, int cx, int cy, Selection selected) {
			gg.fill(cx - 98, cy - 42, cx + 98, cy + 42, 0x92000000);
			gg.drawCenteredString(mc.font, "Управление Лесом", cx, cy - 28, 0xFFFFFFFF);

			if (selected != null && selected.item != null) {
				gg.drawCenteredString(mc.font, selected.item.label, cx, cy - 10, tintByState(selected.item.actionId, 0xFFFFFFFF));
				int lineY = cy + 4;
				for (String line : wrapDescription(getActionDescription(selected.item.actionId), 32)) {
					gg.drawCenteredString(mc.font, line, cx, lineY, 0xFFD7D7D7);
					lineY += 10;
				}
			} else if (LATEST != null) {
				gg.drawCenteredString(mc.font, "Древо: " + (LATEST.centralGrowthPaused() ? "Пауза" : "Рост"), cx, cy - 6, 0xFFA7F1FF);
				gg.drawCenteredString(mc.font, "Лес: " + (LATEST.forestGrowthPaused() ? "Пауза" : "Рост"), cx, cy + 8, 0xFFCAEFFF);
			} else {
				gg.drawCenteredString(mc.font, "Наведи курсор", cx, cy - 6, 0xFFE5E5E5);
				gg.drawCenteredString(mc.font, "на сектор", cx, cy + 8, 0xFFBFBFBF);
			}
		}

		private static void drawRing(Minecraft mc, GuiGraphics gg, int cx, int cy, Selection selected) {
			int radius = 108;
			double step = (Math.PI * 2.0) / ITEMS.length;
			double start = -Math.PI / 2.0;

			for (int i = 0; i < ITEMS.length; i++) {
				MenuItem item = ITEMS[i];
				double a = start + step * i;
				int rx = cx + (int) (Math.cos(a) * radius);
				int ry = cy + (int) (Math.sin(a) * radius);
				boolean hover = selected != null && selected.item == item;
				int base = hover ? 0xFFFFFFFF : 0xFFD4D4D4;
				int color = tintByState(item.actionId, base);
				if (hover) gg.fill(rx - 58, ry - 10, rx + 58, ry + 12, 0x70000000);
				gg.drawCenteredString(mc.font, item.label, rx, ry, color);
			}
		}

		private static Selection getSelection(double mouseX, double mouseY, int w, int h) {
			int cx = w / 2;
			int cy = h / 2;
			int radius = 108;
			int hitRadius = 54;
			double step = (Math.PI * 2.0) / ITEMS.length;
			double start = -Math.PI / 2.0;

			double bestScore = Double.MAX_VALUE;
			Selection best = null;

			for (int i = 0; i < ITEMS.length; i++) {
				double a = start + step * i;
				double rx = cx + Math.cos(a) * radius;
				double ry = cy + Math.sin(a) * radius;
				double pdx = mouseX - rx;
				double pdy = mouseY - ry;
				double pointDist = Math.sqrt(pdx * pdx + pdy * pdy);
				if (pointDist > hitRadius) continue;

				double mdx = mouseX - cx;
				double mdy = mouseY - cy;
				double mouseAngle = Math.atan2(mdy, mdx);
				double diff = angleDiff(mouseAngle, a);
				if (diff > step * 0.65) continue;

				double score = pointDist + diff * 42.0;
				if (score < bestScore) {
					bestScore = score;
					best = new Selection(ITEMS[i], i);
				}
			}

			return best;
		}

		private static double angleDiff(double a, double b) {
			double d = a - b;
			while (d <= -Math.PI) d += Math.PI * 2.0;
			while (d > Math.PI) d -= Math.PI * 2.0;
			return Math.abs(d);
		}

		private static int tintByState(int actionId, int base) {
			if (LATEST == null) return base;

			if (actionId == FairyForestManager.ACTION_SET_OPEN)
				return LATEST.accessMode() == FairyForestManager.ACCESS_OPEN ? 0xFF77FF77 : base;
			if (actionId == FairyForestManager.ACTION_SET_CLOSED)
				return LATEST.accessMode() == FairyForestManager.ACCESS_CLOSED ? 0xFFFF7777 : base;
			if (actionId == FairyForestManager.ACTION_TOGGLE_SANCTUARY)
				return LATEST.sanctuarySealed() ? 0xFFFF9955 : 0xFF77FF77;
			if (actionId == FairyForestManager.ACTION_TOGGLE_CENTRAL_GROWTH)
				return LATEST.centralGrowthPaused() ? 0xFFFFCC55 : 0xFF77FF77;
			if (actionId == FairyForestManager.ACTION_TOGGLE_FOREST_GROWTH)
				return LATEST.forestGrowthPaused() ? 0xFFFFCC55 : 0xFF77FF77;

			return base;
		}

		private static String getActionDescription(int actionId) {
			return switch (actionId) {
				case FairyForestManager.ACTION_SET_OPEN -> "Открывает лес. Барьер выключен, все могут войти.";
				case FairyForestManager.ACTION_SET_CLOSED -> "Закрывает лес. Барьер отталкивает всех, кроме фей.";
				case FairyForestManager.ACTION_TOGGLE_SANCTUARY -> "Запечатывает или открывает вход в святилище.";
				case FairyForestManager.ACTION_TOGGLE_CENTRAL_GROWTH -> "Останавливает или возобновляет рост главного древа.";
				case FairyForestManager.ACTION_TOGGLE_FOREST_GROWTH -> "Останавливает или возобновляет рост внешнего леса. При паузе барьер восстанавливает 2% энергии в секунду.";
				default -> "Управление Лесом Фей.";
			};
		}

		private static String[] wrapDescription(String text, int maxChars) {
			java.util.List<String> lines = new java.util.ArrayList<>();
			StringBuilder current = new StringBuilder();
			for (String word : text.split(" ")) {
				if (current.length() == 0) {
					current.append(word);
				} else if (current.length() + 1 + word.length() <= maxChars) {
					current.append(' ').append(word);
				} else {
					lines.add(current.toString());
					current = new StringBuilder(word);
				}
			}
			if (!current.isEmpty()) lines.add(current.toString());
			return lines.toArray(new String[0]);
		}

		private static void drawLineDotted(GuiGraphics gg, int x0, int y0, double x1, double y1, int argb) {
			int x1i = (int) x1;
			int y1i = (int) y1;
			int dx = x1i - x0;
			int dy = y1i - y0;
			int steps = Math.max(1, Math.max(Math.abs(dx), Math.abs(dy)));
			double sx = dx / (double) steps;
			double sy = dy / (double) steps;
			double x = x0;
			double y = y0;
			for (int i = 0; i < steps; i++) {
				if ((i % 3) == 0) {
					int px = (int) Math.round(x);
					int py = (int) Math.round(y);
					gg.fill(px, py, px + 1, py + 1, argb);
				}
				x += sx;
				y += sy;
			}
		}

		private static void drawCircleOutline(GuiGraphics gg, int cx, int cy, int r, int color) {
			for (int deg = 0; deg < 360; deg += 2) {
				double a = Math.toRadians(deg);
				int x = cx + (int) Math.round(Math.cos(a) * r);
				int y = cy + (int) Math.round(Math.sin(a) * r);
				gg.fill(x, y, x + 1, y + 1, color);
			}
		}

		private static void requestMenu() {
			PacketDistributor.sendToServer(new C2SRequestMenu());
		}

		private static void setWheelOpen(boolean open) {
			if (WHEEL_OPEN == open) return;
			WHEEL_OPEN = open;
			Minecraft mc = Minecraft.getInstance();
			if (mc.player == null) return;
			if (WHEEL_OPEN) {
				LAST_CLICK_AT = 0L;
				long win = mc.getWindow().getWindow();
				mc.mouseHandler.releaseMouse();
				GLFW.glfwSetCursorPos(win, mc.getWindow().getScreenWidth() / 2.0, mc.getWindow().getScreenHeight() / 2.0);
			} else {
				mc.mouseHandler.grabMouse();
			}
		}
	}

	private static class MenuItem {
		final String label;
		final int actionId;

		MenuItem(String label, int actionId) {
			this.label = label;
			this.actionId = actionId;
		}
	}

	private static class Selection {
		final MenuItem item;
		final int index;

		Selection(MenuItem item, int index) {
			this.item = item;
			this.index = index;
		}
	}
}