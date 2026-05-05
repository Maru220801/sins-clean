package net.mcreator.sins.client.photon;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.mcreator.sins.init.SinsModMobEffects;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;

@EventBusSubscriber(modid = "sins", value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class PlayerLightBladePhotonLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {

	private static final ResourceLocation FX_RIGHT = ResourceLocation.fromNamespaceAndPath("photon", "god_light_blade_right");
	private static final ResourceLocation FX_LEFT = ResourceLocation.fromNamespaceAndPath("photon", "god_light_blade_left");

	private static final Map<Integer, FxInstance> RIGHT_FX = new HashMap<>();
	private static final Map<Integer, FxInstance> LEFT_FX = new HashMap<>();

	private static final Vector3f BLADE_SCALE = new Vector3f(0.85f, 0.85f, 0.85f);

	private static final float ARM_OFFSET_X = 0.46f;
	private static final float ARM_OFFSET_Y = 1.08f;
	private static final float ARM_OFFSET_Z = 0.02f;

	private static final float FP_OFFSET_FORWARD = 0.34f;
	private static final float FP_OFFSET_SIDE = 0.28f;
	private static final float FP_OFFSET_UP = -0.10f;

	public PlayerLightBladePhotonLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent) {
		super(parent);
	}

	@SubscribeEvent
	public static void addLayers(EntityRenderersEvent.AddLayers event) {
		for (PlayerSkin.Model skin : event.getSkins()) {
			var renderer = event.getSkin(skin);
			if (renderer instanceof PlayerRenderer playerRenderer) {
				playerRenderer.addLayer(new PlayerLightBladePhotonLayer(playerRenderer));
			}
		}
	}

	@Override
	public void render(PoseStack poseStack,
					   net.minecraft.client.renderer.MultiBufferSource buffer,
					   int packedLight,
					   AbstractClientPlayer player,
					   float limbSwing, float limbSwingAmount, float partialTick,
					   float ageInTicks, float netHeadYaw, float headPitch) {

		updateFxFromModel(poseStack, player, this.getParentModel());
	}

	public static void onClientFrame() {
		Minecraft mc = Minecraft.getInstance();
		if (mc.player == null) return;
		if (!(mc.player instanceof AbstractClientPlayer p)) return;
		if (mc.level == null) return;

		if (!hasLightBlade(p)) {
			stop(p.getId(), true);
			return;
		}

		if (mc.options.getCameraType() == CameraType.FIRST_PERSON) {
			FxInstance right = RIGHT_FX.computeIfAbsent(p.getId(), k -> new FxInstance(p));
			FxInstance left = LEFT_FX.computeIfAbsent(p.getId(), k -> new FxInstance(p));

			if (right.ensureStarted(FX_RIGHT)) {
				HandTransform t = computeFirstPersonApproxTransform(p, true);
				right.setTarget(t);
			}

			if (left.ensureStarted(FX_LEFT)) {
				HandTransform t = computeFirstPersonApproxTransform(p, false);
				left.setTarget(t);
			}
		}
	}

	private void updateFxFromModel(PoseStack poseStack, AbstractClientPlayer player, PlayerModel<?> model) {
		int key = player.getId();

		if (!hasLightBlade(player)) {
			stop(key, true);
			return;
		}

		FxInstance right = RIGHT_FX.computeIfAbsent(key, k -> new FxInstance(player));
		FxInstance left = LEFT_FX.computeIfAbsent(key, k -> new FxInstance(player));

		if (right.ensureStarted(FX_RIGHT)) {
			HandTransform t = computeArmWorldTransform(poseStack, model, true);
			right.setTarget(t);
		}

		if (left.ensureStarted(FX_LEFT)) {
			HandTransform t = computeArmWorldTransform(poseStack, model, false);
			left.setTarget(t);
		}
	}

	private static boolean hasLightBlade(AbstractClientPlayer player) {
		Minecraft mc = Minecraft.getInstance();
		if (mc.player != player) return false;

		return player.getMainHandItem().isEmpty()
				&& player.getOffhandItem().isEmpty()
				&& player instanceof LivingEntity living
				&& hasRequiredEffect(living);
	}

	private static boolean hasRequiredEffect(LivingEntity living) {
		return living.hasEffect(SinsModMobEffects.GODLIGHTBLADE);
	}

	private static void stop(int key, boolean force) {
		FxInstance r = RIGHT_FX.remove(key);
		if (r != null) r.kill(force);

		FxInstance l = LEFT_FX.remove(key);
		if (l != null) l.kill(force);
	}

	private static final class HandTransform {
		final Vec3 pos;
		final Quaternionf rot;
		final Vector3f scale;

		HandTransform(Vec3 pos, Quaternionf rot, Vector3f scale) {
			this.pos = pos;
			this.rot = rot;
			this.scale = scale;
		}
	}

	private static HandTransform computeArmWorldTransform(PoseStack poseStack, PlayerModel<?> model, boolean rightArm) {
		poseStack.pushPose();

		ModelPart arm = rightArm ? model.rightArm : model.leftArm;
		arm.translateAndRotate(poseStack);

		float side = rightArm ? 1.0f : -1.0f;

		poseStack.translate(ARM_OFFSET_X * side, ARM_OFFSET_Y, ARM_OFFSET_Z);
		poseStack.mulPose(Axis.XP.rotationDegrees(180.0f));

		Matrix4f mat = poseStack.last().pose();
		Vector3f local = new Vector3f();
		mat.getTranslation(local);

		Vec3 camWorld = Minecraft.getInstance().gameRenderer.getMainCamera().getPosition();
		Vec3 worldPos = camWorld.add(local.x, local.y, local.z);

		Quaternionf rot = new Quaternionf();
		mat.getUnnormalizedRotation(rot);
		rot.normalize();

		poseStack.popPose();

		return new HandTransform(worldPos, rot, BLADE_SCALE);
	}

	private static HandTransform computeFirstPersonApproxTransform(AbstractClientPlayer player, boolean rightHand) {
		Minecraft mc = Minecraft.getInstance();
		Vec3 camPos = mc.gameRenderer.getMainCamera().getPosition();
		float yaw = mc.gameRenderer.getMainCamera().getYRot();
		float pitch = mc.gameRenderer.getMainCamera().getXRot();

		Vec3 forward = Vec3.directionFromRotation(pitch, yaw);
		Vec3 right = Vec3.directionFromRotation(0.0F, yaw + 90.0F);
		Vec3 up = right.cross(forward).normalize();

		double side = rightHand ? 1.0 : -1.0;

		Vec3 pos = camPos
				.add(forward.scale(FP_OFFSET_FORWARD))
				.add(right.scale(FP_OFFSET_SIDE * side))
				.add(up.scale(FP_OFFSET_UP));

		Quaternionf rot = new Quaternionf()
				.rotateY((float) Math.toRadians(-yaw + 180.0f))
				.rotateX((float) Math.toRadians(pitch));

		rot.rotateX((float) Math.toRadians(180.0f));
		rot.normalize();

		return new HandTransform(pos, rot, BLADE_SCALE);
	}

	private static final class FxInstance {
		private final Level level;

		private volatile Vec3 targetPos = Vec3.ZERO;
		private volatile float qx = 0f, qy = 0f, qz = 0f, qw = 1f;
		private volatile float sx = 1f, sy = 1f, sz = 1f;

		private Object fx;
		private Object runtime;
		private Object executorProxy;
		private ResourceLocation activeFxId = null;

		FxInstance(AbstractClientPlayer player) {
			this.level = player.level();
		}

		void setTarget(HandTransform t) {
			this.targetPos = t.pos;
			this.qx = t.rot.x;
			this.qy = t.rot.y;
			this.qz = t.rot.z;
			this.qw = t.rot.w;
			this.sx = t.scale.x;
			this.sy = t.scale.y;
			this.sz = t.scale.z;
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
				runtime = null;
				executorProxy = null;
				fx = null;
				activeFxId = null;
			}
		}
	}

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
				C_FX_HELPER = Class.forName("com.lowdragmc.photon.client.fx.FXHelper");
				C_FX = Class.forName("com.lowdragmc.photon.client.fx.FX");
				C_FX_RUNTIME = Class.forName("com.lowdragmc.photon.client.fx.FXRuntime");
				C_IEXECUTOR = Class.forName("com.lowdragmc.photon.client.fx.IEffectExecutor");
				C_IFXOBJECT = Class.forName("com.lowdragmc.photon.client.gameobject.IFXObject");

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

		static Object getFX(ResourceLocation id) throws Exception { return M_GET_FX.invoke(null, id); }
		static Object createRuntime(Object fx) throws Exception { return M_CREATE_RUNTIME.invoke(fx); }
		static void emit(Object runtime, Object proxy) throws Exception { M_EMIT.invoke(runtime, proxy); }
		static void destroy(Object runtime, boolean force) throws Exception { M_DESTROY.invoke(runtime, force); }

		static Object createExecutorProxy(Level level, PosSupplier pos, RotSupplier rot, ScaleSupplier scale) {
			final RandomSource rng = RandomSource.create();

			InvocationHandler handler = (proxy, method, args) -> {
				String name = method.getName();

				if (name.equals("getLevel") && method.getParameterCount() == 0) return level;
				if ((name.equals("getRandomSource") || method.getReturnType() == RandomSource.class) && method.getParameterCount() == 0) return rng;

				if (args != null && args.length >= 1 && args[0] != null && C_IFXOBJECT.isInstance(args[0])) {
					Object fxObject = args[0];
					Vec3 p = pos.get();
					M_SET_POS.invoke(fxObject, new Vector3f((float) p.x, (float) p.y, (float) p.z));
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
			for (String n : names) {
				try {
					return c.getMethod(n, params);
				} catch (Exception ignored) {
				}
			}
			return null;
		}

		interface PosSupplier { Vec3 get(); }
		interface RotSupplier { Quaternionf get(); }
		interface ScaleSupplier { Vector3f get(); }
	}
}