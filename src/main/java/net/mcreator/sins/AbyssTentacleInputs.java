package net.mcreator.sins;

import net.minecraft.server.level.ServerPlayer;

import java.util.WeakHashMap;

public final class AbyssTentacleInputs {
    private AbyssTentacleInputs() {}

    private static final WeakHashMap<ServerPlayer, Float> FORWARD = new WeakHashMap<>();
    private static final WeakHashMap<ServerPlayer, Float> STRAFE = new WeakHashMap<>();
    private static final WeakHashMap<ServerPlayer, Boolean> JUMP = new WeakHashMap<>();
    private static final WeakHashMap<ServerPlayer, Boolean> SNEAK = new WeakHashMap<>();

    public static void set(ServerPlayer p, float forward, float strafe, boolean jump, boolean sneak) {
        FORWARD.put(p, forward);
        STRAFE.put(p, strafe);
        JUMP.put(p, jump);
        SNEAK.put(p, sneak);
    }

    public static float forward(ServerPlayer p) { return FORWARD.getOrDefault(p, 0f); }
    public static float strafe(ServerPlayer p) { return STRAFE.getOrDefault(p, 0f); }
    public static boolean jump(ServerPlayer p) { return JUMP.getOrDefault(p, false); }
    public static boolean sneak(ServerPlayer p) { return SNEAK.getOrDefault(p, false); }
}