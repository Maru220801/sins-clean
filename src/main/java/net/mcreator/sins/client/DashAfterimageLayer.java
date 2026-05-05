package net.mcreator.sins.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3f;
import org.joml.Vector3f;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class DashAfterimageLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {

    private static final int LIFE_TICKS = 8;
    private static final int MAX_SNAPSHOTS = 8;
    private static final float MAX_ALPHA = 0.45f;
    private static final float TINT_R = 0.75f, TINT_G = 0.90f, TINT_B = 1.0f;

    // Если true — след не будет прыгать вверх/вниз (только XZ)
    private static final boolean FLAT_Y = false;


    private final Map<UUID, Deque<PoseSnapshot>> snapshots = new HashMap<>();
    private final Map<UUID, Integer> lastRecordedTick = new HashMap<>();

    public DashAfterimageLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent) {
        super(parent);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight,
                       AbstractClientPlayer player,
                       float limbSwing, float limbSwingAmount, float partialTick,
                       float ageInTicks, float netHeadYaw, float headPitch) {

        Deque<PoseSnapshot> q = snapshots.computeIfAbsent(player.getUUID(), u -> new ArrayDeque<>());

        boolean hasTrail = hasDashTrailEffect(player);

        if (hasTrail) {
            int tick = player.tickCount;
            Integer last = lastRecordedTick.get(player.getUUID());
            if (last == null || last != tick) {
                lastRecordedTick.put(player.getUUID(), tick);
                q.addFirst(PoseSnapshot.capture(player, this.getParentModel(), partialTick));
                while (q.size() > MAX_SNAPSHOTS) q.removeLast();
            }
        }

        // 2) удаляем старые
        while (!q.isEmpty() && (player.tickCount - q.getLast().tickCreated) > LIFE_TICKS) {
            q.removeLast();
        }

        if (q.isEmpty()) return;

        Vec3 curPos = player.getPosition(partialTick);
        float curYaw = Mth.rotLerp(partialTick, player.yBodyRotO, player.yBodyRot);

        PlayerModel<AbstractClientPlayer> model = this.getParentModel();

        PoseSnapshot restore = PoseSnapshot.captureOnlyPose(model);

        int i = 0;
        for (PoseSnapshot snap : q) {
            float age = (player.tickCount - snap.tickCreated) + partialTick;
            float k = 1.0f - (age / (float) LIFE_TICKS);
            if (k <= 0) continue;

            float alpha = MAX_ALPHA * k;

            double dx = snap.pos.x - curPos.x;
            double dy = snap.pos.y - curPos.y;
            double dz = snap.pos.z - curPos.z;
            if (FLAT_Y) dy = 0.0;

            poseStack.pushPose();

            /*
             * ВАЖНО:
             * poseStack уже содержит повороты (yaw/pitch/roll) текущего игрока.
             * Если просто translate(dx,dy,dz), 
             * localDelta = inverse(rotationMatrixOfPoseStack) * worldDelta
             */
            Matrix3f invRot = new Matrix3f(poseStack.last().pose()).invert();
            Vector3f localDelta = new Vector3f((float) dx, (float) dy, (float) dz);
            invRot.transform(localDelta);

            poseStack.translate(localDelta.x, localDelta.y, localDelta.z + (i * 0.001));

            // Повернём "призрака" на yaw из момента снимка (только Y, чтобы не усложнять)
            poseStack.mulPose(Axis.YP.rotationDegrees(snap.yaw - curYaw));

            snap.applyPoseTo(model);

            var vc = buffer.getBuffer(RenderType.entityTranslucent(player.getSkin().texture()));
            int packedColor = packColor(TINT_R, TINT_G, TINT_B, alpha);

            model.renderToBuffer(
                    poseStack,
                    vc,
                    LightTexture.FULL_BRIGHT,
                    OverlayTexture.NO_OVERLAY,
                    packedColor
            );

            poseStack.popPose();
            i++;
        }

        restore.applyPoseTo(model);
    }

private static boolean hasDashTrailEffect(AbstractClientPlayer player) {
    return player.getPersistentData().getBoolean("DashTrailActive");
}

    private static int packColor(float r, float g, float b, float a) {
        int ai = Mth.clamp((int) (a * 255.0f), 0, 255);
        int ri = Mth.clamp((int) (r * 255.0f), 0, 255);
        int gi = Mth.clamp((int) (g * 255.0f), 0, 255);
        int bi = Mth.clamp((int) (b * 255.0f), 0, 255);
        return (ai << 24) | (ri << 16) | (gi << 8) | bi;
    }

    private record PoseSnapshot(
            Vec3 pos, float yaw, int tickCreated,
            PartPose head, PartPose hat, PartPose body,
            PartPose rightArm, PartPose leftArm, PartPose rightLeg, PartPose leftLeg,
            PartPose jacket, PartPose rightSleeve, PartPose leftSleeve, PartPose rightPants, PartPose leftPants
    ) {
        static PoseSnapshot capture(AbstractClientPlayer p, PlayerModel<?> m, float partialTick) {
            float bodyYaw = Mth.rotLerp(partialTick, p.yBodyRotO, p.yBodyRot);
            return new PoseSnapshot(
                    p.getPosition(partialTick),
                    bodyYaw,
                    p.tickCount,
                    PartPose.of(m.head), PartPose.of(m.hat), PartPose.of(m.body),
                    PartPose.of(m.rightArm), PartPose.of(m.leftArm),
                    PartPose.of(m.rightLeg), PartPose.of(m.leftLeg),
                    PartPose.of(m.jacket),
                    PartPose.of(m.rightSleeve), PartPose.of(m.leftSleeve),
                    PartPose.of(m.rightPants), PartPose.of(m.leftPants)
            );
        }

        static PoseSnapshot captureOnlyPose(PlayerModel<?> m) {
            return new PoseSnapshot(
                    Vec3.ZERO, 0, 0,
                    PartPose.of(m.head), PartPose.of(m.hat), PartPose.of(m.body),
                    PartPose.of(m.rightArm), PartPose.of(m.leftArm),
                    PartPose.of(m.rightLeg), PartPose.of(m.leftLeg),
                    PartPose.of(m.jacket),
                    PartPose.of(m.rightSleeve), PartPose.of(m.leftSleeve),
                    PartPose.of(m.rightPants), PartPose.of(m.leftPants)
            );
        }

        void applyPoseTo(PlayerModel<?> m) {
            head.apply(m.head);
            hat.apply(m.hat);
            body.apply(m.body);
            rightArm.apply(m.rightArm);
            leftArm.apply(m.leftArm);
            rightLeg.apply(m.rightLeg);
            leftLeg.apply(m.leftLeg);
            jacket.apply(m.jacket);
            rightSleeve.apply(m.rightSleeve);
            leftSleeve.apply(m.leftSleeve);
            rightPants.apply(m.rightPants);
            leftPants.apply(m.leftPants);
        }
    }

    private record PartPose(float xRot, float yRot, float zRot) {
        static PartPose of(ModelPart p) {
            return new PartPose(p.xRot, p.yRot, p.zRot);
        }

        void apply(ModelPart p) {
            p.xRot = xRot;
            p.yRot = yRot;
            p.zRot = zRot;
        }
    }
}