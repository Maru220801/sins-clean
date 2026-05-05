package net.mcreator.sins.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.mcreator.sins.FlightState;
import net.mcreator.sins.client.FlightAnimationState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerRenderer.class)
public abstract class PlayerRendererMixin {

    @Inject(method = "setupRotations", at = @At("TAIL"))
    private void sins$flightRotations(
            AbstractClientPlayer player,
            PoseStack poseStack,
            float bob,
            float yBodyRot,
            float partialTick,
            float scale,
            CallbackInfo ci
    ) {
        if (player != Minecraft.getInstance().player) return;

        boolean boosting = FlightState.isClientBoosting();
        boolean normalFlying = FlightState.isClientFlying() && !boosting;

        if (!boosting && !normalFlying) return;

        float roll = FlightAnimationState.getSmoothRoll(partialTick);

        if (boosting) {
            // ═══════════════════════════════════════════════════════════
            //  ОПУСКАЕМ МОДЕЛЬ чтобы совпадала с уменьшенным хитбоксом
            //  
            //  Хитбокс: 1.8 -> 0.6, разница = 1.2
            //  Центр хитбокса сместился вниз на ~0.6
            //  Опускаем модель примерно на столько же
            // ═══════════════════════════════════════════════════════════
            float yOffset = -1.5f;  // подбери значение если нужно
            poseStack.translate(0.0, yOffset, 0.0);

            // ═══════════════════════════════════════════════════════════
            //  НАКЛОН ТЕЛА (твой существующий код)
            // ═══════════════════════════════════════════════════════════
            float pitch = FlightAnimationState.getSmoothPitchTilt(partialTick);
            float tilt;

            if (pitch >= 0) {
                float diveProgress = pitch / 90f;
                float fastDive = (float) Math.pow(diveProgress, 0.6);
                tilt = 90f + fastDive * 70f;
            } else {
                tilt = 90f + pitch;
            }

            tilt = Math.max(0f, Math.min(tilt, 165f));

            float pivotY = 1.501f;
            float tiltRad = (float) Math.toRadians(tilt);
            float verticalCompensation = (float) (pivotY * (1.0 - Math.cos(tiltRad)));

            poseStack.translate(0.0, pivotY + verticalCompensation * 0.3, 0.0);
            poseStack.mulPose(Axis.XP.rotationDegrees(-tilt));

            if (Math.abs(roll) > 0.1f) {
                poseStack.mulPose(Axis.ZP.rotationDegrees(-roll));
            }

            poseStack.translate(0.0, -pivotY, 0.0);

        } else {
            // ═══════════════════════════════════════════════════════════
            //  ОБЫЧНЫЙ ПОЛЁТ: лёгкий roll при повороте
            // ═══════════════════════════════════════════════════════════
            if (Math.abs(roll) > 0.1f) {
                poseStack.mulPose(Axis.ZP.rotationDegrees(-roll));
            }
        }
    }
}