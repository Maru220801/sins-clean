package net.mcreator.sins;

import net.mcreator.sins.entity.AbyssTentacleEntity;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.procedures.AbyssTentaclesToggleProcedure;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.Comparator;
import java.util.List;
import java.util.WeakHashMap;

@EventBusSubscriber(modid = SinsMod.MODID)
public class AbyssTentacleServerHandler {

    private static final WeakHashMap<ServerPlayer, Integer> STEP_CD = new WeakHashMap<>();
    private static final WeakHashMap<ServerPlayer, Integer> STEP_IDX = new WeakHashMap<>();
    private static final WeakHashMap<ServerPlayer, Integer> IMPALE_CD = new WeakHashMap<>();
    private static final WeakHashMap<ServerPlayer, Integer> ATTACK_SEQ = new WeakHashMap<>();
    private static final WeakHashMap<ServerPlayer, Integer> ATTACK_SEQ_CD = new WeakHashMap<>();
    private static final WeakHashMap<ServerPlayer, Boolean> LAST_MODE_ACTIVE = new WeakHashMap<>();

    private static final int MIN_ANCHORS = 2;
    private static final double EXTRA_GRAVITY = 0.08;

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (!(player.level() instanceof ServerLevel level)) return;

        var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
        if (!vars.AbyssTentaclesActive) return;

        List<AbyssTentacleEntity> tentacles = AbyssTentaclesToggleProcedure.getTentacles(level, player);
        if (tentacles.isEmpty()) return;

        tentacles.sort(Comparator.comparingInt(AbyssTentacleEntity::getIndex));

        boolean modeActive = AbyssTentacleModes.active(player);
        String mode = AbyssTentacleModes.get(player);

        boolean wantsBasicAttack = vars.AbyssSpikesTicks > 0 || vars.AbyssSpikesGigaTicks > 0;

        float fwd = AbyssTentacleInputs.forward(player);
        float str = AbyssTentacleInputs.strafe(player);

        boolean up = AbyssTentacleInputs.jump(player);
        boolean down = AbyssTentacleInputs.sneak(player) || player.isCrouching();

        boolean movingInput = Math.abs(fwd) > 0.1f || Math.abs(str) > 0.1f;

        int impaleCd = IMPALE_CD.getOrDefault(player, 0);
        if (impaleCd > 0) IMPALE_CD.put(player, impaleCd - 1);

        int seqCd = ATTACK_SEQ_CD.getOrDefault(player, 0);
        if (seqCd > 0) ATTACK_SEQ_CD.put(player, seqCd - 1);

        boolean lastMode = LAST_MODE_ACTIVE.getOrDefault(player, false);

        // если mode закончился — сбросить спецсостояния
        if (lastMode && !modeActive) {
            for (AbyssTentacleEntity t : tentacles) {
                t.releaseAnchor();
                t.setShieldMode(false);

                if (t.getState() == AbyssTentacleEntity.STATE_GRAPPLE
                    || t.getState() == AbyssTentacleEntity.STATE_WHIRLWIND
                    || t.getState() == AbyssTentacleEntity.STATE_SHIELD
                    || t.getState() == AbyssTentacleEntity.STATE_SLAM
                    || t.getState() == AbyssTentacleEntity.STATE_GRAB_PULL
                    || t.getState() == AbyssTentacleEntity.STATE_IMPALE) {
                    t.setState(AbyssTentacleEntity.STATE_IDLE);
                }
            }
        }
        LAST_MODE_ACTIVE.put(player, modeActive);

        if (modeActive) {
            switch (mode) {
                case AbyssTentacleModes.WALK -> tickWalkMode(player, tentacles, fwd, str, up, down, movingInput);
                case AbyssTentacleModes.GRAB -> tickGrabMode(player, level, tentacles);
                case AbyssTentacleModes.IMPALE -> tickImpaleMode(player, level, tentacles);
                case AbyssTentacleModes.WHIRLWIND -> tickWhirlwindMode(player, level, tentacles);
                case AbyssTentacleModes.SHIELD -> tickShieldMode(player, level, tentacles);
                case AbyssTentacleModes.SLAM -> tickSlamMode(player, tentacles);
            }

            // В этих режимах свободные щупальца тоже атакуют
            if (AbyssTentacleModes.WALK.equals(mode)
                || AbyssTentacleModes.GRAB.equals(mode)
                || AbyssTentacleModes.IMPALE.equals(mode)) {
                if (wantsBasicAttack) {
                    basicAttackWave(player, level, tentacles, true);
                }
            }

            return;
        }

        // обычное состояние
        for (AbyssTentacleEntity t : tentacles) {
            if (t.getState() != AbyssTentacleEntity.STATE_STRIKE) {
                t.releaseAnchor();
                t.setShieldMode(false);
                t.setState(AbyssTentacleEntity.STATE_IDLE);
            }
        }

        if (wantsBasicAttack) {
            basicAttackWave(player, level, tentacles, false);
        }
    }

    // ================= WALK =================
    private static void tickWalkMode(ServerPlayer player, List<AbyssTentacleEntity> tentacles,
                                     float fwd, float str, boolean up, boolean down, boolean movingInput) {

        for (AbyssTentacleEntity t : tentacles) {
            if (t.getState() != AbyssTentacleEntity.STATE_GRAPPLE
                && t.getState() != AbyssTentacleEntity.STATE_STRIKE
                && t.getState() != AbyssTentacleEntity.STATE_GRAB_PULL
                && t.getState() != AbyssTentacleEntity.STATE_IMPALE) {
                t.setState(AbyssTentacleEntity.STATE_GRAPPLE);
            }
        }

        int anchored = 0;
        for (AbyssTentacleEntity t : tentacles) {
            if (t.isAnchored()) anchored++;
        }

        if (movingInput && !player.onGround()) {
            int cd = STEP_CD.getOrDefault(player, 0);
            if (cd > 0) STEP_CD.put(player, cd - 1);

            if (cd <= 0 && anchored > MIN_ANCHORS) {
                STEP_CD.put(player, 4);

                int idx = STEP_IDX.getOrDefault(player, 0);
                STEP_IDX.put(player, idx + 1);

                AbyssTentacleEntity stepper = null;
                for (AbyssTentacleEntity t : tentacles) {
                    if (t.getIndex() == (idx % tentacles.size())
                        && t.isAnchored()
                        && t.getState() == AbyssTentacleEntity.STATE_GRAPPLE) {
                        stepper = t;
                        break;
                    }
                }

                if (stepper != null && anchored - 1 >= MIN_ANCHORS) {
                    stepper.releaseAnchor();
                }
            }
        }

        if (!player.onGround()) {
            Vec3 vel = player.getDeltaMovement();
            anchored = 0;
            for (AbyssTentacleEntity t : tentacles) if (t.isAnchored()) anchored++;

            if (anchored >= MIN_ANCHORS) {
                double newY = vel.y;

                if (up) {
                    newY += 0.12;
                } else if (down) {
                    newY = -0.15;
                } else {
                    newY += EXTRA_GRAVITY;
                    newY *= 0.85;
                    if (newY > 0.05) newY = 0.05;
                }

                Vec3 look = player.getLookAngle();
                Vec3 forward = new Vec3(look.x, 0, look.z);
                if (forward.lengthSqr() < 1e-6) forward = new Vec3(0, 0, 1);
                forward = forward.normalize();
                Vec3 right = new Vec3(forward.z, 0, -forward.x);

                Vec3 wish = forward.scale(fwd).add(right.scale(str));
                if (wish.lengthSqr() > 1e-6) wish = wish.normalize();

                double speed = AbyssTentacleStats.getWalkSpeed(player);
                if (player.isSprinting()) speed *= 1.3;

                double targetVX = wish.x * speed;
                double targetVZ = wish.z * speed;

                double newVX = vel.x * 0.6 + targetVX * 0.4;
                double newVZ = vel.z * 0.6 + targetVZ * 0.4;

                player.setDeltaMovement(newVX, newY, newVZ);
                player.fallDistance = 0;
                player.hurtMarked = true;
            }
        }
    }

    // ================= GRAB =================
    private static void tickGrabMode(ServerPlayer player, ServerLevel level, List<AbyssTentacleEntity> tentacles) {
        int targetId = AbyssTentacleModes.getTargetId(player);
        Entity target = level.getEntity(targetId);

        if (!(target instanceof LivingEntity living) || !living.isAlive()) {
            AbyssTentacleModes.clear(player);
            return;
        }

        int assigned = 0;
        for (AbyssTentacleEntity t : tentacles) {
            if (assigned >= 2) break;
            if (t.getState() == AbyssTentacleEntity.STATE_GRAB_PULL) {
                assigned++;
                continue;
            }
            t.setGrabTarget(target);
            assigned++;
        }
    }

    // ================= IMPALE =================
    private static void tickImpaleMode(ServerPlayer player, ServerLevel level, List<AbyssTentacleEntity> tentacles) {
        int targetId = AbyssTentacleModes.getTargetId(player);
        Entity target = level.getEntity(targetId);

        if (!(target instanceof LivingEntity living) || !living.isAlive()) {
            AbyssTentacleModes.clear(player);
            return;
        }

        int impaleCd = IMPALE_CD.getOrDefault(player, 0);
        if (impaleCd > 0) return;

        int assigned = 0;
        for (AbyssTentacleEntity t : tentacles) {
            if (t.getState() == AbyssTentacleEntity.STATE_IMPALE) assigned++;
        }

        if (assigned >= 3) return;

        for (AbyssTentacleEntity t : tentacles) {
            if (t.isAnchored()) continue;
            if (t.getState() == AbyssTentacleEntity.STATE_STRIKE
                || t.getState() == AbyssTentacleEntity.STATE_GRAB_PULL
                || t.getState() == AbyssTentacleEntity.STATE_IMPALE) continue;

            t.setImpaleTarget(target);
            IMPALE_CD.put(player, 6);
            break;
        }
    }

    // ================= WHIRLWIND =================
    private static void tickWhirlwindMode(ServerPlayer player, ServerLevel level, List<AbyssTentacleEntity> tentacles) {
        for (AbyssTentacleEntity t : tentacles) {
            if (t.getState() != AbyssTentacleEntity.STATE_WHIRLWIND) {
                t.setWhirlwind(10);
            }
        }

        float radius = 6.0f * player.getScale();
        AABB box = player.getBoundingBox().inflate(radius);

        List<LivingEntity> targets = level.getEntitiesOfClass(
            LivingEntity.class, box,
            e -> e != player && e.isAlive() && e.isPickable()
        );

        for (LivingEntity t : targets) {
            double dx = t.getX() - player.getX();
            double dz = t.getZ() - player.getZ();
            double len = Math.sqrt(dx * dx + dz * dz);
            if (len < 0.001) continue;

            t.hurt(level.damageSources().playerAttack(player), AbyssTentacleStats.getWhirlwindDamage(player));
            t.setDeltaMovement(dx / len * 1.0, 0.25, dz / len * 1.0);
            t.hurtMarked = true;
        }
    }

    // ================= SHIELD =================
    private static void tickShieldMode(ServerPlayer player, ServerLevel level, List<AbyssTentacleEntity> tentacles) {
        for (AbyssTentacleEntity t : tentacles) {
            if (t.getState() != AbyssTentacleEntity.STATE_SHIELD) {
                t.setShieldMode(true);
            }
        }

        Vec3 vel = player.getDeltaMovement();
        player.setDeltaMovement(vel.x * 0.08, Math.max(vel.y * 0.08, -0.02), vel.z * 0.08);
        player.hurtMarked = true;

        player.addEffect(new MobEffectInstance(
            MobEffects.DAMAGE_RESISTANCE,
            5,
            AbyssTentacleStats.getShieldResistanceAmplifier(player),
            false, false, true
        ));
    }

    // ================= SLAM =================
    private static void tickSlamMode(ServerPlayer player, List<AbyssTentacleEntity> tentacles) {
        for (AbyssTentacleEntity t : tentacles) {
            if (t.getState() != AbyssTentacleEntity.STATE_SLAM) {
                t.setSlamming(true);
            }
        }
    }

    // ================= WAVE ATTACK =================
    private static void basicAttackWave(ServerPlayer player, ServerLevel level, List<AbyssTentacleEntity> tentacles, boolean walkMode) {
        int seqCd = ATTACK_SEQ_CD.getOrDefault(player, 0);
        if (seqCd > 0) return;

        float reach = AbyssTentacleStats.getRange(player) * player.getScale();
        AABB box = player.getBoundingBox().inflate(reach);

        List<LivingEntity> enemies = level.getEntitiesOfClass(
            LivingEntity.class, box,
            e -> e != player && e.isAlive() && e.isPickable()
        );
        if (enemies.isEmpty()) return;

        enemies.sort(Comparator.comparingDouble(e -> e.distanceTo(player)));

        int maxAttackers = AbyssTentacleStats.getMaxAttackers(player, walkMode);

        // 3 фазы волны
        int phase = ATTACK_SEQ.getOrDefault(player, 0) % 3;
        ATTACK_SEQ.put(player, phase + 1);
        ATTACK_SEQ_CD.put(player, 1); // быстрее и активнее

        int started = 0;
        for (int i = 0; i < tentacles.size(); i++) {
            AbyssTentacleEntity t = tentacles.get(i);

            if (walkMode && t.isAnchored()) continue;
            if (t.getState() == AbyssTentacleEntity.STATE_STRIKE) continue;
            if (t.getState() == AbyssTentacleEntity.STATE_GRAB_PULL) continue;
            if (t.getState() == AbyssTentacleEntity.STATE_IMPALE) continue;
            if (t.getState() == AbyssTentacleEntity.STATE_SHIELD) continue;
            if (t.getState() == AbyssTentacleEntity.STATE_SLAM) continue;
            if (t.getState() == AbyssTentacleEntity.STATE_WHIRLWIND) continue;

            // только щупальца своей фазы
            if ((i % 3) != phase) continue;

            int enemyIndex = (phase + started) % enemies.size();
            t.startStrike(enemies.get(enemyIndex));
            started++;

            if (started >= maxAttackers) break;
        }
    }
}