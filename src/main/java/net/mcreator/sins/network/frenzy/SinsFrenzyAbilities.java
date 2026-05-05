package net.mcreator.sins.frenzy;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import net.neoforged.neoforge.network.PacketDistributor;

import net.mcreator.sins.network.PlayPlayerAnimationMessage;
import net.mcreator.sins.network.SetAnimSpeedPayload;

import java.util.List;

public class SinsFrenzyAbilities {

	private static final int A_NONE = 0;
	private static final int A_CLAW = 1;
	private static final int A_IMPACT = 2;
	private static final int A_COMBO = 3;

	private static final String K_AB_ID = "sins_fa_id";
	private static final String K_AB_PHASE = "sins_fa_phase";
	private static final String K_AB_T = "sins_fa_t";
	private static final String K_AB_GCD = "sins_fa_gcd";
	private static final String K_AB_VAR = "sins_fa_variant";

	private static final String K_CD_CLAW = "sins_fa_cd_claw";
	private static final String K_CD_IMPACT = "sins_fa_cd_impact";
	private static final String K_CD_COMBO = "sins_fa_cd_combo";

	private static final String K_PHOTON_DISABLED = "sins_photon_fx_disabled";
	private static final String K_ANIM_LOCK = "sins_frenzy_anim_lock";

	// Anim IDs
	private static final String ANIM_ATTACK_1 = "sins:demonassaultattackone";
	private static final String ANIM_ATTACK_2 = "sins:demonassaultattacktwo";
	private static final String ANIM_ATTACK_3 = "sins:demonassaultattackthree";
	private static final String ANIM_COMBO = "sins:demonassaultattackcombo";
	private static final String ANIM_IMPACT = "sins:demonassaultimpact";

	// FX IDs
	private static final String FX_ATTACK_1 = "photon:demonassaultattackone";
	private static final String FX_ATTACK_2 = "photon:demonassaultattacktwo";
	private static final String FX_ATTACK_3 = "photon:demonassaultattackthree";
	private static final String FX_IMPACT = "photon:demonassaultimpact";

	// cooldowns
	private static final int CD_CLAW = 10;
	private static final int CD_IMPACT = 320;
	private static final int CD_COMBO = 90;
	private static final int GCD_TICKS = 4;

	// ranges
	private static final double RANGE_CLAW = 3.4;
	private static final double RANGE_CLAW_SPLASH = 4.0;
	private static final double RANGE_COMBO = 3.8;
	private static final double RANGE_IMPACT = 6.5;

	// claw damage
	private static final float MUL_CLAW_MAIN = 1.10f;
	private static final float MUL_CLAW_SPLASH = 0.75f;

	// combo damage
	private static final float MUL_COMBO_1 = 0.95f;
	private static final float MUL_COMBO_2 = 1.05f;
	private static final float MUL_COMBO_3 = 1.40f;

	// knockback
	private static final float CLAW_KB_MAIN = 0.70f;
	private static final float CLAW_KB_SPLASH = 0.45f;
	private static final float IMPACT_KB = 1.65f;
	private static final float COMBO_KB_1 = 0.35f;
	private static final float COMBO_KB_2 = 0.45f;
	private static final float COMBO_KB_3 = 1.10f;

	// combo splash x2.5-ish
	private static final double COMBO_SPLASH_RADIUS = 4.2;
	private static final float COMBO_SPLASH_DAMAGE_MULT = 0.60f;

	// timings
	private static final int WINDUP_CLAW = 3;
	private static final int RECOVER_CLAW = 4;

	private static final int WINDUP_IMPACT = 8;
	private static final int RECOVER_IMPACT = 18;

	// combo hit windows from your animation:
	// 0.13-0.23, 0.58-0.68, 1.04-1.14
	// mapped to ~ tick 4, 13, 22
	private static final int COMBO_HIT_1 = 4;
	private static final int COMBO_HIT_2 = 9;
	private static final int COMBO_HIT_3 = 9;
	private static final int RECOVER_COMBO = 6;

	public static void reset(ServerPlayer sp) {
		sp.getPersistentData().putInt(K_AB_ID, A_NONE);
		sp.getPersistentData().putInt(K_AB_PHASE, 0);
		sp.getPersistentData().putInt(K_AB_T, 0);
		sp.getPersistentData().putInt(K_AB_GCD, 0);
		sp.getPersistentData().putInt(K_AB_VAR, 0);
		sp.getPersistentData().putInt(K_ANIM_LOCK, 0);

		sp.getPersistentData().putInt(K_CD_CLAW, 0);
		sp.getPersistentData().putInt(K_CD_IMPACT, 0);
		sp.getPersistentData().putInt(K_CD_COMBO, 0);
	}

	public static void tick(ServerPlayer sp, LivingEntity target) {
		tickDown(sp, K_CD_CLAW);
		tickDown(sp, K_CD_IMPACT);
		tickDown(sp, K_CD_COMBO);
		tickDown(sp, K_AB_GCD);

		int phase = sp.getPersistentData().getInt(K_AB_PHASE);
		if (phase != 0) {
			tickActiveAbility(sp, target);
			return;
		}

		if (target == null) return;
		if (sp.getPersistentData().getInt(K_AB_GCD) > 0) return;

		double dist = sp.distanceTo(target);

		if (dist <= RANGE_IMPACT && sp.getPersistentData().getInt(K_CD_IMPACT) <= 0 && countNearbyTargets(sp, RANGE_IMPACT) >= 2) {
			startAbility(sp, A_IMPACT, 1, WINDUP_IMPACT);
			playAnimation(sp, ANIM_IMPACT, 1.0, 18);
			runPhotonFx(sp, FX_IMPACT);
			return;
		}

		if (dist <= RANGE_COMBO && sp.getPersistentData().getInt(K_CD_COMBO) <= 0) {
			startAbility(sp, A_COMBO, 1, COMBO_HIT_1);
			playAnimation(sp, ANIM_COMBO, 1.0, 28);
			return;
		}

		if (dist <= RANGE_CLAW && sp.getPersistentData().getInt(K_CD_CLAW) <= 0) {
			int variant = sp.getRandom().nextInt(3);
			sp.getPersistentData().putInt(K_AB_VAR, variant);
			startAbility(sp, A_CLAW, 1, WINDUP_CLAW);

			switch (variant) {
				case 0 -> playAnimation(sp, ANIM_ATTACK_1, 1.0, 15);
				case 1 -> playAnimation(sp, ANIM_ATTACK_2, 1.0, 15);
				default -> playAnimation(sp, ANIM_ATTACK_3, 1.0, 15);
			}
		}
	}

	private static void tickActiveAbility(ServerPlayer sp, LivingEntity target) {
		int id = sp.getPersistentData().getInt(K_AB_ID);
		int phase = sp.getPersistentData().getInt(K_AB_PHASE);
		int t = sp.getPersistentData().getInt(K_AB_T) - 1;
		sp.getPersistentData().putInt(K_AB_T, t);

		if (t > 0) return;

		if (id == A_CLAW) {
			if (phase == 1) {
				int variant = sp.getPersistentData().getInt(K_AB_VAR);
				doClawStrike(sp, target);

				switch (variant) {
					case 0 -> runPhotonFx(sp, FX_ATTACK_1);
					case 1 -> runPhotonFx(sp, FX_ATTACK_2);
					default -> runPhotonFx(sp, FX_ATTACK_3);
				}

				setPhase(sp, 9, RECOVER_CLAW);
			} else if (phase == 9) {
				endAbility(sp, K_CD_CLAW, CD_CLAW);
			}
		}
		else if (id == A_IMPACT) {
			if (phase == 1) {
				doImpact(sp);
				setPhase(sp, 9, RECOVER_IMPACT);
			} else if (phase == 9) {
				endAbility(sp, K_CD_IMPACT, CD_IMPACT);
			}
		}
		else if (id == A_COMBO) {
			if (phase == 1) {
				doComboStrike(sp, target, MUL_COMBO_1, COMBO_KB_1);
				runPhotonFxScaled(sp, FX_ATTACK_1, 2.5f, 2.5f, 2.5f);
				setPhase(sp, 2, COMBO_HIT_2);
			} else if (phase == 2) {
				doComboStrike(sp, target, MUL_COMBO_2, COMBO_KB_2);
				runPhotonFxScaled(sp, FX_ATTACK_2, 2.5f, 2.5f, 2.5f);
				setPhase(sp, 3, COMBO_HIT_3);
			} else if (phase == 3) {
				doComboStrike(sp, target, MUL_COMBO_3, COMBO_KB_3);
				runPhotonFxScaled(sp, FX_ATTACK_3, 2.5f, 2.5f, 2.5f);
				setPhase(sp, 9, RECOVER_COMBO);
			} else if (phase == 9) {
				endAbility(sp, K_CD_COMBO, CD_COMBO);
			}
		}
	}

	private static void doClawStrike(ServerPlayer sp, LivingEntity mainTarget) {
		Vec3 forward = sp.getLookAngle();
		Vec3 flatForward = new Vec3(forward.x, 0, forward.z);
		if (flatForward.lengthSqr() < 1.0E-6) flatForward = new Vec3(0, 0, 1);
		flatForward = flatForward.normalize();

		AABB box = sp.getBoundingBox().inflate(RANGE_CLAW_SPLASH, 1.0, RANGE_CLAW_SPLASH);

		List<LivingEntity> hits = sp.level().getEntitiesOfClass(LivingEntity.class, box, e -> {
			if (e == sp) return false;
			if (!e.isAlive()) return false;
			if (e instanceof Player p && p.isSpectator()) return false;
			return true;
		});

		float base = (float) sp.getAttributeValue(Attributes.ATTACK_DAMAGE);
		float mainDmg = Math.max(1.0f, base * MUL_CLAW_MAIN);
		float splashDmg = Math.max(1.0f, base * MUL_CLAW_SPLASH);

		for (LivingEntity e : hits) {
			Vec3 to = e.getBoundingBox().getCenter().subtract(sp.position());
			Vec3 flatTo = new Vec3(to.x, 0, to.z);

			double dist = flatTo.length();
			if (dist > RANGE_CLAW_SPLASH || dist < 1.0E-6) continue;

			flatTo = flatTo.normalize();
			double dot = flatTo.dot(flatForward);

			if (dot < -0.05) continue;

			boolean isMain = (mainTarget != null && e == mainTarget) || dist <= RANGE_CLAW;
			float dmg = isMain ? mainDmg : splashDmg;
			float kb = isMain ? CLAW_KB_MAIN : CLAW_KB_SPLASH;

			e.hurt(sp.damageSources().playerAttack(sp), dmg);
			knockbackFrom(sp, e, kb);
		}
	}

	private static void doComboStrike(ServerPlayer sp, LivingEntity target, float dmgMul, float kb) {
		if (target == null || !target.isAlive()) return;
		if (sp.distanceTo(target) > RANGE_COMBO + 1.5) return;

		float base = (float) sp.getAttributeValue(Attributes.ATTACK_DAMAGE);
		float mainDmg = Math.max(1.0f, base * dmgMul);
		float splashDmg = Math.max(1.0f, base * (dmgMul * COMBO_SPLASH_DAMAGE_MULT));

		// main hit
		target.hurt(sp.damageSources().playerAttack(sp), mainDmg);
		knockbackFrom(sp, target, kb);

		// splash around target
		AABB box = target.getBoundingBox().inflate(COMBO_SPLASH_RADIUS);
		List<LivingEntity> hits = sp.level().getEntitiesOfClass(LivingEntity.class, box, e -> {
			if (e == sp) return false;
			if (e == target) return false;
			if (!e.isAlive()) return false;
			if (e instanceof Player p && p.isSpectator()) return false;
			return true;
		});

		for (LivingEntity e : hits) {
			e.hurt(sp.damageSources().playerAttack(sp), splashDmg);
			knockbackFrom(sp, e, kb * 0.8f);
		}
	}

	private static void doImpact(ServerPlayer sp) {
		AABB box = sp.getBoundingBox().inflate(RANGE_IMPACT);

		List<LivingEntity> hits = sp.level().getEntitiesOfClass(LivingEntity.class, box, e -> {
			if (e == sp) return false;
			if (!e.isAlive()) return false;
			if (e instanceof Player p && p.isSpectator()) return false;
			return true;
		});

		for (LivingEntity e : hits) {
			knockbackFrom(sp, e, IMPACT_KB);
		}
	}

	private static int countNearbyTargets(ServerPlayer sp, double radius) {
		AABB box = sp.getBoundingBox().inflate(radius);
		return sp.level().getEntitiesOfClass(LivingEntity.class, box, e -> {
			if (e == sp) return false;
			if (!e.isAlive()) return false;
			if (e instanceof Player p && p.isSpectator()) return false;
			return true;
		}).size();
	}

	private static void knockbackFrom(ServerPlayer sp, LivingEntity target, float strength) {
		double dx = target.getX() - sp.getX();
		double dz = target.getZ() - sp.getZ();
		double len = Math.sqrt(dx * dx + dz * dz);
		if (len < 1.0e-6) return;

		dx /= len;
		dz /= len;
		target.knockback(strength, -dx, -dz);
	}

	private static void startAbility(ServerPlayer sp, int id, int phase, int ticks) {
		sp.getPersistentData().putInt(K_AB_ID, id);
		sp.getPersistentData().putInt(K_AB_PHASE, phase);
		sp.getPersistentData().putInt(K_AB_T, Math.max(1, ticks));
	}

	private static void setPhase(ServerPlayer sp, int phase, int ticks) {
		sp.getPersistentData().putInt(K_AB_PHASE, phase);
		sp.getPersistentData().putInt(K_AB_T, Math.max(1, ticks));
	}

	private static void endAbility(ServerPlayer sp, String cdKey, int cdTicks) {
		sp.getPersistentData().putInt(K_AB_ID, A_NONE);
		sp.getPersistentData().putInt(K_AB_PHASE, 0);
		sp.getPersistentData().putInt(K_AB_T, 0);
		sp.getPersistentData().putInt(K_AB_VAR, 0);

		sp.getPersistentData().putInt(cdKey, cdTicks);
		sp.getPersistentData().putInt(K_AB_GCD, GCD_TICKS);
	}

	private static void tickDown(ServerPlayer sp, String key) {
		int v = sp.getPersistentData().getInt(key);
		if (v > 0) sp.getPersistentData().putInt(key, v - 1);
	}

	private static void playAnimation(ServerPlayer sp, String animId, double animMult, int lockTicks) {
		int old = sp.getPersistentData().getInt(K_ANIM_LOCK);
		if (lockTicks > old) sp.getPersistentData().putInt(K_ANIM_LOCK, lockTicks);

		PacketDistributor.sendToPlayersTrackingEntityAndSelf(
				sp, new SetAnimSpeedPayload(sp.getId(), true, animMult, animId)
		);

		if (sp.level() instanceof ServerLevel sl) {
			PacketDistributor.sendToPlayersInDimension(
					sl, new PlayPlayerAnimationMessage(sp.getId(), animId, true, true)
			);
		}
	}

	private static void runPhotonFx(ServerPlayer sp, String fxId) {
		runPhotonFxScaled(sp, fxId, 1.0f, 1.0f, 1.0f);
	}

	private static void runPhotonFxScaled(ServerPlayer sp, String fxId, float sx, float sy, float sz) {
		if (sp.getPersistentData().getBoolean(K_PHOTON_DISABLED)) return;
		if (sp.getServer() == null) return;

		var dispatcher = sp.getServer().getCommands().getDispatcher();
		if (dispatcher.getRoot().getChild("photon") == null) {
			sp.getPersistentData().putBoolean(K_PHOTON_DISABLED, true);
			return;
		}

		String cmd = "photon fx " + fxId + " entity @s 0 0 0 0 0 0 " + sx + " " + sy + " " + sz + " 0 false true xrot";
		try {
			CommandSourceStack src = sp.createCommandSourceStack().withSuppressedOutput().withPermission(4);
			sp.getServer().getCommands().performPrefixedCommand(src, cmd);
		} catch (Throwable t) {
			sp.getPersistentData().putBoolean(K_PHOTON_DISABLED, true);
		}
	}
}