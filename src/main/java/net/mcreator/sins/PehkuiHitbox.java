package net.mcreator.sins;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import virtuoel.pehkui.api.ScaleData;
import virtuoel.pehkui.api.ScaleTypes;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Pehkui manager for flight.
 * - Handles hitbox scaling while flying/boosting.
 * - Handles third-person camera distance while flying.
 * - Server side only.
 */
public final class PehkuiHitbox {

    private static final float FLIGHT_HITBOX_HEIGHT = 1.0f;
    private static final float FLIGHT_HITBOX_WIDTH = 1.00f;
    private static final float BOOST_HITBOX_HEIGHT = 0.33333334f;
    private static final float BOOST_HITBOX_WIDTH = 0.90f;

    private static final float THIRD_PERSON_BASE_SCALE = 1.0f;
    private static final float THIRD_PERSON_MAX_SCALE = 4.0f;
    private static final double SPEED_FOR_MAX_DISTANCE = 2.5;

    private static final float EPS = 0.001f;

    private static final Map<UUID, float[]> ORIGINAL_HITBOX = new ConcurrentHashMap<>();
    private static final Map<UUID, float[]> APPLIED_HITBOX = new ConcurrentHashMap<>();
    private static final Map<UUID, Float> ORIGINAL_THIRD_PERSON = new ConcurrentHashMap<>();
    private static final Map<UUID, Float> APPLIED_THIRD_PERSON = new ConcurrentHashMap<>();

    private PehkuiHitbox() {}

    public static void cleanup(ServerPlayer player) {
        if (player == null) return;
        UUID id = player.getUUID();
        ORIGINAL_HITBOX.remove(id);
        APPLIED_HITBOX.remove(id);
        ORIGINAL_THIRD_PERSON.remove(id);
        APPLIED_THIRD_PERSON.remove(id);
    }

    public static void tick(ServerPlayer player) {
        if (player == null || player.level().isClientSide()) return;

        UUID id = player.getUUID();
        boolean isFlying = FlightState.isFlying(id);
        boolean isBoosting = FlightState.isBoosting(id);

        handleHitbox(player, id, isFlying, isBoosting);
        handleThirdPersonDistance(player, id, isFlying);
    }

    private static void handleHitbox(ServerPlayer player, UUID id, boolean isFlying, boolean isBoosting) {
        if (isFlying) {
            ORIGINAL_HITBOX.computeIfAbsent(id, u -> readCurrentHitbox(player));

            float targetW = isBoosting ? BOOST_HITBOX_WIDTH : FLIGHT_HITBOX_WIDTH;
            float targetH = isBoosting ? BOOST_HITBOX_HEIGHT : FLIGHT_HITBOX_HEIGHT;

            applyHitboxIfNeeded(player, targetW, targetH);
            APPLIED_HITBOX.put(id, new float[]{targetW, targetH});
            return;
        }

        // Restore only if this system applied a custom value before.
        if (!APPLIED_HITBOX.containsKey(id)) {
            ORIGINAL_HITBOX.remove(id);
            return;
        }

        float[] original = ORIGINAL_HITBOX.get(id);
        if (original == null) original = new float[]{1.0f, 1.0f};

        applyHitboxIfNeeded(player, original[0], original[1]);
        APPLIED_HITBOX.remove(id);
        ORIGINAL_HITBOX.remove(id);
    }

    private static void handleThirdPersonDistance(ServerPlayer player, UUID id, boolean isFlying) {
        if (isFlying) {
            ORIGINAL_THIRD_PERSON.computeIfAbsent(id,
                u -> ScaleTypes.THIRD_PERSON.getScaleData(player).getScale());

            Vec3 velocity = player.getDeltaMovement();
            double speed = velocity.length();
            double progress = Math.min(1.0, speed / SPEED_FOR_MAX_DISTANCE);

            float targetScale = (float) (THIRD_PERSON_BASE_SCALE
                + (THIRD_PERSON_MAX_SCALE - THIRD_PERSON_BASE_SCALE) * progress);

            applyThirdPersonIfNeeded(player, targetScale);
            APPLIED_THIRD_PERSON.put(id, targetScale);
            return;
        }

        // If we did not modify camera scale this session, do not overwrite other systems.
        if (!APPLIED_THIRD_PERSON.containsKey(id)) {
            ORIGINAL_THIRD_PERSON.remove(id);
            return;
        }

        float original = ORIGINAL_THIRD_PERSON.getOrDefault(id, THIRD_PERSON_BASE_SCALE);
        applyThirdPersonIfNeeded(player, original);

        APPLIED_THIRD_PERSON.remove(id);
        ORIGINAL_THIRD_PERSON.remove(id);
    }

    private static float[] readCurrentHitbox(ServerPlayer player) {
        return new float[]{
            ScaleTypes.HITBOX_WIDTH.getScaleData(player).getScale(),
            ScaleTypes.HITBOX_HEIGHT.getScaleData(player).getScale()
        };
    }

    private static boolean applyHitboxIfNeeded(ServerPlayer player, float w, float h) {
        ScaleData hitboxW = ScaleTypes.HITBOX_WIDTH.getScaleData(player);
        ScaleData hitboxH = ScaleTypes.HITBOX_HEIGHT.getScaleData(player);

        boolean changed = false;
        if (Math.abs(hitboxW.getScale() - w) > EPS) {
            hitboxW.setScale(w);
            changed = true;
        }
        if (Math.abs(hitboxH.getScale() - h) > EPS) {
            hitboxH.setScale(h);
            changed = true;
        }

        if (changed) player.refreshDimensions();
        return changed;
    }

    private static boolean applyThirdPersonIfNeeded(ServerPlayer player, float scale) {
        ScaleData thirdPerson = ScaleTypes.THIRD_PERSON.getScaleData(player);
        if (Math.abs(thirdPerson.getScale() - scale) > EPS) {
            thirdPerson.setScale(scale);
            return true;
        }
        return false;
    }

    // Legacy no-op for old calls.
    public static void setBoostHitbox(Player player, boolean boosting) {}
}