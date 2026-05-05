package net.mcreator.sins.mixin.user;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.model.PlayerModel;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;

import net.mcreator.sins.SinsMod;

import java.util.Set;

@Mixin(value = PlayerModel.class, priority = 1500)
public abstract class PlayerAnimationSpeedMixin<T extends LivingEntity> {
private static final Set<String> SPEEDABLE = Set.of(
    "sins:attack_swing" // добавь сюда свои id
);

private static final double BASE_APS = 1.6D;
private static final double MIN_MULT = 0.25D;
private static final double MAX_MULT = 3.0D;

@Inject(method = "setupAnim(Lnet/minecraft/world/entity/LivingEntity;FFFFF)V", at = @At("HEAD"))
private void sins$userSpeedHead(T entityIn, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, CallbackInfo ci) {
    if (!(entityIn instanceof Player p)) return;

    CompoundTag data = p.getPersistentData();
    String playing = data.getString("PlayerCurrentAnimation");
    if (playing == null || playing.isEmpty()) return;

    boolean gate = data.getBoolean("pa_gate");
    String onlyId = data.getString("pa_anim");
    boolean idOk = onlyId == null || onlyId.isEmpty() || onlyId.equals(playing);
    if (!(gate && idOk) && !SPEEDABLE.contains(playing)) return;

    // на первом тике прогресса ещё нет
    if (!data.contains("PlayerAnimationProgress")) return;

    double mult = data.contains("pa_mult") ? data.getDouble("pa_mult") : 0.0D;
    if (mult <= 0.0D) {
        var inst = p.getAttribute(Attributes.ATTACK_SPEED);
        double aps = inst != null ? inst.getValue() : BASE_APS;
        mult = aps / BASE_APS;
    }
    if (mult < MIN_MULT) mult = MIN_MULT;
    if (mult > MAX_MULT) mult = MAX_MULT;
    if (Math.abs(mult - 1.0D) < 1e-6) return;

    // Подкручиваем LastTickTime, чтобы deltaTime в плагине умножилось на mult
    float last = data.getFloat("LastTickTime");
    float passed = ageInTicks - last;
    if (passed <= 0.0001f) return;

    float newLast = (float) (ageInTicks - passed * mult);
    data.putFloat("LastTickTime", newLast);

    // разовая отладка
    if (!data.getBoolean("sins_dbg_once")) {
        SinsMod.LOGGER.warn("[SINS user mixin] playing='{}' mult={} aps={}", playing, mult,
            (p.getAttribute(Attributes.ATTACK_SPEED) != null ? p.getAttribute(Attributes.ATTACK_SPEED).getValue() : BASE_APS));
        data.putBoolean("sins_dbg_once", true);
    }
}
}