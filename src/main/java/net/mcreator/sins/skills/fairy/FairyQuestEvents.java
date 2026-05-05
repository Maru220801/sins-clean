package net.mcreator.sins.skills.fairy;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public final class FairyQuestEvents {
    private FairyQuestEvents() {}

    public static void onManaSpent(Player player, int amount) {
        FairyWeaponSystem.addQuestProgress(player, FairyWeaponSystem.Quest.SPEND_MANA, Math.max(0, amount));
    }

    public static void onChloroHit(Player player, int hits) {
        FairyWeaponSystem.addQuestProgress(player, FairyWeaponSystem.Quest.CHLORO_HITS, Math.max(1, hits));
    }

    public static void onWaterHit(Player player, int hits) {
        FairyWeaponSystem.addQuestProgress(player, FairyWeaponSystem.Quest.WATER_HITS, Math.max(1, hits));
    }

    public static void onShapeshiftTick(Player player) {
        FairyWeaponSystem.addQuestProgress(player, FairyWeaponSystem.Quest.SHAPESHIFT_TICKS, 1);
    }

    public static void onNoDeathRunComplete(Player player) {
        FairyWeaponSystem.addQuestProgress(player, FairyWeaponSystem.Quest.NO_DEATH_RUN, 1);
    }

    public static void onTreeRitualComplete(Player player) {
        FairyWeaponSystem.addQuestProgress(player, FairyWeaponSystem.Quest.TREE_RITUAL, 1);
    }

    public static void onKill(Player killer, LivingEntity victim) {
        if (killer == null || victim == null) return;
        String path = victim.getType().builtInRegistryHolder().key().location().getPath();
        if (path.contains("demon")) {
            FairyWeaponSystem.addQuestProgress(killer, FairyWeaponSystem.Quest.KILL_DEMONS, 1);
        }
        if (victim.getMaxHealth() >= 40f || victim.getPersistentData().getBoolean("sins_elite")) {
            FairyWeaponSystem.addQuestProgress(killer, FairyWeaponSystem.Quest.KILL_ELITES, 1);
        }
        if (victim.getMaxHealth() >= 150f || victim.getPersistentData().getBoolean("sins_boss")) {
            FairyWeaponSystem.addQuestProgress(killer, FairyWeaponSystem.Quest.KILL_BOSSES, 1);
        }
    }
}