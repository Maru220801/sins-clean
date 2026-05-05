package net.mcreator.sins.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.core.registries.BuiltInRegistries;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.lang.reflect.*;
import java.util.HashMap;
import java.util.Map;

public class PlayerRightItemPhotonFxLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {

    private static final String FX_SUFFIX = "click";

    private static final ResourceLocation[] FALLBACK_FX = new ResourceLocation[] {
            ResourceLocation.fromNamespaceAndPath("sins", "default" + FX_SUFFIX),
            ResourceLocation.fromNamespaceAndPath("photon", "default" + FX_SUFFIX),
            ResourceLocation.fromNamespaceAndPath("sins", "swordblackflame"),
            ResourceLocation.fromNamespaceAndPath("photon", "swordblackflame")
    };

    private static final Map<Integer, FxInstance> FX = new HashMap<>();
    private static final Map<ResourceLocation, ResourceLocation> FX_ID_CACHE = new HashMap<>();

    public PlayerRightItemPhotonFxLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent) {
        super(parent);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight,
                       AbstractClientPlayer player,
                       float limbSwing, float limbSwingAmount, float partialTick,
                       float ageInTicks, float netHeadYaw, float headPitch) {
        updateFxFromModel(poseStack, player, this.getParentModel());
    }

    public static void onClientEntityTick(Entity e) {
        if (!(e instanceof AbstractClientPlayer p)) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) return;

        int key = p.getId();

        if (!hasMarker(p)) {
            stop(key, false);
            return;
        }

        if (mc.player == p && mc.options.getCameraType() == CameraType.FIRST_PERSON) {
            FxInstance inst = FX.get(key);
            if (inst == null) {
                inst = new FxInstance(p);
                FX.put(key, inst);
            }

            ResourceLocation fxId = resolveFxIdForPlayer(p);
            if (fxId == null) return;

            if (!inst.ensureStarted(fxId)) return;

            HandTransform t = computeFirstPersonApproxTransform(p, p.getMainHandItem());
            inst.setTarget(t);
        }
    }

    private void updateFxFromModel(PoseStack poseStack, AbstractClientPlayer player, PlayerModel<?> model) {
        int key = player.getId();

        if (!hasMarker(player)) {
            stop(key, false);
            return;
        }

        FxInstance inst = FX.get(key);
        if (inst == null) {
            inst = new FxInstance(player);
            FX.put(key, inst);
        }

        ResourceLocation fxId = resolveFxIdForPlayer(player);
        if (fxId == null) return;

        if (!inst.ensureStarted(fxId)) return;

        HandTransform t = computeRightItemWorldTransform(poseStack, model, player.getMainHandItem());
        inst.setTarget(t);
    }

    private static boolean hasMarker(AbstractClientPlayer player) {
        return player.getPersistentData().getBoolean("SwordTrailActive");
    }

    private static void stop(int key, boolean force) {
        FxInstance inst = FX.remove(key);
        if (inst != null) inst.kill(force);
    }

    private static ResourceLocation resolveFxIdForPlayer(AbstractClientPlayer player) {
        PhotonBridge.init();
        if (!PhotonBridge.available()) return null;

        ItemStack stack = player.getMainHandItem();

        // Если в руке пусто или это не меч — не показываем эффект
        if (stack == null || stack.isEmpty()) return null;
        if (!(stack.getItem() instanceof SwordItem)) return null;

        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(stack.getItem());

        // Проверяем кэш
        ResourceLocation cached = FX_ID_CACHE.get(itemId);
        if (cached != null) return cached;

        // Ищем эффект для конкретного предмета
        String fxPath = itemId.getPath() + FX_SUFFIX;
        ResourceLocation[] candidates = new ResourceLocation[] {
                ResourceLocation.fromNamespaceAndPath(itemId.getNamespace(), fxPath),
                ResourceLocation.fromNamespaceAndPath("sins", fxPath),
                ResourceLocation.fromNamespaceAndPath("photon", fxPath)
        };

        ResourceLocation found = firstExisting(candidates);
        if (found != null) {
            FX_ID_CACHE.put(itemId, found);
            return found;
        }

        // Если эффект для этого меча не найден — возвращаем null (без эффекта)
        return null;
    }

    private static ResourceLocation firstExisting(ResourceLocation[] ids) {
        for (ResourceLocation id : ids) {
            if (id == null) continue;
            if (PhotonBridge.fxExists(id)) return id;
        }
        return null;
    }

    // --- Transforms ---
    private static final class HandTransform {
        final Vec3 pos;
        final Quaternionf rot;
        final Vector3f scale;
        HandTransform(Vec3 pos, Quaternionf rot, Vector3f scale) {
            this.pos = pos; this.rot = rot; this.scale = scale;
        }
    }

    private static HandTransform computeRightItemWorldTransform(PoseStack poseStack, PlayerModel<?> model, ItemStack stack) {
        poseStack.pushPose();
        model.translateToHand(HumanoidArm.RIGHT, poseStack);

        poseStack.mulPose(Axis.XP.rotationDegrees(-90.0F));
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));

        SwordTrailPresetManager.Preset p = SwordTrailPresetManager.get(stack);
        if (p.rotX() != 0f) poseStack.mulPose(Axis.XP.rotationDegrees(p.rotX()));
        if (p.rotY() != 0f) poseStack.mulPose(Axis.YP.rotationDegrees(p.rotY()));
        if (p.rotZ() != 0f) poseStack.mulPose(Axis.ZP.rotationDegrees(p.rotZ()));

        poseStack.translate(p.x(), p.y(), p.z());

        Matrix4f mat = poseStack.last().pose();
        Vector3f camLocal = new Vector3f();
        mat.getTranslation(camLocal);
        Vec3 camWorld = Minecraft.getInstance().gameRenderer.getMainCamera().getPosition();
        Vec3 worldPos = camWorld.add(camLocal.x, camLocal.y, camLocal.z);

        Quaternionf rot = new Quaternionf();
        mat.getUnnormalizedRotation(rot);
        rot.normalize();

        poseStack.popPose();
        return new HandTransform(worldPos, rot, p.scaleVec());
    }

    private static HandTransform computeFirstPersonApproxTransform(AbstractClientPlayer player, ItemStack stack) {
        Minecraft mc = Minecraft.getInstance();
        Vec3 camPos = mc.gameRenderer.getMainCamera().getPosition();
        float yaw = mc.gameRenderer.getMainCamera().getYRot();
        float pitch = mc.gameRenderer.getMainCamera().getXRot();

        Vec3 forward = Vec3.directionFromRotation(pitch, yaw);
        Vec3 right = Vec3.directionFromRotation(0.0F, yaw + 90.0F);
        Vec3 up = right.cross(forward).normalize();

        double side = (player.getMainArm() == HumanoidArm.RIGHT) ? 1.0 : -1.0;
        Vec3 pos = camPos.add(forward.scale(0.55)).add(right.scale(0.35 * side)).add(up.scale(-0.25));

        SwordTrailPresetManager.Preset p = SwordTrailPresetManager.get(stack);
        pos = pos.add(right.scale(p.x() * side)).add(up.scale(p.y())).add(forward.scale(p.z()));

        Quaternionf rot = new Quaternionf()
                .rotateY((float) Math.toRadians(-yaw + 180.0f))
                .rotateX((float) Math.toRadians(pitch));
        rot.rotateX((float) Math.toRadians(-90.0f));
        rot.rotateY((float) Math.toRadians(180.0f));

        if (p.rotX() != 0f) rot.rotateX((float) Math.toRadians(p.rotX()));
        if (p.rotY() != 0f) rot.rotateY((float) Math.toRadians(p.rotY()));
        if (p.rotZ() != 0f) rot.rotateZ((float) Math.toRadians(p.rotZ()));
        rot.normalize();

        return new HandTransform(pos, rot, p.scaleVec());
    }

    // --- Runtime ---
    private static final class FxInstance {
        private final Level level;
        private volatile Vec3 targetPos = Vec3.ZERO;
        private volatile float qx = 0f, qy = 0f, qz = 0f, qw = 1f;
        private volatile float sx = 1f, sy = 1f, sz = 1f;

        private Object fx;
        private Object runtime;
        private Object executorProxy;
        private ResourceLocation activeFxId = null;

        FxInstance(AbstractClientPlayer player) { this.level = player.level(); }

        void setTarget(HandTransform t) {
            this.targetPos = t.pos;
            this.qx = t.rot.x; this.qy = t.rot.y; this.qz = t.rot.z; this.qw = t.rot.w;
            this.sx = t.scale.x; this.sy = t.scale.y; this.sz = t.scale.z;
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

                if (this.executorProxy == null) {
                    kill(true);
                    return false;
                }
                PhotonBridge.emit(this.runtime, this.executorProxy);
                return true;
            } catch (Throwable t) {
                kill(true);
                return false;
            }
        }

        void kill(boolean force) {
            try {
                if (runtime != null) PhotonBridge.destroy(runtime, force);
            } catch (Throwable ignored) {
            } finally {
                runtime = null; executorProxy = null; fx = null; activeFxId = null;
            }
        }
    }

    // --- Bridge ---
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

                M_SET_POS = C_IFXOBJECT.getMethod("updatePos", Vector3f.class);
                M_SET_ROT = C_IFXOBJECT.getMethod("updateRotation", Quaternionf.class);
                M_SET_SCALE = C_IFXOBJECT.getMethod("updateScale", Vector3f.class);
                OK = true;
            } catch (Throwable t) {
                OK = false;
            }
        }

        static boolean available() { return OK; }
        static boolean fxExists(ResourceLocation id) {
            try { init(); if (!OK) return false; return M_GET_FX.invoke(null, id) != null; } catch (Throwable t) { return false; }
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
                if ((name.equals("getRandomSource") || (method.getReturnType() == RandomSource.class)) && method.getParameterCount() == 0) return rng;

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
            for (String n : names) { try { return c.getMethod(n, params); } catch (Exception e) {} }
            return null;
        }

        interface PosSupplier { Vec3 get(); }
        interface RotSupplier { Quaternionf get(); }
        interface ScaleSupplier { Vector3f get(); }
    }
}