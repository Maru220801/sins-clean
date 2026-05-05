package net.mcreator.sins.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.mcreator.sins.AbyssTentacleStats;
import net.mcreator.sins.SinsMod;
import net.mcreator.sins.entity.AbyssTentacleEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class AbyssTentacleRenderer extends EntityRenderer<AbyssTentacleEntity> {

    private static final ResourceLocation TEXTURE =
        ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "textures/entity/abyss_tentacle.png");

    private static final int TUBE_SIDES = 8;

    public AbyssTentacleRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0f;
    }

    @Override
    public void render(AbyssTentacleEntity entity, float entityYaw, float partialTick,
                       PoseStack poseStack, MultiBufferSource buffer, int packedLight) {

        Player owner = entity.getOwner();

        Vec3[] positions = new Vec3[AbyssTentacleEntity.SEGMENTS];
        for (int i = 0; i < AbyssTentacleEntity.SEGMENTS; i++) {
            positions[i] = lerpVec(entity.prevSegments[i], entity.segments[i], partialTick);
        }

        Vec3 entityPos = entity.position();
        VertexConsumer vc = buffer.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));

        int color = getColor(entity);

        float growthScale = 1.0f;
        if (owner != null) {
            growthScale = (float) AbyssTentacleStats.getPhotonScale(owner);
        }

        float widthMul = getSmoothWidthMultiplier(entity, partialTick) * growthScale;
        float lengthMul = getSmoothLengthMultiplier(entity, partialTick);

        for (int i = 0; i < AbyssTentacleEntity.SEGMENTS - 1; i++) {
            Vec3 start = positions[i];
            Vec3 end = positions[i + 1];
            if (start == null || end == null) continue;

            Vec3 startRel = start.subtract(entityPos);
            Vec3 endRel = end.subtract(entityPos);

            if (lengthMul != 1.0f) {
                Vec3 dir = endRel.subtract(startRel);
                endRel = startRel.add(dir.scale(lengthMul));
            }

            float t = (float) i / (AbyssTentacleEntity.SEGMENTS - 1);
            float t2 = (float) (i + 1) / (AbyssTentacleEntity.SEGMENTS - 1);

            // IDLE намного тоньше
            float baseRadius = 0.045f;

            // taper
            float radiusStart = baseRadius * (1.0f - t * 0.72f) * widthMul;
            float radiusEnd = baseRadius * (1.0f - t2 * 0.72f) * widthMul;

            if (entity.getState() == AbyssTentacleEntity.STATE_IMPALE) {
                radiusStart *= 0.85f;
                radiusEnd *= 0.75f;
            }

            renderTubeSegment(poseStack, vc, startRel, endRel, radiusStart, radiusEnd, packedLight, color);
        }

        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }

    private float getSmoothWidthMultiplier(AbyssTentacleEntity entity, float partialTick) {
        int state = entity.getState();
        float time = entity.tickCount + partialTick;

        return switch (state) {
            case AbyssTentacleEntity.STATE_STRIKE -> 1.0f;
            case AbyssTentacleEntity.STATE_GRAB_PULL -> 1.12f;
            case AbyssTentacleEntity.STATE_IMPALE -> 0.82f;
            case AbyssTentacleEntity.STATE_WHIRLWIND -> {
                float pulse = 1.0f + Mth.sin(time * 0.35f) * 0.10f;
                yield 1.7f * pulse;
            }
            case AbyssTentacleEntity.STATE_SHIELD -> {
                float pulse = 1.0f + Mth.sin(time * 0.25f) * 0.05f;
                yield 2.0f * pulse;
            }
            case AbyssTentacleEntity.STATE_SLAM -> {
                float grow = 0.5f + (Mth.sin(time * 0.9f) + 1f) * 0.5f;
                yield 4.5f + grow * 2.5f;
            }
            case AbyssTentacleEntity.STATE_GRAPPLE -> entity.isAnchored() ? 0.95f : 0.85f;
            default -> 0.75f; // idle тоньше
        };
    }

    private float getSmoothLengthMultiplier(AbyssTentacleEntity entity, float partialTick) {
        int state = entity.getState();
        float time = entity.tickCount + partialTick;

        return switch (state) {
            case AbyssTentacleEntity.STATE_WHIRLWIND -> 1.18f + Mth.sin(time * 0.3f) * 0.05f;
            case AbyssTentacleEntity.STATE_SHIELD -> 0.95f;
            case AbyssTentacleEntity.STATE_IMPALE -> 1.12f;
            case AbyssTentacleEntity.STATE_SLAM -> 1.12f + (Mth.sin(time * 0.8f) + 1f) * 0.06f;
            default -> 1.0f;
        };
    }

    private int getColor(AbyssTentacleEntity entity) {
        return switch (entity.getState()) {
            case AbyssTentacleEntity.STATE_GRAPPLE -> 0xFFFFFFFF;
            case AbyssTentacleEntity.STATE_STRIKE -> 0xFFF7F0F0;
            case AbyssTentacleEntity.STATE_GRAB_PULL -> 0xFFF6E9FF;
            case AbyssTentacleEntity.STATE_IMPALE -> 0xFFFFD9D9;
            case AbyssTentacleEntity.STATE_WHIRLWIND -> 0xFFEDE7FF;
            case AbyssTentacleEntity.STATE_SHIELD -> 0xFFDDE7FF;
            case AbyssTentacleEntity.STATE_SLAM -> 0xFFFFE0E0;
            default -> 0xFFF2F2FF;
        };
    }

    private void renderTubeSegment(PoseStack poseStack, VertexConsumer vc,
                                   Vec3 start, Vec3 end,
                                   float radiusStart, float radiusEnd,
                                   int light, int color) {
        Vec3 dir = end.subtract(start);
        float len = (float) dir.length();
        if (len < 0.001f) return;
        dir = dir.normalize();

        Vector3f dirF = new Vector3f((float) dir.x, (float) dir.y, (float) dir.z);
        Vector3f up = new Vector3f(0, 1, 0);
        Vector3f right = new Vector3f(up).cross(dirF);
        if (right.lengthSquared() < 0.001f) {
            right = new Vector3f(1, 0, 0).cross(dirF);
        }
        right.normalize();
        Vector3f actualUp = new Vector3f(dirF).cross(right).normalize();

        float a = ((color >> 24) & 255) / 255f;
        float r = ((color >> 16) & 255) / 255f;
        float g = ((color >> 8) & 255) / 255f;
        float b = (color & 255) / 255f;

        poseStack.pushPose();
        poseStack.translate(start.x, start.y, start.z);
        Matrix4f pose = poseStack.last().pose();

        for (int i = 0; i < TUBE_SIDES; i++) {
            float angle1 = (float) (2 * Math.PI * i / TUBE_SIDES);
            float angle2 = (float) (2 * Math.PI * (i + 1) / TUBE_SIDES);

            float cos1 = (float) Math.cos(angle1), sin1 = (float) Math.sin(angle1);
            float cos2 = (float) Math.cos(angle2), sin2 = (float) Math.sin(angle2);

            Vector3f p1 = new Vector3f(right).mul(cos1 * radiusStart)
                .add(new Vector3f(actualUp).mul(sin1 * radiusStart));

            Vector3f p2 = new Vector3f(right).mul(cos2 * radiusStart)
                .add(new Vector3f(actualUp).mul(sin2 * radiusStart));

            Vector3f p3 = new Vector3f(right).mul(cos2 * radiusEnd)
                .add(new Vector3f(actualUp).mul(sin2 * radiusEnd))
                .add(dirF.mul(len, new Vector3f()));

            Vector3f p4 = new Vector3f(right).mul(cos1 * radiusEnd)
                .add(new Vector3f(actualUp).mul(sin1 * radiusEnd))
                .add(dirF.mul(len, new Vector3f()));

            Vector3f n1 = new Vector3f(right).mul(cos1).add(new Vector3f(actualUp).mul(sin1)).normalize();
            Vector3f n2 = new Vector3f(right).mul(cos2).add(new Vector3f(actualUp).mul(sin2)).normalize();

            float u1 = (float) i / TUBE_SIDES;
            float u2 = (float) (i + 1) / TUBE_SIDES;

            vertex(vc, pose, p1.x, p1.y, p1.z, r, g, b, a, u1, 0, light, n1.x, n1.y, n1.z);
            vertex(vc, pose, p2.x, p2.y, p2.z, r, g, b, a, u2, 0, light, n2.x, n2.y, n2.z);
            vertex(vc, pose, p3.x, p3.y, p3.z, r, g, b, a, u2, 1, light, n2.x, n2.y, n2.z);
            vertex(vc, pose, p4.x, p4.y, p4.z, r, g, b, a, u1, 1, light, n1.x, n1.y, n1.z);
        }

        poseStack.popPose();
    }

    private void vertex(VertexConsumer vc, Matrix4f pose,
                        float x, float y, float z,
                        float r, float g, float b, float a,
                        float u, float v, int light,
                        float nx, float ny, float nz) {
        vc.addVertex(pose, x, y, z)
            .setColor(r, g, b, a)
            .setUv(u, v)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setLight(light)
            .setNormal(nx, ny, nz);
    }

    private Vec3 lerpVec(Vec3 a, Vec3 b, float t) {
        if (a == null && b == null) return Vec3.ZERO;
        if (a == null) return b;
        if (b == null) return a;

        return new Vec3(
            Mth.lerp(t, a.x, b.x),
            Mth.lerp(t, a.y, b.y),
            Mth.lerp(t, a.z, b.z)
        );
    }

    @Override
    public ResourceLocation getTextureLocation(AbyssTentacleEntity entity) {
        return TEXTURE;
    }
}