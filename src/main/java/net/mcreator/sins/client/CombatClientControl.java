package net.mcreator.sins.client;

import net.mcreator.sins.SinsMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@EventBusSubscriber(modid = SinsMod.MODID, value = Dist.CLIENT)
public final class CombatClientControl {
// Ограничения скорости поворота (в градусах за тик)
private static final float BODY_MIN_STEP = 2.0f;
private static final float BODY_MAX_STEP = 25.0f;
private static final float HEAD_MIN_STEP = 2.5f;
private static final float HEAD_MAX_STEP = 35.0f;
@SubscribeEvent
public static void onClientTickAlign(ClientTickEvent.Pre event) {
    Minecraft mc = Minecraft.getInstance();
    ClientLevel level = mc.level;
    if (level == null) return;

    for (Player p : level.players()) {
        var data = p.getPersistentData();

        // Идёт анимация? (NPA ставит этот ключ на клиенте и для удалённых игроков)
        boolean animPlaying = !data.getString("PlayerCurrentAnimation").isEmpty();

        // Локальный «форс-таймер» — чтобы поворот начался ещё до старта анимации
        boolean forced = (p instanceof LocalPlayer) && data.getInt("bs_align_ticks") > 0;

        if (data.getBoolean("NoBodyAlign")) continue;
        if (!animPlaying && !forced) continue;

        float targetYaw = p.getYRot();

        // Плавно подводим ТЕЛО к целевому yaw
        float bodyNow = p.yBodyRot;
        float bodyDiff = Mth.wrapDegrees(targetYaw - bodyNow);
        float bodyStep = Mth.clamp(Math.abs(bodyDiff) * 0.35f, BODY_MIN_STEP, BODY_MAX_STEP);
        float bodyNew = Mth.approachDegrees(bodyNow, targetYaw, bodyStep);
        p.yBodyRot = bodyNew;
        // НЕ трогаем p.yBodyRotO — ванилла сама интерполирует

        // Плавно подводим ГОЛОВУ к целевому yaw
        float headNow = p.getYHeadRot();
        float headDiff = Mth.wrapDegrees(targetYaw - headNow);
        float headStep = Mth.clamp(Math.abs(headDiff) * 0.5f, HEAD_MIN_STEP, HEAD_MAX_STEP);
        float headNew = Mth.approachDegrees(headNow, targetYaw, headStep);
        p.setYHeadRot(headNew);
        // НЕ трогаем p.yHeadRotO

        // Тикаем таймер только у локального игрока
        if (forced && p instanceof LocalPlayer) {
            int t = data.getInt("bs_align_ticks");
            data.putInt("bs_align_ticks", Math.max(0, t - 1));
        }
    }
}
}