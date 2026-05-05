package net.mcreator.sins.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.math.Axis;
import net.mcreator.sins.network.BindSkillC2SPayload;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.network.UpgradeSkillC2SPayload;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import org.lwjgl.glfw.GLFW;

import java.util.*;

public class SkillTreeScreen extends Screen {

	private record HoldState(Object target, long startTime) {
		static final HoldState NONE = new HoldState(null, 0);

		boolean isActive() { return target != null; }

		float progress() {
			if (!isActive()) return 0f;
			return Math.min(1f, (System.currentTimeMillis() - startTime) / (float) HOLD_DURATION);
		}

		boolean isComplete() {
			return isActive() && (System.currentTimeMillis() - startTime) >= HOLD_DURATION;
		}

		static HoldState start(Object target) {
			return new HoldState(target, System.currentTimeMillis());
		}
	}

	private static class ZoomCamera {
		float zoom, camX, camY;
		final float minZoom, maxZoom;

		boolean dragging;
		double dragStartX, dragStartY;
		float camStartX, camStartY;

		ZoomCamera(float zoom, float camX, float camY, float minZoom, float maxZoom) {
			this.zoom = zoom;
			this.camX = camX;
			this.camY = camY;
			this.minZoom = minZoom;
			this.maxZoom = maxZoom;
		}

		void scroll(double sy, double mx, double my, int centerX, int centerY) {
			float newZ = clampF(zoom + (float) (sy * ZOOM_STEP), minZoom, maxZoom);
			if (newZ == zoom) return;
			double wx = camX + (mx - centerX) / zoom;
			double wy = camY + (my - centerY) / zoom;
			zoom = newZ;
			camX = (float) (wx - (mx - centerX) / zoom);
			camY = (float) (wy - (my - centerY) / zoom);
		}

		void startDrag(double mx, double my) {
			dragging = true;
			dragStartX = mx;
			dragStartY = my;
			camStartX = camX;
			camStartY = camY;
		}

		void updateDrag(double mx, double my) {
			if (!dragging) return;
			camX = camStartX - (float) ((mx - dragStartX) / zoom);
			camY = camStartY - (float) ((my - dragStartY) / zoom);
		}

		void stopDrag() { dragging = false; }

		int toScreenX(int wx, int cx) {
			return (int) Math.round(cx + (wx - camX) * zoom);
		}

		int toScreenY(int wy, int cy) {
			return (int) Math.round(cy + (wy - camY) * zoom);
		}
	}

	private static final boolean LOCK_SCALE_1_IF_POSSIBLE = true;
	private static final int SCALE_QUANT = 8;
	private static final float ZOOM_STEP = 0.12f;

	private static final int TEX_SIZE = 256;
	private static final int LINE_TEX_SIZE = 128;
	private static final int FRAME_TEX_W = 1120;
	private static final int FRAME_TEX_H = 840;
	private static final int FRAME_INNER_X = 240;
	private static final int FRAME_INNER_Y = 140;
	private static final int FRAME_INNER_W = FRAME_TEX_W - 2 * FRAME_INNER_X;
	private static final int FRAME_INNER_H = FRAME_TEX_H - 2 * FRAME_INNER_Y;

	private static final int SKILL_SIZE = 80;
	private static final int ICON_SIZE = 61;
	private static final int CENTER_SIZE = 125;
	private static final int CENTER_ICON_SIZE = 110;

	private static final int TAB_TEX_SIZE = 64;
	private static final int TAB_SIZE_BASE = 102;
	private static final int TAB_SPACING = 6;
	private static final int TAB_MARGIN_FROM_FRAME = 4;

	private static final int SCREEN_DARKEN = 0x66000000;
	private static final int INNER_BG_GRAY = 0xFF3A3A3A;

	private static final int NODE_BASE = 0xFF3A3A3A;
	private static final int NODE_LOCKED = 0xFF2A2A2A;
	private static final int NODE_COMBO = 0xFF2A2A4A;
	private static final int NODE_STYLE = 0xFF3A2A4A;

	private static final int LINE_NORMAL = 0xFF666666;
	private static final int LINE_LOCKED = 0xFF333333;
	private static final int LINE_PROGRESS = 0xFFFFFFFF;

	private static final int MAXED_BORDER = 0xFFFFD700;
	private static final int MAXED_BG = 0xFF554400;

	private static final int LINE_THICKNESS = 55;
	private static final long HOLD_DURATION = 500;
	private static final float LINE_PHASE = 0.5f;
	private static final float CIRCLE_PHASE = 0.5f;

	private static final ResourceLocation CIRCLE_FILLED = rl("textures/gui/circle_filled.png");
	private static final ResourceLocation CIRCLE_EMPTY = rl("textures/gui/circle_empty.png");

	private static final ResourceLocation LINE_BG_H = rl("textures/gui/line_bg_h.png");
	private static final ResourceLocation LINE_FILL_H = rl("textures/gui/line_fill_h.png");
	private static final ResourceLocation LINE_BG_V = rl("textures/gui/line_bg_v.png");
	private static final ResourceLocation LINE_FILL_V = rl("textures/gui/line_fill_v.png");

	private static final ResourceLocation FRAME_BG = rl("textures/gui/skilltree_frame.png");
	private static final ResourceLocation FRAME_OVERLAY = rl("textures/gui/skilltree_overlay.png");

	private static final ResourceLocation TAB_STATS_ACTIVE = rl("textures/gui/tab_stats_active.png");
	private static final ResourceLocation TAB_STATS_INACTIVE = rl("textures/gui/tab_stats_inactive.png");
	private static final ResourceLocation TAB_ABILITIES_ACTIVE = rl("textures/gui/tab_abilities_active.png");
	private static final ResourceLocation TAB_ABILITIES_INACTIVE = rl("textures/gui/tab_abilities_inactive.png");
	private static final ResourceLocation TAB_CURSES_ACTIVE = rl("textures/gui/tab_curses_active.png");
	private static final ResourceLocation TAB_CURSES_INACTIVE = rl("textures/gui/tab_curses_inactive.png");

	private static final ResourceLocation ICON_BODY = rl("textures/gui/guitree_body.png");
	private static final ResourceLocation ICON_HEALTH = rl("textures/gui/guitree_health.png");
	private static final ResourceLocation ICON_SPEED = rl("textures/gui/guitree_speed.png");
	private static final ResourceLocation ICON_STRENGTH = rl("textures/gui/guitree_strength.png");
	private static final ResourceLocation ICON_DEFENSE = rl("textures/gui/guitree_defense.png");
	private static final ResourceLocation ICON_MANA = rl("textures/gui/guitree_mana.png");
	private static final ResourceLocation ICON_MAGIC_POWER = rl("textures/gui/guitree_magic_power.png");
	private static final ResourceLocation ICON_MANA_REGEN = rl("textures/gui/guitree_mana_regen.png");
	private static final ResourceLocation ICON_DASH = rl("textures/gui/guitree_dash.png");
	private static final ResourceLocation ICON_DASH_REGEN = rl("textures/gui/guitree_dash_regen.png");
	private static final ResourceLocation ICON_ATTACK_SPEED = rl("textures/gui/guitree_attack_speed.png");
	private static final ResourceLocation ICON_EVASION = rl("textures/gui/guitree_evasion.png");
	private static final ResourceLocation ICON_ADRENALINE = rl("textures/gui/guitree_adrenaline.png");
	private static final ResourceLocation ICON_PHASE = rl("textures/gui/guitree_phase.png");
	private static final ResourceLocation ICON_IMPACT = rl("textures/gui/guitree_impact.png");
	private static final ResourceLocation ICON_BLITZ = rl("textures/gui/guitree_blitz.png");
	private static final ResourceLocation ICON_SHADOW_STEP = rl("textures/gui/guitree_shadow_step.png");
	private static final ResourceLocation ICON_REBOUND_STRIKE = rl("textures/gui/guitree_rebound_strike.png");
	private static final ResourceLocation ICON_SOLAR_PLEXUS = rl("textures/gui/guitree_solar_plexus.png");
	private static final ResourceLocation ICON_ARMOR_PEN = rl("textures/gui/guitree_armor_pen.png");
	private static final ResourceLocation ICON_CRIT_DAMAGE = rl("textures/gui/guitree_crit_damage.png");
	private static final ResourceLocation ICON_CRIT_CHANCE = rl("textures/gui/guitree_crit_chance.png");
	private static final ResourceLocation ICON_DOUBLE_JUMP = rl("textures/gui/guitree_double_jump.png");
	private static final ResourceLocation ICON_MEDICAL_DISCIPLINE = rl("textures/gui/guitree_medical_discipline.png");
	private static final ResourceLocation ICON_HEALTHY_GUARD = rl("textures/gui/guitree_healthy_guard.png");
	private static final ResourceLocation ICON_ANTI_CRIT_PADDING = rl("textures/gui/guitree_anti_crit_padding.png");
	private static final ResourceLocation ICON_SECOND_WIND = rl("textures/gui/guitree_second_wind.png");

	private static final ResourceLocation CURSE_WEAKNESS_STRENGTH = rl("textures/gui/curse_weakness_strength.png");
	private static final ResourceLocation CURSE_WEAKNESS_SPEED = rl("textures/gui/curse_weakness_speed.png");
	private static final ResourceLocation CURSE_WEAKNESS_DEFENSE = rl("textures/gui/curse_weakness_defense.png");
	private static final ResourceLocation CURSE_WEAKNESS_MANA = rl("textures/gui/curse_weakness_mana.png");
	private static final ResourceLocation CURSE_WEAKNESS_HP = rl("textures/gui/curse_weakness_hp.png");
	private static final ResourceLocation CURSE_HUNGRY_GAMBIT = rl("textures/gui/curse_hungry_gambit.png");
	private static final ResourceLocation CURSE_GIANT_BODY = rl("textures/gui/curse_giant_body.png");
	private static final ResourceLocation CURSE_FRAGILE_BODY = rl("textures/gui/curse_fragile_body.png");

	private static final ResourceLocation BLESSING_STRENGTH = rl("textures/gui/blessing_strength.png");
	private static final ResourceLocation BLESSING_SPEED = rl("textures/gui/blessing_speed.png");
	private static final ResourceLocation BLESSING_DEFENSE = rl("textures/gui/blessing_defense.png");
	private static final ResourceLocation BLESSING_MANA = rl("textures/gui/blessing_mana.png");
	private static final ResourceLocation BLESSING_HP = rl("textures/gui/blessing_hp.png");
	private static final ResourceLocation BLESSING_MANA_FLOW = rl("textures/gui/blessing_mana_flow.png");
	private static final ResourceLocation BLESSING_TALENT = rl("textures/gui/blessing_talent.png");
	private static final ResourceLocation BLESSING_LUNAR_ZENITH = rl("textures/gui/blessing_lunar_zenith.png");

	private static final ResourceLocation NEUTRAL_HEAVY_HAND = rl("textures/gui/neutral_heavy_hand.png");
	private static final ResourceLocation NEUTRAL_LIGHT_HAND = rl("textures/gui/neutral_light_hand.png");

	private static final ResourceLocation COMMANDMENT_PIETY = rl("textures/gui/commandment_piety.png");
	private static final ResourceLocation COMMANDMENT_LOVE = rl("textures/gui/commandment_love.png");
	private static final ResourceLocation COMMANDMENT_FAITH = rl("textures/gui/commandment_faith.png");
	private static final ResourceLocation COMMANDMENT_TRUTH = rl("textures/gui/commandment_truth.png");
	private static final ResourceLocation COMMANDMENT_PACIFISM = rl("textures/gui/commandment_pacifism.png");
	private static final ResourceLocation COMMANDMENT_SELFLESSNESS = rl("textures/gui/commandment_selflessness.png");
	private static final ResourceLocation COMMANDMENT_TEMPERANCE = rl("textures/gui/commandment_temperance.png");
	private static final ResourceLocation COMMANDMENT_CHASTITY = rl("textures/gui/commandment_chastity.png");
	private static final ResourceLocation COMMANDMENT_PATIENCE = rl("textures/gui/commandment_patience.png");
	private static final ResourceLocation COMMANDMENT_REPOSE = rl("textures/gui/commandment_repose.png");

	private static final ResourceLocation GRACE_TORNADO = rl("textures/gui/grace_tornado.png");
	private static final ResourceLocation GRACE_OCEAN = rl("textures/gui/grace_ocean.png");
	private static final ResourceLocation GRACE_FLASH = rl("textures/gui/grace_flash.png");
	private static final ResourceLocation GRACE_SUNSHINE = rl("textures/gui/grace_sunshine.png");

	private static final int CURSE_ICON_SIZE = 48;
	private static final int CURSE_ICON_SPACING = 8;
	private static final int CURSE_ICON_TEX_SIZE = 256;
	private static final int CURSE_ROW_SPACING = 56;

	private enum Tab {
		STATISTICS("Statistics"),
		ABILITIES("Abilities"),
		CURSES("Curses & Blessings");

		final String name;
		Tab(String name) { this.name = name; }
	}

	private record Layout(int frameX, int frameY, int frameW, int frameH,
						  int innerX, int innerY, int innerW, int innerH,
						  int centerX, int centerY, float scale) {}

	private record TabLayout(int x, int y, int size) {}

	private Tab currentTab = Tab.STATISTICS;
	private Tab hoveredTab = null;
	private TabLayout statsTab, abilitiesTab, cursesTab;

	private final ZoomCamera statCamera = new ZoomCamera(0.55f, 0f, 60f, 0.3f, 2.5f);
	private final ZoomCamera abilCamera = new ZoomCamera(0.80f, 0f, 0f, 0.35f, 2.2f);
	private final ZoomCamera cursesCamera = new ZoomCamera(1.00f, 0f, 0f, 0.5f, 2.0f);

	private HoldState statHold = HoldState.NONE;
	private HoldState abilHold = HoldState.NONE;

	private StatSkill hoveredSkill = null;
	private Skill hoveredAbilitySkill = null;
	private int hoveredBindSlot = 0;
	private int hoveredCurseId = 0;
	private String hoveredCurseType = null;

	private int selectedBindSlot = 1;
	private static final int BIND_SLOT_COUNT = 10;

	private final Set<ResourceLocation> texCache = new HashSet<>();
	private final Set<ResourceLocation> texMissing = new HashSet<>();

	private record Line(StatSkill from, StatSkill to) {}
	private final List<Line> lines = new ArrayList<>();

	private record AbilityLine(Skill from, Skill to) {}
	private final List<AbilityLine> abilityLines = new ArrayList<>();

	private enum StatSkill {
		BODY("body","Body","Your physical form",0xFFCCCCCC,0,0,ICON_BODY,null,null,-1,null,-1,true,false,false,false,0),
		HEALTH("health","Health","+2 Max Health",0xFFFF4444,-260,-180,ICON_HEALTH,"body",null,-1,null,-1,false,false,false,false,1),
		MEDICAL_DISCIPLINE("medical_discipline","Medical Discipline","Healing received +5% (+1%/lv)",0xFFFF5A5A,-440,-260,ICON_MEDICAL_DISCIPLINE,"health","health",10,null,-1,false,false,false,true,4),
		HEALTHY_GUARD("healthy_guard","Healthy Guard","HP>80%: dmg taken -3% (+1%/lv)",0xFFFF6A6A,-610,-340,ICON_HEALTHY_GUARD,"medical_discipline","health",25,"defense",5,false,false,false,true,5),
		ANTI_CRIT_PADDING("anti_crit_padding","Anti-Crit Padding","Crit dmg taken -6% (+2%/lv)",0xFFFF7A7A,-780,-420,ICON_ANTI_CRIT_PADDING,"healthy_guard","health",50,"defense",10,false,false,false,true,6),
		SECOND_WIND("second_wind","Second Wind","Low HP: heal 6% MaxHP (cd scales)",0xFFFFAAAA,-950,-500,ICON_SECOND_WIND,"anti_crit_padding","health",80,"defense",15,false,false,false,true,8),
		ADRENALINE("adrenaline","Adrenaline","Panic mode: speed+toughness at low HP",0xFFFF6644,-180,-340,ICON_ADRENALINE,"health","health",15,"move_speed",5,false,false,false,true,10),
		STRENGTH("strength","Strength","+1 Base Strength",0xFFFF8844,-300,80,ICON_STRENGTH,"body",null,-1,null,-1,false,false,false,false,1),
		ATTACK_SPEED("attack_speed","Attack Speed","+2% Attack Speed",0xFFFFAA00,-480,170,ICON_ATTACK_SPEED,"strength","move_speed",10,"strength",5,false,false,false,false,2),
		ARMOR_PEN("armor_pen","Armor Penetration","+1% Armor Penetration",0xFFCC6644,-650,130,ICON_ARMOR_PEN,"attack_speed","strength",10,null,-1,false,false,false,false,1),
		CRIT_DAMAGE("crit_damage","Critical Damage","+2% Crit Multiplier",0xFFFF6666,-810,90,ICON_CRIT_DAMAGE,"armor_pen","strength",15,"move_speed",20,false,true,false,false,2),
		CRIT_CHANCE("crit_chance","Critical Chance","+1% Crit Chance",0xFFFFAAAA,-960,40,ICON_CRIT_CHANCE,"crit_damage","crit_damage",5,null,-1,false,false,false,false,2),
		DEFENSE("defense","Defense","+2.5% Defense",0xFFAAAA44,0,230,ICON_DEFENSE,"body",null,-1,null,-1,false,false,false,false,1),
		EVASION("evasion","Evasion","+0.5% Dodge Chance",0xFF88FFAA,0,400,ICON_EVASION,"defense","defense",5,"move_speed",5,false,true,false,false,3),
		SHADOW_STEP("shadow_step","Shadow Step","+30% speed 2s after dodge",0xFF88FFCC,-170,530,ICON_SHADOW_STEP,"evasion","evasion",5,"move_speed",10,false,false,true,false,20),
		REBOUND_STRIKE("rebound_strike","Rebound Strike","Counter + knockback",0xFFFFAA44,0,560,ICON_REBOUND_STRIKE,"evasion","evasion",5,"move_speed",10,false,false,true,false,20),
		SOLAR_PLEXUS("solar_plexus","Solar Plexus","Stun attacker 0.5s",0xFFDD44DD,170,530,ICON_SOLAR_PLEXUS,"evasion","evasion",5,"move_speed",10,false,false,true,false,20),
		MOVE_SPEED("move_speed","Movement Speed","+1% Move Speed",0xFF44FF44,300,80,ICON_SPEED,"body",null,-1,null,-1,false,false,false,false,2),
		DASH("dash","Dash","Max Dashes +1",0xFF00FFFF,500,170,ICON_DASH,"move_speed","move_speed",5,null,-1,false,false,false,false,5),
		DASH_REGEN("dash_regen","Dash Recovery","Regen -10% time",0xFF00DDAA,700,130,ICON_DASH_REGEN,"dash","dash",1,null,-1,false,false,false,false,2),
		DOUBLE_JUMP("double_jump","Double Jump","Jump again in mid-air",0xFF44FF88,870,80,ICON_DOUBLE_JUMP,"dash_regen","move_speed",15,null,-1,false,false,false,false,10),
		PHASE("phase","Phase","I-frames during dash",0xFF4488FF,400,330,ICON_PHASE,"dash","dash",3,"defense",5,false,false,true,false,20),
		BLITZ("blitz","Blitz","+50% attack speed after dash",0xFFFFDD44,520,360,ICON_BLITZ,"dash","dash",3,"attack_speed",5,false,false,true,false,20),
		IMPACT("impact","Impact","Collision damage + knockback",0xFFFF4444,640,330,ICON_IMPACT,"dash","dash",3,"strength",5,false,false,true,false,20),
		MANA("mana","Mana","+25 Max Mana",0xFF44DDFF,260,-180,ICON_MANA,"body",null,-1,null,-1,false,false,false,false,1),
		MANA_REGEN("mana_regen","Mana Regen","+5% Mana Regen",0xFF22AAFF,430,-310,ICON_MANA_REGEN,"mana","mana",5,null,-1,false,false,false,false,1),
		MAGIC_POWER("magic_power","Magic Power","+1 Magic Damage",0xFF8844FF,600,-420,ICON_MAGIC_POWER,"mana_regen","mana",5,null,-1,false,false,false,false,1);

		final String id, name, desc;
		final int color, x, y;
		final ResourceLocation icon;
		final String parentId, req1Id, req2Id;
		final int req1Lvl, req2Lvl;
		final boolean isCenter, isCombo, isStyle, isPassive;
		final int cost;

		StatSkill(String id, String name, String desc, int color, int x, int y, ResourceLocation icon,
				  String parentId, String req1Id, int req1Lvl, String req2Id, int req2Lvl,
				  boolean isCenter, boolean isCombo, boolean isStyle, boolean isPassive, int cost) {
			this.id = id; this.name = name; this.desc = desc;
			this.color = color; this.x = x; this.y = y; this.icon = icon;
			this.parentId = parentId;
			this.req1Id = req1Id; this.req1Lvl = req1Lvl;
			this.req2Id = req2Id; this.req2Lvl = req2Lvl;
			this.isCenter = isCenter; this.isCombo = isCombo;
			this.isStyle = isStyle; this.isPassive = isPassive;
			this.cost = cost;
		}

		StatSkill getParent() {
			if (parentId == null) return null;
			for (StatSkill s : values()) if (s.id.equals(parentId)) return s;
			return null;
		}

		StatSkill getReq1() {
			if (req1Id == null) return null;
			for (StatSkill s : values()) if (s.id.equals(req1Id)) return s;
			return null;
		}

		StatSkill getReq2() {
			if (req2Id == null) return null;
			for (StatSkill s : values()) if (s.id.equals(req2Id)) return s;
			return null;
		}

		int getMaxLevel() {
			Player p = Minecraft.getInstance().player;
			if (p == null) return 0;
			var vars = p.getData(SinsModVariables.PLAYER_VARIABLES);
			int bt = (int) vars.BodyType;
			return switch (this) {
				case HEALTH -> Integer.MAX_VALUE;
				case MANA -> Integer.MAX_VALUE;
				case MOVE_SPEED -> switch (bt) { case 1 -> 50; case 2 -> 150; default -> 100; };
				case DEFENSE -> switch (bt) { case 1 -> 120; case 2 -> 40; default -> 80; };
				case STRENGTH -> switch (bt) { case 1 -> 150; case 2 -> 80; default -> 100; };
				case ATTACK_SPEED -> switch (bt) { case 1 -> 25; case 2 -> 75; default -> 50; };
				case DASH -> switch (bt) { case 1 -> 5; case 2 -> 15; default -> 10; };
				case DASH_REGEN -> switch (bt) { case 1 -> 3; case 2 -> 7; default -> 5; };
				case EVASION -> switch (bt) { case 1 -> 10; case 2 -> 35; default -> 20; };
				case MAGIC_POWER -> 100;
				case MANA_REGEN -> 50;
				case ARMOR_PEN -> 30;
				case CRIT_DAMAGE -> 25;
				case CRIT_CHANCE -> 30;
				case DOUBLE_JUMP -> 1;
				case ADRENALINE -> 5;
				case PHASE, IMPACT, BLITZ, SHADOW_STEP, REBOUND_STRIKE, SOLAR_PLEXUS -> 1;
				case MEDICAL_DISCIPLINE -> 5;
				case HEALTHY_GUARD -> 4;
				case ANTI_CRIT_PADDING -> 3;
				case SECOND_WIND -> 3;
				case BODY -> 0;
			};
		}
	}

	private static ResourceLocation rl(String path) {
		return ResourceLocation.fromNamespaceAndPath("sins", path);
	}

	private static float clamp01(float v) { return Math.max(0f, Math.min(1f, v)); }
	private static float clampF(float v, float min, float max) { return Math.max(min, Math.min(max, v)); }
	private static int clamp(int v, int min, int max) { return Math.max(min, Math.min(max, v)); }
	private static float smooth(float t) { return t * t * (3f - 2f * t); }

	public SkillTreeScreen() {
		super(Component.literal("Skill Tree"));
		buildLines();
	}

	private void buildLines() {
		lines.clear();
		for (StatSkill s : StatSkill.values()) {
			if (s.isCenter) continue;
			StatSkill parent = s.getParent();
			if (parent != null) lines.add(new Line(parent, s));
		}
	}

private void buildAbilityLines(Player player) {
	abilityLines.clear();
	if (player == null) return;

	String race = getPlayerRace(player);
	List<Skill> skills = SkillRegistry.getSkillsForRace(race);

	Skill centerSkill = null;
	for (Skill s : skills) {
		if (s.isCenter()) {
			centerSkill = s;
			break;
		}
	}

	for (Skill s : skills) {
		if (s.isCenter()) continue;

		String reqId = s.requiredSkillId();

		// Если есть обычное требование — рисуем линию к нему
		if (reqId != null && !reqId.isEmpty()) {
			Skill req = SkillRegistry.getByStringId(reqId);
			if (req != null) {
				abilityLines.add(new AbilityLine(req, s));
			}
		}
		// Если требования нет, но есть центр — рисуем линию от центра
		else if (centerSkill != null) {
			abilityLines.add(new AbilityLine(centerSkill, s));
		}
	}
}

	private Layout computeLayout() {
		int marginW = (int) (width * 0.06f);
		int marginH = (int) (height * 0.08f);
		int maxW = width - marginW * 2;
		int maxH = height - marginH * 2;

		float fit = Math.min(maxW / (float) FRAME_TEX_W, maxH / (float) FRAME_TEX_H);
		float scale = LOCK_SCALE_1_IF_POSSIBLE && fit >= 1f
				? 1f
				: Math.max(0.25f, (float) Math.floor(fit * SCALE_QUANT) / SCALE_QUANT);

		int frameW = Math.round(FRAME_TEX_W * scale);
		int frameH = Math.round(FRAME_TEX_H * scale);
		int frameX = (width - frameW) / 2;
		int frameY = (height - frameH) / 2;

		int innerX = frameX + Math.round(FRAME_INNER_X * scale);
		int innerY = frameY + Math.round(FRAME_INNER_Y * scale);
		int innerW = Math.round(FRAME_INNER_W * scale);
		int innerH = Math.round(FRAME_INNER_H * scale);

		int centerX = innerX + innerW / 2;
		int centerY = innerY + innerH / 2;

		int tabSize = Math.round(TAB_SIZE_BASE * scale);
		int tabMargin = Math.round(TAB_MARGIN_FROM_FRAME * scale);
		int tabSpacing = Math.round(TAB_SPACING * scale);
		int tabX = frameX - tabSize - tabMargin;

		int totalH = tabSize * 3 + tabSpacing * 2;
		int tabStartY = innerY + (innerH - totalH) / 2;

		statsTab = new TabLayout(tabX, tabStartY, tabSize);
		abilitiesTab = new TabLayout(tabX, tabStartY + tabSize + tabSpacing, tabSize);
		cursesTab = new TabLayout(tabX, tabStartY + tabSize * 2 + tabSpacing * 2, tabSize);

		return new Layout(frameX, frameY, frameW, frameH, innerX, innerY, innerW, innerH, centerX, centerY, scale);
	}

	private boolean isUnlocked(Player p, StatSkill s) {
		if (p == null || s.isCenter) return false;
		StatSkill parent = s.getParent();
		if (parent != null && !parent.isCenter && getLevel(p, parent) <= 0) return false;
		if (s.req1Id != null && s.req1Lvl >= 0) {
			StatSkill r = s.getReq1();
			if (r != null && getLevel(p, r) < s.req1Lvl) return false;
		}
		if (s.req2Id != null && s.req2Lvl >= 0) {
			StatSkill r = s.getReq2();
			if (r != null && getLevel(p, r) < s.req2Lvl) return false;
		}
		return true;
	}

	private boolean isMaxed(Player p, StatSkill s) {
		if (p == null || s.isCenter) return false;
		int max = s.getMaxLevel();
		return max > 0 && max != Integer.MAX_VALUE && getLevel(p, s) >= max;
	}

	private boolean isActive(Player p, StatSkill s) {
		if (p == null) return false;
		var v = p.getData(SinsModVariables.PLAYER_VARIABLES);
		int dash = (int) v.DashStyle;
		int rev = (int) v.ReversalStyle;
		if (s == StatSkill.PHASE) return dash == 1;
		if (s == StatSkill.IMPACT) return dash == 2;
		if (s == StatSkill.BLITZ) return dash == 3;
		if (s == StatSkill.SHADOW_STEP) return rev == 1;
		if (s == StatSkill.REBOUND_STRIKE) return rev == 2;
		if (s == StatSkill.SOLAR_PLEXUS) return rev == 3;
		return false;
	}

	private int getLevel(Player p, StatSkill s) {
		if (p == null) return 0;
		var v = p.getData(SinsModVariables.PLAYER_VARIABLES);
		return switch (s) {
			case BODY -> 0;
			case HEALTH -> (int) (v.Health / 2);
			case MOVE_SPEED -> (int) v.IndSpeed;
			case STRENGTH -> (int) v.INDStrenge;
			case DEFENSE -> (int) v.INDresist;
			case MANA -> (int) v.INDMana;
			case MAGIC_POWER -> (int) v.INDMagicPower;
			case MANA_REGEN -> (int) v.INDManaRegen;
			case DASH -> (int) v.INDDash;
			case DASH_REGEN -> (int) v.INDDashRegen;
			case ATTACK_SPEED -> (int) v.INDSpeedAttack;
			case EVASION -> Math.round((float) (v.INDplayerescape / 0.5));
			case ADRENALINE -> (int) v.INDAdrenaline;
			case PHASE -> (int) v.INDPhase;
			case IMPACT -> (int) v.INDImpact;
			case BLITZ -> (int) v.INDBlitz;
			case SHADOW_STEP -> (int) v.INDShadowStep;
			case REBOUND_STRIKE -> (int) v.INDReboundStrike;
			case SOLAR_PLEXUS -> (int) v.INDSolarPlexus;
			case ARMOR_PEN -> (int) v.INDArmorPen;
			case CRIT_DAMAGE -> (int) v.INDCritDamage;
			case CRIT_CHANCE -> (int) v.INDCritChance;
			case DOUBLE_JUMP -> (int) v.INDDoubleJump;
			case MEDICAL_DISCIPLINE -> (int) v.INDMedicalDiscipline;
			case HEALTHY_GUARD -> (int) v.INDHealthyGuard;
			case ANTI_CRIT_PADDING -> (int) v.INDAntiCritPadding;
			case SECOND_WIND -> (int) v.INDSecondWind;
		};
	}

	private String getPlayerRace(Player player) {
		if (player == null) return "human";
		var v = player.getData(SinsModVariables.PLAYER_VARIABLES);
		if (v.Grace >= 1) return "god";
		if (v.Godless >= 1) return "god";
		if (v.Demon >= 1) return "demon";
		if (v.Giant >= 1) return "giant";
		if (v.Fairy >= 1) return "fairy";
		return "human";
	}

	@Override
	public void render(GuiGraphics g, int mx, int my, float pt) {
		Layout L = computeLayout();

		g.fill(0, 0, width, height, SCREEN_DARKEN);

		renderTabs(g, mx, my);
		blitFrame(g, FRAME_BG, L.frameX, L.frameY, L.frameW, L.frameH);

		g.flush();
		withScissor(L, () -> {
			g.fill(L.innerX, L.innerY, L.innerX + L.innerW, L.innerY + L.innerH, INNER_BG_GRAY);
			switch (currentTab) {
				case STATISTICS -> renderStatistics(g, L, mx, my);
				case ABILITIES -> renderAbilities(g, L, mx, my);
				case CURSES -> renderCursesTab(g, L, mx, my);
			}
			g.flush();
		});

		blitFrame(g, FRAME_OVERLAY, L.frameX, L.frameY, L.frameW, L.frameH);

		Player player = Minecraft.getInstance().player;
		if (currentTab == Tab.ABILITIES && player != null) {
			renderAbilityBindPanelOutside(g, L, mx, my, player);
		}

		if (player != null) {
			int pts = (int) player.getData(SinsModVariables.PLAYER_VARIABLES).SkillPoint;
			g.drawCenteredString(font, "Skill Points: " + pts, width / 2, L.frameY + L.frameH + 10, 0xFFFFFF);
		}

		renderTooltips(g, mx, my);
	}

	private void renderTooltips(GuiGraphics g, int mx, int my) {
		if (hoveredTab != null) {
			renderTabTooltip(g, hoveredTab, mx, my);
			return;
		}
		switch (currentTab) {
			case STATISTICS -> {
				if (hoveredSkill != null && !statCamera.dragging)
					renderStatTooltip(g, hoveredSkill, mx, my);
			}
			case ABILITIES -> {
				if (hoveredAbilitySkill != null && !abilCamera.dragging)
					renderAbilityTooltip(g, hoveredAbilitySkill, mx, my);
				else if (hoveredBindSlot > 0)
					renderBindSlotTooltip(g, hoveredBindSlot, mx, my);
			}
			case CURSES -> {
				if (hoveredCurseId > 0 && hoveredCurseType != null)
					renderCurseTooltip(g, hoveredCurseId, hoveredCurseType, mx, my);
				else if (hoveredCurseId == -1 && hoveredCurseType != null)
					renderEmptySlotTooltip(g, hoveredCurseType, mx, my);
			}
		}
	}

	private void renderTabs(GuiGraphics g, int mx, int my) {
		hoveredTab = null;

		boolean h1 = inRect(mx, my, statsTab.x, statsTab.y, statsTab.size, statsTab.size);
		if (h1) hoveredTab = Tab.STATISTICS;
		blitTinted(g, currentTab == Tab.STATISTICS ? TAB_STATS_ACTIVE : TAB_STATS_INACTIVE,
				statsTab.x, statsTab.y, statsTab.size, statsTab.size,
				currentTab == Tab.STATISTICS ? 0xFFFFFFFF : (h1 ? 0xFFFFFFAA : 0xFFAAAAAA),
				TAB_TEX_SIZE);

		boolean h2 = inRect(mx, my, abilitiesTab.x, abilitiesTab.y, abilitiesTab.size, abilitiesTab.size);
		if (h2) hoveredTab = Tab.ABILITIES;
		blitTinted(g, currentTab == Tab.ABILITIES ? TAB_ABILITIES_ACTIVE : TAB_ABILITIES_INACTIVE,
				abilitiesTab.x, abilitiesTab.y, abilitiesTab.size, abilitiesTab.size,
				currentTab == Tab.ABILITIES ? 0xFFFFFFFF : (h2 ? 0xFFFFFFAA : 0xFFAAAAAA),
				TAB_TEX_SIZE);

		boolean h3 = inRect(mx, my, cursesTab.x, cursesTab.y, cursesTab.size, cursesTab.size);
		if (h3) hoveredTab = Tab.CURSES;
		blitTinted(g, currentTab == Tab.CURSES ? TAB_CURSES_ACTIVE : TAB_CURSES_INACTIVE,
				cursesTab.x, cursesTab.y, cursesTab.size, cursesTab.size,
				currentTab == Tab.CURSES ? 0xFFFFFFFF : (h3 ? 0xFFFFFFAA : 0xFFAAAAAA),
				TAB_TEX_SIZE);
	}

	private void renderTabTooltip(GuiGraphics g, Tab tab, int mx, int my) {
		String t = tab.name;
		int tw = font.width(t);
		int pad = 6;
		int tipW = tw + pad * 2;
		int tipH = 12 + pad * 2;
		int tipX = mx + 14;
		int tipY = my - 10;
		if (tipX + tipW > width) tipX = mx - tipW - 6;
		if (tipY + tipH > height) tipY = my - tipH - 6;
		if (tipY < 0) tipY = 4;
		g.fill(tipX - 1, tipY - 1, tipX + tipW + 1, tipY + tipH + 1, 0xFF222222);
		g.fill(tipX, tipY, tipX + tipW, tipY + tipH, 0xF0100010);
		g.drawString(font, t, tipX + pad, tipY + pad, 0xFFFFFFFF, false);
	}

	private void renderStatistics(GuiGraphics g, Layout L, int mx, int my) {
		Player player = Minecraft.getInstance().player;

		if (statHold.isActive() && !isMouseDown()) statHold = HoldState.NONE;

		float progress = statHold.progress();

		int thick = Math.max(4, Math.round(LINE_THICKNESS * statCamera.zoom));
		int nodeSize = clamp(Math.round(SKILL_SIZE * statCamera.zoom), 12, 128);
		int iconSize = clamp(Math.round(ICON_SIZE * statCamera.zoom), 8, 96);
		int cNodeSz = clamp(Math.round(CENTER_SIZE * statCamera.zoom), 20, 160);
		int cIconSz = clamp(Math.round(CENTER_ICON_SIZE * statCamera.zoom), 12, 120);

		for (Line line : lines) {
			int x1 = statCamera.toScreenX(line.from.x, L.centerX);
			int y1 = statCamera.toScreenY(line.from.y, L.centerY);
			int x2 = statCamera.toScreenX(line.to.x, L.centerX);
			int y2 = statCamera.toScreenY(line.to.y, L.centerY);

			boolean unlocked = isUnlocked(player, line.to);
			drawConnection(g, x1, y1, x2, y2, unlocked ? LINE_NORMAL : LINE_LOCKED, thick);

			if (statHold.isActive() && statHold.target() == line.to && progress > 0 && unlocked) {
				float lp = Math.min(1f, progress / LINE_PHASE);
				drawConnectionAnimated(g, x1, y1, x2, y2, LINE_PROGRESS, thick, lp);
			}
		}

		hoveredSkill = null;
		for (StatSkill s : StatSkill.values()) {
			int sx = statCamera.toScreenX(s.x, L.centerX);
			int sy = statCamera.toScreenY(s.y, L.centerY);

			float circleP = 0f;
			if (statHold.isActive() && statHold.target() == s && progress > LINE_PHASE)
				circleP = smooth(clamp01((progress - LINE_PHASE) / CIRCLE_PHASE));

			if (s.isCenter) renderCenter(g, s, sx, sy, mx, my, cNodeSz, cIconSz);
			else renderStatNode(g, s, sx, sy, mx, my, circleP, nodeSize, iconSize, player);
		}
	}

	private void renderCenter(GuiGraphics g, StatSkill s, int cx, int cy, int mx, int my, int size, int iconSize) {
		int r = size / 2;
		if (inCircle(mx, my, cx, cy, r + 2)) hoveredSkill = s;
		blitCentered(g, CIRCLE_FILLED, cx, cy, size, 0xFF4A4A5A);
		blitCentered(g, CIRCLE_EMPTY, cx, cy, size, hoveredSkill == s ? 0xFFFFFFFF : 0xFFBBBBBB);
		blitCentered(g, s.icon, cx, cy, iconSize, 0xFFFFFFFF);
	}

	private void renderStatNode(GuiGraphics g, StatSkill s, int cx, int cy, int mx, int my, float circleP, int size, int iconSize, Player player) {
		int r = size / 2;
		boolean hovered = inCircle(mx, my, cx, cy, r + 2);
		if (hovered) hoveredSkill = s;

		int level = getLevel(player, s);
		boolean unlocked = isUnlocked(player, s);
		boolean maxed = isMaxed(player, s);
		boolean active = isActive(player, s);

		int bg, border, iconTint;
		if (!unlocked) {
			bg = NODE_LOCKED; border = 0xFF444444; iconTint = 0xFF555555;
		} else if (maxed) {
			bg = MAXED_BG; border = MAXED_BORDER; iconTint = 0xFFFFFFFF;
		} else if (s.isStyle) {
			bg = NODE_STYLE;
			if (active) { border = 0xFFFFD700; iconTint = 0xFFFFFFFF; }
			else if (level > 0) { border = 0xFF8866DD; iconTint = 0xFFCCCCCC; }
			else { border = hovered ? 0xFFAA88FF : 0xFF664499; iconTint = hovered ? 0xFFAAAAAA : 0xFF888888; }
		} else if (s.isCombo || s.isPassive) {
			bg = NODE_COMBO;
			if (level > 0) { border = s.color; iconTint = 0xFFFFFFFF; }
			else { border = hovered ? 0xFFBB99FF : 0xFF8866AA; iconTint = hovered ? 0xFFCCCCCC : 0xFF888888; }
		} else if (level > 0) {
			bg = NODE_BASE; border = s.color; iconTint = 0xFFFFFFFF;
		} else {
			bg = NODE_BASE; border = hovered ? 0xFFAAAAAA : 0xFF777777; iconTint = hovered ? 0xFFCCCCCC : 0xFF777777;
		}

		boolean upgrading = statHold.isActive() && statHold.target() == s && isMouseDown() && unlocked && !maxed;

		blitCentered(g, CIRCLE_FILLED, cx, cy, size, bg);
		if (upgrading && circleP > 0) {
			int a = (int) (255 * circleP);
			blitCentered(g, CIRCLE_FILLED, cx, cy, size, (a << 24) | 0x00FFFFFF);
		}
		blitCentered(g, CIRCLE_EMPTY, cx, cy, size, border);
		blitCentered(g, s.icon, cx, cy, iconSize, iconTint);

		if (active && s.isStyle) {
			int star = Math.round(10 * statCamera.zoom);
			blitCentered(g, CIRCLE_FILLED, cx + size / 3, cy - size / 3, star, 0xFFFFD700);
		}
	}

	private void renderStatTooltip(GuiGraphics g, StatSkill s, int mx, int my) {
		Player player = Minecraft.getInstance().player;
		int level = getLevel(player, s);
		boolean unlocked = isUnlocked(player, s);
		boolean maxed = isMaxed(player, s);
		boolean active = isActive(player, s);

		String req = getReqText(s);
		String status;
		int statusCol;

		if (s.isCenter) {
			status = "§7All skills branch from here"; statusCol = 0xFFAAAAAA;
		} else if (!unlocked) {
			status = "§cLOCKED"; statusCol = 0xFFFF4444;
		} else if (s.isStyle) {
			status = level > 0 ? (active ? "§6✦ ACTIVE §7| Right-click to switch" : "§7Right-click to activate")
					: "Hold to learn §e(Cost: " + s.cost + " SP)";
			statusCol = (level > 0 && active) ? 0xFFFFD700 : 0xFF888888;
		} else if (s.isPassive) {
			status = level > 0 ? "§d✦ PASSIVE - Always active" : "Hold to learn §e(Cost: " + s.cost + " SP)";
			statusCol = level > 0 ? 0xFFDD88FF : 0xFF888888;
		} else if (maxed) {
			status = "§6✦ Fully upgraded!"; statusCol = 0xFFFFD700;
		} else {
			status = "Hold to upgrade §e(Cost: " + s.cost + " SP)"; statusCol = 0xFF888888;
		}

		String prefix = s.isPassive ? "§d[PASSIVE] §r" : s.isStyle ? "§5[STYLE] §r" : s.isCombo ? "§d[COMBO] §r" : "";

		int tipW = 290;
		int tipH = 54 + ((!s.isCenter && req != null) ? 14 : 0);
		int tipX = mx + 12, tipY = my + 12;
		if (tipX + tipW > width) tipX = mx - tipW - 12;
		if (tipY + tipH > height) tipY = my - tipH - 12;

		int border = s.isCenter ? 0xFFAAAAAA : !unlocked ? 0xFF444444 : maxed ? MAXED_BORDER : s.color;

		g.fill(tipX - 2, tipY - 2, tipX + tipW + 2, tipY + tipH + 2, border);
		g.fill(tipX, tipY, tipX + tipW, tipY + tipH, 0xF0100010);

		String title = s.isCenter ? s.name : !unlocked ? "§8" + prefix + s.name + " §c[LOCKED]"
				: maxed ? prefix + s.name + " §6[MAX]" : prefix + s.name + " §7[Lv." + level + "]";

		int ly = tipY + 6;
		g.drawString(font, title, tipX + 6, ly, 0xFFFFFFFF, false); ly += 16;
		g.drawString(font, s.isCenter ? "The core of your being" : s.desc, tipX + 6, ly, 0xFFAAAAAA, false); ly += 14;
		if (!s.isCenter && req != null) {
			g.drawString(font, unlocked ? "§7Requires: " + req : "§c⚠ Requires: " + req,
					tipX + 6, ly, unlocked ? 0xFF888888 : 0xFFFF6666, false);
			ly += 14;
		}
		g.drawString(font, status, tipX + 6, ly, statusCol, false);
	}

	private String getReqText(StatSkill s) {
		if (s.isCenter) return null;
		List<String> r = new ArrayList<>();
		if (s.req1Id != null && s.req1Lvl >= 0) {
			StatSkill rq = s.getReq1();
			if (rq != null) r.add(rq.name + " Lv." + s.req1Lvl);
		}
		if (s.req2Id != null && s.req2Lvl >= 0) {
			StatSkill rq = s.getReq2();
			if (rq != null) r.add(rq.name + " Lv." + s.req2Lvl);
		}
		return r.isEmpty() ? null : String.join(" + ", r);
	}

	private void renderAbilities(GuiGraphics g, Layout L, int mx, int my) {
		Player player = Minecraft.getInstance().player;
		if (player == null) return;

		if (abilHold.isActive() && !isMouseDown()) abilHold = HoldState.NONE;

		hoveredAbilitySkill = null;
		hoveredBindSlot = 0;

		float holdProgress = abilHold.progress();

		int nodeSize = clamp(Math.round(72 * abilCamera.zoom), 18, 90);
		int iconSize = clamp(Math.round(54 * abilCamera.zoom), 12, 70);
		int thick = Math.max(6, Math.round(38 * abilCamera.zoom));
		int centerNodeSize = clamp(Math.round(110 * abilCamera.zoom), 24, 150);
		int centerIconSize = clamp(Math.round(84 * abilCamera.zoom), 14, 110);

		String race = getPlayerRace(player);
		List<Skill> skills = SkillRegistry.getSkillsForRace(race);

		if (skills.isEmpty()) {
			String t = "No abilities for your race yet.";
			g.drawString(font, t, L.centerX - font.width(t) / 2, L.centerY - 4, 0xFF888888, false);
			return;
		}

		buildAbilityLines(player);

		for (AbilityLine line : abilityLines) {
			int x1 = abilCamera.toScreenX(line.from.worldX(), L.centerX);
			int y1 = abilCamera.toScreenY(line.from.worldY(), L.centerY);
			int x2 = abilCamera.toScreenX(line.to.worldX(), L.centerX);
			int y2 = abilCamera.toScreenY(line.to.worldY(), L.centerY);

			boolean unlocked = line.to.isUnlockedFor(player);
			drawConnection(g, x1, y1, x2, y2, unlocked ? LINE_NORMAL : LINE_LOCKED, thick);

			if (abilHold.isActive() && abilHold.target() == line.to && holdProgress > 0 && unlocked) {
				float lp = Math.min(1f, holdProgress / LINE_PHASE);
				drawConnectionAnimated(g, x1, y1, x2, y2, LINE_PROGRESS, thick, lp);
			}
		}

		for (Skill skill : skills) {
			int sx = abilCamera.toScreenX(skill.worldX(), L.centerX);
			int sy = abilCamera.toScreenY(skill.worldY(), L.centerY);

			if (skill.isCenter()) {
				renderAbilityCenterNode(g, skill, sx, sy, mx, my, centerNodeSize, centerIconSize);
			} else {
				renderAbilityNode(g, player, skill, sx, sy, mx, my, nodeSize, iconSize, holdProgress);
			}
		}
	}

	private void renderAbilityCenterNode(GuiGraphics g, Skill skill, int cx, int cy, int mx, int my, int size, int iconSize) {
		int r = size / 2;
		if (inCircle(mx, my, cx, cy, r + 2)) hoveredAbilitySkill = skill;

		blitCentered(g, CIRCLE_FILLED, cx, cy, size, 0xFF4A4A5A);
		blitCentered(g, CIRCLE_EMPTY, cx, cy, size, hoveredAbilitySkill == skill ? 0xFFFFFFFF : 0xFFBBBBBB);

		ResourceLocation iconLoc = skill.icon();
		ResourceLocation fallbackLoc = ResourceLocation.fromNamespaceAndPath("sins", "textures/gui/skill_" + skill.stringId() + ".png");

		if (textureExists(iconLoc)) {
			blitCentered(g, iconLoc, cx, cy, iconSize, 0xFFFFFFFF);
		} else if (textureExists(fallbackLoc)) {
			blitCentered(g, fallbackLoc, cx, cy, iconSize, 0xFFFFFFFF);
		} else {
			String letter = skill.name().isEmpty() ? "?" : skill.name().substring(0, 1).toUpperCase();
			g.drawCenteredString(font, letter, cx, cy - 4, 0xFFFFFFFF);
		}
	}

	private void renderAbilityNode(GuiGraphics g, Player player, Skill skill, int cx, int cy, int mx, int my, int size, int iconSize, float globalProgress) {
		int r = size / 2;
		boolean hovered = inCircle(mx, my, cx, cy, r + 2);
		if (hovered) hoveredAbilitySkill = skill;

		int level = skill.getLevel(player);
		boolean unlocked = skill.isUnlockedFor(player);
		boolean maxed = level >= skill.maxLevel();

		int bg, border, iconTint;
		if (!unlocked) {
			bg = NODE_LOCKED; border = 0xFF444444; iconTint = 0xFF555555;
		} else if (maxed) {
			bg = MAXED_BG; border = MAXED_BORDER; iconTint = 0xFFFFFFFF;
		} else if (skill.isPassive()) {
			bg = NODE_COMBO;
			border = level > 0 ? (skill.color() | 0xFF000000) : (hovered ? 0xFFFFFFFF : 0xFF8866AA);
			iconTint = level > 0 ? 0xFFFFFFFF : 0xFF999999;
		} else if (level > 0) {
			bg = NODE_BASE; border = (skill.color() | 0xFF000000); iconTint = 0xFFFFFFFF;
		} else {
			bg = NODE_BASE; border = hovered ? 0xFFFFFFFF : 0xFF777777; iconTint = hovered ? 0xFFFFFFFF : 0xFF777777;
		}

		float circleP = 0f;
		if (abilHold.isActive() && abilHold.target() == skill && globalProgress > LINE_PHASE)
			circleP = smooth(clamp01((globalProgress - LINE_PHASE) / CIRCLE_PHASE));

		blitCentered(g, CIRCLE_FILLED, cx, cy, size, bg);
		if (circleP > 0f) {
			int a = (int) (170 * circleP);
			blitCentered(g, CIRCLE_FILLED, cx, cy, size, (a << 24) | 0x00FFFFFF);
		}
		blitCentered(g, CIRCLE_EMPTY, cx, cy, size, border);

		ResourceLocation iconLoc = skill.icon();
		ResourceLocation fallbackLoc = ResourceLocation.fromNamespaceAndPath("sins", "textures/gui/skill_" + skill.stringId() + ".png");

		if (textureExists(iconLoc)) {
			blitCentered(g, iconLoc, cx, cy, iconSize, iconTint);
		} else if (textureExists(fallbackLoc)) {
			blitCentered(g, fallbackLoc, cx, cy, iconSize, iconTint);
		} else {
			String letter = skill.name().isEmpty() ? "?" : skill.name().substring(0, 1).toUpperCase();
			g.drawCenteredString(font, letter, cx, cy - 4, 0xFFFFFFFF);
		}
	}

	private void renderAbilityTooltip(GuiGraphics g, Skill skill, int mx, int my) {
		if (skill.isCenter()) {
			String title = skill.name();
			String desc = skill.description().isEmpty() ? "The core of your power" : skill.description();

			int tipW = Math.max(font.width(title), font.width(desc)) + 24;
			tipW = Math.max(tipW, 220);
			int tipH = 40;
			int tipX = clamp(mx + 12, 0, width - tipW - 4);
			int tipY = clamp(my - tipH - 6, 4, height - tipH - 4);

			g.pose().pushPose();
			g.pose().translate(0, 0, 500);
			g.fill(tipX - 2, tipY - 2, tipX + tipW + 2, tipY + tipH + 2, 0xFFAAAAAA);
			g.fill(tipX, tipY, tipX + tipW, tipY + tipH, 0xF0100010);
			g.drawString(font, title, tipX + 6, tipY + 6, 0xFFFFFFFF, false);
			g.drawString(font, "§7" + desc, tipX + 6, tipY + 22, 0xFFAAAAAA, false);
			g.pose().popPose();
			return;
		}

		Player player = Minecraft.getInstance().player;
		if (player == null) return;

		int level = skill.getLevel(player);
		boolean unlocked = skill.isUnlockedFor(player);
		boolean maxed = level >= skill.maxLevel();

		String status;
		if (!unlocked) {
			status = "§cLOCKED";
			if (skill.requiredSkillId() != null && !skill.requiredSkillId().isEmpty()) {
				Skill req = SkillRegistry.getByStringId(skill.requiredSkillId());
				String reqName = req != null ? req.name() : skill.requiredSkillId();
				status += " §7(Requires: " + reqName + " Lv." + skill.requiredSkillLevel() + ")";
			}
		} else if (maxed) {
			status = "§6✦ MAX LEVEL";
		} else {
			status = "Hold to upgrade §e(Cost: " + skill.upgradeCost() + " SP)";
		}

		String prefix = skill.isPassive() ? "§d[PASSIVE] §r" : "";
		String manaInfo = skill.manaCost() > 0 ? " §9[Mana: " + skill.manaCost() + "]" : "";
		String cdInfo = skill.cooldown() > 0 ? " §b[CD: " + (skill.cooldown() / 20f) + "s]" : "";
		String title = prefix + skill.name() + " §7[Lv." + level + "/" + skill.maxLevel() + "]" + manaInfo + cdInfo;

		int tipW = Math.max(font.width(title), font.width(skill.description())) + 24;
		tipW = Math.max(tipW, 260);
		int tipH = 54;
		int tipX = clamp(mx + 12, 0, width - tipW - 4);
		int tipY = clamp(my - tipH - 6, 4, height - tipH - 4);

		int borderCol = !unlocked ? 0xFF444444 : maxed ? MAXED_BORDER : (skill.color() | 0xFF000000);

		g.pose().pushPose();
		g.pose().translate(0, 0, 500);

		g.fill(tipX - 2, tipY - 2, tipX + tipW + 2, tipY + tipH + 2, borderCol);
		g.fill(tipX, tipY, tipX + tipW, tipY + tipH, 0xF0100010);

		g.drawString(font, title, tipX + 6, tipY + 6, 0xFFFFFFFF, false);
		g.drawString(font, "§7" + skill.description(), tipX + 6, tipY + 22, 0xFFAAAAAA, false);
		g.drawString(font, status, tipX + 6, tipY + 38, maxed ? 0xFFFFD700 : 0xFF888888, false);

		g.pose().popPose();
	}

	private void renderAbilityBindPanelOutside(GuiGraphics g, Layout L, int mx, int my, Player player) {
		int circleSize = clamp(Math.round(36 * L.scale), 20, 50);
		int colGap = clamp(Math.round(12 * L.scale), 6, 18);
		int rowGap = clamp(Math.round(8 * L.scale), 4, 12);

		int stepX = circleSize + colGap;
		int stepY = circleSize + rowGap;

		int panelW = stepX * 2 - colGap;
		int panelH = stepY * 5 - rowGap;

		int margin = clamp(Math.round(12 * L.scale), 8, 16);

		int startX = L.frameX + L.frameW + margin;
		int startY = L.frameY + (L.frameH - panelH) / 2;

		if (startX + panelW > width - 4) {
			startX = L.frameX - panelW - margin;
		}

		startX = clamp(startX, 4, width - panelW - 4);
		startY = clamp(startY, 4, height - panelH - 4);

		int bgPad = 8;
		g.fill(startX - bgPad, startY - bgPad, startX + panelW + bgPad, startY + panelH + bgPad, 0xAA111111);
		g.fill(startX - bgPad - 1, startY - bgPad - 1, startX + panelW + bgPad + 1, startY + panelH + bgPad + 1, 0xFF444444);

		for (int i = 1; i <= BIND_SLOT_COUNT; i++) {
			int index = i - 1;
			int col = index / 5;
			int row = index % 5;

			int cx = startX + col * stepX + circleSize / 2;
			int cy = startY + row * stepY + circleSize / 2;

			renderAbilityBindSlot(g, cx, cy, circleSize, i, mx, my, player);
		}
	}

	private void renderAbilityBindSlot(GuiGraphics g, int cx, int cy, int size, int slot, int mx, int my, Player player) {
		int skillId = getBoundSkill(player, slot);
		int r = size / 2;
		boolean hovered = inCircle(mx, my, cx, cy, r + 2);
		if (hovered) hoveredBindSlot = slot;

		boolean selected = selectedBindSlot == slot;
		boolean filled = skillId != 0;

		if (selected) {
			blitCentered(g, CIRCLE_FILLED, cx, cy, size + 10, 0x55FFD700);
			blitCentered(g, CIRCLE_EMPTY, cx, cy, size + 10, 0xFFFFD700);
			blitCentered(g, CIRCLE_EMPTY, cx, cy, size + 6, 0xFFFFE38A);
		}
		blitCentered(g, CIRCLE_FILLED, cx, cy, size, 0xFF1A1A1F);
		if (hovered && !selected)
			blitCentered(g, CIRCLE_EMPTY, cx, cy, size + 4, 0xFFFFFFFF);
		blitCentered(g, CIRCLE_EMPTY, cx, cy, size, filled ? 0xFFB8B8C8 : 0xFF666666);

		String number = String.valueOf(slot);
		int textColor = selected ? 0xFFFFF2B0 : (filled ? 0xFFFFFFFF : 0xFF9A9A9A);
		g.drawString(font, number, cx - font.width(number) / 2, cy - 4, textColor, false);

		if (filled) {
			int markerSize = Math.max(6, size / 5);
			int markerX = cx + r / 2;
			int markerY = cy - r / 2;
			int markerColor = getBoundSkillColor(skillId);
			blitCentered(g, CIRCLE_FILLED, markerX, markerY, markerSize + 4, 0xFF101014);
			blitCentered(g, CIRCLE_EMPTY, markerX, markerY, markerSize + 4, 0xFFDDDDDD);
			blitCentered(g, CIRCLE_FILLED, markerX, markerY, markerSize, markerColor);
		}
	}

	private void renderBindSlotTooltip(GuiGraphics g, int slot, int mx, int my) {
		Player player = Minecraft.getInstance().player;
		if (player == null) return;

		int skillId = getBoundSkill(player, slot);
		String[] lines = {
				"Bind Slot " + slot,
				"Current: " + SkillRegistry.getNameById(skillId),
				"LMB select slot",
				"RMB skill to bind"
		};
		int w = Arrays.stream(lines).mapToInt(font::width).max().orElse(80) + 16;
		int h = 14 * lines.length;
		int x = clamp(mx + 12, 0, width - w - 4);
		int y = clamp(my + 12, 4, height - h - 4);

		g.fill(x - 1, y - 1, x + w + 1, y + h + 1, 0xFF444444);
		g.fill(x, y, x + w, y + h, 0xF0100010);
		int[] colors = {0xFFFFFFFF, 0xFFCCCCCC, 0xFFAAAAAA, 0xFFAAAAAA};
		for (int i = 0; i < lines.length; i++)
			g.drawString(font, lines[i], x + 6, y + 4 + i * 14, colors[i], false);
	}

	private int getBoundSkill(Player player, int slot) {
		var v = player.getData(SinsModVariables.PLAYER_VARIABLES);
		return switch (slot) {
			case 1 -> (int) v.BoundSkillSlot1;
			case 2 -> (int) v.BoundSkillSlot2;
			case 3 -> (int) v.BoundSkillSlot3;
			case 4 -> (int) v.BoundSkillSlot4;
			case 5 -> (int) v.BoundSkillSlot5;
			case 6 -> (int) v.BoundSkillSlot6;
			case 7 -> (int) v.BoundSkillSlot7;
			case 8 -> (int) v.BoundSkillSlot8;
			case 9 -> (int) v.BoundSkillSlot9;
			case 10 -> (int) v.BoundSkillSlot10;
			default -> 0;
		};
	}

	private int getBoundSkillColor(int skillId) {
		if (skillId == 0) return 0xFF777777;
		Skill s = SkillRegistry.getById(skillId);
		return s != null ? (s.color() | 0xFF000000) : 0xFF777777;
	}

	private void bindHoveredAbilitySkill() {
		if (hoveredAbilitySkill == null) return;
		var conn = Minecraft.getInstance().getConnection();
		if (conn != null)
			conn.send(new ServerboundCustomPayloadPacket(new BindSkillC2SPayload(selectedBindSlot, hoveredAbilitySkill.id())));
	}

	private void renderCursesTab(GuiGraphics g, Layout L, int mx, int my) {
		Player player = Minecraft.getInstance().player;
		if (player == null) return;

		var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
		hoveredCurseId = 0;
		hoveredCurseType = null;

		int iconSize = (int) (CURSE_ICON_SIZE * cursesCamera.zoom);
		int iconSpacing = (int) (CURSE_ICON_SPACING * cursesCamera.zoom);

		int contentStartY = -2 * CURSE_ROW_SPACING;
		int row = 0;

		int[] commandmentSlots = new int[10];
		if (vars.Commandment > 0 && (int) vars.Commandment <= 10)
			commandmentSlots[(int) vars.Commandment - 1] = (int) vars.Commandment;
		renderIconRow(g, mx, my, L, L.centerX,
				cursesToScreenY(contentStartY + row * CURSE_ROW_SPACING, L.centerY),
				commandmentSlots, "commandment", iconSize, iconSpacing);
		row++;

		int[] graceSlots = new int[4];
		if (vars.Grace > 0 && (int) vars.Grace <= 4)
			graceSlots[(int) vars.Grace - 1] = (int) vars.Grace;
		renderIconRow(g, mx, my, L, L.centerX,
				cursesToScreenY(contentStartY + row * CURSE_ROW_SPACING, L.centerY),
				graceSlots, "grace", iconSize, iconSpacing);
		row++;

		int[] curseSlots = new int[8];
		fillSlots(curseSlots, vars.Curse1, vars.Curse2, vars.Curse3, vars.Curse4, vars.Curse5);
		renderIconRow(g, mx, my, L, L.centerX,
				cursesToScreenY(contentStartY + row * CURSE_ROW_SPACING, L.centerY),
				curseSlots, "curse", iconSize, iconSpacing);
		row++;

		int[] blessingSlots = new int[8];
		fillSlots(blessingSlots, vars.Blessing1, vars.Blessing2, vars.Blessing3, vars.Blessing4, vars.Blessing5);
		renderIconRow(g, mx, my, L, L.centerX,
				cursesToScreenY(contentStartY + row * CURSE_ROW_SPACING, L.centerY),
				blessingSlots, "blessing", iconSize, iconSpacing);
		row++;

		int[] neutralSlots = new int[10];
		fillSlots(neutralSlots, vars.Neutral1, vars.Neutral2);
		renderIconRow(g, mx, my, L, L.centerX,
				cursesToScreenY(contentStartY + row * CURSE_ROW_SPACING, L.centerY),
				neutralSlots, "neutral", iconSize, iconSpacing);

		g.drawString(font, "§8Scroll to zoom, drag to move", L.innerX + 10, L.innerY + L.innerH - 14, 0xFF555555, false);
	}

	private int cursesToScreenY(int worldY, int centerY) {
		return (int) Math.round(centerY + (worldY - cursesCamera.camY) * cursesCamera.zoom);
	}

	private void fillSlots(int[] slots, double... values) {
		for (double v : values) {
			int id = (int) v;
			if (id > 0 && id <= slots.length) slots[id - 1] = id;
		}
	}

	private void renderIconRow(GuiGraphics g, int mx, int my, Layout L, int centerX, int y, int[] slots, String type, int iconSize, int iconSpacing) {
		int count = slots.length;
		int totalWidth = count * iconSize + (count - 1) * iconSpacing;
		int startX = centerX - totalWidth / 2 - (int) (cursesCamera.camX * cursesCamera.zoom);
		for (int i = 0; i < count; i++)
			renderCurseIcon(g, startX + i * (iconSize + iconSpacing), y, mx, my, L, slots[i], type, iconSize);
	}

	private void renderCurseIcon(GuiGraphics g, int x, int y, int mx, int my, Layout L, int id, String type, int size) {
		if (x + size < L.innerX || x > L.innerX + L.innerW || y + size < L.innerY || y > L.innerY + L.innerH) return;

		boolean hovered = mx >= x && mx < x + size && my >= y && my < y + size
				&& inRect(mx, my, L.innerX, L.innerY, L.innerW, L.innerH);

		if (id > 0) {
			blitTinted(g, getIconForType(type, id), x, y, size, size, hovered ? 0xFFFFFFFF : 0xFFDDDDDD, CURSE_ICON_TEX_SIZE);
			if (hovered) { hoveredCurseId = id; hoveredCurseType = type; }
		} else {
			blitTinted(g, getEmptyIcon(type), x, y, size, size, hovered ? 0xFFAAAAAA : 0xFF666666, CURSE_ICON_TEX_SIZE);
			if (hovered) { hoveredCurseId = -1; hoveredCurseType = type; }
		}
	}

	private void renderEmptySlotTooltip(GuiGraphics g, String type, int mx, int my) {
		int tipW = font.width("?") + 20, tipH = 24;
		int tipX = clamp(mx + 14, 0, width - tipW - 4);
		int tipY = clamp(my - tipH - 6, 4, height - tipH - 4);
		g.fill(tipX, tipY, tipX + tipW, tipY + tipH, 0xF0100010);
		g.drawCenteredString(font, "?", tipX + tipW / 2, tipY + 8, 0xFF888888);
	}

	private void renderCurseTooltip(GuiGraphics g, int id, String type, int mx, int my) {
		String name = "", desc = "";
		switch (type) {
			case "curse" -> { name = getCurseNameEN(id); desc = getCurseDescEN(id); }
			case "blessing" -> { name = getBlessingNameEN(id); desc = getBlessingDescEN(id); }
			case "neutral" -> { name = getNeutralNameEN(id); desc = getNeutralDescEN(id); }
			case "commandment" -> { name = getCommandmentNameEN(id); desc = "+150% to all stats"; }
			case "grace" -> { name = getGraceNameEN(id); desc = "+200% to all stats"; }
		}
		int tipW = Math.max(font.width(name), font.width(desc)) + 20;
		int tipH = 36;
		int tipX = clamp(mx + 14, 0, width - tipW - 4);
		int tipY = clamp(my - tipH - 6, 4, height - tipH - 4);
		g.fill(tipX, tipY, tipX + tipW, tipY + tipH, 0xF0100010);
		g.drawString(font, name, tipX + 8, tipY + 6, 0xFFFFFFFF, false);
		g.drawString(font, "§7" + desc, tipX + 8, tipY + 20, 0xFFAAAAAA, false);
	}

	private ResourceLocation getIconForType(String type, int id) {
		return switch (type) {
			case "curse" -> getCurseIcon(id);
			case "blessing" -> getBlessingIcon(id);
			case "neutral" -> getNeutralIcon(id);
			case "commandment" -> getCommandmentIcon(id);
			case "grace" -> getGraceIcon(id);
			default -> CIRCLE_FILLED;
		};
	}

	private ResourceLocation getEmptyIcon(String type) {
		return switch (type) {
			case "commandment" -> rl("textures/gui/commandment_empty.png");
			case "grace" -> rl("textures/gui/grace_empty.png");
			case "curse" -> rl("textures/gui/curse_empty.png");
			case "blessing" -> rl("textures/gui/blessing_empty.png");
			case "neutral" -> rl("textures/gui/neutral_empty.png");
			default -> CIRCLE_FILLED;
		};
	}

	private ResourceLocation getCurseIcon(int id) {
		return switch (id) {
			case 1 -> CURSE_WEAKNESS_STRENGTH;
			case 2 -> CURSE_WEAKNESS_SPEED;
			case 3 -> CURSE_WEAKNESS_DEFENSE;
			case 4 -> CURSE_WEAKNESS_MANA;
			case 5 -> CURSE_WEAKNESS_HP;
			case 6 -> CURSE_HUNGRY_GAMBIT;
			case 7 -> CURSE_GIANT_BODY;
			case 8 -> CURSE_FRAGILE_BODY;
			default -> CIRCLE_FILLED;
		};
	}

	private ResourceLocation getBlessingIcon(int id) {
		return switch (id) {
			case 1 -> BLESSING_STRENGTH;
			case 2 -> BLESSING_SPEED;
			case 3 -> BLESSING_DEFENSE;
			case 4 -> BLESSING_MANA;
			case 5 -> BLESSING_HP;
			case 6 -> BLESSING_MANA_FLOW;
			case 7 -> BLESSING_TALENT;
			case 8 -> BLESSING_LUNAR_ZENITH;
			default -> CIRCLE_FILLED;
		};
	}

	private ResourceLocation getNeutralIcon(int id) {
		return switch (id) {
			case 1 -> NEUTRAL_HEAVY_HAND;
			case 2 -> NEUTRAL_LIGHT_HAND;
			default -> rl("textures/gui/neutral_" + id + ".png");
		};
	}

	private ResourceLocation getCommandmentIcon(int id) {
		return switch (id) {
			case 1 -> COMMANDMENT_PIETY;
			case 2 -> COMMANDMENT_LOVE;
			case 3 -> COMMANDMENT_FAITH;
			case 4 -> COMMANDMENT_TRUTH;
			case 5 -> COMMANDMENT_PACIFISM;
			case 6 -> COMMANDMENT_SELFLESSNESS;
			case 7 -> COMMANDMENT_TEMPERANCE;
			case 8 -> COMMANDMENT_CHASTITY;
			case 9 -> COMMANDMENT_PATIENCE;
			case 10 -> COMMANDMENT_REPOSE;
			default -> CIRCLE_FILLED;
		};
	}

	private ResourceLocation getGraceIcon(int id) {
		return switch (id) {
			case 1 -> GRACE_TORNADO;
			case 2 -> GRACE_OCEAN;
			case 3 -> GRACE_FLASH;
			case 4 -> GRACE_SUNSHINE;
			default -> CIRCLE_FILLED;
		};
	}

	private String getCurseNameEN(int id) {
		return switch (id) {
			case 1 -> "Weakness of Strength";
			case 2 -> "Weakness of Agility";
			case 3 -> "Weakness of Fortitude";
			case 4 -> "Weakness of Magic";
			case 5 -> "Weakness of Vitality";
			case 6 -> "Hungry Gambit";
			case 7 -> "Giant's Body";
			case 8 -> "Fragile Body";
			default -> "Unknown Curse";
		};
	}

	private String getCurseDescEN(int id) {
		return switch (id) {
			case 1 -> "-20% Strength";
			case 2 -> "-20% Speed";
			case 3 -> "-20% Defense";
			case 4 -> "-20% Mana";
			case 5 -> "-20% HP";
			case 6 -> "Night: hunger<3 = blindness + bonuses";
			case 7 -> "+70% HP, +30% Str, -40% Speed, larger size";
			case 8 -> "+30% damage, +30% AS, -50% HP";
			default -> "";
		};
	}

	private String getBlessingNameEN(int id) {
		return switch (id) {
			case 1 -> "Innate Strength";
			case 2 -> "Innate Agility";
			case 3 -> "Innate Fortitude";
			case 4 -> "Innate Magic";
			case 5 -> "Innate Vitality";
			case 6 -> "Mana Flow";
			case 7 -> "Talent";
			case 8 -> "Lunar Zenith";
			default -> "Unknown Blessing";
		};
	}

	private String getBlessingDescEN(int id) {
		return switch (id) {
			case 1 -> "+20% Strength";
			case 2 -> "+20% Speed";
			case 3 -> "+20% Defense";
			case 4 -> "+20% Mana";
			case 5 -> "+20% HP";
			case 6 -> "x2 Mana Regeneration";
			case 7 -> "x2 Experience gain";
			case 8 -> "At midnight: +200% all stats (1 min)";
			default -> "";
		};
	}

	private String getNeutralNameEN(int id) {
		return switch (id) {
			case 1 -> "Heavy Hand";
			case 2 -> "Light Hand";
			default -> "Unknown Neutral";
		};
	}

	private String getNeutralDescEN(int id) {
		return switch (id) {
			case 1 -> "+30% Damage, -25% Attack Speed";
			case 2 -> "+25% Attack Speed, -10% Damage";
			default -> "";
		};
	}

	private String getCommandmentNameEN(int id) {
		return switch (id) {
			case 1 -> "Piety";
			case 2 -> "Love";
			case 3 -> "Faith";
			case 4 -> "Truth";
			case 5 -> "Pacifism";
			case 6 -> "Selflessness";
			case 7 -> "Temperance";
			case 8 -> "Chastity";
			case 9 -> "Patience";
			case 10 -> "Repose";
			default -> "Unknown Commandment";
		};
	}

	private String getGraceNameEN(int id) {
		return switch (id) {
			case 1 -> "Tornado";
			case 2 -> "Ocean";
			case 3 -> "Flash";
			case 4 -> "Sunshine";
			default -> "Unknown Grace";
		};
	}

	@Override
	public boolean mouseClicked(double mx, double my, int btn) {
		if (btn == 0) {
			if (inRect((int) mx, (int) my, statsTab.x, statsTab.y, statsTab.size, statsTab.size)) {
				currentTab = Tab.STATISTICS; return true;
			}
			if (inRect((int) mx, (int) my, abilitiesTab.x, abilitiesTab.y, abilitiesTab.size, abilitiesTab.size)) {
				currentTab = Tab.ABILITIES; return true;
			}
			if (inRect((int) mx, (int) my, cursesTab.x, cursesTab.y, cursesTab.size, cursesTab.size)) {
				currentTab = Tab.CURSES; return true;
			}
		}

		Layout L = computeLayout();
		boolean inInner = inRect((int) mx, (int) my, L.innerX, L.innerY, L.innerW, L.innerH);

		switch (currentTab) {
			case STATISTICS -> {
				if (btn == 0) {
					Player player = Minecraft.getInstance().player;
					if (hoveredSkill != null && !hoveredSkill.isCenter && isUnlocked(player, hoveredSkill) && !isMaxed(player, hoveredSkill)) {
						statHold = HoldState.start(hoveredSkill);
						return true;
					}
					if (inInner) { statCamera.startDrag(mx, my); return true; }
				}
				if (btn == 1 && hoveredSkill != null && hoveredSkill.isStyle) {
					Player player = Minecraft.getInstance().player;
					if (player != null && getLevel(player, hoveredSkill) > 0) {
						upgradeStat(hoveredSkill); return true;
					}
				}
			}
			case ABILITIES -> {
				if (btn == 0) {
					if (hoveredBindSlot > 0) { selectedBindSlot = hoveredBindSlot; return true; }
					Player player = Minecraft.getInstance().player;
					if (player != null && hoveredAbilitySkill != null) {
						if (!hoveredAbilitySkill.isCenter()
								&& hoveredAbilitySkill.isUnlockedFor(player)
								&& hoveredAbilitySkill.getLevel(player) < hoveredAbilitySkill.maxLevel()) {
							abilHold = HoldState.start(hoveredAbilitySkill);
						}
						return true;
					}
					if (inInner) { abilCamera.startDrag(mx, my); return true; }
				}
				if (btn == 1 && hoveredAbilitySkill != null) {
					bindHoveredAbilitySkill(); return true;
				}
			}
			case CURSES -> {
				if (btn == 0 && inInner) {
					cursesCamera.startDrag(mx, my); return true;
				}
			}
		}
		return super.mouseClicked(mx, my, btn);
	}

	@Override
	public boolean mouseReleased(double mx, double my, int btn) {
		if (btn != 0) return super.mouseReleased(mx, my, btn);

		switch (currentTab) {
			case STATISTICS -> {
				if (statHold.isComplete()) upgradeStat((StatSkill) statHold.target());
				statHold = HoldState.NONE;
				statCamera.stopDrag();
			}
			case ABILITIES -> {
				if (abilHold.isComplete()) upgradeAbility((Skill) abilHold.target());
				abilHold = HoldState.NONE;
				abilCamera.stopDrag();
			}
			case CURSES -> cursesCamera.stopDrag();
		}
		return true;
	}

	@Override
	public boolean mouseDragged(double mx, double my, int btn, double dx, double dy) {
		if (btn == 0) {
			switch (currentTab) {
				case STATISTICS -> { statCamera.updateDrag(mx, my); return true; }
				case ABILITIES -> { abilCamera.updateDrag(mx, my); return true; }
				case CURSES -> { cursesCamera.updateDrag(mx, my); return true; }
			}
		}
		return super.mouseDragged(mx, my, btn, dx, dy);
	}

	@Override
	public boolean mouseScrolled(double mx, double my, double sx, double sy) {
		Layout L = computeLayout();
		if (!inRect((int) mx, (int) my, L.innerX, L.innerY, L.innerW, L.innerH))
			return super.mouseScrolled(mx, my, sx, sy);

		switch (currentTab) {
			case STATISTICS -> statCamera.scroll(sy, mx, my, L.centerX, L.centerY);
			case ABILITIES -> abilCamera.scroll(sy, mx, my, L.centerX, L.centerY);
			case CURSES -> cursesCamera.scroll(sy, mx, my, L.centerX, L.centerY);
		}
		return true;
	}

	@Override
	public boolean keyPressed(int key, int scan, int mod) {
		if (key == GLFW.GLFW_KEY_ESCAPE || key == GLFW.GLFW_KEY_K || key == GLFW.GLFW_KEY_E) {
			onClose(); return true;
		}
		return super.keyPressed(key, scan, mod);
	}

	@Override public boolean isPauseScreen() { return false; }
	@Override public void renderBackground(GuiGraphics g, int mx, int my, float pt) {}

	private void upgradeStat(StatSkill s) {
		var conn = Minecraft.getInstance().getConnection();
		if (conn != null)
			conn.send(new ServerboundCustomPayloadPacket(new UpgradeSkillC2SPayload(s.id)));
	}

	private void upgradeAbility(Skill s) {
		var conn = Minecraft.getInstance().getConnection();
		if (conn != null)
			conn.send(new ServerboundCustomPayloadPacket(new UpgradeSkillC2SPayload(s.stringId())));
	}

	private void withScissor(Layout L, Runnable body) {
		scissor(L.innerX, L.innerY, L.innerW, L.innerH);
		try { body.run(); }
		finally { RenderSystem.disableScissor(); }
	}

	private void drawConnection(GuiGraphics g, int x1, int y1, int x2, int y2, int col, int thick) {
		drawLineWithTexture(g, x1, y1, x2, y2, col, thick, false);
	}

	private void drawConnectionAnimated(GuiGraphics g, int x1, int y1, int x2, int y2, int col, int thick, float p) {
		int tx = x1 + (int) ((x2 - x1) * p);
		int ty = y1 + (int) ((y2 - y1) * p);
		drawLineWithTexture(g, x1, y1, tx, ty, col, thick, true);
	}

	private void drawLineWithTexture(GuiGraphics g, int x1, int y1, int x2, int y2, int col, int thick, boolean isFill) {
		float a = ((col >>> 24) & 0xFF) / 255f;
		float r = ((col >>> 16) & 0xFF) / 255f;
		float gr = ((col >>> 8) & 0xFF) / 255f;
		float b = (col & 0xFF) / 255f;

		if (x1 == x2) {
			int top = Math.min(y1, y2), bot = Math.max(y1, y2);
			int len = bot - top;
			if (len <= 0) return;
			ResourceLocation tex = isFill ? LINE_FILL_V : LINE_BG_V;
			applyShaderColor(tex, r, gr, b, a);
			g.blit(tex, x1 - thick / 2, top, thick, len, 0f, 0f, LINE_TEX_SIZE, LINE_TEX_SIZE, LINE_TEX_SIZE, LINE_TEX_SIZE);
			RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
			return;
		}

		if (y1 == y2) {
			int left = Math.min(x1, x2), right = Math.max(x1, x2);
			int len = right - left;
			if (len <= 0) return;
			ResourceLocation tex = isFill ? LINE_FILL_H : LINE_BG_H;
			applyShaderColor(tex, r, gr, b, a);
			g.blit(tex, left, y1 - thick / 2, len, thick, 0f, 0f, LINE_TEX_SIZE, LINE_TEX_SIZE, LINE_TEX_SIZE, LINE_TEX_SIZE);
			RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
			return;
		}

		float dx = x2 - x1, dy = y2 - y1;
		float length = (float) Math.sqrt(dx * dx + dy * dy);
		if (length <= 0) return;
		float angle = (float) Math.atan2(dy, dx);
		ResourceLocation tex = isFill ? LINE_FILL_H : LINE_BG_H;

		g.pose().pushPose();
		g.pose().translate(x1, y1, 0);
		g.pose().mulPose(Axis.ZP.rotation(angle));
		g.pose().translate(0, -thick / 2f, 0);
		applyShaderColor(tex, r, gr, b, a);
		g.blit(tex, 0, 0, (int) length, thick, 0f, 0f, LINE_TEX_SIZE, LINE_TEX_SIZE, LINE_TEX_SIZE, LINE_TEX_SIZE);
		RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
		g.pose().popPose();
	}

	private void applyShaderColor(ResourceLocation tex, float r, float g, float b, float a) {
		RenderSystem.setShader(GameRenderer::getPositionTexShader);
		RenderSystem.setShaderTexture(0, tex);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		RenderSystem.setShaderColor(r, g, b, a);
	}

	private void blitFrame(GuiGraphics g, ResourceLocation tex, int x, int y, int w, int h) {
		applyShaderColor(tex, 1f, 1f, 1f, 1f);
		g.blit(tex, x, y, w, h, 0f, 0f, FRAME_TEX_W, FRAME_TEX_H, FRAME_TEX_W, FRAME_TEX_H);
	}

	private void blitCentered(GuiGraphics g, ResourceLocation tex, int cx, int cy, int size, int argb) {
		int half = size / 2;
		float a = ((argb >>> 24) & 0xFF) / 255f;
		float r = ((argb >>> 16) & 0xFF) / 255f;
		float gr = ((argb >>> 8) & 0xFF) / 255f;
		float b = (argb & 0xFF) / 255f;
		applyShaderColor(tex, r, gr, b, a);
		g.blit(tex, cx - half, cy - half, size, size, 0f, 0f, TEX_SIZE, TEX_SIZE, TEX_SIZE, TEX_SIZE);
		RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
	}

	private void blitTinted(GuiGraphics g, ResourceLocation tex, int x, int y, int w, int h, int argb, int texSize) {
		float a = ((argb >>> 24) & 0xFF) / 255f;
		float r = ((argb >>> 16) & 0xFF) / 255f;
		float gr = ((argb >>> 8) & 0xFF) / 255f;
		float b = (argb & 0xFF) / 255f;
		applyShaderColor(tex, r, gr, b, a);
		g.blit(tex, x, y, w, h, 0f, 0f, texSize, texSize, texSize, texSize);
		RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
	}

	private void scissor(int x, int y, int w, int h) {
		double s = Minecraft.getInstance().getWindow().getGuiScale();
		int wh = Minecraft.getInstance().getWindow().getHeight();
		RenderSystem.enableScissor((int) (x * s), (int) (wh - (y + h) * s), (int) (w * s), (int) (h * s));
	}

	private boolean textureExists(ResourceLocation loc) {
		if (texCache.contains(loc)) return true;
		if (texMissing.contains(loc)) return false;
		boolean exists = Minecraft.getInstance().getResourceManager().getResource(loc).isPresent();
		(exists ? texCache : texMissing).add(loc);
		return exists;
	}

	private boolean inCircle(int mx, int my, int cx, int cy, int r) {
		int dx = mx - cx, dy = my - cy;
		return dx * dx + dy * dy <= r * r;
	}

	private boolean inRect(int mx, int my, int x, int y, int w, int h) {
		return mx >= x && mx < x + w && my >= y && my < y + h;
	}

	private boolean isMouseDown() {
		return GLFW.glfwGetMouseButton(Minecraft.getInstance().getWindow().getWindow(), GLFW.GLFW_MOUSE_BUTTON_1) == GLFW.GLFW_PRESS;
	}
}