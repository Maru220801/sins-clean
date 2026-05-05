package net.mcreator.sins.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.mcreator.sins.SinsMod;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.lang.reflect.*;
import java.util.HashMap;
import java.util.Map;

public class FlightTrailLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {

    private static final Map<Integer, FxInstance> FX = new HashMap<>();

    private enum Limb {
        RIGHT_ARM(0), LEFT_ARM(1), RIGHT_LEG(2), LEFT_LEG(3);
        final int index;
        Limb(int i) { this.index = i; }
    }

    // Кэш выбранного FX id (чтобы не искать каждый кадр)
    private static ResourceLocation CACHED_FX_ID = null;
    private static boolean FX_LOOKUP_DONE = false;

    public FlightTrailLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent) {
        super(parent);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight,
                       AbstractClientPlayer player,
                       float limbSwing, float limbSwingAmount, float partialTick,
                       float ageInTicks, float netHeadYaw, float headPitch) {

        if (!hasFlightTrailMarker(player)) {
            stopAll(player.getId());
            return;
        }

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == player && mc.options.getCameraType() == CameraType.FIRST_PERSON) {
            // От первого лица на себе не рисуем (можете потом включить, если захотите)
            return;
        }

        ResourceLocation fxId = resolveFlightTrailFxId();
        if (fxId == null) {
            stopAll(player.getId());
            return;
        }

        PlayerModel<?> model = this.getParentModel();
        for (Limb limb : Limb.values()) {
            updateLimb(poseStack, player, model, limb, fxId);
        }
    }

    public static void onClientEntityTick(Entity e) {
        if (!(e instanceof AbstractClientPlayer p)) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) return;

        if (!hasFlightTrailMarker(p)) {
            stopAll(p.getId());
        }
    }

    private void updateLimb(PoseStack poseStack, AbstractClientPlayer player,
                            PlayerModel<?> model, Limb limb, ResourceLocation fxId) {

        int key = player.getId() * 10 + limb.index;

        FxInstance inst = FX.get(key);
        if (inst == null) {
            inst = new FxInstance(player);
            FX.put(key, inst);
        }

        PhotonBridge.init();
        if (!PhotonBridge.available()) return;

        if (!inst.ensureStarted(fxId)) return;

        LimbTransform t = computeLimbWorldTransform(poseStack, model, limb);
        inst.setTarget(t.pos, t.rot, t.scale);
    }

    private static boolean hasFlightTrailMarker(AbstractClientPlayer player) {
        return player.getPersistentData().getBoolean("FlightTrailActive");
    }

    public static void stopAll(int playerId) {
        for (Limb limb : Limb.values()) {
            int key = playerId * 10 + limb.index;
            FxInstance inst = FX.remove(key);
            if (inst != null) inst.kill(false);
        }
    }

    // ===== FX resolve (sins/photon + sins:photon/...)
    private static ResourceLocation resolveFlightTrailFxId() {
        PhotonBridge.init();
        if (!PhotonBridge.available()) return null;

        if (FX_LOOKUP_DONE) return CACHED_FX_ID;
        FX_LOOKUP_DONE = true;

        // Сначала ваш будущий формат (sins:photon/...)
        ResourceLocation[] candidates = new ResourceLocation[] {
                ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "photon/flight_trail"),
                ResourceLocation.fromNamespaceAndPath("photon",     "photon/flight_trail"),

                // Потом обычные
                ResourceLocation.fromNamespaceAndPath(SinsMod.MODID, "flight_trail"),
                ResourceLocation.fromNamespaceAndPath("photon",     "flight_trail")
        };

        for (ResourceLocation id : candidates) {
            if (id != null && PhotonBridge.fxExists(id)) {
                CACHED_FX_ID = id;
                return id;
            }
        }

        CACHED_FX_ID = null;
        return null;
    }

    // ══════════════════════════════════════════
    //  ТРАНСФОРМ КОНЕЧНОСТИ
    // ══════════════════════════════════════════

    private static final class LimbTransform {
        final Vec3 pos;
        final Quaternionf rot;
        final Vector3f scale;
        LimbTransform(Vec3 pos, Quaternionf rot, Vector3f scale) {
            this.pos = pos; this.rot = rot; this.scale = scale;
        }
    }

    private static LimbTransform computeLimbWorldTransform(PoseStack poseStack, PlayerModel<?> model, Limb limb) {
        poseStack.pushPose();

        switch (limb) {
            case RIGHT_ARM -> {
                model.translateToHand(HumanoidArm.RIGHT, poseStack);
                poseStack.mulPose(Axis.XP.rotationDegrees(-90.0F));
                poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
                poseStack.translate(0, 0.1, 0);
            }
            case LEFT_ARM -> {
                model.translateToHand(HumanoidArm.LEFT, poseStack);
                poseStack.mulPose(Axis.XP.rotationDegrees(-90.0F));
                poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
                poseStack.translate(0, 0.1, 0);
            }
            case RIGHT_LEG -> {
                translateToLeg(model, true, poseStack);
                poseStack.translate(0, 0.55, 0);
            }
            case LEFT_LEG -> {
                translateToLeg(model, false, poseStack);
                poseStack.translate(0, 0.55, 0);
            }
        }

        Matrix4f mat = poseStack.last().pose();
        Vector3f camLocal = new Vector3f();
        mat.getTranslation(camLocal);

        Vec3 camWorld = Minecraft.getInstance().gameRenderer.getMainCamera().getPosition();
        Vec3 worldPos = camWorld.add(camLocal.x, camLocal.y, camLocal.z);

        Quaternionf rot = new Quaternionf();
        mat.getUnnormalizedRotation(rot);
        rot.normalize();

        poseStack.popPose();

        return new LimbTransform(worldPos, rot, new Vector3f(0.5f, 0.5f, 0.5f));
    }

    private static void translateToLeg(PlayerModel<?> model, boolean right, PoseStack poseStack) {
        ModelPart leg = right ? model.rightLeg : model.leftLeg;
        float sideOffset = right ? -1.9F : 1.9F;
        poseStack.translate(sideOffset / 16.0F, 12.0F / 16.0F, 0);
        leg.translateAndRotate(poseStack);
    }

    // ══════════════════════════════════════════
    //  FxInstance
    // ══════════════════════════════════════════

    private static final class FxInstance {
        private final Level level;
        private volatile Vec3 targetPos = Vec3.ZERO;
        private volatile float qx = 0f, qy = 0f, qz = 0f, qw = 1f;
        private volatile float sx = 0.5f, sy = 0.5f, sz = 0.5f;

        private Object fx;
        private Object runtime;
        private Object executorProxy;
        private ResourceLocation activeFxId = null;

        FxInstance(AbstractClientPlayer player) { this.level = player.level(); }

        void setTarget(Vec3 pos, Quaternionf rot, Vector3f scale) {
            this.targetPos = pos;
            this.qx = rot.x; this.qy = rot.y; this.qz = rot.z; this.qw = rot.w;
            this.sx = scale.x; this.sy = scale.y; this.sz = scale.z;
        }

        boolean ensureStarted(ResourceLocation desiredFxId) {
            try {
                PhotonBridge.init();
                if (!PhotonBridge.available()) return false;
                if (runtime != null && desiredFxId.equals(activeFxId)) return true;

                kill(true);

                Object foundFx = PhotonBridge.getFX(desiredFxId);
                if (foundFx == null) return false;

                this.fx = foundFx;
                this.activeFxId = desiredFxId;
                this.runtime = PhotonBridge.createRuntime(this.fx);
                if (this.runtime == null) return false;

                this.executorProxy = PhotonBridge.createExecutorProxy(level,
                        () -> this.targetPos,
                        () -> new Quaternionf(qx, qy, qz, qw),
                        () -> new Vector3f(sx, sy, sz));

                if (this.executorProxy == null) { kill(true); return false; }

                PhotonBridge.emit(this.runtime, this.executorProxy);
                return true;
            } catch (Throwable t) {
                kill(true);
                return false;
            }
        }

        void kill(boolean force) {
            try { if (runtime != null) PhotonBridge.destroy(runtime, force); }
            catch (Throwable ignored) {}
            finally { runtime = null; executorProxy = null; fx = null; activeFxId = null; }
        }
    }

    // ══════════════════════════════════════════
    //  PhotonBridge (как у вас)
    // ══════════════════════════════════════════

    private static final class PhotonBridge {
        private static boolean INIT = false;
        private static boolean OK = false;
        private static Class<?> C_FX_HELPER, C_FX, C_FX_RUNTIME, C_IEXECUTOR, C_IFXOBJECT;
        private static Method M_GET_FX, M_CREATE_RUNTIME, M_EMIT, M_DESTROY;
        private static Method M_SET_POS, M_SET_ROT, M_SET_SCALE;

        static void init() {
            if (INIT) return;
            INIT = true;
            try {
                C_FX_HELPER  = Class.forName("com.lowdragmc.photon.client.fx.FXHelper");
                C_FX         = Class.forName("com.lowdragmc.photon.client.fx.FX");
                C_FX_RUNTIME = Class.forName("com.lowdragmc.photon.client.fx.FXRuntime");
                C_IEXECUTOR  = Class.forName("com.lowdragmc.photon.client.fx.IEffectExecutor");
                C_IFXOBJECT  = Class.forName("com.lowdragmc.photon.client.gameobject.IFXObject");

                M_GET_FX = C_FX_HELPER.getMethod("getFX", ResourceLocation.class);
                M_CREATE_RUNTIME = C_FX.getMethod("createRuntime");
                M_EMIT = getMethodAny(C_FX_RUNTIME, new String[]{"emmit", "emit"}, C_IEXECUTOR);
                M_DESTROY = C_FX_RUNTIME.getMethod("destroy", boolean.class);

                M_SET_POS   = C_IFXOBJECT.getMethod("updatePos", Vector3f.class);
                M_SET_ROT   = C_IFXOBJECT.getMethod("updateRotation", Quaternionf.class);
                M_SET_SCALE = C_IFXOBJECT.getMethod("updateScale", Vector3f.class);
                OK = true;
            } catch (Throwable t) {
                OK = false;
            }
        }

        static boolean available() { return OK; }

        static boolean fxExists(ResourceLocation id) {
            try { init(); if (!OK) return false; return M_GET_FX.invoke(null, id) != null; }
            catch (Throwable t) { return false; }
        }

        static Object getFX(ResourceLocation id) throws Exception { return M_GET_FX.invoke(null, id); }
        static Object createRuntime(Object fx) throws Exception { return M_CREATE_RUNTIME.invoke(fx); }
        static void emit(Object runtime, Object proxy) throws Exception { M_EMIT.invoke(runtime, proxy); }
        static void destroy(Object runtime, boolean force) throws Exception { M_DESTROY.invoke(runtime, force); }

        static Object createExecutorProxy(Level level, PosSupplier pos, RotSupplier rot, ScaleSupplier scale) {
            final RandomSource rng = RandomSource.create();
            InvocationHandler handler = (proxy, method, args) -> {
                String name = method.getName();
                if (name.equals("getLevel") && method.getParameterCount() == 0) return level;
                if (method.getReturnType() == RandomSource.class && method.getParameterCount() == 0) return rng;

                if (args != null && args.length >= 1 && args[0] != null && C_IFXOBJECT.isInstance(args[0])) {
                    Object fxObject = args[0];
                    Vec3 p = pos.get();
                    M_SET_POS.invoke(fxObject, new Vector3f((float)p.x, (float)p.y, (float)p.z));
                    M_SET_ROT.invoke(fxObject, rot.get());
                    M_SET_SCALE.invoke(fxObject, scale.get());
                    return null;
                }
                Class<?> rt = method.getReturnType();
                if (rt == boolean.class) return false;
                if (rt == int.class) return 0;
                if (rt == float.class) return 0f;
                return null;
            };
            return Proxy.newProxyInstance(C_IEXECUTOR.getClassLoader(), new Class[]{C_IEXECUTOR}, handler);
        }

        static Method getMethodAny(Class<?> c, String[] names, Class<?>... params) {
            for (String n : names) { try { return c.getMethod(n, params); } catch (Exception ignored) {} }
            return null;
        }

        interface PosSupplier { Vec3 get(); }
        interface RotSupplier { Quaternionf get(); }
        interface ScaleSupplier { Vector3f get(); }
    }
}