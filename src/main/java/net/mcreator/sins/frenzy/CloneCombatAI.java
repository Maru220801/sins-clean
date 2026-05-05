package net.mcreator.sins.frenzy;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.mcreator.sins.entity.PlayerCloneEntity;
import net.mcreator.sins.procedures.DashDirectionProcedure;

public class CloneCombatAI {

    // ─── Состояния боя ───
    public enum CombatState {
        IDLE,           // Следование за владельцем
        APPROACH,       // Сближение с целью
        STRAFE,         // Стрейф вокруг цели (как игрок)
        ATTACK,         // Атака
        DASH_FORWARD,   // Рывок к цели
        DASH_EVADE,     // Рывок уклонения
        RETREAT         // Отступление
    }

    private final PlayerCloneEntity clone;
    private CombatState state = CombatState.IDLE;

    // ─── Таймеры ───
    private int attackCooldown;
    private int dashCooldown;
    private int stateTimer;
    private int strafeChangeCd;

    // ─── Параметры стрейфа ───
    private int strafeDirection = 1;  // 1 = влево, -1 = вправо
    private boolean movingForward = true;

    // ─── Константы ───
    private static final int ATTACK_COOLDOWN_TICKS = 15;   // 0.75 сек
    private static final int DASH_COOLDOWN_TICKS = 60;     // 3 сек

    private static final double FOLLOW_DISTANCE = 5.0;
    private static final double APPROACH_DISTANCE = 6.0;
    private static final double ATTACK_DISTANCE = 3.0;
    private static final double RETREAT_DISTANCE = 2.0;

    private static final double FOLLOW_SPEED = 0.45;
    private static final double APPROACH_SPEED = 0.55;
    private static final double STRAFE_SPEED = 0.42;
    private static final double RETREAT_SPEED = 0.35;

    // ═══════════════════════════════════════════════════════
    // КОНСТРУКТОР
    // ═══════════════════════════════════════════════════════

    public CloneCombatAI(PlayerCloneEntity clone) {
        this.clone = clone;
    }

    public CombatState getState() {
        return state;
    }

    // ═══════════════════════════════════════════════════════
    // ГЛАВНЫЙ TICK
    // ═══════════════════════════════════════════════════════

    public void tick(Entity owner, LivingEntity target) {
        // Уменьшаем кулдауны
        if (attackCooldown > 0) attackCooldown--;
        if (dashCooldown > 0) dashCooldown--;
        if (strafeChangeCd > 0) strafeChangeCd--;
        stateTimer++;

        // Решаем какое состояние нужно
        CombatState newState = decideState(owner, target);

        // Если состояние изменилось
        if (newState != state) {
            onStateEnter(newState, target);
            state = newState;
            stateTimer = 0;
        }

        // Выполняем логику текущего состояния
        executeCurrentState(owner, target);

        // Автопрыжок через препятствия
        handleAutoJump();
    }

    // ═══════════════════════════════════════════════════════
    // ВЫБОР СОСТОЯНИЯ
    // ═══════════════════════════════════════════════════════

    private CombatState decideState(Entity owner, LivingEntity target) {
        // Нет цели — следуем за владельцем
        if (target == null || !target.isAlive()) {
            return CombatState.IDLE;
        }

        double dist = clone.distanceTo(target);

        // ─── УМНЫЕ РЫВКИ ───
        if (dashCooldown <= 0) {
            // Рывок к далёкой цели
            if (dist > 8 && dist < 16) {
                if (clone.getRandom().nextFloat() < 0.08f) {
                    return CombatState.DASH_FORWARD;
                }
            }

            // Рывок к убегающей цели
            if (dist > 6 && dist < 14 && isTargetMovingAway(target)) {
                if (clone.getRandom().nextFloat() < 0.15f) {
                    return CombatState.DASH_FORWARD;
                }
            }

            // Уклонение от атакующей цели
            if (dist < 4 && isTargetAttacking(target)) {
                if (clone.getRandom().nextFloat() < 0.35f) {
                    return CombatState.DASH_EVADE;
                }
            }

            // Случайный агрессивный рывок
            if (dist > 5 && dist < 12 && clone.getRandom().nextFloat() < 0.02f) {
                return CombatState.DASH_FORWARD;
            }
        }

        // ─── Обычная логика ───
        if (dist < RETREAT_DISTANCE) {
            return CombatState.RETREAT;
        }

        if (dist <= ATTACK_DISTANCE && attackCooldown <= 0) {
            return CombatState.ATTACK;
        }

        if (dist <= APPROACH_DISTANCE) {
            return CombatState.STRAFE;
        }

        return CombatState.APPROACH;
    }

    // ═══════════════════════════════════════════════════════
    // ВХОД В СОСТОЯНИЕ
    // ═══════════════════════════════════════════════════════

    private void onStateEnter(CombatState newState, LivingEntity target) {
        switch (newState) {
            case STRAFE -> {
                // Случайное направление стрейфа
                strafeDirection = clone.getRandom().nextBoolean() ? 1 : -1;
                movingForward = clone.getRandom().nextFloat() < 0.3f;
            }
            case DASH_FORWARD -> {
                executeDashForward(target);
            }
            case DASH_EVADE -> {
                executeDashEvade(target);
            }
        }
    }

    // ═══════════════════════════════════════════════════════
    // ВЫПОЛНЕНИЕ РЫВКОВ (ИСПОЛЬЗУЕМ ТВОЮ СИСТЕМУ!)
    // ═══════════════════════════════════════════════════════

    private void executeDashForward(LivingEntity target) {
        if (target == null) return;
        faceEntity(target);

        // Выбираем направление с небольшим случайным смещением
        String direction;
        float rand = clone.getRandom().nextFloat();

        if (rand < 0.7f) {
            direction = "forward";
        } else if (rand < 0.85f) {
            direction = "left";
        } else {
            direction = "right";
        }

        // ═══════════════════════════════════════════════════════
        // ВЫЗЫВАЕМ ТВОЮ ПРОЦЕДУРУ ДАША!
        // Клон = ServerPlayer, поэтому всё работает!
        // ═══════════════════════════════════════════════════════
        DashDirectionProcedure.execute(clone, direction);

        dashCooldown = DASH_COOLDOWN_TICKS;
    }

    private void executeDashEvade(LivingEntity target) {
        if (target == null) return;
        faceEntity(target);

        // Уклонение — в сторону или назад
        String direction;
        float rand = clone.getRandom().nextFloat();

        if (rand < 0.4f) {
            direction = "left";
        } else if (rand < 0.8f) {
            direction = "right";
        } else {
            direction = "backward";
        }

        DashDirectionProcedure.execute(clone, direction);

        dashCooldown = DASH_COOLDOWN_TICKS;
    }

    // ═══════════════════════════════════════════════════════
    // ЛОГИКА СОСТОЯНИЙ
    // ═══════════════════════════════════════════════════════

    private void executeCurrentState(Entity owner, LivingEntity target) {
        switch (state) {
            case IDLE -> tickIdle(owner);
            case APPROACH -> tickApproach(target);
            case STRAFE -> tickStrafe(target);
            case ATTACK -> tickAttack(target);
            case DASH_FORWARD, DASH_EVADE -> tickDash();
            case RETREAT -> tickRetreat(target);
        }
    }

    // ─── IDLE: следование за владельцем ───
    private void tickIdle(Entity owner) {
        double dist = clone.distanceTo(owner);
        faceEntity(owner);

        if (dist > FOLLOW_DISTANCE) {
            Vec3 dir = directionTo(owner).normalize();
            applyMovement(dir, FOLLOW_SPEED);
        } else {
            // Стоим рядом
            applyMovement(Vec3.ZERO, 0);
        }
    }

    // ─── APPROACH: сближение с целью ───
    private void tickApproach(LivingEntity target) {
        faceEntity(target);
        Vec3 dir = directionTo(target).normalize();
        applyMovement(dir, APPROACH_SPEED);
    }

    // ─── STRAFE: стрейф вокруг цели (как реальный игрок) ───
    private void tickStrafe(LivingEntity target) {
        faceEntity(target);
        double dist = clone.distanceTo(target);

        // Периодически меняем направление стрейфа
        if (strafeChangeCd <= 0) {
            if (clone.getRandom().nextFloat() < 0.25f) {
                strafeDirection *= -1;
            }
            if (clone.getRandom().nextFloat() < 0.15f) {
                movingForward = !movingForward;
            }
            strafeChangeCd = 15 + clone.getRandom().nextInt(25);
        }

        // Вычисляем направление движения
        Vec3 toTarget = directionTo(target).normalize();
        Vec3 sideVector = new Vec3(-toTarget.z, 0, toTarget.x).scale(strafeDirection);

        // Сколько двигаться вперёд/назад
        double forwardScale;
        if (dist > APPROACH_DISTANCE - 1) {
            forwardScale = 0.4;  // Подходим ближе
        } else if (dist < ATTACK_DISTANCE + 0.5) {
            forwardScale = -0.2; // Немного отходим
        } else {
            forwardScale = movingForward ? 0.15 : -0.1;
        }

        Vec3 moveDir = sideVector.add(toTarget.scale(forwardScale)).normalize();
        applyMovement(moveDir, STRAFE_SPEED);

        // Атакуем если в зоне поражения
        if (dist <= ATTACK_DISTANCE && attackCooldown <= 0) {
            performAttack(target);
        }
    }

    // ─── ATTACK: атака цели ───
    private void tickAttack(LivingEntity target) {
        faceEntity(target);
        double dist = clone.distanceTo(target);

        // Подходим ближе если нужно
        if (dist > ATTACK_DISTANCE) {
            Vec3 dir = directionTo(target).normalize();
            applyMovement(dir, APPROACH_SPEED * 0.8);
            return;
        }

        // Выполняем атаку
        if (attackCooldown <= 0) {
            performAttack(target);

            // Небольшой отскок после удара (как у реального игрока)
            Vec3 away = directionTo(target).normalize().scale(-0.25);
            clone.setDeltaMovement(clone.getDeltaMovement().add(away.x, 0, away.z));
            clone.hurtMarked = true;
        }
    }

    // ─── DASH: ожидание окончания рывка ───
    private void tickDash() {
        // Даш уже выполнен в onStateEnter, просто ждём
        if (stateTimer > 10) {
            state = CombatState.STRAFE;
            stateTimer = 0;
        }
    }

    // ─── RETREAT: отступление ───
    private void tickRetreat(LivingEntity target) {
        faceEntity(target);
        Vec3 away = directionTo(target).normalize().scale(-1);
        Vec3 side = new Vec3(-away.z, 0, away.x).scale(strafeDirection * 0.4);
        Vec3 moveDir = away.add(side).normalize();
        applyMovement(moveDir, RETREAT_SPEED);
    }

    // ═══════════════════════════════════════════════════════
    // АТАКА (с анимациями и трейлами!)
    // ═══════════════════════════════════════════════════════

    private void performAttack(LivingEntity target) {
        if (attackCooldown > 0) return;

        // swing() отправит пакет анимации всем игрокам
        clone.swing(InteractionHand.MAIN_HAND);

        // attack() вызовет все твои системы:
        // - Урон
        // - Трейлы меча
        // - PvP механики
        // - Комбо системы
        // Потому что clone это ServerPlayer!
        clone.attack(target);

        attackCooldown = ATTACK_COOLDOWN_TICKS;
    }

    // ═══════════════════════════════════════════════════════
    // ПРОВЕРКИ ПОВЕДЕНИЯ ЦЕЛИ
    // ═══════════════════════════════════════════════════════

    private boolean isTargetMovingAway(LivingEntity target) {
        Vec3 toTarget = target.position().subtract(clone.position()).normalize();
        Vec3 targetVelocity = target.getDeltaMovement();

        if (targetVelocity.horizontalDistanceSqr() < 0.01) {
            return false;
        }

        Vec3 targetDir = targetVelocity.normalize();
        double dot = toTarget.dot(targetDir);

        return dot > 0.5; // Цель двигается от нас
    }

    private boolean isTargetAttacking(LivingEntity target) {
        // Цель замахивается
        if (target.swinging) return true;

        // Цель смотрит на нас
        Vec3 toUs = clone.position().subtract(target.position()).normalize();
        Vec3 targetLook = target.getLookAngle();
        double dot = toUs.dot(new Vec3(targetLook.x, 0, targetLook.z).normalize());

        return dot > 0.7 && target.swinging;
    }

    // ═══════════════════════════════════════════════════════
    // УТИЛИТЫ ДВИЖЕНИЯ
    // ═══════════════════════════════════════════════════════

    private void applyMovement(Vec3 direction, double speed) {
        if (direction.lengthSqr() < 0.001) {
            // Торможение
            Vec3 vel = clone.getDeltaMovement();
            clone.setDeltaMovement(vel.x * 0.6, vel.y, vel.z * 0.6);
            return;
        }

        Vec3 vel = clone.getDeltaMovement();

        // Плавное ускорение (lerp)
        double acceleration = 0.12;
        double newVx = Mth.lerp(acceleration, vel.x, direction.x * speed);
        double newVz = Mth.lerp(acceleration, vel.z, direction.z * speed);

        clone.setDeltaMovement(newVx, vel.y, newVz);
        clone.hurtMarked = true;
    }

    private void handleAutoJump() {
        if (clone.horizontalCollision && clone.onGround()) {
            clone.setDeltaMovement(clone.getDeltaMovement().add(0, 0.42, 0));
            clone.hurtMarked = true;
        }
    }

    private Vec3 directionTo(Entity target) {
        return target.position().subtract(clone.position());
    }

    // ═══════════════════════════════════════════════════════
    // ПЛАВНЫЙ ПОВОРОТ
    // ═══════════════════════════════════════════════════════

    private void faceEntity(Entity target) {
        Vec3 to = target.getEyePosition().subtract(clone.getEyePosition());

        float targetYaw = (float) (Mth.atan2(to.z, to.x) * (180.0 / Math.PI)) - 90.0F;
        float targetPitch = (float) (-(Mth.atan2(to.y,
            Math.sqrt(to.x * to.x + to.z * to.z)) * (180.0 / Math.PI)));

        // Плавный поворот, не мгновенный
        clone.setYRot(smoothRotation(clone.getYRot(), targetYaw, 12f));
        clone.setXRot(smoothRotation(clone.getXRot(), targetPitch, 8f));
        clone.setYHeadRot(clone.getYRot());
        clone.yBodyRot = clone.getYRot();
    }

    private float smoothRotation(float current, float target, float maxStep) {
        float diff = Mth.wrapDegrees(target - current);
        return current + Mth.clamp(diff, -maxStep, maxStep);
    }
}