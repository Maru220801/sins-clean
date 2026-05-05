package net.mcreator.sins;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;

public final class AbyssTentaclePersistent {
    private AbyssTentaclePersistent() {}

    public static final String ROOT = "sins_abyss_tentacles";

    private static CompoundTag root(Player player) {
        CompoundTag data = player.getPersistentData();
        if (!data.contains(ROOT)) {
            data.put(ROOT, new CompoundTag());
        }
        return data.getCompound(ROOT);
    }

    public static void initHp(Player player, int count, double hp) {
        CompoundTag root = root(player);
        root.putInt("count", count);
        root.putDouble("maxHp", hp);

        CompoundTag hpTag = new CompoundTag();
        for (int i = 0; i < count; i++) {
            hpTag.putDouble("hp_" + i, hp);
        }
        root.put("hp", hpTag);
    }

    public static int getCount(Player player) {
        return root(player).getInt("count");
    }

    public static double getMaxHp(Player player) {
        return root(player).getDouble("maxHp");
    }

    public static double getHp(Player player, int index) {
        CompoundTag root = root(player);
        if (!root.contains("hp")) return 0;
        CompoundTag hpTag = root.getCompound("hp");
        return hpTag.getDouble("hp_" + index);
    }

    public static void setHp(Player player, int index, double hp) {
        CompoundTag root = root(player);
        CompoundTag hpTag = root.getCompound("hp");
        hpTag.putDouble("hp_" + index, hp);
        root.put("hp", hpTag);
    }

    public static int countAlive(Player player) {
        int count = getCount(player);
        int alive = 0;
        for (int i = 0; i < count; i++) {
            if (getHp(player, i) > 0) alive++;
        }
        return alive;
    }

    public static void clear(Player player) {
        player.getPersistentData().remove(ROOT);
    }
}