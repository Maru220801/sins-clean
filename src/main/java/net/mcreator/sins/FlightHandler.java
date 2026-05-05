package net.mcreator.sins;

import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillRegistry;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@EventBusSubscriber(modid = SinsMod.MODID)
public class FlightHandler {

    private static final boolean DEBUG_BOOST_DENY = false;

    private static final Map<UUID, Boolean> photonActive = new ConcurrentHashMap<>();
    private static final Map<UUID, Long> lastSideDashTime = new ConcurrentHashMap<>();
    private static final Map<UUID, Boolean> prevBoosting = new ConcurrentHashMap<>();

    // Отдельно храним импульс от сайд-даша, чтобы он не зависел от поворота камеры.
    private static final Map<UUID, Vec3> dashCarry = new ConcurrentHashMap<>();

    private static final double DASH_PRESERVE = 0.82;

    private static final double NORMAL_FLIGHT_DRAG = 0.97;

    private static final float BASE_FLIGHT_SPEED = 0.035f;
    private static final float MAX_FLIGHT_SPEED = 0.075f;
    private static final double MAX_NORMAL_FLIGHT_VELOCITY = 0.45;

    private static final double BASE_BOOST_SPEED = 2.2;
    private static final double BASE_DIVE_MULTIPLIER = 1.40;

    private static final double FLIGHT_ENERGY_BASE = 100.0;
    private static final double FLIGHT_ENERGY_PER_LEVEL = 29.0;
    private static final double FLIGHT_ENERGY_CAP = 3000.0;

    private static final double STAMINA_COST_PER_TICK = 2.2;
    private static final double STAMINA_REGEN_AIR = 1.4;
    private static final double STAMINA_REGEN_GROUND = 4.5;

    private static final double PHOTON_SPEED_THRESHOLD = 0.65;

    private static final int SIDE_DASH_COOLDOWN_MS = 450;
    private static final double SIDE_DASH_ENERGY_COST = 10.0;
    private static final int SIDE_DASH_IFRAMES = 4;
    private static final double SIDE_DASH_POWER = 2.05;

    private static Skill skill(String id) { return SkillRegistry.getByStringId(id); }
    private static int level(ServerPlayer p, String id) { Skill s = skill(id); return s != null ? s.getLevel(p) : 0; }
    private static double progress01(ServerPlayer p, String id) { Skill s = skill(id); if (s == null) return 0.0; int max = Math.max(1, s.maxLevel()); return clamp(level(p, id) / (double) max, 0.0, 1.0); }
    private static String raceKey(SinsModVariables.PlayerVariables v) { if (v.Demon >= 1) return "demon"; if (v.Fairy >= 1) return "fairy"; if (v.Godless >= 1 || v.Grace >= 1) return "god"; return "none"; }
    private static boolean wingMasteryUnlocked(ServerPlayer p, SinsModVariables.PlayerVariables v) { return switch (raceKey(v)) { case "demon" -> level(p, "demon_flight") >= 1; case "fairy" -> level(p, "fairy_wing_mastery") >= 1; case "god" -> level(p, "god_wing_mastery") >= 1; default -> false; }; }
    private static String wingSkillId(SinsModVariables.PlayerVariables v, String suffix) { return switch (raceKey(v)) { case "demon" -> "demon_wing_" + suffix; case "fairy" -> "fairy_wing_" + suffix; case "god" -> "god_wing_" + suffix; default -> ""; }; }
    private static double wingCapacityAdd(ServerPlayer p, SinsModVariables.PlayerVariables v) { if (!wingMasteryUnlocked(p, v)) return 0.0; String id = wingSkillId(v, "capacity"); if (id.isEmpty()) return 0.0; return progress01(p, id) * 1500.0; }
    private static double wingSpeedMul(ServerPlayer p, SinsModVariables.PlayerVariables v) { if (!wingMasteryUnlocked(p, v)) return 1.0; String id = wingSkillId(v, "speed"); if (id.isEmpty()) return 1.0; return 1.0 + progress01(p, id) * 1.50; }
    private static double wingControlAdd(ServerPlayer p, SinsModVariables.PlayerVariables v) { if (!wingMasteryUnlocked(p, v)) return 0.0; String id = wingSkillId(v, "control"); if (id.isEmpty()) return 0.0; return progress01(p, id) * 0.12; }
    private static double wingDiveMul(ServerPlayer p, SinsModVariables.PlayerVariables v) { if (!wingMasteryUnlocked(p, v)) return 1.0; String id = wingSkillId(v, "dive"); if (id.isEmpty()) return 1.0; return 1.0 + progress01(p, id) * 1.00; }
    private static double wingRegenMul(ServerPlayer p, SinsModVariables.PlayerVariables v) { if (!wingMasteryUnlocked(p, v)) return 1.0; String id = wingSkillId(v, "stamina"); if (id.isEmpty()) return 1.0; return 1.0 + progress01(p, id) * 2.00; }
    private static void syncDemonUnlockFly(ServerPlayer p) { var v = p.getData(SinsModVariables.PLAYER_VARIABLES); if (v.Demon < 1) return; double before = v.DemonUnlockFly; v.DemonUnlockFly = (level(p, "demon_flight") >= 1) ? 1 : 0; if (v.DemonUnlockFly != before) v.markSyncDirty(); }
    private static boolean canUseFlight(ServerPlayer player) { var v = player.getData(SinsModVariables.PLAYER_VARIABLES); if (v.Demon >= 1) syncDemonUnlockFly(player); return v.Fairy >= 1.0 || v.Godless >= 1.0 || v.Grace >= 1.0 || v.DemonUnlockFly >= 1.0; }

    private static double clamp(double v, double min, double max) { return Math.max(min, Math.min(max, v)); }
    private static float clampF(float v, float min, float max) { return Math.max(min, Math.min(max, v)); }
    private static Vec3 safeNormalize(Vec3 v, Vec3 fallback) { if (v == null) return fallback; double ls = v.lengthSqr(); if (ls < 1.0E-10) return fallback; return v.scale(1.0 / Math.sqrt(ls)); }
    private static double hpSpeedMul(ServerPlayer p) { float max = p.getMaxHealth(); if (max <= 0.0f) return 1.0; return clamp(p.getHealth() / max, 0.0, 1.0); }

    private static Vec3 getBoostDirection(ServerPlayer player) {
        float yaw = player.getYHeadRot();
        float pitch = player.getXRot();

        double pitchRad = Math.toRadians(pitch);
        double yawRad = Math.toRadians(yaw);

        double xDir = -Math.sin(yawRad) * Math.cos(pitchRad);
        double yDir = -Math.sin(pitchRad);
        double zDir = Math.cos(yawRad) * Math.cos(pitchRad);

        return safeNormalize(new Vec3(xDir, yDir, zDir), new Vec3(0, 0, 1));
    }

    // Тот же yaw, что и у boost-направления -> без рассинхрона базиса.
    private static Vec3 getHorizontalRight(ServerPlayer player) {
        double rad = Math.toRadians(player.getYHeadRot() + 90.0);
        return new Vec3(-Math.sin(rad), 0.0, Math.cos(rad));
    }

    private static double calcMaxFlightEnergy(ServerPlayer p, SinsModVariables.PlayerVariables v) {
        double lvl = Math.max(0, v.INDSustainedBoost);
        double max = FLIGHT_ENERGY_BASE + lvl * FLIGHT_ENERGY_PER_LEVEL;
        max = clamp(max, FLIGHT_ENERGY_BASE, FLIGHT_ENERGY_CAP);
        max += wingCapacityAdd(p, v);
        return clamp(max, FLIGHT_ENERGY_BASE, FLIGHT_ENERGY_CAP + 1500.0);
    }

    private static double clampFlightEnergy(ServerPlayer p, SinsModVariables.PlayerVariables v) {
        double max = calcMaxFlightEnergy(p, v);
        double before = v.FlightEnergy;
        v.FlightEnergy = clamp(v.FlightEnergy, 0, max);
        if (v.FlightEnergy != before) v.markSyncDirty();
        return max;
    }

    private static float calcAbilitiesFlySpeed(ServerPlayer p, SinsModVariables.PlayerVariables v, boolean boosting, double hpMul) {
        double mul = clamp(1.0 + 0.06 * v.INDFlightSpeed + 0.03 * v.IndSpeed, 0.6, 3.0);
        float base = boosting ? MAX_FLIGHT_SPEED : BASE_FLIGHT_SPEED;
        float out = (float) (base * mul * hpMul);
        out = (float) (out * (1.0 + wingControlAdd(p, v)));
        return clampF(out, 0.00f, 0.20f);
    }

    private static double calcMaxNormalVelocity(SinsModVariables.PlayerVariables v) {
        double mul = clamp(1.0 + 0.08 * v.INDFlightSpeed + 0.05 * v.INDAerialAgility, 0.7, 3.0);
        return clamp(MAX_NORMAL_FLIGHT_VELOCITY * mul, 0.20, 1.20);
    }

    private static double calcBoostSpeed(ServerPlayer p, SinsModVariables.PlayerVariables v) {
        double mul = clamp(1.0 + 0.10 * v.INDBoostSpeed, 0.6, 4.0);
        double base = clamp(BASE_BOOST_SPEED * mul, 0.8, 6.0);
        base *= wingSpeedMul(p, v);
        return clamp(base, 0.8, 12.0);
    }

    private static double calcDiveMultiplier(ServerPlayer p, SinsModVariables.PlayerVariables v) {
        double mul = clamp(1.0 + 0.10 * v.INDDiveBoost, 0.7, 4.0);
        double base = clamp(BASE_DIVE_MULTIPLIER * mul, 1.0, 6.0);
        base *= wingDiveMul(p, v);
        return clamp(base, 1.0, 12.0);
    }

    private static double calcStaminaCostPerTick() { return clamp(STAMINA_COST_PER_TICK, 0.2, 20.0); }

    public static void toggleFlight(ServerPlayer player) {
        UUID uuid = player.getUUID();
        var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
        boolean wantEnable = !FlightState.isFlying(uuid);

        if (wantEnable && !canUseFlight(player)) {
            player.displayClientMessage(Component.literal("Полёт недоступен."), true);
            return;
        }

        if (wantEnable) {
            FlightState.setFlying(uuid, true);
            vars.isFlying = true;
            clampFlightEnergy(player, vars);

            double hpMul = hpSpeedMul(player);
            player.getAbilities().mayfly = true;
            player.getAbilities().flying = true;
            player.getAbilities().setFlyingSpeed(calcAbilitiesFlySpeed(player, vars, false, hpMul));
            player.onUpdateAbilities();

            player.fallDistance = 0f;
            vars.markSyncDirty();
        } else {
            FlightState.setFlying(uuid, false);
            FlightState.setBoosting(uuid, false);
            vars.isFlying = false;
            vars.flightBoosting = false;

            player.getAbilities().flying = false;
            if (!player.isCreative() && !player.isSpectator()) player.getAbilities().mayfly = false;
            player.getAbilities().setFlyingSpeed(BASE_FLIGHT_SPEED);
            player.onUpdateAbilities();

            player.setNoGravity(false);
            removePhotonEffect(player, uuid);

            dashCarry.remove(uuid);
            prevBoosting.remove(uuid);
            lastSideDashTime.remove(uuid);

            PehkuiHitbox.tick(player);
            vars.markSyncDirty();
        }
    }

    public static boolean tryStartBoost(ServerPlayer player) {
        UUID uuid = player.getUUID();

        if (!FlightState.isFlying(uuid)) {
            if (DEBUG_BOOST_DENY) player.displayClientMessage(Component.literal("Boost deny: not flying"), true);
            return false;
        }
        if (FlightState.isBoosting(uuid)) return true;

        var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
        if (!canUseFlight(player)) {
            if (DEBUG_BOOST_DENY) player.displayClientMessage(Component.literal("Boost deny: no access"), true);
            return false;
        }

        double maxEnergy = clampFlightEnergy(player, vars);
        if (vars.FlightEnergy < maxEnergy * 0.20) {
            if (DEBUG_BOOST_DENY) player.displayClientMessage(Component.literal("Boost deny: <20%"), true);
            else player.displayClientMessage(Component.literal("§cНедостаточно энергии для буста!"), true);
            return false;
        }

        double cost = calcStaminaCostPerTick();
        if (vars.FlightEnergy <= cost) {
            if (DEBUG_BOOST_DENY) player.displayClientMessage(Component.literal("Boost deny: not enough for 1 tick"), true);
            return false;
        }

        FlightState.setBoosting(uuid, true);
        vars.flightBoosting = true;
        vars.markSyncDirty();
        return true;
    }

    public static boolean trySideDash(ServerPlayer player, boolean dashRight) {
        UUID uuid = player.getUUID();
        var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);

        if (!FlightState.isFlying(uuid)) return false;
        if (!vars.isFlying) return false;
        if (!player.getAbilities().flying) return false;

        long now = System.currentTimeMillis();
        long last = lastSideDashTime.getOrDefault(uuid, 0L);
        if (now - last < SIDE_DASH_COOLDOWN_MS) return false;

        double maxEnergy = clampFlightEnergy(player, vars);
        if (vars.FlightEnergy < SIDE_DASH_ENERGY_COST) return false;

        vars.FlightEnergy = clamp(vars.FlightEnergy - SIDE_DASH_ENERGY_COST, 0, maxEnergy);
        vars.markSyncDirty();
        lastSideDashTime.put(uuid, now);

        double hpMul = hpSpeedMul(player);
        double dashPower = SIDE_DASH_POWER * hpMul;

        Vec3 rightVec = getHorizontalRight(player);
        if (!dashRight) rightVec = rightVec.scale(-1.0);

        Vec3 impulse = rightVec.scale(dashPower);
        Vec3 vel = player.getDeltaMovement();

        player.setDeltaMovement(vel.x + impulse.x, vel.y, vel.z + impulse.z);
        player.hasImpulse = true;
        player.hurtMarked = true;
        player.invulnerableTime = SIDE_DASH_IFRAMES;

        dashCarry.put(uuid, impulse);
        return true;
    }

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (!player.isAlive()) return;

        UUID uuid = player.getUUID();
        var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);

        if (vars.Demon >= 1) syncDemonUnlockFly(player);

        boolean isFlying = FlightState.isFlying(uuid);
        boolean isBoosting = FlightState.isBoosting(uuid);

        PehkuiHitbox.tick(player);

        boolean wasBoosting = prevBoosting.getOrDefault(uuid, false);
        if (wasBoosting && !isBoosting) endBoost(player, uuid, vars);
        prevBoosting.put(uuid, isBoosting);

        if (isFlying && !canUseFlight(player)) {
            FlightState.setFlying(uuid, false);
            FlightState.setBoosting(uuid, false);
            vars.isFlying = false;
            vars.flightBoosting = false;
            vars.markSyncDirty();

            player.setNoGravity(false);
            dashCarry.remove(uuid);
            removePhotonEffect(player, uuid);
            return;
        }

        if (vars.flightBoosting != isBoosting) {
            vars.flightBoosting = isBoosting;
            vars.markSyncDirty();
        }

        double hpMul = hpSpeedMul(player);
        double maxEnergy = clampFlightEnergy(player, vars);

        if (!isFlying) {
            if (player.getAbilities().flying) {
                player.getAbilities().flying = false;
                if (!player.isCreative() && !player.isSpectator()) player.getAbilities().mayfly = false;
                player.getAbilities().setFlyingSpeed(BASE_FLIGHT_SPEED);
                player.onUpdateAbilities();
            }

            player.setNoGravity(false);

            if (player.onGround()) {
                double regenMul = wingRegenMul(player, vars);
                double before = vars.FlightEnergy;
                vars.FlightEnergy = Math.min(maxEnergy, vars.FlightEnergy + STAMINA_REGEN_GROUND * regenMul);
                if (vars.FlightEnergy != before) vars.markSyncDirty();
            }

            dashCarry.remove(uuid);
            removePhotonEffect(player, uuid);
            return;
        }

        player.fallDistance = 0f;
        player.getAbilities().flying = true;
        player.getAbilities().mayfly = true;
        player.setNoGravity(false);

        float desiredFlySpeed = isBoosting ? 0.0f : calcAbilitiesFlySpeed(player, vars, false, hpMul);
        if (Math.abs(player.getAbilities().getFlyingSpeed() - desiredFlySpeed) > 1.0E-5) {
            player.getAbilities().setFlyingSpeed(desiredFlySpeed);
            player.onUpdateAbilities();
        }

        double staminaCost = calcStaminaCostPerTick();

        if (isBoosting && vars.FlightEnergy > staminaCost) {
            vars.FlightEnergy -= staminaCost;
            if (vars.FlightEnergy < 0) vars.FlightEnergy = 0;
            vars.markSyncDirty();

            Vec3 boostDir = getBoostDirection(player);
            double speed = calcBoostSpeed(player, vars);

            if (boostDir.y < 0.0) {
                double diveProgress = clamp(-boostDir.y, 0.0, 1.0);
                double diveMul = 1.0 + (calcDiveMultiplier(player, vars) - 1.0) * diveProgress;
                speed *= diveMul;
            }

            speed *= hpMul;

            Vec3 targetVel = boostDir.scale(speed);

            Vec3 carry = dashCarry.getOrDefault(uuid, Vec3.ZERO);
            if (carry.lengthSqr() > 1.0E-5) {
                targetVel = targetVel.add(carry);

                Vec3 decayed = carry.scale(DASH_PRESERVE);
                if (decayed.lengthSqr() < 0.01) dashCarry.remove(uuid);
                else dashCarry.put(uuid, decayed);
            } else {
                dashCarry.remove(uuid);
            }

            Vec3 current = player.getDeltaMovement();
            double steer = clamp(0.20 + wingControlAdd(player, vars), 0.18, 0.40);
            Vec3 finalVel = current.lerp(targetVel, steer);

            player.setDeltaMovement(finalVel);
            player.hasImpulse = true;
            player.hurtMarked = true;

            updatePhotonEffect(player, uuid);

            if (vars.FlightEnergy <= staminaCost) endBoost(player, uuid, vars);

        } else {
            if (isBoosting) endBoost(player, uuid, vars);

            Vec3 vel = player.getDeltaMovement();

            if (!player.isCreative() && !player.isSpectator()) {
                double lookDown = clamp(-getBoostDirection(player).y, 0.0, 1.0);
                vel = vel.add(0.0, -0.004 - 0.010 * lookDown, 0.0);
            }

            vel = vel.scale(NORMAL_FLIGHT_DRAG);
            player.setDeltaMovement(vel);

            Vec3 carry = dashCarry.getOrDefault(uuid, Vec3.ZERO);
            if (carry.lengthSqr() > 1.0E-5) {
                Vec3 decayed = carry.scale(DASH_PRESERVE);
                if (decayed.lengthSqr() < 0.01) dashCarry.remove(uuid);
                else dashCarry.put(uuid, decayed);
            }

            double regenMul = wingRegenMul(player, vars);
            double regen = (player.onGround() ? STAMINA_REGEN_GROUND : STAMINA_REGEN_AIR) * regenMul;
            double before = vars.FlightEnergy;
            vars.FlightEnergy = Math.min(maxEnergy, vars.FlightEnergy + regen);
            if (vars.FlightEnergy != before) vars.markSyncDirty();

            vel = player.getDeltaMovement();
            double hSpeed = vel.horizontalDistance();
            double maxVel = calcMaxNormalVelocity(vars) * hpMul;
            if (hSpeed > maxVel) {
                double scale = maxVel / hSpeed;
                player.setDeltaMovement(vel.x * scale, vel.y, vel.z * scale);
                player.hasImpulse = true;
                player.hurtMarked = true;
            }

            updatePhotonEffect(player, uuid);
        }
    }

    private static void endBoost(ServerPlayer player, UUID uuid, SinsModVariables.PlayerVariables vars) {
        FlightState.setBoosting(uuid, false);
        vars.flightBoosting = false;
        vars.markSyncDirty();
        removePhotonEffect(player, uuid);

        double hpMul = hpSpeedMul(player);
        player.getAbilities().setFlyingSpeed(calcAbilitiesFlySpeed(player, vars, false, hpMul));
        player.onUpdateAbilities();
    }

    private static void updatePhotonEffect(ServerPlayer player, UUID uuid) {
        double hSpeed = player.getDeltaMovement().horizontalDistance();
        boolean active = photonActive.getOrDefault(uuid, false);
        boolean boosting = FlightState.isBoosting(uuid);

        if ((boosting || hSpeed > PHOTON_SPEED_THRESHOLD) && FlightState.isFlying(uuid)) {
            if (!active) {
                runCommand(player, "photon fx photon:flywawe entity @s 0 0 0 0 0 0 1 1 1 0 false false forward");
                photonActive.put(uuid, true);
            }
        } else if (active) {
            removePhotonEffect(player, uuid);
        }
    }

    private static void removePhotonEffect(ServerPlayer player, UUID uuid) {
        if (!photonActive.getOrDefault(uuid, false)) return;
        runCommand(player, "photon fx remove entity @s false photon:flywawe");
        photonActive.put(uuid, false);
    }

    private static void runCommand(ServerPlayer player, String command) {
        MinecraftServer server = player.getServer();
        if (server == null) return;
        CommandSourceStack source = player.createCommandSourceStack().withPermission(4).withSuppressedOutput();
        server.getCommands().performPrefixedCommand(source, command);
    }

    @SubscribeEvent
    public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent e) {
        if (!(e.getEntity() instanceof ServerPlayer player)) return;

        UUID uuid = player.getUUID();
        removePhotonEffect(player, uuid);
        player.setNoGravity(false);

        photonActive.remove(uuid);
        dashCarry.remove(uuid);
        lastSideDashTime.remove(uuid);
        prevBoosting.remove(uuid);

        PehkuiHitbox.cleanup(player);
        FlightState.remove(uuid);
    }
}