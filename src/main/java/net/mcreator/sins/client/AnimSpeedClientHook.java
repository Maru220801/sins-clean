package net.mcreator.sins.client;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLivingEvent;

import java.util.Set;

@EventBusSubscriber(modid = "sins", value = Dist.CLIENT, bus = EventBusSubscriber.Bus.GAME)
public class AnimSpeedClientHook {
// Впиши сюда свои ID анимаций, которые ВСЕГДА должны ускоряться
private static final Set<String> SPEEDABLE = Set.of(
    "sins:attackswiperightleft", 
    "sins:attackswipeleftright",
    "sins:galansicklefrontright",
    "sins:galansicklefrontleft"
);

private static final double BASE_APS = 1.6D;
private static final double MIN_MULT = 0.25D;
private static final double MAX_MULT = 7.0D;
private static final boolean DEBUG = false;

@SubscribeEvent
public static void onRenderLivingPre(RenderLivingEvent.Pre<?, ?> event) {
    LivingEntity e = event.getEntity();
    if (!(e instanceof Player p)) return;

    CompoundTag data = p.getPersistentData();
    String playing = data.getString("PlayerCurrentAnimation");
    if (playing == null || playing.isEmpty()) return;

    boolean gate = data.getBoolean("pa_gate");
    String onlyId = data.getString("pa_anim");
    boolean idOk = onlyId == null || onlyId.isEmpty() || onlyId.equals(playing);

    // Разрешение ускорения: либо сервер включил gate, либо в белом списке
    boolean allowed = (gate && idOk) || SPEEDABLE.contains(playing);
    if (!allowed) return;

    // Множитель (приоритет у pa_mult)
    double mult = data.contains("pa_mult") ? data.getDouble("pa_mult") : 0.0D;
    if (mult <= 0.0D) {
        var inst = p.getAttribute(Attributes.ATTACK_SPEED);
        double aps = inst != null ? inst.getValue() : BASE_APS;
        mult = aps / BASE_APS;
    }
    if (mult < MIN_MULT) mult = MIN_MULT;
    if (mult > MAX_MULT) mult = MAX_MULT;
    if (Math.abs(mult - 1.0D) < 1e-6) return;

    float age = p.tickCount + event.getPartialTick();

    // Если это самый первый кадр (плагин ещё не создал прогресс):
    // создаём прогресс и «подсаживаем» LastTickTime, чтобы сразу была прибавка = mult/20 сек
    if (!data.contains("PlayerAnimationProgress")) {
        data.putFloat("PlayerAnimationProgress", 0.0F);
        float seedTicks = (float) mult; // deltaTime = seedTicks/20
        data.putFloat("LastTickTime", age - seedTicks);
        if (DEBUG) data.remove("sins_speed_dbg");
        return; // на этом кадре плагин уже попадёт в ветку "else" и посчитает deltaTime
    }

    // Обычное ускорение остальных кадров: домножаем прошлый прошедший интервал на mult
    float last = data.getFloat("LastTickTime");
    float passedTicks = age - last;
    if (passedTicks <= 0.0001f) return;

    float newLast = (float) (age - passedTicks * mult);
    data.putFloat("LastTickTime", newLast);

    if (DEBUG && !data.getBoolean("sins_speed_dbg")) {
        double apsLog = (p.getAttribute(Attributes.ATTACK_SPEED) != null ? p.getAttribute(Attributes.ATTACK_SPEED).getValue() : BASE_APS);
        net.mcreator.sins.SinsMod.LOGGER.warn("[AnimSpeed] applied: anim='{}' mult={} aps={}", playing, mult, apsLog);
        data.putBoolean("sins_speed_dbg", true);
    }
}
}