package net.mcreator.sins.client.frenzy;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.client.lockon.SinsLockOnClientState;
import net.mcreator.sins.client.prefrenzy.SinsPreFrenzyClientState;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.network.frenzy.C2SMarkScrollPayload;
import net.mcreator.sins.network.frenzy.C2SQteKeyPayload;
import net.mcreator.sins.network.frenzy.SinsFrenzyClientState;
import net.mcreator.sins.network.frenzy.SinsOverloadClientState;

import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = SinsMod.MODID, value = Dist.CLIENT)
public class SinsFrenzyClientEvents {

	@SubscribeEvent
	public static void onMouseScroll(InputEvent.MouseScrollingEvent event) {
		Minecraft mc = Minecraft.getInstance();
		if (mc.player == null) return;
		if (mc.screen != null) return;

		if (SinsFrenzyClientState.frenzyActive) return;
		if (SinsFrenzyKeybinds.MARK_HOLD == null || !SinsFrenzyKeybinds.MARK_HOLD.isDown()) return;

		SinsModVariables.PlayerVariables vars = mc.player.getData(SinsModVariables.PLAYER_VARIABLES);
		if ((int) vars.Demon != 1) return;

		int dir = event.getScrollDeltaY() > 0 ? 1 : -1;
		event.setCanceled(true);
		PacketDistributor.sendToServer(new C2SMarkScrollPayload(dir));
	}

	@SubscribeEvent
	public static void onKey(InputEvent.Key event) {
		Minecraft mc = Minecraft.getInstance();
		if (mc.player == null) return;
		if (mc.screen != null) return;

		// WASD отправляем и в Frenzy, и в PreFrenzy
		if (!(SinsFrenzyClientState.frenzyActive || SinsPreFrenzyClientState.active)) return;
		if (event.getAction() != GLFW.GLFW_PRESS) return;

		byte idx = switch (event.getKey()) {
			case GLFW.GLFW_KEY_W -> (byte) 0;
			case GLFW.GLFW_KEY_A -> (byte) 1;
			case GLFW.GLFW_KEY_S -> (byte) 2;
			case GLFW.GLFW_KEY_D -> (byte) 3;
			default -> (byte) -1;
		};
		if (idx != -1) PacketDistributor.sendToServer(new C2SQteKeyPayload(idx));
	}

	@SubscribeEvent
	public static void onRenderGui(RenderGuiEvent.Post event) {
		Minecraft mc = Minecraft.getInstance();
		if (mc.player == null) return;

		// ---------- LOCK-ON camera (soft) ----------
		// Камеру “подтягиваем” к цели только во Frenzy/PreFrenzy, и только когда нет открытого GUI
		if (mc.level != null && mc.screen == null && (SinsFrenzyClientState.frenzyActive || SinsPreFrenzyClientState.active)) {
			int tid = SinsLockOnClientState.targetId;
			if (tid != -1) {
				Entity e = mc.level.getEntity(tid);
				if (e != null) {
					Vec3 from = mc.player.getEyePosition();
					Vec3 to = e.getBoundingBox().getCenter().add(0, e.getBbHeight() * 0.25, 0);
					Vec3 d = to.subtract(from);

					double dx = d.x;
					double dy = d.y;
					double dz = d.z;

					double dxz = Math.sqrt(dx * dx + dz * dz);
					float targetYaw = (float) (Math.atan2(dz, dx) * (180.0 / Math.PI)) - 90.0f;
					float targetPitch = (float) (-(Math.atan2(dy, dxz) * (180.0 / Math.PI)));

					float curYaw = mc.player.getYRot();
					float curPitch = mc.player.getXRot();

					float yawDiff = Mth.wrapDegrees(targetYaw - curYaw);
					float pitchDiff = targetPitch - curPitch;

					// лимиты поворота за кадр (мягкий lock-on)
					float yawStep = Mth.clamp(yawDiff, -10.0f, 10.0f);
					float pitchStep = Mth.clamp(pitchDiff, -8.0f, 8.0f);

					float newYaw = curYaw + yawStep;
					float newPitch = curPitch + pitchStep;

					mc.player.setYRot(newYaw);
					mc.player.setYHeadRot(newYaw);
					mc.player.setXRot(newPitch);
				}
			}
		}

		GuiGraphics gg = event.getGuiGraphics();
		Font font = mc.font;
		int w = mc.getWindow().getGuiScaledWidth();
		int h = mc.getWindow().getGuiScaledHeight();

		// ---------- WARNING (same as before) ----------
		if (SinsOverloadClientState.active && mc.level != null) {
			float a = Mth.clamp(SinsOverloadClientState.intensity, 0.0f, 1.0f);
			long t = mc.level.getGameTime();

			int period;
			if (a < 0.40f) period = (int) Mth.clamp(38 - a * 20.0f, 30, 38);
			else if (a < 0.75f) {
				float k = (a - 0.40f) / 0.35f;
				period = (int) Mth.clamp(30 - k * 14.0f, 16, 30);
			} else {
				float k = (a - 0.75f) / 0.25f;
				period = (int) Mth.clamp(16 - k * 8.0f, 8, 16);
			}

			if (SinsOverloadClientState.lastBeatGameTime < 0) SinsOverloadClientState.lastBeatGameTime = t;
			if (t - SinsOverloadClientState.lastBeatGameTime >= period) {
				SinsOverloadClientState.lastBeatGameTime = t;
				float vol = 0.10f + a * 0.70f;
				float pitch = 0.70f + a * 0.35f;
				mc.player.playSound(SoundEvents.NOTE_BLOCK_BASEDRUM.value(), vol, pitch);
			}

			if (a >= 0.75f) {
				if (SinsOverloadClientState.lastTinnitusGameTime < 0) SinsOverloadClientState.lastTinnitusGameTime = t;
				if (t - SinsOverloadClientState.lastTinnitusGameTime >= 60) {
					SinsOverloadClientState.lastTinnitusGameTime = t;
					mc.player.playSound(SoundEvents.AMBIENT_CAVE.value(), 0.08f + a * 0.10f, 1.8f);
				}
			}

			float edgeA = (a < 0.40f) ? 0.0f : Mth.clamp((a - 0.40f) / 0.60f, 0.0f, 1.0f);
			if (a >= 0.75f) {
				float pulse = (float) (0.70 + 0.30 * Math.sin(t / 3.0));
				edgeA *= pulse;
			}

			int thick = 24;
			int alpha = (int) (edgeA * 170);
			int col = (alpha << 24) | 0x880000;

			gg.fill(0, 0, w, thick, col);
			gg.fill(0, h - thick, w, h, col);
			gg.fill(0, 0, thick, h, col);
			gg.fill(w - thick, 0, w, h, col);

			if (a >= 0.90f) {
				float k = (a - 0.90f) / 0.10f;
				int ta = (int) (k * 140);
				int black = (ta << 24);

				int tt = 42;
				gg.fill(0, 0, w, tt, black);
				gg.fill(0, h - tt, w, h, black);
				gg.fill(0, 0, tt, h, black);
				gg.fill(w - tt, 0, w, h, black);
			}
		}

		// ---------- LEFT-CENTER HUD ----------
		SinsModVariables.PlayerVariables vars = mc.player.getData(SinsModVariables.PLAYER_VARIABLES);

		boolean showHud = (SinsFrenzyKeybinds.MARK_HOLD != null && SinsFrenzyKeybinds.MARK_HOLD.isDown())
				|| vars.DemonMark > 0 || vars.DemonMarkPickPower > 0 || vars.DmCd > 0 || vars.DmStage > 0
				|| SinsOverloadClientState.active
				|| SinsFrenzyClientState.frenzyActive
				|| SinsPreFrenzyClientState.active;

		int bx = 2;
		int blockH = 78;
		int by = h / 2 - blockH / 2;

		if (showHud) {
			String line = "Stage " + (int)vars.DmStage + "  P " + (int)vars.DemonMark + "/300  T " + (int)vars.DemonMarkPickPower;
			gg.drawString(font, line, bx, by, 0xFFFFFF, true);

			int barW = 110, barH = 7;
			int pby = by + 12;

			float p = (float) Mth.clamp(vars.DemonMark / 300.0, 0.0, 1.0);
			float tt = (float) Mth.clamp(vars.DemonMarkPickPower / 300.0, 0.0, 1.0);

			// P bar (horizontal)
			gg.fill(bx, pby, bx + barW, pby + barH, 0x88000000);
			gg.fill(bx, pby, bx + (int)(barW * p), pby + barH, 0xFFB000FF);
			int tx = bx + (int)(barW * tt);
			gg.fill(tx, pby - 1, tx + 1, pby + barH + 1, 0xFFFFFFFF);

			// E bar (VERTICAL)
			int eW = 6;
			int eH = 28;
			int ex = bx + barW + 4;
			int ey = pby - 1;

			float e = (float) Mth.clamp(vars.DemonEnergy / 1000.0, 0.0, 1.0);

			gg.fill(ex, ey, ex + eW, ey + eH, 0x88000000);
			int fill = (int)(eH * e);
			gg.fill(ex, ey + (eH - fill), ex + eW, ey + eH, 0xFF44FFFF);
			gg.drawString(font, "E", ex - 1, ey + eH + 2, 0x88FFFF, true);

			// CD
			if (vars.DmCd > 0) {
				int sec = (int)(vars.DmCd / 20.0);
				gg.drawString(font, "CD " + sec + "s", bx, pby + 18, 0xFF7777, true);
			}

			// Build percent
			if (SinsOverloadClientState.active) {
				int pct = (int)(SinsOverloadClientState.intensity * 100);
				gg.drawString(font, "BUILD " + pct + "%", bx, pby + 30, 0xFFDDDD, true);
			}

			// Frenzy rage
			if (SinsFrenzyClientState.frenzyActive) {
				int fby = pby + 42;
				float r = Mth.clamp(SinsFrenzyClientState.rage / 100.0f, 0.0f, 1.0f);
				gg.fill(bx, fby, bx + barW, fby + 8, 0x88000000);
				gg.fill(bx, fby, bx + (int)(barW * r), fby + 8, 0xFFFF4444);
				gg.drawString(font, "R " + SinsFrenzyClientState.rage, bx + barW + 3, fby - 2, 0xFFDDDD, true);
			}
		}

		// disable movement during Frenzy
		if (SinsFrenzyClientState.frenzyActive) {
			mc.options.keyUp.setDown(false);
			mc.options.keyDown.setDown(false);
			mc.options.keyLeft.setDown(false);
			mc.options.keyRight.setDown(false);
			mc.options.keyJump.setDown(false);
			mc.options.keyShift.setDown(false);
		}

		// ---------- PreFrenzy QTE letter overlay ----------
		if (SinsPreFrenzyClientState.active && SinsPreFrenzyClientState.visible && SinsPreFrenzyClientState.totalTicks > 0 && mc.level != null) {
			if (SinsPreFrenzyClientState.promptStartGameTime < 0) {
				SinsPreFrenzyClientState.promptStartGameTime = mc.level.getGameTime();
			}

			long elapsed = mc.level.getGameTime() - SinsPreFrenzyClientState.promptStartGameTime;

			int total = Math.max(1, SinsPreFrenzyClientState.promptStartTotalTicks);
			int left = (int)Math.max(0, (long)SinsPreFrenzyClientState.promptStartLeftTicks - elapsed);

			float timeAlpha = Mth.clamp(left / (float)total, 0.0f, 1.0f);
			float progress = 1.0f - timeAlpha;

			float fadeIn = 0.12f;
			float in = (progress < fadeIn) ? (progress / fadeIn) : 1.0f;

			float alpha = Mth.clamp(timeAlpha * in, 0.0f, 1.0f);
			if (alpha > 0.01f) {
				char c = SinsPreFrenzyClientState.expectedChar(SinsPreFrenzyClientState.expected);
				String text = String.valueOf(c);

				int x = (int)(w * SinsPreFrenzyClientState.posX);
				int y = (int)(h * SinsPreFrenzyClientState.posY);

				float scale = 2.8f;
				int color = SinsPreFrenzyClientState.alphaARGB(alpha, 0xFFFFAA);

				gg.pose().pushPose();
				gg.pose().translate(x, y, 0);
				gg.pose().scale(scale, scale, 1.0f);

				int tw = font.width(text);
				gg.drawString(font, text, -tw/2, -font.lineHeight/2, color, true);

				gg.pose().popPose();
			}
		}

		// ---------- Frenzy QTE letter overlay ----------
		if (!SinsFrenzyClientState.frenzyActive) return;
		if (!SinsFrenzyClientState.visible) return;
		if (SinsFrenzyClientState.totalTicks <= 0) return;
		if (mc.level == null) return;

		if (SinsFrenzyClientState.promptStartGameTime < 0) {
			SinsFrenzyClientState.promptStartGameTime = mc.level.getGameTime();
		}

		long elapsed = mc.level.getGameTime() - SinsFrenzyClientState.promptStartGameTime;

		int total = Math.max(1, SinsFrenzyClientState.promptStartTotalTicks);
		int left = (int)Math.max(0, (long)SinsFrenzyClientState.promptStartLeftTicks - elapsed);

		float timeAlpha = Mth.clamp(left / (float)total, 0.0f, 1.0f);
		float progress = 1.0f - timeAlpha;

		float fadeIn = 0.12f;
		float in = (progress < fadeIn) ? (progress / fadeIn) : 1.0f;

		float alpha = Mth.clamp(timeAlpha * in, 0.0f, 1.0f);
		if (alpha <= 0.01f) return;

		char c = SinsFrenzyClientState.expectedChar(SinsFrenzyClientState.expected);
		String text = String.valueOf(c);

		int x = (int)(w * SinsFrenzyClientState.posX);
		int y = (int)(h * SinsFrenzyClientState.posY);

		float scale = 3.0f;
		int color = SinsFrenzyClientState.alphaARGB(alpha, 0xFFFFFF);

		gg.pose().pushPose();
		gg.pose().translate(x, y, 0);
		gg.pose().scale(scale, scale, 1.0f);
		int tw = font.width(text);
		gg.drawString(font, text, -tw/2, -font.lineHeight/2, color, true);
		gg.pose().popPose();

		int qBarW = 70;
		int qBarH = 6;
		int qbx = x - qBarW / 2;
		int qby = y + 30;

		int bg = SinsFrenzyClientState.alphaARGB(alpha * 0.35f, 0x000000);
		gg.fill(qbx, qby, qbx + qBarW, qby + qBarH, bg);

		int fillW = (int)(qBarW * timeAlpha);
		int fg = SinsFrenzyClientState.alphaARGB(alpha * 0.95f, 0xFF4444);
		gg.fill(qbx, qby, qbx + fillW, qby + qBarH, fg);
	}
}