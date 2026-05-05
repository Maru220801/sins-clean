package net.mcreator.sins.util;

import net.minecraft.world.phys.Vec3;

public class AbyssSpikeCurve {

    private static float hash01(long seed) {
        double x = Math.sin(seed * 12.9898 + 78.233) * 43758.5453;
        return (float) (x - Math.floor(x));
    }

    public static Vec3 point(Vec3 dirLocalNorm, float len, float t, Vec3 startOffset, long seed, float chaos) {
        Vec3 base = dirLocalNorm.scale(len * t);
        Vec3 start = startOffset.scale(1.0 - t);

        Vec3 axis = new Vec3(0, 1, 0);
        Vec3 p1 = dirLocalNorm.cross(axis);
        if (p1.lengthSqr() < 1e-6) p1 = dirLocalNorm.cross(new Vec3(1, 0, 0));
        p1 = p1.normalize();
        Vec3 p2 = dirLocalNorm.cross(p1).normalize();

        float r1 = hash01(seed * 131 + 1);
        float r2 = hash01(seed * 131 + 2);
        float r3 = hash01(seed * 131 + 3);
        float r4 = hash01(seed * 131 + 4);

        chaos = Math.max(0f, chaos);

        float a1 = (0.30f + r1 * 0.45f) * chaos;
        float a2 = (0.22f + r2 * 0.35f) * chaos;
        float a3 = (0.10f + r3 * 0.18f) * chaos;

        float f1 = 1.1f + r1 * 0.9f;
        float f2 = 0.9f + r2 * 0.8f;

        float ph1 = (float) (r4 * Math.PI * 2.0);
        float ph2 = (float) (r2 * Math.PI * 2.0);
        float ph3 = (float) (r3 * Math.PI * 2.0);

        float endMask = (float) Math.sin(Math.PI * t);

        float w1 = (float) Math.sin((Math.PI * t * f1) + ph1) * endMask;
        float w2 = (float) Math.cos((Math.PI * t * f2) + ph2) * endMask;
        float drift = (float) Math.sin(Math.PI * t + ph3) * endMask;

        Vec3 wave = p1.scale(w1 * a1 + drift * a3)
            .add(p2.scale(w2 * a2));

        return base.add(start).add(wave);
    }
}