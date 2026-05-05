package net.mcreator.sins.client.screens;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.mcreator.sins.FlightState;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.procedures.BattlePowerProcedure;
import net.mcreator.sins.procedures.INDstatProcedure;
import net.mcreator.sins.procedures.MinManaProcedure;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiEvent;

import java.util.Locale;

@EventBusSubscriber(value = Dist.CLIENT, modid = "sins")
public class HudOverlay {

	private static final ResourceLocation FRAME = ResourceLocation.parse("sins:textures/gui/hud/hud_bars_frame.png");
	private static final int FRAME_TEX_W = 1024;
	private static final int FRAME_TEX_H = 1024;

	private static final int HUD_LEFT = 9;
	private static final int HUD_BOTTOM_MARGIN = 18;

	private static final int FRAME_SRC_U = 0;
	private static final int FRAME_SRC_V = 220;
	private static final int FRAME_SRC_W = 1024;
	private static final int FRAME_SRC_H = 520;

	private static final double HUD_SCALE = 0.72;
	private static final int FRAME_DST_W_BASE = 320;

	private static final int RIGHT_SRC_X = 894;

	private static final int EXP_INNER_X = 217;
	private static final int EXP_CENTER_SRC_Y = 575 + 7;
	private static final int EXP_INNER_H = 70;
	private static final int EXP_INNER_W = Math.max(1, RIGHT_SRC_X - EXP_INNER_X);

	private static final int MANA_INNER_X = 133;
	private static final int MANA_INNER_W = Math.max(1, RIGHT_SRC_X - MANA_INNER_X);
	private static final int MANA_TOP_SRC_Y = 439;
	private static final int MANA_INNER_H = 57;

	private static final int COL_MANA = 0xFF86FAFF;
	private static final int COL_EXP = 0xFFFFC928;

	private static final int COL_TEXT = 0xFFFFFFFF;
	private static final int MANA_TEXT_UP = 26;
	private static final int LVL_TEXT_DOWN = 10;

	private static final int INFO_X_OFFSET = 16;
	private static final int INFO_GAP_AFTER_LVL = 14;
	private static final int INFO_LINE_GAP = 10;
	private static final int COL_SKILLPOINTS = 0xFFFFFFFF;
	private static final int COL_BATTLEPOWER = 0xFF0000FF;

	private static final boolean SHOW_FLIGHT_BAR = true;
	private static final int FLIGHT_BAR_X_FROM_CENTER = -70;
	private static final int FLIGHT_BAR_Y_FROM_CENTER = 10;
	private static final int FLIGHT_BAR_W = 10;
	private static final int FLIGHT_BAR_H = 90;
	private static final int FLIGHT_BG = 0xAA0A0A0A;
	private static final int FLIGHT_BORDER = 0xCCFFFFFF;
	private static final int FLIGHT_FILL = 0xFF77D6FF;
	private static final int FLIGHT_FILL_BOOST = 0xFFFFE27A;

	private static final int FLIGHT_PCT_COL = 0xFFFFFFFF;
	private static final int FLIGHT_PCT_COL_LOW = 0xFFFF7777;

	private static final double FLIGHT_BASE_MAX = 100.0;
	private static final double FLIGHT_PER_LEVEL = 29.0;
	private static final double FLIGHT_CAP_MAX = 3000.0;

	private static double shownManaPct = 1.0;
	private static double shownExpPct = 0.0;
	private static double shownFlightPct = 1.0;
	private static long lastNanos = 0L;

	private static double clamp(double v, double min, double max) {
		return Math.max(min, Math.min(max, v));
	}

	private static double clamp01(double v) {
		return clamp(v, 0.0, 1.0);
	}

	private static double approach(double current, double target, double maxDelta) {
		double diff = target - current;
		if (diff > maxDelta)
			return current + maxDelta;
		if (diff < -maxDelta)
			return current - maxDelta;
		return target;
	}

	private record Rect(int x, int y, int w, int h) {
	}

	private static String raceKey(SinsModVariables.PlayerVariables v) {
		if (v.Demon >= 1)
			return "demon";
		if (v.Fairy >= 1)
			return "fairy";
		if (v.Godless >= 1 || v.Grace >= 1)
			return "god";
		return "none";
	}

	private static boolean masteryUnlocked(Player p, SinsModVariables.PlayerVariables v) {
		return switch (raceKey(v)) {
			case "demon" -> {
				Skill s = SkillRegistry.getByStringId("demon_flight");
				yield s != null && s.getLevel(p) >= 1;
			}
			case "fairy" -> {
				Skill s = SkillRegistry.getByStringId("fairy_wing_mastery");
				yield s != null && s.getLevel(p) >= 1;
			}
			case "god" -> {
				Skill s = SkillRegistry.getByStringId("god_wing_mastery");
				yield s != null && s.getLevel(p) >= 1;
			}
			default -> false;
		};
	}

	private static String capacitySkillId(SinsModVariables.PlayerVariables v) {
		return switch (raceKey(v)) {
			case "demon" -> "demon_wing_capacity";
			case "fairy" -> "fairy_wing_capacity";
			case "god" -> "god_wing_capacity";
			default -> "";
		};
	}

	private static double capacityAdd(Player p, SinsModVariables.PlayerVariables v) {
		if (!masteryUnlocked(p, v))
			return 0.0;
		String id = capacitySkillId(v);
		if (id.isEmpty())
			return 0.0;
		Skill s = SkillRegistry.getByStringId(id);
		if (s == null)
			return 0.0;
		int max = Math.max(1, s.maxLevel());
		int lvl = s.getLevel(p);
		double prog = clamp(lvl / (double) max, 0.0, 1.0);
		return prog * 1500.0; // как на сервере
	}

	@SubscribeEvent(priority = EventPriority.HIGH)
	public static void eventHandler(RenderGuiEvent.Pre event) {
		Minecraft mc = Minecraft.getInstance();
		Player entity = mc.player;
		if (entity == null)
			return;
		if (mc.options.hideGui)
			return;

		GuiGraphics gg = event.getGuiGraphics();
		int w = gg.guiWidth();
		int h = gg.guiHeight();

		long now = System.nanoTime();
		if (lastNanos == 0L)
			lastNanos = now;
		double dt = (now - lastNanos) / 1_000_000_000.0;
		lastNanos = now;
		if (dt < 0)
			dt = 0;
		if (dt > 0.25)
			dt = 0.25;

		int frameW = (int) Math.round(FRAME_DST_W_BASE * HUD_SCALE);
		int frameH = (int) Math.round(FRAME_SRC_H * (frameW / (double) FRAME_SRC_W));
		int frameX = HUD_LEFT;
		int frameY = h - HUD_BOTTOM_MARGIN - frameH;

		SinsModVariables.PlayerVariables vars = entity.getData(SinsModVariables.PLAYER_VARIABLES);

		double manaMax = vars.max_mana <= 0 ? 1.0 : vars.max_mana;
		double manaPct = clamp01(vars.Minmana / manaMax);

		double expNeed = vars.EXPLEVELUP <= 0 ? 1.0 : vars.EXPLEVELUP;
		double expPct = clamp01(vars.EXP / expNeed);

		double speed = 7.0;
		shownManaPct = clamp01(approach(shownManaPct, manaPct, speed * dt));
		shownExpPct = clamp01(approach(shownExpPct, expPct, speed * dt));

		RenderSystem.disableDepthTest();
		RenderSystem.depthMask(false);
		RenderSystem.enableBlend();
		RenderSystem.setShader(GameRenderer::getPositionTexShader);
		RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
		RenderSystem.setShaderColor(1, 1, 1, 1);

		Rect manaDst = mapSrcToDst(MANA_INNER_X, MANA_TOP_SRC_Y, MANA_INNER_W, MANA_INNER_H, frameX, frameY, frameW, frameH);

		int expTopY = EXP_CENTER_SRC_Y - (EXP_INNER_H / 2);
		Rect expDst = mapSrcToDst(EXP_INNER_X, expTopY, EXP_INNER_W, EXP_INNER_H, frameX, frameY, frameW, frameH);

		drawSolidFillClipped(gg, manaDst, shownManaPct, COL_MANA);
		drawSolidFillClipped(gg, expDst, shownExpPct, COL_EXP);

		gg.blit(FRAME, frameX, frameY, frameW, frameH, FRAME_SRC_U, FRAME_SRC_V, FRAME_SRC_W, FRAME_SRC_H, FRAME_TEX_W, FRAME_TEX_H);

		String manaText = MinManaProcedure.execute(entity);
		int manaTextW = mc.font.width(manaText);
		int manaTextX = manaDst.x + (manaDst.w - manaTextW) / 2;
		int manaTextY = manaDst.y - MANA_TEXT_UP;
		gg.drawString(mc.font, manaText, manaTextX, manaTextY, COL_TEXT, false);

		String lvlText = "LVL " + (int) Math.floor(vars.Level);
		int lvlTextW = mc.font.width(lvlText);
		int lvlTextX = expDst.x + (expDst.w - lvlTextW) / 2;
		int lvlTextY = expDst.y + expDst.h + LVL_TEXT_DOWN;
		gg.drawString(mc.font, lvlText, lvlTextX, lvlTextY, COL_TEXT, false);

		int infoX = frameX + INFO_X_OFFSET;
		int spY = lvlTextY + INFO_GAP_AFTER_LVL;
		int bpY = spY + INFO_LINE_GAP;

		String spValue = INDstatProcedure.execute(entity);
		gg.drawString(mc.font, "SkillPoints: " + spValue, infoX, spY, COL_SKILLPOINTS, false);
		gg.drawString(mc.font, "Battle Power: " + BattlePowerProcedure.execute(entity), infoX, bpY, COL_BATTLEPOWER, false);

		// ---- cooldown lines ----
		int cdBaseX = 1;
		int cdBaseY = 48;
		int cdLineH = 9;
		for (int slot = 1; slot <= 10; slot++) {
			int cooldown = getBoundSkillCooldown(entity, slot);
			if (cooldown > 0) {
				String text = "Skill " + slot + " CD: " + formatCooldownTicks(cooldown);
				gg.drawString(mc.font, text, cdBaseX, cdBaseY + (slot - 1) * cdLineH, 0xFFFFFFFF, false);
			}
		}

		// ===== FLIGHT BAR + % =====
		if (SHOW_FLIGHT_BAR) {
			boolean isActuallyFlying = FlightState.isClientFlying() || (vars.isFlying && entity.getAbilities().flying);
			if (isActuallyFlying) {
				double maxEnergy = FLIGHT_BASE_MAX + Math.max(0.0, vars.INDSustainedBoost) * FLIGHT_PER_LEVEL;
				maxEnergy = clamp(maxEnergy, FLIGHT_BASE_MAX, FLIGHT_CAP_MAX);
				maxEnergy += capacityAdd(entity, vars);
				maxEnergy = clamp(maxEnergy, FLIGHT_BASE_MAX, FLIGHT_CAP_MAX + 1500.0);
				double curEnergy = clamp(vars.FlightEnergy, 0.0, maxEnergy);
				double pct = (maxEnergy <= 0.0) ? 0.0 : (curEnergy / maxEnergy);
				pct = clamp01(pct);
				shownFlightPct = clamp01(approach(shownFlightPct, pct, 12.0 * dt));
				int barX = (w / 2) + FLIGHT_BAR_X_FROM_CENTER;
				int barY = (h / 2) + FLIGHT_BAR_Y_FROM_CENTER - (FLIGHT_BAR_H / 2);
				gg.fill(barX, barY, barX + FLIGHT_BAR_W, barY + FLIGHT_BAR_H, FLIGHT_BG);
				drawRectBorder(gg, barX, barY, FLIGHT_BAR_W, FLIGHT_BAR_H, FLIGHT_BORDER);
				int innerW = FLIGHT_BAR_W - 2;
				int innerH = FLIGHT_BAR_H - 2;
				int fillH = (int) Math.round(innerH * shownFlightPct);
				fillH = (int) clamp(fillH, 0, innerH);
				int fillX1 = barX + 1;
				int fillX2 = barX + 1 + innerW;
				int fillY2 = barY + 1 + innerH;
				int fillY1 = fillY2 - fillH;
				int col = vars.flightBoosting ? FLIGHT_FILL_BOOST : FLIGHT_FILL;
				gg.enableScissor(barX + 1, barY + 1, barX + 1 + innerW, barY + 1 + innerH);
				if (fillH > 0)
					gg.fill(fillX1, fillY1, fillX2, fillY2, col);
				gg.disableScissor();
				int pctInt = (int) Math.round(pct * 100.0);
				String pctText = pctInt + "%";
				int textX = barX + FLIGHT_BAR_W + 6;
				int textY = barY + (FLIGHT_BAR_H / 2) - (mc.font.lineHeight / 2);
				int txtCol = (pctInt <= 20) ? FLIGHT_PCT_COL_LOW : FLIGHT_PCT_COL;
				gg.drawString(mc.font, pctText, textX, textY, txtCol, true);
			}
		}

		RenderSystem.depthMask(true);
		RenderSystem.defaultBlendFunc();
		RenderSystem.enableDepthTest();
		RenderSystem.disableBlend();
		RenderSystem.setShaderColor(1, 1, 1, 1);
	}

	private static Rect mapSrcToDst(int srcX, int srcY, int srcW, int srcH, int frameX, int frameY, int frameW, int frameH) {
		double sx = frameW / (double) FRAME_SRC_W;
		double sy = frameH / (double) FRAME_SRC_H;
		int x = frameX + (int) Math.round((srcX - FRAME_SRC_U) * sx);
		int y = frameY + (int) Math.round((srcY - FRAME_SRC_V) * sy);
		int w = (int) Math.round(srcW * sx);
		int h = (int) Math.round(srcH * sy);
		return new Rect(x, y, w, h);
	}

	private static void drawSolidFillClipped(GuiGraphics gg, Rect dst, double pct, int argb) {
		pct = clamp01(pct);
		int fillW = (int) Math.round(dst.w * pct);
		if (fillW <= 0)
			return;
		gg.enableScissor(dst.x, dst.y, dst.x + fillW, dst.y + dst.h);
		gg.fill(dst.x, dst.y, dst.x + dst.w, dst.y + dst.h, argb);
		gg.disableScissor();
	}

	private static void drawRectBorder(GuiGraphics gg, int x, int y, int w, int h, int col) {
		gg.fill(x, y, x + w, y + 1, col);
		gg.fill(x, y + h - 1, x + w, y + h, col);
		gg.fill(x, y, x + 1, y + h, col);
		gg.fill(x + w - 1, y, x + w, y + h, col);
	}

	private static int getBoundSkillId(Player player, int slot) {
		var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
		return switch (slot) {
			case 1 -> (int) vars.BoundSkillSlot1;
			case 2 -> (int) vars.BoundSkillSlot2;
			case 3 -> (int) vars.BoundSkillSlot3;
			case 4 -> (int) vars.BoundSkillSlot4;
			case 5 -> (int) vars.BoundSkillSlot5;
			case 6 -> (int) vars.BoundSkillSlot6;
			case 7 -> (int) vars.BoundSkillSlot7;
			case 8 -> (int) vars.BoundSkillSlot8;
			case 9 -> (int) vars.BoundSkillSlot9;
			case 10 -> (int) vars.BoundSkillSlot10;
			default -> 0;
		};
	}

	private static int getBoundSkillCooldown(Player player, int slot) {
		int skillId = getBoundSkillId(player, slot);
		if (skillId == 0)
			return 0;
		Skill skill = SkillRegistry.getById(skillId);
		if (skill == null)
			return 0;
		return skill.getCooldown(player);
	}

	private static String formatCooldownTicks(int ticks) {
		if (ticks <= 0)
			return "0";
		return String.format(Locale.US, "%.1f", ticks / 20.0);
	}
}