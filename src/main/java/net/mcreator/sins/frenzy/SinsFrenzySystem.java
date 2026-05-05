package net.mcreator.sins.frenzy;

import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.network.frenzy.S2CFrenzyEndPayload;
import net.mcreator.sins.network.frenzy.S2CQtePromptPayload;
import net.mcreator.sins.network.lockon.S2CLockOnTargetPayload;

import java.util.Comparator;
import java.util.List;

@EventBusSubscriber(modid = SinsMod.MODID)
public class SinsFrenzySystem {

	public static final String K_CD_OVERRIDE = "sins_frenzy_cd_override";

	private static final ResourceLocation MOD_FRENZY_DMG = ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "frenzy_dmg_x5");
	private static final ResourceLocation MOD_FRENZY_ASP = ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "frenzy_atkspd_x5");
	private static final ResourceLocation MOD_FRENZY_MSP = ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "frenzy_movespd_x5");
	private static final ResourceLocation MOD_FRENZY_KBR = ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "frenzy_knockback_resist");

	private static final float INCOMING_DAMAGE_MULT = 0.20f;

	private static final int FAIL_COOLDOWN_TICKS = 10;
	private static final int NO_DAMAGE_TIMEOUT_TICKS = 2 * 60 * 20;

	private static final double FRENZY_TARGET_RANGE = 48.0;

	private static final String K_FRENZY = "sins_frenzy";
	private static final String K_RAGE = "sins_rage";
	private static final String K_STREAK = "sins_streak";
	private static final String K_EXPECTED = "sins_expected";
	private static final String K_TIME_LEFT = "sins_time_left";
	private static final String K_TIME_TOTAL = "sins_time_total";
	private static final String K_FAIL_CD = "sins_fail_cd";
	private static final String K_NO_DMG = "sins_no_dmg";
	private static final String K_NO_TARGET = "sins_no_target";
	private static final String K_PROMPT_NONCE = "sins_prompt_nonce";
	private static final String K_QTE_VISIBLE = "sins_qte_visible";
	private static final String K_DMG_LOG = "sins_dmg_log";

	private static final String K_LOCK_LAST = "sins_lock_last_target";

	@SubscribeEvent
	public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
		if (!(event.getEntity() instanceof ServerPlayer sp)) return;
		if (isFrenzy(sp)) syncFrenzyStateToClient(sp);
	}

	@SubscribeEvent
	public static void onDimChange(PlayerEvent.PlayerChangedDimensionEvent event) {
		if (!(event.getEntity() instanceof ServerPlayer sp)) return;
		if (isFrenzy(sp)) syncFrenzyStateToClient(sp);
	}

	private static void syncFrenzyStateToClient(ServerPlayer sp) {
		int nonce = getInt(sp, K_PROMPT_NONCE);
		byte expected = sp.getPersistentData().getByte(K_EXPECTED);
		boolean visible = getBool(sp, K_QTE_VISIBLE);
		int rage = getInt(sp, K_RAGE);
		int streak = getInt(sp, K_STREAK);
		int total = getInt(sp, K_TIME_TOTAL);
		int left = getInt(sp, K_TIME_LEFT);

		PacketDistributor.sendToPlayer(sp, new S2CQtePromptPayload(nonce, expected, visible, rage, streak, total, left));
	}

	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		if (!(event.getEntity() instanceof ServerPlayer sp)) return;

		final SinsModVariables.PlayerVariables vars = sp.getData(SinsModVariables.PLAYER_VARIABLES);

		if (vars.DmCd > 0) {
			vars.DmCd = Math.max(0, vars.DmCd - 1);
			vars.markSyncDirty();
		}

		if (!isFrenzy(sp)) {
			applyFrenzyBuffs(sp, false);
			sendLockTarget(sp, -1);
			return;
		}

		applyFrenzyBuffs(sp, true);

		LivingEntity target = findNearestTarget(sp, FRENZY_TARGET_RANGE);
		if (target == null) setInt(sp, K_NO_TARGET, getInt(sp, K_NO_TARGET) + 1);
		else setInt(sp, K_NO_TARGET, 0);

		sendLockTarget(sp, target == null ? -1 : target.getId());

		frenzyTick(sp, target);

		SinsFrenzyBrain.tick(sp, target);
		SinsFrenzyAbilities.tick(sp, target);
	}

	@SubscribeEvent
	public static void onIncomingDamage(LivingIncomingDamageEvent event) {
		if (!(event.getEntity() instanceof ServerPlayer sp)) return;
		if (!isFrenzy(sp)) return;

		setInt(sp, K_NO_DMG, 0);

		float scaled = event.getAmount() * INCOMING_DAMAGE_MULT;
		event.setAmount(scaled);

		if (scaled >= sp.getHealth() + sp.getAbsorptionAmount()) {
			SinsMod.queueServerWork(1, () -> {
				if (sp.isAlive() && isFrenzy(sp)) endBroken(sp);
			});
		}
	}

	@SubscribeEvent
	public static void onDeath(LivingDeathEvent event) {
		if (!(event.getEntity() instanceof ServerPlayer sp)) return;
		if (!isFrenzy(sp)) return;
		endBroken(sp);
	}

	public static void forceStartFrenzy(ServerPlayer sp) { startFrenzy(sp); }
	public static void forceEndRecovered(ServerPlayer sp) { endRecovered(sp); }
	public static void forceEndBroken(ServerPlayer sp) { endBroken(sp); }

	private static void startFrenzy(ServerPlayer sp) {
		setBool(sp, K_FRENZY, true);

		// Полный сброс состояния QTE
		setInt(sp, K_RAGE, 100);
		setInt(sp, K_STREAK, 0);
		setInt(sp, K_FAIL_CD, 0);
		setInt(sp, K_NO_DMG, 0);
		setInt(sp, K_NO_TARGET, 0);
		setBool(sp, K_QTE_VISIBLE, false); // сначала false, потом nextPrompt включает
		sp.getPersistentData().putByte(K_EXPECTED, (byte) 0);
		setInt(sp, K_TIME_LEFT, 0);
		setInt(sp, K_TIME_TOTAL, 0);

		SinsFrenzyAbilities.reset(sp);

		sp.getPersistentData().put(K_DMG_LOG, new ListTag());

		nextPrompt(sp);
	}

	private static void endRecovered(ServerPlayer sp) {
		final SinsModVariables.PlayerVariables vars = sp.getData(SinsModVariables.PLAYER_VARIABLES);

		vars.DemonMark = 0;
		vars.DemonMarkPickPower = 0;
		vars.markSyncDirty();

		sp.getPersistentData().putInt(K_CD_OVERRIDE, 0);

		setBool(sp, K_FRENZY, false);
		setBool(sp, K_QTE_VISIBLE, false);

		// reset client-facing qte data
		setInt(sp, K_RAGE, 0);
		setInt(sp, K_STREAK, 0);
		setInt(sp, K_FAIL_CD, 0);
		setInt(sp, K_TIME_LEFT, 0);
		setInt(sp, K_TIME_TOTAL, 0);

		SinsFrenzyAbilities.reset(sp);

		applyFrenzyBuffs(sp, false);
		sendLockTarget(sp, -1);

		PacketDistributor.sendToPlayer(sp, new S2CFrenzyEndPayload(false, 0));
	}

	private static void endBroken(ServerPlayer sp) {
		final SinsModVariables.PlayerVariables vars = sp.getData(SinsModVariables.PLAYER_VARIABLES);

		vars.DemonMark = 0;
		vars.DemonMarkPickPower = 0;

		int override = sp.getPersistentData().getInt(K_CD_OVERRIDE);
		if (override > 0) {
			vars.DmCd = Math.max(vars.DmCd, (long) override);
			sp.getPersistentData().putInt(K_CD_OVERRIDE, 0);
		} else {
			vars.DmCd = 15 * 60 * 20;
		}

		vars.markSyncDirty();

		setBool(sp, K_FRENZY, false);
		setBool(sp, K_QTE_VISIBLE, false);

		// reset client-facing qte data
		setInt(sp, K_RAGE, 0);
		setInt(sp, K_STREAK, 0);
		setInt(sp, K_FAIL_CD, 0);
		setInt(sp, K_TIME_LEFT, 0);
		setInt(sp, K_TIME_TOTAL, 0);

		SinsFrenzyAbilities.reset(sp);

		applyFrenzyBuffs(sp, false);
		sendLockTarget(sp, -1);

		PacketDistributor.sendToPlayer(sp, new S2CFrenzyEndPayload(true, (int) vars.DmCd));
	}

	private static void frenzyTick(ServerPlayer sp, LivingEntity target) {
		int noDmg = getInt(sp, K_NO_DMG) + 1;
		setInt(sp, K_NO_DMG, noDmg);

		if (noDmg >= NO_DAMAGE_TIMEOUT_TICKS) {
			int noTarget = getInt(sp, K_NO_TARGET);
			if (target == null && noTarget >= NO_DAMAGE_TIMEOUT_TICKS) {
				endRecovered(sp);
				return;
			}
		}

		int rage = getInt(sp, K_RAGE);
		if (rage <= 0) {
			endRecovered(sp);
			return;
		}

		int failCd = getInt(sp, K_FAIL_CD);
		if (failCd > 0) {
			setInt(sp, K_FAIL_CD, failCd - 1);
			if (failCd - 1 == 0) {
				nextPrompt(sp);
			}
			return;
		}

		int left = getInt(sp, K_TIME_LEFT) - 1;
		setInt(sp, K_TIME_LEFT, left);
		if (left <= 0) qteFail(sp);
	}

	public static void handleQteKey(ServerPlayer sp, byte keyIndex) {
		if (!isFrenzy(sp)) return;
		if (getInt(sp, K_FAIL_CD) > 0) return;
		if (!getBool(sp, K_QTE_VISIBLE)) return;
		if (getInt(sp, K_TIME_LEFT) <= 0) return;

		byte expected = sp.getPersistentData().getByte(K_EXPECTED);
		if (keyIndex == expected) {
			int rage = Math.max(0, getInt(sp, K_RAGE) - 5);
			setInt(sp, K_RAGE, rage);

			int streak = getInt(sp, K_STREAK) + 1;
			if (streak >= 5) streak = 0;
			setInt(sp, K_STREAK, streak);

			if (rage <= 0) {
				endRecovered(sp);
				return;
			}
			nextPrompt(sp);
		} else {
			qteFail(sp);
		}
	}

	private static void qteFail(ServerPlayer sp) {
		int rage = Math.min(100, getInt(sp, K_RAGE) + 10);
		setInt(sp, K_RAGE, rage);
		setInt(sp, K_STREAK, 0);

		setBool(sp, K_QTE_VISIBLE, false);
		setInt(sp, K_TIME_LEFT, 0);
		setInt(sp, K_TIME_TOTAL, 0);

		setInt(sp, K_FAIL_CD, FAIL_COOLDOWN_TICKS);

		PacketDistributor.sendToPlayer(sp, new S2CQtePromptPayload(
				getInt(sp, K_PROMPT_NONCE), (byte) 0, false, getInt(sp, K_RAGE), getInt(sp, K_STREAK), 0, 0
		));
	}

	private static void nextPrompt(ServerPlayer sp) {
		RandomSource rng = sp.getRandom();
		byte expected = (byte) rng.nextInt(4);
		sp.getPersistentData().putByte(K_EXPECTED, expected);

		int total = calcQteTimeTicks(sp);

		setBool(sp, K_QTE_VISIBLE, true);
		setInt(sp, K_TIME_TOTAL, total);
		setInt(sp, K_TIME_LEFT, total);

		int nonce = getInt(sp, K_PROMPT_NONCE) + 1;
		setInt(sp, K_PROMPT_NONCE, nonce);

		PacketDistributor.sendToPlayer(sp, new S2CQtePromptPayload(
				nonce, expected, true, getInt(sp, K_RAGE), getInt(sp, K_STREAK), total, total
		));
	}

	private static void sendLockTarget(ServerPlayer sp, int targetId) {
		int last = sp.getPersistentData().getInt(K_LOCK_LAST);
		if (last == targetId) return;
		sp.getPersistentData().putInt(K_LOCK_LAST, targetId);
		PacketDistributor.sendToPlayer(sp, new S2CLockOnTargetPayload(targetId));
	}

	private static LivingEntity findNearestTarget(ServerPlayer sp, double range) {
		AABB box = sp.getBoundingBox().inflate(range);
		List<LivingEntity> list = sp.level().getEntitiesOfClass(LivingEntity.class, box, e -> {
			if (e == sp) return false;
			if (!e.isAlive()) return false;
			if (e instanceof Player pl && pl.isSpectator()) return false;
			return true;
		});
		if (list.isEmpty()) return null;

		LivingEntity nearestEnemy = list.stream()
				.filter(e -> e instanceof Enemy)
				.min(Comparator.comparingDouble(sp::distanceToSqr))
				.orElse(null);
		if (nearestEnemy != null) return nearestEnemy;

		return list.stream().min(Comparator.comparingDouble(sp::distanceToSqr)).orElse(null);
	}

	private static int calcQteTimeTicks(ServerPlayer sp) {
		final SinsModVariables.PlayerVariables vars = sp.getData(SinsModVariables.PLAYER_VARIABLES);

		double P = vars.DemonMark;
		int stage = (P < 125.0) ? 2 : (P < 175.0) ? 3 : 4;

		float tMax, tMin;
		if (stage == 2) { tMax = 0.95f; tMin = 0.65f; }
		else if (stage == 3) { tMax = 0.85f; tMin = 0.55f; }
		else { tMax = 0.75f; tMin = 0.45f; }

		tMax += 0.20f;
		tMin += 0.20f;

		float r = getInt(sp, K_RAGE) / 100.0f;
		float tt = tMax + (tMin - tMax) * r;
		return Math.max(4, Math.round(tt * 20.0f));
	}

	private static void applyFrenzyBuffs(ServerPlayer sp, boolean on) {
		applyMulTotal(sp.getAttribute(Attributes.ATTACK_DAMAGE), MOD_FRENZY_DMG, on ? 4.0 : 0.0);
		applyMulTotal(sp.getAttribute(Attributes.ATTACK_SPEED), MOD_FRENZY_ASP, 0.0);
		applyMulTotal(sp.getAttribute(Attributes.MOVEMENT_SPEED), MOD_FRENZY_MSP, on ? 4.0 : 0.0);
		applyAddValue(sp.getAttribute(Attributes.KNOCKBACK_RESISTANCE), MOD_FRENZY_KBR, on ? 0.80 : 0.0);
	}

	private static void applyMulTotal(AttributeInstance inst, ResourceLocation id, double mult) {
		if (inst == null) return;
		if (inst.getModifier(id) != null) inst.removeModifier(id);
		if (mult == 0.0) return;
		inst.addTransientModifier(new AttributeModifier(id, mult, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
	}

	private static void applyAddValue(AttributeInstance inst, ResourceLocation id, double val) {
		if (inst == null) return;
		if (inst.getModifier(id) != null) inst.removeModifier(id);
		if (val == 0.0) return;
		inst.addTransientModifier(new AttributeModifier(id, val, AttributeModifier.Operation.ADD_VALUE));
	}

	private static boolean isFrenzy(ServerPlayer sp) { return sp.getPersistentData().getBoolean(K_FRENZY); }
	private static int getInt(ServerPlayer sp, String k) { return sp.getPersistentData().getInt(k); }
	private static void setInt(ServerPlayer sp, String k, int v) { sp.getPersistentData().putInt(k, v); }
	private static boolean getBool(ServerPlayer sp, String k) { return sp.getPersistentData().getBoolean(k); }
	private static void setBool(ServerPlayer sp, String k, boolean v) { sp.getPersistentData().putBoolean(k, v); }
}