package net.mcreator.sins.mark;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.frenzy.SinsFrenzySystem;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.network.frenzy.S2COverloadWarningPayload;
import net.mcreator.sins.network.prefrenzy.S2CPreFrenzyPromptPayload;

@EventBusSubscriber(modid = SinsMod.MODID)
public class SinsDemonMarkSystem {

	// ---------- Power ranges ----------
	public static final double S1_MAX = 75.0;
	public static final double S2_MAX = 125.0;
	public static final double S3_MAX = 175.0;
	public static final double S4_MAX = 300.0;

	// ---------- Stage1 awaken via loss of control ----------
	private static final int MED_AWAKEN_1 = 10;
	private static final float AWAKEN1_BASE = 0.010f;
	private static final float AWAKEN1_CAP  = 0.070f;
	private static final int AWAKEN1_CD_TICKS = 90 * 20;

	// ---------- Demonic Energy ----------
	private static final double E_MAX = 1000.0;

	// energy regen per tick
	private static final double E_REGEN_MARK_OFF = 0.25;
	private static final double E_REGEN_MARK_ON  = 0.10;
	private static final double E_REGEN_COMBAT_MULT = 0.50;

	// heal each tick from energy (strong)
	private static final double HP_PER_SEC_PER_STAGE = 3.0;
	private static final double HEAL_WITHIN_BONUS = 1.00;
	private static final double ENERGY_DRAIN_FACTOR = 3.5;
	private static final double ENERGY_DRAIN_STAGE_SCALE = 0.35;

	// ---------- Mark pressure ----------
	private static final int PRESSURE_PERIOD = 40; // 2 sec
	private static final double PRESSURE_STEP = 1.0;
	private static final double PRESSURE_COMBAT_BONUS = 1.0;

	private static final String K_COMBAT = "sins_mark_combat";
	private static final String K_PRESSURE_CD = "sins_mark_pressure_cd";

	// ---------- Frenzy Build (0..1000 => 0..100%) ----------
	private static final String K_BUILD = "sins_frenzy_build";
	private static final String K_BUILD_LAST_SEND = "sins_frenzy_build_last_send";

	// mastery (seconds in form)
	private static final String K_M1 = "sins_form1_mastery";
	private static final String K_M2 = "sins_form2_mastery";
	private static final String K_M3 = "sins_form3_mastery";
	private static final String K_M4 = "sins_form4_mastery";
	private static final String K_MASTERY_CD = "sins_mastery_cd";
	private static final int MASTERY_CAP = 600;
	private static final double SAFE_MASTERY_BONUS = 10.0;

	// ---------- PreFrenzy state ----------
	private static final String K_PRE_ACTIVE = "sins_prefrenzy_active";
	private static final String K_PRE_NONCE = "sins_prefrenzy_nonce";
	private static final String K_PRE_VISIBLE = "sins_prefrenzy_visible";
	private static final String K_PRE_EXPECTED = "sins_prefrenzy_expected";
	private static final String K_PRE_TIME_LEFT = "sins_prefrenzy_time_left";
	private static final String K_PRE_TIME_TOTAL = "sins_prefrenzy_time_total";
	private static final String K_PRE_FAIL_CD = "sins_prefrenzy_fail_cd";

	private static final int PRE_START_RAW = 800; // 80%
	private static final int PRE_END_RAW   = 400; // 40%
	private static final int PRE_DELTA_RAW = 50;  // 5%
	private static final int PRE_FAIL_COOLDOWN = 10; // 0.5 sec

	@SubscribeEvent
	public static void onIncomingDamage(LivingIncomingDamageEvent event) {
		if (!(event.getEntity() instanceof ServerPlayer sp)) return;
		SinsModVariables.PlayerVariables v = sp.getData(SinsModVariables.PLAYER_VARIABLES);
		if ((int) v.Demon != 1) return;

		sp.getPersistentData().putInt(K_COMBAT, 100);

		boolean frenzy = sp.getPersistentData().getBoolean("sins_frenzy");

		// Awaken stage1 via loss of control
		if (!frenzy && (int) v.DmStage <= 0 && v.Meditation >= MED_AWAKEN_1) {
			float dmg = event.getAmount();
			float maxHp = sp.getMaxHealth();
			float after = sp.getHealth() - dmg;

			float chance = AWAKEN1_BASE;
			if (maxHp > 0 && dmg >= maxHp * 0.10f) chance += 0.015f;
			if (maxHp > 0 && after / maxHp < 0.50f) chance += 0.010f;
			if (maxHp > 0 && after / maxHp < 0.25f) chance += 0.020f;
			chance = Math.min(AWAKEN1_CAP, chance);

			if (sp.getRandom().nextFloat() < chance) {
				v.DmStage = 1;

				v.DmCd = Math.max(v.DmCd, (long) AWAKEN1_CD_TICKS);
				v.DemonMark = 0;
				v.DemonMarkPickPower = 0;

				// override broken CD for this case
				sp.getPersistentData().putInt(SinsFrenzySystem.K_CD_OVERRIDE, AWAKEN1_CD_TICKS);

				setBuildRaw(sp, 0);
				sendBuildWarning(sp, 0);
				stopPreFrenzy(sp);

				v.markSyncDirty();

				sp.displayClientMessage(net.minecraft.network.chat.Component.literal(
						"Demon Mark awakened (Stage 1). You lost control..."), false);

				SinsFrenzySystem.forceStartFrenzy(sp);
			}
			return;
		}

		// Damage during PreFrenzy increases build
		if (!frenzy && sp.getPersistentData().getBoolean(K_PRE_ACTIVE)) {
			float dmg = event.getAmount();
			float maxHp = sp.getMaxHealth();
			int add = 20; // +2%
			if (maxHp > 0) add += (int) Mth.clamp((dmg / maxHp) * 120.0f, 0.0f, 180.0f); // up to +18%
			addBuildRaw(sp, add);
		}
	}

	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		if (!(event.getEntity() instanceof ServerPlayer sp)) return;

		SinsModVariables.PlayerVariables v = sp.getData(SinsModVariables.PLAYER_VARIABLES);
		if ((int) v.Demon != 1) {
			setBuildRaw(sp, 0);
			sendBuildWarning(sp, 0);
			stopPreFrenzy(sp);
			return;
		}

		boolean frenzy = sp.getPersistentData().getBoolean("sins_frenzy");

		// combat timer down
		int combat = sp.getPersistentData().getInt(K_COMBAT);
		if (combat > 0) sp.getPersistentData().putInt(K_COMBAT, combat - 1);

		// if not awakened -> force off + decay build + energy regen
		if ((int) v.DmStage <= 0) {
			if (v.DemonMark != 0 || v.DemonMarkPickPower != 0) {
				v.DemonMark = 0;
				v.DemonMarkPickPower = 0;
				v.markSyncDirty();
			}
			stopPreFrenzy(sp);
			buildDecayTick(sp, v);
			regenEnergyTick(sp, v);
			return;
		}

		// cooldown -> force off
		if (v.DmCd > 0) {
			if (v.DemonMark != 0 || v.DemonMarkPickPower != 0) {
				v.DemonMark = 0;
				v.DemonMarkPickPower = 0;
				v.markSyncDirty();
			}
			stopPreFrenzy(sp);
			buildDecayTick(sp, v);
			regenEnergyTick(sp, v);
			return;
		}

		// clamp target
		v.DemonMarkPickPower = clamp(v.DemonMarkPickPower, 0.0, 300.0);

		// pressure + approach always
		autoPressureTick(sp, v);
		approachPowerTick(v);

		// energy regen always
		regenEnergyTick(sp, v);

		// heal from energy (works even during Frenzy)
		healTickFromEnergy(sp, v);

		// Stage4 full control: no build, no prefrenzy, no frenzy from build
		if ((int) v.DmStage >= 4) {
			setBuildRaw(sp, 0);
			sendBuildWarning(sp, 0);
			stopPreFrenzy(sp);
			return;
		}

		// while in Frenzy: build/pre off
		if (frenzy) {
			setBuildRaw(sp, 0);
			sendBuildWarning(sp, 0);
			stopPreFrenzy(sp);
			return;
		}

		// mastery tick (only outside frenzy)
		masteryTick(sp, v);

		// build tick (only outside frenzy)
		buildTick(sp, v);

		// prefrenzy logic
		preFrenzyTick(sp, v);

		v.markSyncDirty();
	}

	// ===================== PreFrenzy =====================

	private static void preFrenzyTick(ServerPlayer sp, SinsModVariables.PlayerVariables v) {
		int buildRaw = getBuildRaw(sp);

		boolean active = sp.getPersistentData().getBoolean(K_PRE_ACTIVE);

		// Enter prefrenzy at >=80%
		if (!active && buildRaw >= PRE_START_RAW) {
			sp.getPersistentData().putBoolean(K_PRE_ACTIVE, true);
			sp.getPersistentData().putInt(K_PRE_FAIL_CD, 0);
			startNewPrePrompt(sp, v);
			return;
		}

		// If not active -> nothing
		if (!sp.getPersistentData().getBoolean(K_PRE_ACTIVE)) return;

		// Exit prefrenzy if cooled down to <=40%
		if (buildRaw <= PRE_END_RAW) {
			stopPreFrenzy(sp);
			return;
		}

		// If build reached 100% -> real Frenzy
		if (buildRaw >= 1000) {
			stopPreFrenzy(sp);
			SinsFrenzySystem.forceStartFrenzy(sp);
			return;
		}

		// fail cooldown handling
		int failCd = sp.getPersistentData().getInt(K_PRE_FAIL_CD);
		if (failCd > 0) {
			sp.getPersistentData().putInt(K_PRE_FAIL_CD, failCd - 1);
			if (failCd - 1 == 0) {
				// show new prompt after cooldown
				startNewPrePrompt(sp, v);
			}
			return;
		}

		boolean visible = sp.getPersistentData().getBoolean(K_PRE_VISIBLE);
		if (!visible) {
			startNewPrePrompt(sp, v);
			return;
		}

		int left = sp.getPersistentData().getInt(K_PRE_TIME_LEFT) - 1;
		sp.getPersistentData().putInt(K_PRE_TIME_LEFT, left);

		if (left <= 0) {
			// timeout => +5%
			addBuildRaw(sp, PRE_DELTA_RAW);
			preFail(sp);
		} else {
			// sync prompt each second? not needed; client has local timer.
		}
	}

	public static void handlePreFrenzyKey(ServerPlayer sp, byte keyIndex) {
		if (sp == null) return;
		if (sp.getPersistentData().getBoolean("sins_frenzy")) return;
		if (!sp.getPersistentData().getBoolean(K_PRE_ACTIVE)) return;

		int failCd = sp.getPersistentData().getInt(K_PRE_FAIL_CD);
		if (failCd > 0) return;

		if (!sp.getPersistentData().getBoolean(K_PRE_VISIBLE)) return;
		if (sp.getPersistentData().getInt(K_PRE_TIME_LEFT) <= 0) return;

		byte expected = sp.getPersistentData().getByte(K_PRE_EXPECTED);
		if (keyIndex == expected) {
			// success => -5%
			addBuildRaw(sp, -PRE_DELTA_RAW);

			// if cooled enough => stop
			if (getBuildRaw(sp) <= PRE_END_RAW) {
				stopPreFrenzy(sp);
				return;
			}

			// next prompt immediately
			startNewPrePrompt(sp, sp.getData(SinsModVariables.PLAYER_VARIABLES));
		} else {
			// fail => +5%
			addBuildRaw(sp, PRE_DELTA_RAW);
			preFail(sp);
		}
	}

	private static void preFail(ServerPlayer sp) {
		sp.getPersistentData().putBoolean(K_PRE_VISIBLE, false);
		sp.getPersistentData().putInt(K_PRE_TIME_LEFT, 0);
		sp.getPersistentData().putInt(K_PRE_TIME_TOTAL, 0);
		sp.getPersistentData().putInt(K_PRE_FAIL_CD, PRE_FAIL_COOLDOWN);

		// send hide
		PacketDistributor.sendToPlayer(sp, new S2CPreFrenzyPromptPayload(
				sp.getPersistentData().getInt(K_PRE_NONCE),
				(byte) 0,
				false,
				getBuildRaw(sp),
				0,
				0
		));
	}

	private static void stopPreFrenzy(ServerPlayer sp) {
		if (!sp.getPersistentData().getBoolean(K_PRE_ACTIVE) && !sp.getPersistentData().getBoolean(K_PRE_VISIBLE)) return;

		sp.getPersistentData().putBoolean(K_PRE_ACTIVE, false);
		sp.getPersistentData().putBoolean(K_PRE_VISIBLE, false);
		sp.getPersistentData().putInt(K_PRE_FAIL_CD, 0);
		sp.getPersistentData().putInt(K_PRE_TIME_LEFT, 0);
		sp.getPersistentData().putInt(K_PRE_TIME_TOTAL, 0);

		PacketDistributor.sendToPlayer(sp, new S2CPreFrenzyPromptPayload(
				sp.getPersistentData().getInt(K_PRE_NONCE),
				(byte) 0,
				false,
				getBuildRaw(sp),
				0,
				0
		));
	}

	private static void startNewPrePrompt(ServerPlayer sp, SinsModVariables.PlayerVariables v) {
		RandomSource rng = sp.getRandom();
		byte expected = (byte) rng.nextInt(4); // 0=W 1=A 2=S 3=D

		int total = calcPreQteTimeTicks(v.DemonMark);

		int nonce = sp.getPersistentData().getInt(K_PRE_NONCE) + 1;
		sp.getPersistentData().putInt(K_PRE_NONCE, nonce);

		sp.getPersistentData().putByte(K_PRE_EXPECTED, expected);
		sp.getPersistentData().putBoolean(K_PRE_VISIBLE, true);
		sp.getPersistentData().putInt(K_PRE_TIME_TOTAL, total);
		sp.getPersistentData().putInt(K_PRE_TIME_LEFT, total);

		PacketDistributor.sendToPlayer(sp, new S2CPreFrenzyPromptPayload(
				nonce,
				expected,
				true,
				getBuildRaw(sp),
				total,
				total
		));
	}

	private static int calcPreQteTimeTicks(double P) {
		// PreFrenzy окно чуть мягче, чем в Frenzy
		int form;
		if (P < S2_MAX) form = 2;
		else if (P < S3_MAX) form = 3;
		else form = 4;

		float t;
		if (form == 2) t = 1.05f;
		else if (form == 3) t = 0.95f;
		else t = 0.85f;

		return Math.max(6, Math.round(t * 20.0f));
	}

	// ===================== Energy =====================

	private static void regenEnergyTick(ServerPlayer sp, SinsModVariables.PlayerVariables v) {
		double e = v.DemonEnergy;
		if (e < 0) e = 0;
		if (e > E_MAX) e = E_MAX;

		boolean markActive = (v.DemonMark > 0 || v.DemonMarkPickPower > 0);
		boolean inCombat = sp.getPersistentData().getInt(K_COMBAT) > 0;

		double rate = markActive ? E_REGEN_MARK_ON : E_REGEN_MARK_OFF;
		if (inCombat) rate *= E_REGEN_COMBAT_MULT;

		v.DemonEnergy = Math.min(E_MAX, e + rate);
	}

	private static void healTickFromEnergy(ServerPlayer sp, SinsModVariables.PlayerVariables v) {
		if (v.DemonMark <= 0) return;
		if (sp.getHealth() >= sp.getMaxHealth()) return;
		if (v.DemonEnergy <= 0.0) return;

		int stage = formOfP(v.DemonMark);
		if (stage <= 0) return;

		double within = withinForm(v.DemonMark);

		double hpPerSec = stage * HP_PER_SEC_PER_STAGE * (1.0 + HEAL_WITHIN_BONUS * within);
		double heal = hpPerSec / 20.0;

		double missing = sp.getMaxHealth() - sp.getHealth();
		if (missing <= 0) return;
		if (heal > missing) heal = missing;

		double maxHp = sp.getMaxHealth();
		double frac = (maxHp <= 0) ? 0 : (heal / maxHp);

		double stageMul = 1.0 + ENERGY_DRAIN_STAGE_SCALE * (stage - 1);
		double cost = frac * E_MAX * ENERGY_DRAIN_FACTOR * stageMul;

		if (cost <= 0) return;
		if (v.DemonEnergy < cost) {
			double k = v.DemonEnergy / cost;
			heal *= k;
			cost = v.DemonEnergy;
		}

		if (heal > 0) sp.heal((float) heal);
		v.DemonEnergy = Math.max(0.0, v.DemonEnergy - cost);

		// healing increases build only outside frenzy and only if stage<4
		if (!sp.getPersistentData().getBoolean("sins_frenzy")) {
			double add = frac * 18.0;
			addBuildPercent(sp, (float) add);
		}
	}

	// ===================== Pressure / Approach =====================

	private static void autoPressureTick(ServerPlayer sp, SinsModVariables.PlayerVariables v) {
		if (v.DemonMarkPickPower <= 0) return;

		int cd = sp.getPersistentData().getInt(K_PRESSURE_CD);
		if (cd > 0) {
			sp.getPersistentData().putInt(K_PRESSURE_CD, cd - 1);
			return;
		}
		sp.getPersistentData().putInt(K_PRESSURE_CD, PRESSURE_PERIOD);

		boolean inCombat = sp.getPersistentData().getInt(K_COMBAT) > 0;

		double stageFactor = switch ((int) v.DmStage) {
			case 1 -> 1.00;
			case 2 -> 0.85;
			case 3 -> 0.65;
			default -> 0.45;
		};

		double step = PRESSURE_STEP * stageFactor;
		if (inCombat) step += PRESSURE_COMBAT_BONUS * stageFactor;

		v.DemonMarkPickPower = Math.min(300.0, v.DemonMarkPickPower + step);
	}

	private static void approachPowerTick(SinsModVariables.PlayerVariables v) {
		double cur = v.DemonMark;
		double target = v.DemonMarkPickPower;

		double up = 1.4;
		double down = 0.8;

		if (cur < target) v.DemonMark = approach(cur, target, up);
		else if (cur > target) v.DemonMark = approach(cur, target, down);
	}

	// ===================== Mastery / Build =====================

	private static void masteryTick(ServerPlayer sp, SinsModVariables.PlayerVariables v) {
		if (v.DemonMark <= 0) return;

		int cd = sp.getPersistentData().getInt(K_MASTERY_CD);
		if (cd > 0) {
			sp.getPersistentData().putInt(K_MASTERY_CD, cd - 1);
			return;
		}
		sp.getPersistentData().putInt(K_MASTERY_CD, 20);

		int f = formOfP(v.DemonMark);
		if (f <= 0) return;

		String key = switch (f) {
			case 1 -> K_M1;
			case 2 -> K_M2;
			case 3 -> K_M3;
			default -> K_M4;
		};

		int cur = sp.getPersistentData().getInt(key);
		if (cur < MASTERY_CAP) sp.getPersistentData().putInt(key, cur + 1);
	}

	private static int getMastery(ServerPlayer sp, int form) {
		String key = switch (form) {
			case 1 -> K_M1;
			case 2 -> K_M2;
			case 3 -> K_M3;
			default -> K_M4;
		};
		return sp.getPersistentData().getInt(key);
	}

	private static void buildTick(ServerPlayer sp, SinsModVariables.PlayerVariables v) {
		boolean markActive = (v.DemonMark > 0 || v.DemonMarkPickPower > 0);
		if (!markActive) {
			buildDecayTick(sp, v);
			return;
		}

		double P = Math.max(v.DemonMark, 0.0);
		double pk = Mth.clamp(P / 300.0, 0.0, 1.0);

		boolean inCombat = sp.getPersistentData().getInt(K_COMBAT) > 0;

		int awakened = Math.max(1, (int) v.DmStage);
		int form = formOfP(P);
		int mastery = getMastery(sp, Math.max(1, form));
		double masteryK = Mth.clamp(mastery / (double) MASTERY_CAP, 0.0, 1.0);

		double safeBase = switch (awakened) {
			case 1 -> 100.0;
			case 2 -> 150.0;
			default -> 200.0;
		};

		double safeMed = v.Meditation * 0.05;
		double safeM = masteryK * SAFE_MASTERY_BONUS;
		double safeP = safeBase + safeMed + safeM;

		double over = Math.max(0.0, P - safeP);

		double addPerSec = 0.35 + 1.15 * Math.pow(pk, 1.3);
		if (inCombat) addPerSec += 0.70;

		double overTerm = Math.pow(over / 30.0, 2.0) * 1.20;
		addPerSec += overTerm;

		double calm = Mth.clamp(v.Meditation / 500.0, 0.0, 0.30);
		addPerSec *= (1.0 - calm);
		addPerSec *= (1.0 - masteryK * 0.15);

		addBuildPercent(sp, (float) (addPerSec / 20.0));
	}

	private static void buildDecayTick(ServerPlayer sp, SinsModVariables.PlayerVariables v) {
		float b = getBuildPercent(sp);
		if (b <= 0.0f) {
			setBuildRaw(sp, 0);
			sendBuildWarning(sp, 0);
			return;
		}

		double decPerSec = 1.0 + Mth.clamp(v.Meditation * 0.01, 0.0, 3.0);
		float nb = (float) Math.max(0.0, b - decPerSec / 20.0);

		setBuildPercent(sp, nb);
	}

	private static void addBuildPercent(ServerPlayer sp, float add) {
		int raw = getBuildRaw(sp);
		int addRaw = (int) Math.round(add * 10.0f);
		addBuildRaw(sp, addRaw);
	}

	private static void addBuildRaw(ServerPlayer sp, int addRaw) {
		int raw = getBuildRaw(sp);
		raw = Mth.clamp(raw + addRaw, 0, 1000);
		setBuildRaw(sp, raw);
		sendBuildWarning(sp, raw);

		// if reached 100% and not in prefrenzy cancel -> start frenzy
		if (raw >= 1000 && !sp.getPersistentData().getBoolean("sins_frenzy")) {
			stopPreFrenzy(sp);
			SinsFrenzySystem.forceStartFrenzy(sp);
		}
	}

	private static int getBuildRaw(ServerPlayer sp) {
		return sp.getPersistentData().getInt(K_BUILD);
	}

	private static float getBuildPercent(ServerPlayer sp) {
		return Mth.clamp(getBuildRaw(sp) / 10.0f, 0.0f, 100.0f);
	}

	private static void setBuildPercent(ServerPlayer sp, float percent) {
		int raw = (int) (Mth.clamp(percent, 0.0f, 100.0f) * 10.0f);
		setBuildRaw(sp, raw);
		sendBuildWarning(sp, raw);
	}

	private static void setBuildRaw(ServerPlayer sp, int raw0to1000) {
		sp.getPersistentData().putInt(K_BUILD, Mth.clamp(raw0to1000, 0, 1000));
	}

	private static void sendBuildWarning(ServerPlayer sp, int raw0to1000) {
		int last = sp.getPersistentData().getInt(K_BUILD_LAST_SEND);
		if (raw0to1000 == last) return;
		if (last != 0 && Math.abs(raw0to1000 - last) < 10) return;

		sp.getPersistentData().putInt(K_BUILD_LAST_SEND, raw0to1000);

		float intensity = Mth.clamp(raw0to1000 / 1000.0f, 0.0f, 1.0f);
		boolean active = raw0to1000 > 0;

		PacketDistributor.sendToPlayer(sp, new S2COverloadWarningPayload(active, intensity, 0, 0, 0, 0));
	}

	// ===================== Helpers =====================

	private static int formOfP(double P) {
		if (P <= 0) return 0;
		if (P < S1_MAX) return 1;
		if (P < S2_MAX) return 2;
		if (P < S3_MAX) return 3;
		return 4;
	}

	private static double withinForm(double P) {
		int f = formOfP(P);
		if (f <= 0) return 0;

		double min = (f == 1) ? 0.0 : (f == 2) ? S1_MAX : (f == 3) ? S2_MAX : S3_MAX;
		double max = (f == 1) ? S1_MAX : (f == 2) ? S2_MAX : (f == 3) ? S3_MAX : S4_MAX;
		if (max <= min) return 0;
		return Mth.clamp((P - min) / (max - min), 0.0, 1.0);
	}

	private static double approach(double cur, double target, double maxDelta) {
		double d = target - cur;
		if (Math.abs(d) <= maxDelta) return target;
		return cur + Math.signum(d) * maxDelta;
	}

	private static double clamp(double v, double a, double b) {
		return Math.max(a, Math.min(b, v));
	}
}