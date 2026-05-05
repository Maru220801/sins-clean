package net.mcreator.sins.skills.fairy;

import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public final class FairyWeaponSystem {

    public enum SpearType {
        NONE(0), VERDANT(1), ABYSS(2);
        public final int id;
        SpearType(int id) { this.id = id; }
        public static SpearType byId(int id) {
            for (SpearType t : values()) if (t.id == id) return t;
            return NONE;
        }
    }

    public enum WeaponType {
        NONE(0), DREVESWORD(1), CHASTIEFOL(2);
        public final int id;
        WeaponType(int id) { this.id = id; }
        public static WeaponType byId(int id) {
            for (WeaponType t : values()) if (t.id == id) return t;
            return NONE;
        }
    }

    public enum Quest {
        KILL_DEMONS, KILL_ELITES, SPEND_MANA, HEART_READING,
        CHLORO_HITS, SHAPESHIFT_TICKS, WATER_HITS,
        NO_DEATH_RUN, KILL_BOSSES, TREE_RITUAL
    }

    private static final String PFX = "sins_fairy_";
    private static final String K_INIT = PFX + "init";
    private static final String K_PHASE = PFX + "phase";
    private static final String K_SAPLING = PFX + "sapling";
    private static final String K_SPROUT = PFX + "sprout";
    private static final String K_SPEAR = PFX + "spear";
    private static final String K_WEAPON_LVL = PFX + "weapon_lvl";
    private static final String K_RELIC_SURGE_UNTIL = PFX + "relic_surge_until";
    private static final String K_RELIC_CD_UNTIL = PFX + "relic_cd_until";

    private FairyWeaponSystem() {}

    public static boolean isFairy(Player p) {
        if (p == null) return false;
        var v = p.getData(SinsModVariables.PLAYER_VARIABLES);
        return v.Fairy >= 1;
    }

    public static void initIfNeeded(Player p) {
        if (p == null || !isFairy(p)) return;
        var tag = p.getPersistentData();
        if (tag.getBoolean(K_INIT)) return;
        tag.putBoolean(K_INIT, true);
        tag.putInt(K_PHASE, 1);
        tag.putBoolean(K_SAPLING, false);
        tag.putBoolean(K_SPROUT, false);
        tag.putInt(K_SPEAR, SpearType.NONE.id);
        tag.putInt(K_WEAPON_LVL, 0);
        tag.putLong(K_RELIC_SURGE_UNTIL, 0L);
        tag.putLong(K_RELIC_CD_UNTIL, 0L);
    }

    public static int getBasePhase(Player p) {
        if (p == null) return 1;
        return Mth.clamp(p.getPersistentData().getInt(K_PHASE), 1, 4);
    }

    public static int getEffectivePhase(Player p) {
        if (p == null) return 1;
        int base = getBasePhase(p);
        long now = p.level().getGameTime();
        long surgeUntil = p.getPersistentData().getLong(K_RELIC_SURGE_UNTIL);
        return now < surgeUntil ? Math.min(4, base + 1) : base;
    }

    public static SpearType getSpear(Player p) {
        if (p == null) return SpearType.NONE;
        return SpearType.byId(p.getPersistentData().getInt(K_SPEAR));
    }

    public static int getWeaponLevel(Player p) {
        if (p == null) return 0;
        return Mth.clamp(p.getPersistentData().getInt(K_WEAPON_LVL), 0, 10);
    }

    public static boolean hasSapling(Player p) { return p != null && p.getPersistentData().getBoolean(K_SAPLING); }
    public static boolean hasSprout(Player p) { return p != null && p.getPersistentData().getBoolean(K_SPROUT); }

    public static void addQuestProgress(Player p, Quest q, int add) {
        if (p == null || q == null || add <= 0) return;
    }

    public static boolean claimSapling(Player p) {
        if (p == null || !isFairy(p)) return false;
        initIfNeeded(p);
        if (hasSapling(p)) return false;
        p.getPersistentData().putBoolean(K_SAPLING, true);
        return true;
    }

    public static boolean growSprout(Player p, int manaCost) {
        if (p == null || !isFairy(p)) return false;
        initIfNeeded(p);
        if (!hasSapling(p) || hasSprout(p)) return false;
        var vars = p.getData(SinsModVariables.PLAYER_VARIABLES);
        if (vars.Minmana < manaCost) return false;
        vars.Minmana = Math.max(0, vars.Minmana - manaCost);
        vars.markSyncDirty();
        p.getPersistentData().putBoolean(K_SPROUT, true);
        p.getPersistentData().putInt(K_PHASE, 2);
        assignSpearOnce(p);
        return true;
    }

    public static void assignSpearOnce(Player p) {
        if (p == null || getSpear(p) != SpearType.NONE) return;
        p.getPersistentData().putInt(K_SPEAR, p.level().getRandom().nextBoolean() ? SpearType.VERDANT.id : SpearType.ABYSS.id);
    }

    public static boolean levelUpWeapon(Player p) {
        if (p == null || !hasSprout(p)) return false;
        int lvl = getWeaponLevel(p);
        if (lvl >= 10) return false;
        p.getPersistentData().putInt(K_WEAPON_LVL, lvl + 1);
        return true;
    }

    public static boolean trueAwaken(Player p) {
        if (p == null || getBasePhase(p) != 2 || getWeaponLevel(p) < 10) return false;
        p.getPersistentData().putInt(K_PHASE, 3);
        return true;
    }

    public static boolean enhancedAwaken(Player p) {
        if (p == null || getBasePhase(p) != 3) return false;
        p.getPersistentData().putInt(K_PHASE, 4);
        return true;
    }

    public static boolean activateRelic(Player p) {
        if (p == null || getBasePhase(p) != 2) return false;
        long now = p.level().getGameTime();
        if (now < p.getPersistentData().getLong(K_RELIC_CD_UNTIL)) return false;
        p.getPersistentData().putLong(K_RELIC_SURGE_UNTIL, now + 30L * 20L);
        p.getPersistentData().putLong(K_RELIC_CD_UNTIL, now + 75L * 20L);
        return true;
    }

    public static boolean relicDebuffActive(Player p) {
        if (p == null) return false;
        long now = p.level().getGameTime();
        long surge = p.getPersistentData().getLong(K_RELIC_SURGE_UNTIL);
        long cd = p.getPersistentData().getLong(K_RELIC_CD_UNTIL);
        return now >= surge && now < cd;
    }

    public static void tick(Player p) {
        if (p == null || p.level().isClientSide() || !isFairy(p)) return;
        initIfNeeded(p);
        if (relicDebuffActive(p) && p.tickCount % 20 == 0) {
            p.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 40, 2, false, false, true));
            p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1, false, false, true));
            p.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 40, 1, false, false, true));
        }
    }

    public static boolean canUseSkill(Player p, Set<String> tags) {
        if (p == null) return false;
        if (tags == null || tags.isEmpty()) return true;
        int phase = getEffectivePhase(p);
        SpearType spear = getSpear(p);
        if (tags.contains("fairy_phase_2") && phase < 2) return false;
        if (tags.contains("fairy_phase_3") && phase < 3) return false;
        if (tags.contains("fairy_phase_4") && phase < 4) return false;
        if (tags.contains("fairy_spear_verdant") && spear != SpearType.VERDANT) return false;
        if (tags.contains("fairy_spear_abyss") && spear != SpearType.ABYSS) return false;
        return true;
    }

    public static void loseSproutReset(Player p) {
        if (p == null) return;
        p.getPersistentData().putBoolean(K_SPROUT, false);
        p.getPersistentData().putInt(K_WEAPON_LVL, 0);
        p.getPersistentData().putInt(K_PHASE, 1);
        p.getPersistentData().putLong(K_RELIC_SURGE_UNTIL, 0L);
        p.getPersistentData().putLong(K_RELIC_CD_UNTIL, 0L);
    }
}
