package net.mcreator.sins.mixin;

import net.mcreator.sins.FlightState;
import net.mcreator.sins.client.FlightAnimationState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerModel.class)
public abstract class PlayerModelMixin {

    @Inject(method = "setupAnim", at = @At("TAIL"))
    private void sins$animateFlight(
        LivingEntity entity,
        float limbSwing,
        float limbSwingAmount,
        float ageInTicks,
        float netHeadYaw,
        float headPitch,
        CallbackInfo ci
    ) {
        if (!(entity instanceof Player player)) return;
        if (player != Minecraft.getInstance().player) return;

        boolean boosting     = FlightState.isClientBoosting();
        boolean normalFlying = FlightState.isClientFlying() && !boosting;

        if (!boosting && !normalFlying) return;

        PlayerModel<?> self = (PlayerModel<?>) (Object) this;

        // ВАЖНО: убираем ванильный body-наклон от плавания (иначе миксуется)
        self.body.xRot = 0f;
        self.body.yRot = 0f;
        self.body.zRot = 0f;

        if (boosting) {
            animateBoost(self, ageInTicks, netHeadYaw, headPitch);
        } else {
            animateNormalFlight(self, ageInTicks);
        }

        self.rightSleeve.copyFrom(self.rightArm);
        self.leftSleeve.copyFrom(self.leftArm);
        self.rightPants.copyFrom(self.rightLeg);
        self.leftPants.copyFrom(self.leftLeg);
        self.jacket.copyFrom(self.body);
    }

    private static void animateNormalFlight(PlayerModel<?> self, float ageInTicks) {
        float wind = FlightAnimationState.getWindSway();
        float yawDelta = FlightAnimationState.getSmoothYawDelta();

        float armSway = (float) Math.sin(ageInTicks * 0.06f) * 0.03f;
        float legSway = (float) Math.sin(ageInTicks * 0.05f + 1.0f) * 0.02f;

        self.rightArm.xRot = rad(-3f) + armSway + wind;
        self.leftArm.xRot  = rad(-3f) - armSway + wind;
        self.rightArm.yRot = 0f;
        self.leftArm.yRot  = 0f;
        self.rightArm.zRot = rad(10f) + armSway * 0.5f + yawDelta * 0.01f;
        self.leftArm.zRot  = rad(-10f) - armSway * 0.5f - yawDelta * 0.01f;

        self.rightLeg.xRot = rad(3f) + legSway;
        self.leftLeg.xRot  = rad(3f) - legSway;
        self.rightLeg.yRot = 0f;
        self.leftLeg.yRot  = 0f;
        self.rightLeg.zRot = rad(2f);
        self.leftLeg.zRot  = rad(-2f);
    }

    private static void animateBoost(PlayerModel<?> self, float ageInTicks, float netHeadYaw, float headPitch) {
        float yawDelta     = FlightAnimationState.getSmoothYawDelta();
        float pitch        = FlightAnimationState.getSmoothPitchTilt();
        double momentum    = FlightAnimationState.getMomentum();
        float wind         = FlightAnimationState.getWindSway();

        float speedFactor  = (float) Math.min(1.0, momentum / 4.0);

        float diveMix = 0f;
        if (pitch > 10f) {
            float diveProgress = (pitch - 10f) / 35f;
            diveProgress = Math.min(1f, diveProgress);
            diveMix = (float) Math.pow(diveProgress, 0.7);
        }

        float climbMix = 0f;
        if (pitch < -10f) {
            float climbProgress = (-pitch - 10f) / 35f;
            climbMix = Math.min(1f, climbProgress);
        }

        float baseArmX = rad(0f);
        float baseArmZ = rad(20f);

        float diveArmX = rad(-45f);
        float diveArmZ = rad(5f);

        float climbArmX = rad(25f);
        float climbArmZ = rad(25f);

        float armXBase = baseArmX;
        float armZBase = baseArmZ;

        if (diveMix > 0) {
            armXBase = lerp(baseArmX, diveArmX, diveMix);
            armZBase = lerp(baseArmZ, diveArmZ, diveMix);
        } else if (climbMix > 0) {
            armXBase = lerp(baseArmX, climbArmX, climbMix);
            armZBase = lerp(baseArmZ, climbArmZ, climbMix);
        }

        float vibration = speedFactor * 0.07f;
        float vibR1 = (float) Math.sin(ageInTicks * 0.13f) * vibration;
        float vibR2 = (float) Math.sin(ageInTicks * 0.17f + 2.0f) * vibration;
        float vibL1 = (float) Math.sin(ageInTicks * 0.11f + 1.0f) * vibration;
        float vibL2 = (float) Math.sin(ageInTicks * 0.19f + 3.0f) * vibration;
        float vibLeg = (float) Math.sin(ageInTicks * 0.09f + 0.5f) * vibration * 0.5f;

        float breathe = (float) Math.sin(ageInTicks * 0.08f) * 0.025f;

        float armXSpeed = rad(-5f) * speedFactor;
        float armZSpeed = rad(-3f) * speedFactor;

        float yawArm = yawDelta * 0.04f;
        float yawSpread = Math.abs(yawDelta) * 0.015f;

        self.rightArm.xRot = armXBase + armXSpeed + yawArm + vibR1 + breathe + wind;
        self.leftArm.xRot  = armXBase + armXSpeed - yawArm + vibL1 + breathe + wind;
        self.rightArm.yRot = yawDelta * 0.02f;
        self.leftArm.yRot  = -yawDelta * 0.02f;
        self.rightArm.zRot = armZBase + armZSpeed + yawSpread + vibR2;
        self.leftArm.zRot  = -(armZBase + armZSpeed + yawSpread) + vibL2;

        float baseLegX = rad(0f);
        float baseLegZ = rad(3f);

        float diveLegX = rad(5f);
        float diveLegZ = rad(1f);

        float climbLegX = rad(-10f);
        float climbLegZ = rad(5f);

        float legX = baseLegX;
        float legZ = baseLegZ;

        if (diveMix > 0) {
            legX = lerp(baseLegX, diveLegX, diveMix);
            legZ = lerp(baseLegZ, diveLegZ, diveMix);
        } else if (climbMix > 0) {
            legX = lerp(baseLegX, climbLegX, climbMix);
            legZ = lerp(baseLegZ, climbLegZ, climbMix);
        }

        self.rightLeg.xRot = legX + vibLeg + breathe * 0.2f;
        self.leftLeg.xRot  = legX - vibLeg + breathe * 0.2f;
        self.rightLeg.yRot = 0f;
        self.leftLeg.yRot  = 0f;
        self.rightLeg.zRot = legZ;
        self.leftLeg.zRot  = -legZ;

        self.head.xRot = 0f;
        self.head.yRot = rad(netHeadYaw) * 0.5f;
        self.hat.copyFrom(self.head);
    }

    private static float rad(float degrees) {
        return (float) Math.toRadians(degrees);
    }

    private static float lerp(float a, float b, float t) {
        return a + (b - a) * t;
    }
}