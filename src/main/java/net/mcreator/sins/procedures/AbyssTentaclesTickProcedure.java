package net.mcreator.sins.procedures;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.util.AbyssSpikeCurve;
import net.mcreator.sins.util.AbyssTentacleMath;
import net.mcreator.sins.util.SkillLevelUtil;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.*;
import java.util.stream.Collectors;

public class AbyssTentaclesTickProcedure {

    public static final float ATTACH_Y_DOWN = 0.38F;
    public static final float ATTACH_Z_BACK = 0.145F;

    private static final int SMALL_DURATION = 25;
    private static final int SMALL_EXTEND_TICKS = 4;

    private static final int GIGA_DURATION = 12;
    private static final int GIGA_EXTEND_TICKS = 6;

    private static final int AUTO_INTERVAL = 14;
    public static final double AUTO_RANGE = 8.0;

    private static final int MAX_TARGETS_PER_SMALL_VOLLEY = 6;

    private static final float PIERCE_EXTRA_SMALL = 1.15F;
    private static final float PIERCE_EXTRA_GIGA  = 2.60F;

    private static final float SMALL_START_RADIUS = 0.14F;

    private static final float REGEN_PER_TICK = 0.05F;
    private static final int MAX_TENTACLES = 10;

    public static void execute(LevelAccessor world, Entity entity) {
        if (!(entity instanceof ServerPlayer player)) return;

        var v = player.getData(SinsModVariables.PLAYER_VARIABLES);
        if (!v.AbyssTentaclesActive) return;

        // тики интерцепта (для визуала)
        if ((int) v.AbyssInterceptTicks > 0) {
            v.AbyssInterceptTicks = (int) v.AbyssInterceptTicks - 1;
            if ((int) v.AbyssInterceptTicks <= 0) {
                v.AbyssInterceptTicks = 0;
                v.AbyssInterceptProjectileId = 0;
            }
        }

        int lvl = SkillLevelUtil.getLevel(player, "abyss_tentacles", 1);
        lvl = Mth.clamp(lvl, 1, 20);

        float maxHp = computeTentacleMaxHp(player, lvl);
        if (v.AbyssTentacleMaxHp <= 0) v.AbyssTentacleMaxHp = maxHp;
        v.AbyssTentacleMaxHp = Math.max(v.AbyssTentacleMaxHp, maxHp);

        regenAll(v);

        int countByLevel = getSpikeCount(lvl);
        int alive = countAlive(v, countByLevel);
        int count = Math.min(countByLevel, alive);

        int gigaLvl = SkillLevelUtil.getLevel(player, "abyss_tentacles_giga", 0);

        if ((int) v.AbyssSpikesTicks <= 0 && (int) v.AbyssSpikesGigaTicks <= 0) {
            if (player.tickCount % AUTO_INTERVAL == 0 && count > 0) {
                LivingEntity t = findNearestEnemy(world, player, AUTO_RANGE);
                if (t != null) startSmallVolley(v, t.getId());
            }
        }

        // малый залп — ТОЛЬКО ТАЙМЕР, урон через AbyssTentacleServerHandler
        if ((int) v.AbyssSpikesTicks > 0) {
            int ticks = (int) v.AbyssSpikesTicks;
            
            // УРОН ОТКЛЮЧЕН — теперь через реальный хитбокс
            // int age = SMALL_DURATION - ticks;
            // if (age == SMALL_EXTEND_TICKS && count > 0) {
            //     doSmallHitVolley(...);
            // }

            ticks--;
            v.AbyssSpikesTicks = ticks;
            if (ticks <= 0) v.AbyssSpikesTargetId = 0;
        }

        // гига — ТОЛЬКО ТАЙМЕР, урон через AbyssTentacleServerHandler
        if ((int) v.AbyssSpikesGigaTicks > 0) {
            int ticks = (int) v.AbyssSpikesGigaTicks;
            int age = GIGA_DURATION - ticks;

            if (age == 0) {
                if (gigaLvl >= 5) {
                    if ((int) v.AbyssSpikesTicks <= 0 && count > 0) {
                        LivingEntity t = findById(world, player, (int) v.AbyssSpikesGigaTargetId, 16);
                        if (t != null) startSmallVolley(v, t.getId());
                    }
                } else {
                    v.AbyssSpikesTicks = 0;
                    v.AbyssSpikesTargetId = 0;
                }
            }

            // УРОН ОТКЛЮЧЕН — теперь через реальный хитбокс
            // if (age == GIGA_EXTEND_TICKS) {
            //     doGigaHit(...);
            // }

            ticks--;
            v.AbyssSpikesGigaTicks = ticks;
            if (ticks <= 0) v.AbyssSpikesGigaTargetId = 0;
        }

        v.markSyncDirty();
    }

    public static int getSpikeCount(int level) {
        level = Mth.clamp(level, 1, 20);
        return Math.min(10, 2 + 2 * (level / 5));
    }

    public static float computeUnitDamage(ServerPlayer p, SinsModVariables.PlayerVariables v, int lvl) {
        float atk = (float) p.getAttributeValue(Attributes.ATTACK_DAMAGE);
        float mp = (float) v.MagicPower;
        return 2.8f + lvl * 0.42f + mp * 0.22f + atk * 0.10f;
    }

    public static float computeGigaDamage(ServerPlayer p, SinsModVariables.PlayerVariables v, int lvl) {
        float atk = (float) p.getAttributeValue(Attributes.ATTACK_DAMAGE);
        float mp = (float) v.MagicPower;
        return 11.0f + lvl * 0.75f + mp * 0.40f + atk * 0.20f;
    }

    private static float computeTentacleMaxHp(ServerPlayer p, int lvl) {
        float atk = (float) p.getAttributeValue(Attributes.ATTACK_DAMAGE);
        return 16.0f + lvl * 1.10f + atk * 1.50f;
    }

    private static void regenAll(SinsModVariables.PlayerVariables v) {
        float max = (float) v.AbyssTentacleMaxHp;
        if (max <= 0) return;
        for (int i = 1; i <= MAX_TENTACLES; i++) {
            double hp = getHp(v, i);
            if (hp < max) {
                hp = Math.min(max, hp + REGEN_PER_TICK);
                setHp(v, i, hp);
            }
        }
    }

    public static int countAlive(SinsModVariables.PlayerVariables v, int limit) {
        int alive = 0;
        for (int i = 1; i <= Math.min(limit, MAX_TENTACLES); i++) {
            if (getHp(v, i) > 0.001) alive++;
        }
        return alive;
    }

    public static double getShieldCost(ServerPlayer player) {
        var v = player.getData(SinsModVariables.PLAYER_VARIABLES);
        int lvl = SkillLevelUtil.getLevel(player, "abyss_tentacles", 1);
        lvl = Mth.clamp(lvl, 1, 20);
        return computeUnitDamage(player, v, lvl);
    }

    public static boolean consumeTentacleHp(ServerPlayer player, double amount) {
        if (player == null) return false;
        var v = player.getData(SinsModVariables.PLAYER_VARIABLES);
        if (!v.AbyssTentaclesActive) return false;

        int best = -1;
        double bestHp = 0;
        for (int i = 1; i <= MAX_TENTACLES; i++) {
            double hp = getHp(v, i);
            if (hp > bestHp) { bestHp = hp; best = i; }
        }
        if (best < 0 || bestHp <= 0.001) return false;

        setHp(v, best, Math.max(0.0, bestHp - amount));
        v.markSyncDirty();
        return true;
    }

    public static void startSmallVolley(SinsModVariables.PlayerVariables v, int targetId) {
        v.AbyssSpikesTicks = SMALL_DURATION;
        v.AbyssSpikesVolleyId = (int) v.AbyssSpikesVolleyId + 1;
        v.AbyssSpikesTargetId = targetId;
    }

    public static void startGigaVolley(ServerPlayer player, LivingEntity target) {
        var v = player.getData(SinsModVariables.PLAYER_VARIABLES);
        v.AbyssSpikesGigaTicks = GIGA_DURATION;
        v.AbyssSpikesGigaVolleyId = (int) v.AbyssSpikesGigaVolleyId + 1;
        v.AbyssSpikesGigaTargetId = target.getId();
        v.markSyncDirty();
    }

    public static void triggerTentacleAttack(ServerPlayer player, LivingEntity target, boolean strong) {
        if (player == null || target == null) return;
        if (strong) startGigaVolley(player, target);
        else {
            var v = player.getData(SinsModVariables.PLAYER_VARIABLES);
            startSmallVolley(v, target.getId());
            v.markSyncDirty();
        }
    }

    public static LivingEntity findNearestEnemy(LevelAccessor world, ServerPlayer player, double radius) {
        List<LivingEntity> list = findEnemiesSorted(world, player, radius);
        return list.isEmpty() ? null : list.get(0);
    }

    public static List<LivingEntity> findEnemiesSorted(LevelAccessor world, ServerPlayer player, double radius) {
        AABB box = player.getBoundingBox().inflate(radius);
        return world.getEntitiesOfClass(LivingEntity.class, box, e ->
            e != player && e.isAlive() && e.isPickable() && !isSameTeam(player, e)
        ).stream().sorted(Comparator.comparingDouble(e -> e.distanceTo(player))).collect(Collectors.toList());
    }

    private static LivingEntity findById(LevelAccessor world, ServerPlayer player, int id, double range) {
        if (id == 0) return null;
        return world.getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(range), e -> e.getId() == id)
            .stream().findFirst().orElse(null);
    }

    private static boolean isSameTeam(Entity a, Entity b) {
        var ta = a.getTeam();
        var tb = b.getTeam();
        if (ta == null || tb == null) return false;
        return ta.getName().equals(tb.getName());
    }

    public static double getHp(SinsModVariables.PlayerVariables v, int i) {
        return switch (i) {
            case 1 -> v.AbyssTentacleHp1;
            case 2 -> v.AbyssTentacleHp2;
            case 3 -> v.AbyssTentacleHp3;
            case 4 -> v.AbyssTentacleHp4;
            case 5 -> v.AbyssTentacleHp5;
            case 6 -> v.AbyssTentacleHp6;
            case 7 -> v.AbyssTentacleHp7;
            case 8 -> v.AbyssTentacleHp8;
            case 9 -> v.AbyssTentacleHp9;
            case 10 -> v.AbyssTentacleHp10;
            default -> 0;
        };
    }

    private static void setHp(SinsModVariables.PlayerVariables v, int i, double val) {
        switch (i) {
            case 1 -> v.AbyssTentacleHp1 = val;
            case 2 -> v.AbyssTentacleHp2 = val;
            case 3 -> v.AbyssTentacleHp3 = val;
            case 4 -> v.AbyssTentacleHp4 = val;
            case 5 -> v.AbyssTentacleHp5 = val;
            case 6 -> v.AbyssTentacleHp6 = val;
            case 7 -> v.AbyssTentacleHp7 = val;
            case 8 -> v.AbyssTentacleHp8 = val;
            case 9 -> v.AbyssTentacleHp9 = val;
            case 10 -> v.AbyssTentacleHp10 = val;
        }
    }
}