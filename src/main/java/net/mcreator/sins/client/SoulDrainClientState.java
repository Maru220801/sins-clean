package net.mcreator.sins.client;

import net.mcreator.sins.duel.SoulDrainDuel;
import net.mcreator.sins.network.SoulDrainSyncPacket;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import java.util.UUID;

@OnlyIn(Dist.CLIENT)
public class SoulDrainClientState {

    public static boolean inDuel = false;
    public static UUID duelId = null;

    public static int opponentEntityId = -1;
    public static String opponentName = "";
    public static boolean isCaster = false;

    public static float bar = 50.0f;
    public static float displayBar = 50.0f;

    public static SoulDrainDuel.QTEKey currentKey = SoulDrainDuel.QTEKey.W;
    public static float keyX = 0.5f;
    public static float keyY = 0.5f;
    public static SoulDrainDuel.Phase phase = SoulDrainDuel.Phase.COUNTDOWN;
    public static int combo = 0;
    public static float countdownTimer = 3.0f;
    public static float keyTimeLimit = 2.0f;
    public static long keySpawnTime = 0;
    public static float timeRemaining = 25.0f;
    public static int skillLevel = 1;

    public static float shakeIntensity = 0;
    public static float flashTimer = 0;
    public static String floatingText = "";
    public static int floatingTextColor = 0xFFFFFF;
    public static float floatingTextTimer = 0;

    public static void startDuel(UUID id, int opponentId, String name, boolean caster,
                                  int curKey, float kx, float ky, float keyLimit, 
                                  float duration, int level) {
        inDuel = true;
        duelId = id;
        opponentEntityId = opponentId;
        opponentName = name;
        isCaster = caster;
        bar = 50.0f;
        displayBar = 50.0f;
        currentKey = SoulDrainDuel.QTEKey.values()[curKey];
        keyX = kx;
        keyY = ky;
        phase = SoulDrainDuel.Phase.COUNTDOWN;
        combo = 0;
        countdownTimer = 3.0f;
        keyTimeLimit = keyLimit;
        keySpawnTime = System.currentTimeMillis();
        timeRemaining = duration;
        skillLevel = level;
        shakeIntensity = 0;
        flashTimer = 0;
    }

    public static void syncDuel(SoulDrainSyncPacket packet) {
        if (!inDuel) return;
        bar = packet.bar();
        currentKey = SoulDrainDuel.QTEKey.values()[packet.currentKey()];
        keyX = packet.keyX();
        keyY = packet.keyY();
        phase = SoulDrainDuel.Phase.values()[packet.phase()];
        combo = packet.combo();
        countdownTimer = packet.countdownTimer();
        keyTimeLimit = packet.keyTimeLimit();
        keySpawnTime = packet.keySpawnTime();
        timeRemaining = packet.timeRemaining();
    }

    public static void endDuel() {
        inDuel = false;
        duelId = null;
        opponentEntityId = -1;
        opponentName = "";
        isCaster = false;
        bar = 50.0f;
        displayBar = 50.0f;
        phase = SoulDrainDuel.Phase.COUNTDOWN;
        combo = 0;
        shakeIntensity = 0;
        flashTimer = 0;
        floatingTextTimer = 0;
    }

    public static void clientTick() {
        float diff = bar - displayBar;
        displayBar += diff * 0.25f;

        shakeIntensity = Math.max(0, shakeIntensity - 0.08f);
        flashTimer = Math.max(0, flashTimer - 0.05f);
        floatingTextTimer = Math.max(0, floatingTextTimer - 0.05f);
    }

    public static void onCorrectPress() {
        shakeIntensity = 0.2f;
        flashTimer = 0.15f;
        showFloatingText("HIT!", 0x00FF00);
    }

    public static void onWrongPress() {
        shakeIntensity = 0.4f;
        showFloatingText("MISS!", 0xFF0000);
    }

    public static void showFloatingText(String text, int color) {
        floatingText = text;
        floatingTextColor = color;
        floatingTextTimer = 0.8f;
    }

    public static float getKeyTimeProgress() {
        if (!inDuel || phase == SoulDrainDuel.Phase.COUNTDOWN) return 0;
        long elapsed = System.currentTimeMillis() - keySpawnTime;
        return Math.min(1.0f, elapsed / (keyTimeLimit * 1000));
    }

    public static boolean canPressKeys() {
        return inDuel && (phase == SoulDrainDuel.Phase.ACTIVE || phase == SoulDrainDuel.Phase.FINISHING);
    }
}