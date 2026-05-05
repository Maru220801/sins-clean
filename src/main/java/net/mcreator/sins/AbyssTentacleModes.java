package net.mcreator.sins;

import net.minecraft.server.level.ServerPlayer;

public final class AbyssTentacleModes {
    private AbyssTentacleModes() {}

    public static final String MODE_KEY = "sins_ten_mode";
    public static final String MODE_END_KEY = "sins_ten_mode_end";
    public static final String MODE_TARGET_ID_KEY = "sins_ten_mode_target_id";

    public static final String NONE = "none";
    public static final String WALK = "walk";
    public static final String GRAB = "grab";
    public static final String IMPALE = "impale";
    public static final String WHIRLWIND = "whirlwind";
    public static final String SHIELD = "shield";
    public static final String SLAM = "slam";

    public static void set(ServerPlayer player, String mode, int durationTicks) {
        player.getPersistentData().putString(MODE_KEY, mode);
        player.getPersistentData().putInt(MODE_END_KEY, player.tickCount + durationTicks);
    }

    public static void set(ServerPlayer player, String mode, int durationTicks, int targetId) {
        set(player, mode, durationTicks);
        player.getPersistentData().putInt(MODE_TARGET_ID_KEY, targetId);
    }

    public static String get(ServerPlayer player) {
        if (!player.getPersistentData().contains(MODE_KEY)) return NONE;
        return player.getPersistentData().getString(MODE_KEY);
    }

    public static boolean active(ServerPlayer player) {
        String mode = get(player);
        if (NONE.equals(mode)) return false;

        int end = player.getPersistentData().getInt(MODE_END_KEY);
        if (player.tickCount >= end) {
            clear(player);
            return false;
        }
        return true;
    }

    public static int getTargetId(ServerPlayer player) {
        return player.getPersistentData().getInt(MODE_TARGET_ID_KEY);
    }

    public static void clear(ServerPlayer player) {
        player.getPersistentData().putString(MODE_KEY, NONE);
        player.getPersistentData().putInt(MODE_END_KEY, 0);
        player.getPersistentData().putInt(MODE_TARGET_ID_KEY, 0);
    }
}