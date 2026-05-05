package net.mcreator.sins.frenzy;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

import net.neoforged.neoforge.network.PacketDistributor;

import net.mcreator.sins.network.PlayPlayerAnimationMessage;
import net.mcreator.sins.network.SetAnimSpeedPayload;

public class SinsFrenzyBrain {

	private static final String K_MODE = "sins_fb_mode";        // 0=circle, 1=press
	private static final String K_MODE_T = "sins_fb_mode_t";
	private static final String K_STRAFE = "sins_fb_strafe";    // -1/+1
	private static final String K_STRAFE_T = "sins_fb_strafe_t";
	private static final String K_DASH_CD = "sins_fb_dash_cd";

	private static final String K_AB_PHASE = "sins_fa_phase";

	private static final int MODE_MIN_T = 12;
	private static final int MODE_MAX_T = 28;

	private static final int STRAFE_MIN_T = 4;
	private static final int STRAFE_MAX_T = 10;

	private static final double TOO_CLOSE = 2.2;
	private static final double CLOSE = 3.8;
	private static final double MID_MIN = 4.0;
	private static final double MID_MAX = 7.5;
	private static final double FAR = 15.0;

	// regular movement
	private static final double SPEED_PRESS = 0.85;
	private static final double SPEED_CIRCLE = 0.78;
	private static final double SPEED_RETREAT = 0.68;
	private static final double SPEED_FAR = 1.10;

	// DASHES x2.5-ish
	private static final int DASH_CD_TICKS = 8;

	// было 3.0 / 2.4 / 3.2
	private static final double DASH_STRAFE_SPEED = 7.5;
	private static final double DASH_BACK_SPEED = 6.0;
	private static final double DASH_FORWARD_SPEED = 8.0;

	private static final double DASH_FORWARD_BONUS = 0.35;
	private static final double DASH_Y_BOOST = 0.18;
	private static final int DASHTRAIL_DURATION = 10;

	public static void tick(ServerPlayer sp, LivingEntity target) {
		if (target == null || !target.isAlive()) return;

		int abPhase = sp.getPersistentData().getInt(K_AB_PHASE);
		if (abPhase != 0) {
			faceTarget(sp, target);
			return;
		}

		int dashCd = sp.getPersistentData().getInt(K_DASH_CD);
		if (dashCd > 0) {
			sp.getPersistentData().putInt(K_DASH_CD, dashCd - 1);
		}

		int modeT = sp.getPersistentData().getInt(K_MODE_T) - 1;
		if (modeT <= 0) {
			int mode = (sp.getRandom().nextFloat() < 0.70f) ? 1 : 0; // mostly aggressive
			sp.getPersistentData().putInt(K_MODE, mode);
			modeT = MODE_MIN_T + sp.getRandom().nextInt(MODE_MAX_T - MODE_MIN_T + 1);
		}
		sp.getPersistentData().putInt(K_MODE_T, modeT);

		int strafeT = sp.getPersistentData().getInt(K_STRAFE_T) - 1;
		if (strafeT <= 0) {
			int sign = sp.getRandom().nextBoolean() ? 1 : -1;
			sp.getPersistentData().putInt(K_STRAFE, sign);
			strafeT = STRAFE_MIN_T + sp.getRandom().nextInt(STRAFE_MAX_T - STRAFE_MIN_T + 1);
		}
		sp.getPersistentData().putInt(K_STRAFE_T, strafeT);

		int mode = sp.getPersistentData().getInt(K_MODE);
		int strafeSign = sp.getPersistentData().getInt(K_STRAFE);
		if (strafeSign == 0) strafeSign = 1;

		Vec3 to = target.position().subtract(sp.position());
		Vec3 forward = new Vec3(to.x, 0, to.z);
		double d2 = forward.lengthSqr();
		if (d2 < 1.0E-6) return;

		double dist = Math.sqrt(d2);
		Vec3 f = forward.scale(1.0 / dist);
		Vec3 right = new Vec3(-f.z, 0, f.x);

		faceTarget(sp, target);

		// Very active dashes
		if (sp.getPersistentData().getInt(K_DASH_CD) <= 0 && dist < FAR) {
			float dashChance;

			if (dist < TOO_CLOSE) dashChance = 0.42f;
			else if (dist > MID_MAX) dashChance = 0.28f;
			else if (mode == 0) dashChance = 0.24f;
			else dashChance = 0.18f;

			if (sp.getRandom().nextFloat() < dashChance) {
				if (dist > MID_MAX) {
					doForwardDash(sp, f);
				} else if (dist < TOO_CLOSE && sp.getRandom().nextFloat() < 0.65f) {
					doBackDash(sp, f);
				} else {
					doStrafeDash(sp, f, right, strafeSign);
				}
				sp.getPersistentData().putInt(K_DASH_CD, DASH_CD_TICKS);
				return;
			}
		}

		Vec3 move;
		double speed;

		if (dist > FAR) {
			move = f;
			speed = SPEED_FAR;
		} else if (dist < TOO_CLOSE) {
			move = f.scale(-0.95).add(right.scale(strafeSign * 0.85)).normalize();
			speed = SPEED_RETREAT;
		} else {
			if (mode == 1) {
				if (dist > CLOSE) {
					move = f.scale(1.0).add(right.scale(strafeSign * 0.30)).normalize();
					speed = SPEED_PRESS;
				} else {
					move = right.scale(strafeSign).add(f.scale(0.20)).normalize();
					speed = SPEED_CIRCLE;
				}
			} else {
				if (dist < MID_MIN) {
					move = f.scale(-0.50).add(right.scale(strafeSign * 1.10)).normalize();
					speed = SPEED_CIRCLE;
				} else if (dist > MID_MAX) {
					move = f.scale(0.65).add(right.scale(strafeSign * 0.95)).normalize();
					speed = SPEED_CIRCLE;
				} else {
					move = right.scale(strafeSign).add(f.scale(0.15)).normalize();
					speed = SPEED_CIRCLE;
				}
			}
		}

		Vec3 vel = new Vec3(move.x * speed, sp.getDeltaMovement().y, move.z * speed);

		boolean targetHigher = target.getY() > sp.getY() + 0.8;
		if (sp.onGround() && (sp.horizontalCollision || targetHigher)) {
			vel = vel.add(0, 0.62, 0);
		}

		if (sp.onGround() && Math.abs(sp.getDeltaMovement().x) + Math.abs(sp.getDeltaMovement().z) < 0.05 && targetHigher) {
			vel = vel.add(0, 0.20, 0);
		}

		sp.setSprinting(true);
		sp.setDeltaMovement(vel);
		sp.hurtMarked = true;
	}

	private static void doForwardDash(ServerPlayer sp, Vec3 forward) {
		Vec3 dashDir = forward.normalize();

		Vec3 vel = new Vec3(
				dashDir.x * DASH_FORWARD_SPEED,
				sp.getDeltaMovement().y + DASH_Y_BOOST,
				dashDir.z * DASH_FORWARD_SPEED
		);

		sp.setDeltaMovement(vel);
		sp.hurtMarked = true;

		applyDashTrailEffect(sp);
		playDashAnimation(sp, "forward");
	}

	private static void doStrafeDash(ServerPlayer sp, Vec3 forward, Vec3 right, int sign) {
		Vec3 dashDir = right.scale(sign).add(forward.scale(DASH_FORWARD_BONUS)).normalize();

		Vec3 vel = new Vec3(
				dashDir.x * DASH_STRAFE_SPEED,
				sp.getDeltaMovement().y + DASH_Y_BOOST,
				dashDir.z * DASH_STRAFE_SPEED
		);

		sp.setDeltaMovement(vel);
		sp.hurtMarked = true;

		applyDashTrailEffect(sp);
		playDashAnimation(sp, sign < 0 ? "left" : "right");
	}

	private static void doBackDash(ServerPlayer sp, Vec3 forward) {
		Vec3 dashDir = forward.scale(-1).normalize();

		Vec3 vel = new Vec3(
				dashDir.x * DASH_BACK_SPEED,
				sp.getDeltaMovement().y + DASH_Y_BOOST,
				dashDir.z * DASH_BACK_SPEED
		);

		sp.setDeltaMovement(vel);
		sp.hurtMarked = true;

		applyDashTrailEffect(sp);
		playDashAnimation(sp, "backward");
	}

	private static void applyDashTrailEffect(ServerPlayer sp) {
		ResourceLocation id = ResourceLocation.fromNamespaceAndPath("sins", "dashtrail");
		ResourceKey<MobEffect> key = ResourceKey.create(Registries.MOB_EFFECT, id);

		BuiltInRegistries.MOB_EFFECT.getHolder(key).ifPresent(holder -> {
			sp.addEffect(new MobEffectInstance(holder, DASHTRAIL_DURATION, 0, false, false, false));
		});
	}

	private static void playDashAnimation(ServerPlayer sp, String direction) {
		String animId = "sins:dash_" + direction;
		double animMult = 1.55;

		PacketDistributor.sendToPlayersTrackingEntityAndSelf(
				sp, new SetAnimSpeedPayload(sp.getId(), true, animMult, animId)
		);

		if (sp.level() instanceof ServerLevel sl) {
			PacketDistributor.sendToPlayersInDimension(
					sl, new PlayPlayerAnimationMessage(sp.getId(), animId, true, true)
			);
		}
	}

	private static void faceTarget(ServerPlayer sp, LivingEntity target) {
		Vec3 to = target.position().subtract(sp.position());
		Vec3 horiz = new Vec3(to.x, 0, to.z);
		if (horiz.lengthSqr() < 1.0E-6) return;

		Vec3 dir = horiz.normalize();
		float yaw = (float) (Mth.atan2(dir.z, dir.x) * (180.0 / Math.PI)) - 90.0f;
		sp.setYRot(yaw);
		sp.setYHeadRot(yaw);

		double dxz = Math.sqrt(to.x * to.x + to.z * to.z);
		float pitch = (float) (-(Mth.atan2(to.y, dxz) * (180.0 / Math.PI)));
		sp.setXRot(pitch);
	}
}