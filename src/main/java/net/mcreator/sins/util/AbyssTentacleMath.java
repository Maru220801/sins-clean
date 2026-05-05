package net.mcreator.sins.util;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class AbyssTentacleMath {

    public static final Vec3 UP = new Vec3(0, 1, 0);

    public record Basis(Vec3 left, Vec3 down, Vec3 back) {}

    public static Basis basisFromBodyYawDeg(float bodyYawDeg) {
        float yawRad = bodyYawDeg * Mth.DEG_TO_RAD;
        Vec3 forward = new Vec3(-Mth.sin(yawRad), 0, Mth.cos(yawRad));
        Vec3 back = forward.scale(-1);

        Vec3 left = UP.cross(forward);
        if (left.lengthSqr() < 1e-8) left = new Vec3(1, 0, 0);
        else left = left.normalize();

        Vec3 down = new Vec3(0, -1, 0);
        return new Basis(left, down, back);
    }

    public static Vec3 worldToLocalDir(Basis b, Vec3 worldDir) {
        return new Vec3(worldDir.dot(b.left), worldDir.dot(b.down), worldDir.dot(b.back));
    }

    public static Vec3 localToWorldDir(Basis b, Vec3 localDir) {
        return b.left.scale(localDir.x).add(b.down.scale(localDir.y)).add(b.back.scale(localDir.z));
    }

    public static Vec3 getAttachWorldPos(Entity player, float bodyYawDeg,
                                         float partialTick,
                                         double offX_left, double offY_down, double offZ_back) {
        Basis b = basisFromBodyYawDeg(bodyYawDeg);
        Vec3 neck = player.getEyePosition(partialTick).add(0, -0.25, 0);

        Vec3 offset = b.left.scale(offX_left)
            .add(b.down.scale(offY_down))
            .add(b.back.scale(offZ_back));

        return neck.add(offset);
    }

    public static float smoothStep(float t) {
        t = Mth.clamp(t, 0F, 1F);
        return t * t * (3F - 2F * t);
    }

    public static Vec3 lerpVec(Vec3 a, Vec3 b, double t) {
        return new Vec3(
            Mth.lerp(t, a.x, b.x),
            Mth.lerp(t, a.y, b.y),
            Mth.lerp(t, a.z, b.z)
        );
    }

    public static Vec3 safeNormalize(Vec3 v, Vec3 fallback) {
        if (v == null) return fallback;
        if (v.lengthSqr() < 1e-8) return fallback;
        return v.normalize();
    }

    public static boolean segmentHitsAABB(Vec3 a, Vec3 b, AABB box, int steps) {
        for (int i = 0; i <= steps; i++) {
            double t = i / (double) steps;
            Vec3 p = lerpVec(a, b, t);
            if (box.contains(p)) return true;
        }
        return false;
    }

    public static Vec3 crossSafe(Vec3 a, Vec3 b, Vec3 fallback) {
        Vec3 c = a.cross(b);
        if (c.lengthSqr() < 1e-8) return fallback;
        return c.normalize();
    }
}