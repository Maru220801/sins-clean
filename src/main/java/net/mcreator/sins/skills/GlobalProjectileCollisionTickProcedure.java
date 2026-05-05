package net.mcreator.sins.skills;

import net.mcreator.sins.SinsMod;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import java.lang.reflect.Method;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Глобальная проверка столкновений снарядов
 * Может вызываться вручную и автоматически по тикам уровня.
 */
@EventBusSubscriber(modid = SinsMod.MODID)
public class GlobalProjectileCollisionTickProcedure {

    // Настройки коллизии
    private static final double PLAYER_SCAN_RADIUS = 96.0; // Радиус сбора снарядов вокруг игроков
    private static final double COLLISION_DISTANCE_MIN = 1.2; // Минимальная дистанция столкновения
    private static final double COLLISION_DISTANCE_MULTIPLIER = 1.35; // Усиление виртуального радиуса
    private static final double VISUAL_RADIUS_COEF = 0.75; // Влияние визуального scale на виртуальный радиус
    private static final double SPEED_PAD_COEF = 0.35; // Добавка для быстрых снарядов
    private static final int CHECK_INTERVAL = 2;           // Проверка каждые 2 тика
    private static final int MAX_PROJECTILES_PER_TICK = 256; // Жесткий лимит защиты от лагов
    private static final float DRAW_THRESHOLD = 0.05f;      // 0-5%: ничья
    private static final float DOMINATE_THRESHOLD = 0.70f;  // 70%+: сильный не замедляется
    private static final String TAG_SLOW_TICKS = "ProjectileCollisionSlowTicks";
    private static final String TAG_SLOW_FACTOR = "ProjectileCollisionSlowFactor";
    private static final String TAG_HP_CURRENT = "CollisionHPCurrent";
    private static final String TAG_HP_MAX = "CollisionHPMax";

    @SubscribeEvent
    public static void onLevelTick(LevelTickEvent.Post event) {
        if (event.getLevel() instanceof ServerLevel serverLevel) {
            execute(serverLevel);
        }
    }

    public static void execute(ServerLevel world) {
        if (world == null || world.isClientSide()) {
            return;
        }

        // Пропускаем каждый второй тик для производительности
        long currentTick = world.getGameTime();
        if (currentTick % CHECK_INTERVAL != 0) {
            return;
        }

        // Собираем снаряды только вокруг активных игроков, а не по всей карте.
        List<Projectile> projectiles = collectProjectilesNearPlayers(world);
        if (projectiles.size() < 2) return;

        // Применяем накопленное замедление. Это помогает даже при несоответствии визуального размера.
        for (Projectile projectile : projectiles) {
            applySlowTick(projectile);
        }

        // Проверяем каждый снаряд с каждым
        for (int i = 0; i < projectiles.size(); i++) {
            Projectile proj1 = projectiles.get(i);

            for (int j = i + 1; j < projectiles.size(); j++) {
                Projectile proj2 = projectiles.get(j);

                // Проверяем коллизию
                checkCollision(world, proj1, proj2);
            }
        }
    }

    private static List<Projectile> collectProjectilesNearPlayers(ServerLevel world) {
        List<Projectile> out = new ArrayList<>();
        Set<Integer> seenIds = new HashSet<>();

        for (ServerPlayer player : world.players()) {
            AABB area = player.getBoundingBox().inflate(PLAYER_SCAN_RADIUS);
            List<Projectile> near = world.getEntitiesOfClass(Projectile.class, area);

            for (Projectile p : near) {
                if (p == null || p.isRemoved()) continue;
                if (!seenIds.add(p.getId())) continue;
                out.add(p);

                // Ограничиваем объем работы на тик при массовом спаме.
                if (out.size() >= MAX_PROJECTILES_PER_TICK) {
                    return out;
                }
            }
        }

        return out;
    }

    private static void checkCollision(ServerLevel world, Projectile proj1, Projectile proj2) {
        // Пропускаем если один из снарядов уничтожен
        if (proj1.isRemoved() || proj2.isRemoved()) {
            return;
        }

        // Не сталкиваем снаряды одного владельца
        if (proj1.getOwner() != null && proj1.getOwner() == proj2.getOwner()) {
            return;
        }

        // Союзные владельцы не сталкиваются.
        if (isAllied(proj1.getOwner(), proj2.getOwner())) {
            return;
        }

        // Считаем дистанцию между центрами
        double distance = proj1.position().distanceTo(proj2.position());

        // Динамическая дистанция столкновения: зависит от реального размера и скорости.
        double collisionDistance = dynamicCollisionDistance(proj1, proj2);
        if (distance >= collisionDistance) {
            return;
        }

        boolean magical1 = ProjectilePowerRegistry.isRegistered(proj1);
        boolean magical2 = ProjectilePowerRegistry.isRegistered(proj2);

        // Обычный vs обычный - не трогаем
        if (!magical1 && !magical2) {
            return;
        }

        // Магический vs обычный - обычный отлетает/замедляется
        if (magical1 != magical2) {
            Projectile magical = magical1 ? proj1 : proj2;
            Projectile normal = magical1 ? proj2 : proj1;

            normal.setDeltaMovement(normal.getDeltaMovement().scale(-0.35));
            queueSlow(magical, 2, 0.9f);
            return;
        }

        // Получаем силу снарядов
        float power1 = ProjectilePowerRegistry.getPower(proj1);
        float power2 = ProjectilePowerRegistry.getPower(proj2);

        // Считаем разницу в силе
        float maxPower = Math.max(power1, power2);
        if (maxPower <= 0.0001f) return;
        float diffPercent = Math.abs(power1 - power2) / maxPower;

        // Определяем результат
        CollisionResult result;
        if (diffPercent < DRAW_THRESHOLD) {
            // Ничья (0-5% разница) - оба взрываются
            result = CollisionResult.draw(proj1, proj2);
        } else if (diffPercent < DOMINATE_THRESHOLD) {
            // Победа (5-70% разница) - слабый взрывается, сильный замедляется
            // Замедление = половина разницы в процентах:
            // 40% разницы -> 20% замедления (factor 0.8)
            Projectile winner = power1 > power2 ? proj1 : proj2;
            Projectile loser = power1 > power2 ? proj2 : proj1;
            float slowFactor = 1.0f - (diffPercent / 2.0f);
            result = CollisionResult.win(winner, loser, slowFactor);
        } else {
            // Доминирование (70%+ разница) - слабый взрывается, сильный без замедления
            Projectile winner = power1 > power2 ? proj1 : proj2;
            Projectile loser = power1 > power2 ? proj2 : proj1;
            result = CollisionResult.win(winner, loser, 1.0f);
        }

        // Снарядная "прочность": даже победитель получает урон от коллизии.
        // Это позволяет снести очень сильный снаряд серией 3-5 сильных попаданий.
        if (result.outcome() == CollisionResult.Outcome.WIN) {
            Projectile winner = result.winner();
            Projectile loser = result.loser();
            if (winner != null && loser != null && !winner.isRemoved() && !loser.isRemoved()) {
                float maxHpWinner = getOrInitMaxHp(winner);
                float winnerHpDamagePercent = (float) (0.08 + (1.0 - diffPercent) * 0.30); // 70% diff -> ~17%
                winnerHpDamagePercent = Math.max(0.08f, Math.min(0.38f, winnerHpDamagePercent));
                applyCollisionDamage(winner, maxHpWinner * winnerHpDamagePercent);

                // Проигравший в WIN-сценарии всегда уничтожается по ТЗ.
                setCurrentHp(loser, 0.0f);
            }
        }

        // Применяем результат
        applyCollisionResult(world, result);
    }

    private static void applyCollisionResult(ServerLevel world, CollisionResult result) {
        if (result.outcome() == CollisionResult.Outcome.DRAW) {
            // Ничья - оба уничтожаются
            if (result.proj1() != null && !result.proj1().isRemoved()) {
                destroyWithImpact(result.proj1());
            }
            if (result.proj2() != null && !result.proj2().isRemoved()) {
                destroyWithImpact(result.proj2());
            }
        } else if (result.outcome() == CollisionResult.Outcome.WIN) {
            // Победа - слабый уничтожается
            if (result.loser() != null && !result.loser().isRemoved()) {
                destroyWithImpact(result.loser());
            }

            // Если победитель уже потерял всю "прочность" от серии столкновений — тоже взрываем.
            if (result.winner() != null && !result.winner().isRemoved()) {
                if (getCurrentHp(result.winner()) <= 0.001f) {
                    destroyWithImpact(result.winner());
                    return;
                }
            }

            // Замедляем победителя если нужно
            if (result.winner() != null && !result.winner().isRemoved() && result.slowFactor() < 1.0f) {
                // Ставим замедление на несколько тиков, чтобы эффект был заметен.
                // Применяем замедление сразу и закрепляем его на несколько тиков.
                result.winner().setDeltaMovement(result.winner().getDeltaMovement().scale(Math.max(0.10f, result.slowFactor())));
                queueSlow(result.winner(), 8, result.slowFactor());
            }
        }
    }

    private static double dynamicCollisionDistance(Projectile a, Projectile b) {
        // Физический хитбокс оставляем «как у стрелы», а для столкновений используем виртуальный радиус.
        double radiusA = readVirtualCollisionRadius(a);
        double radiusB = readVirtualCollisionRadius(b);
        double speedPad = (a.getDeltaMovement().length() + b.getDeltaMovement().length()) * SPEED_PAD_COEF;
        return Math.max(COLLISION_DISTANCE_MIN, (radiusA + radiusB) * COLLISION_DISTANCE_MULTIPLIER + speedPad);
    }

    private static double readVirtualCollisionRadius(Projectile projectile) {
        if (projectile == null) return 0.35;

        // Явный override: если снаряд задает готовый виртуальный радиус, используем его.
        if (projectile.getPersistentData().contains("CollisionVirtualRadius")) {
            return Math.max(0.2, projectile.getPersistentData().getDouble("CollisionVirtualRadius"));
        }

        // База радиуса задается вручную в projectile/procedure.
        double baseRadius = projectile.getPersistentData().contains("CollisionBaseRadius")
            ? projectile.getPersistentData().getDouble("CollisionBaseRadius")
            : 0.35;

        // Визуальный масштаб также задается вручную и влияет только на виртуальную коллизию.
        double visualScale = projectile.getPersistentData().contains("CollisionVisualScale")
            ? projectile.getPersistentData().getDouble("CollisionVisualScale")
            : 1.0;

        double extraRadius = Math.max(0.0, visualScale - 1.0) * VISUAL_RADIUS_COEF;
        return Math.max(0.2, baseRadius + extraRadius);
    }

    private static void queueSlow(Projectile projectile, int ticks, float factor) {
        if (projectile == null || projectile.isRemoved()) return;
        int oldTicks = projectile.getPersistentData().getInt(TAG_SLOW_TICKS);
        float oldFactor = projectile.getPersistentData().contains(TAG_SLOW_FACTOR)
            ? projectile.getPersistentData().getFloat(TAG_SLOW_FACTOR)
            : 1.0f;

        projectile.getPersistentData().putInt(TAG_SLOW_TICKS, Math.max(oldTicks, ticks));
        projectile.getPersistentData().putFloat(TAG_SLOW_FACTOR, Math.min(oldFactor, factor));
    }

    private static void applySlowTick(Projectile projectile) {
        if (projectile == null || projectile.isRemoved()) return;
        int ticks = projectile.getPersistentData().getInt(TAG_SLOW_TICKS);
        if (ticks <= 0) return;

        float factor = projectile.getPersistentData().contains(TAG_SLOW_FACTOR)
            ? projectile.getPersistentData().getFloat(TAG_SLOW_FACTOR)
            : 1.0f;

        if (factor < 0.999f) {
            projectile.setDeltaMovement(projectile.getDeltaMovement().scale(Math.max(0.10f, factor)));
        }

        projectile.getPersistentData().putInt(TAG_SLOW_TICKS, ticks - 1);
        if (ticks - 1 <= 0) {
            projectile.getPersistentData().remove(TAG_SLOW_FACTOR);
            projectile.getPersistentData().remove(TAG_SLOW_TICKS);
        }
    }

    private static float getOrInitMaxHp(Projectile projectile) {
        if (projectile == null) return 100.0f;

        var tag = projectile.getPersistentData();
        float maxHp;
        if (tag.contains("CollisionMaxHP")) {
            maxHp = (float) Math.max(20.0, tag.getDouble("CollisionMaxHP"));
        } else {
            // Дефолт: зависит от виртуального радиуса, чтобы крупные визуальные снаряды были "живучее".
            double vr = readVirtualCollisionRadius(projectile);
            maxHp = (float) (90.0 + vr * 55.0);
        }

        tag.putFloat(TAG_HP_MAX, maxHp);
        if (!tag.contains(TAG_HP_CURRENT)) {
            tag.putFloat(TAG_HP_CURRENT, maxHp);
        }
        return maxHp;
    }

    private static float getCurrentHp(Projectile projectile) {
        if (projectile == null) return 0.0f;
        var tag = projectile.getPersistentData();
        if (!tag.contains(TAG_HP_CURRENT)) {
            return getOrInitMaxHp(projectile);
        }
        return tag.getFloat(TAG_HP_CURRENT);
    }

    private static void setCurrentHp(Projectile projectile, float hp) {
        if (projectile == null) return;
        float maxHp = getOrInitMaxHp(projectile);
        projectile.getPersistentData().putFloat(TAG_HP_CURRENT, Math.max(0.0f, Math.min(maxHp, hp)));
    }

    private static void applyCollisionDamage(Projectile projectile, float damage) {
        if (projectile == null || projectile.isRemoved()) return;
        if (damage <= 0.0f) return;
        float current = getCurrentHp(projectile);
        setCurrentHp(projectile, current - damage);
    }

    private static boolean isAllied(Entity a, Entity b) {
        if (!(a instanceof LivingEntity la) || !(b instanceof LivingEntity lb)) return false;

        // Party из PlayerVariables
        if (la instanceof Player pa && lb instanceof Player pb) {
            var va = pa.getData(net.mcreator.sins.network.SinsModVariables.PLAYER_VARIABLES);
            var vb = pb.getData(net.mcreator.sins.network.SinsModVariables.PLAYER_VARIABLES);
            if (va.In_party && vb.In_party && va.party_id != null && !va.party_id.isEmpty() && va.party_id.equals(vb.party_id)) {
                return true;
            }
        }

        var teamA = la.level().getScoreboard().getPlayersTeam(la instanceof Player p ? p.getGameProfile().getName() : la.getStringUUID());
        var teamB = lb.level().getScoreboard().getPlayersTeam(lb instanceof Player p ? p.getGameProfile().getName() : lb.getStringUUID());
        return teamA != null && teamB != null && teamA.getName().equals(teamB.getName());
    }

    // Пытаемся вызвать логику «как при реальном импакте»:
    // 1) explodeAt(x,y,z)
    // 2) detonate()
    // 3) explode()
    // 4) onHitBlock(BlockHitResult)
    // 5) fallback discard()
    private static void destroyWithImpact(Projectile projectile) {
        try {
            Method explodeAt = projectile.getClass().getDeclaredMethod("explodeAt", double.class, double.class, double.class);
            explodeAt.setAccessible(true);
            explodeAt.invoke(projectile, projectile.getX(), projectile.getY(), projectile.getZ());
            return;
        } catch (Exception ignored) {
            // Не у всех снарядов есть explodeAt
        }

        try {
            Method detonate = projectile.getClass().getDeclaredMethod("detonate");
            detonate.setAccessible(true);
            detonate.invoke(projectile);
            return;
        } catch (Exception ignored) {
            // Не у всех снарядов есть detonate
        }

        try {
            Method explode = projectile.getClass().getDeclaredMethod("explode");
            explode.setAccessible(true);
            explode.invoke(projectile);
            return;
        } catch (Exception ignored) {
            // Не у всех снарядов есть explode
        }

        try {
            Method onHitBlock = projectile.getClass().getDeclaredMethod("onHitBlock", BlockHitResult.class);
            onHitBlock.setAccessible(true);
            Vec3 pos = projectile.position();
            BlockPos blockPos = BlockPos.containing(pos);
            BlockHitResult syntheticHit = new BlockHitResult(pos, Direction.UP, blockPos, false);
            onHitBlock.invoke(projectile, syntheticHit);
            return;
        } catch (Exception ignored) {
            // Если и onHitBlock нет - оставляем fallback
        }

        projectile.discard();
    }
}
