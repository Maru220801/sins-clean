package net.mcreator.sins.client.photon;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.mcreator.sins.SinsMod;
import net.mcreator.sins.network.SinsModVariables;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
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

@EventBusSubscriber(modid = SinsMod.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class PlayerWingPhotonLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {

	// ===== FX IDs =====
	private static final ResourceLocation DEMON_START = rl("demon_wings_start");
	private static final ResourceLocation GODLESS_START = rl("godless_wings_start");

	// ===== per-player fx instances =====
	private static final Map<Integer, FxInstance> RIGHT_FX = new HashMap<>();
	private static final Map<Integer, FxInstance> LEFT_FX = new HashMap<>();
	private static final Map<Integer, FxInstance> START_FX = new HashMap<>();

	// 0 none, 1 demon, 2 godless, 3 fairy
	private static final Map<Integer, Integer> PREV_MODE = new HashMap<>();

	// flap state
	private static final Map<Integer, Float> FLAP_TIMERS = new HashMap<>();
	private static final Map<Integer, Float> FLAP_BLEND = new HashMap<>();

	// ===== attach offsets per race =====
	// Demon (как было у тебя)
	private static final float DEMON_SPREAD_X = 0.12f;
	private static final float DEMON_OFF_Y = -0.8f;
	private static final float DEMON_OFF_Z = -0.4f;

	// Godless: меньше назад (Z ближе к 0), шире развод по X чтобы не входили
	private static final float GODLESS_SPREAD_X = 0.14f;
	private static final float GODLESS_OFF_Y = -0.8f;
	private static final float GODLESS_OFF_Z = -0.28f;

	// Fairy: компактнее
	private static final float FAIRY_SPREAD_X = 0.11f;
	private static final float FAIRY_OFF_Y = -0.8f;
	private static final float FAIRY_OFF_Z = -0.35f;

	// ===== fairy mana scale =====
	private static final float MANA_MIN = 5000f;
	private static final float MANA_MAX = 15000f;

	// ===== flap profiles =====
	// style: 0 normal sine, 1 godless asymmetric (вперёд сильнее, назад мягче)
	private record FlapProfile(
			float speedIdle, float speedFly, float speedBoost,
			float ampIdle, float ampFly, float ampBoost,
			float baseIdle, float baseFly, float baseBoost,
			int style
	) {}

	// Demon 1в1 как было
	private static final FlapProfile FLAP_DEMON = new FlapProfile(
			0.0f, 0.025f, 0.04f,
			0.0f, 20.0f, 40.0f,
			-15.0f, 10.0f, 20.0f,
			0
	);

	// Godless: медленно, слегка впереди всегда, вперед сильнее
	private static final FlapProfile FLAP_GODLESS = new FlapProfile(
			0.0f, 0.012f, 0.018f,
			0.0f, 12.0f, 18.0f,
			16.0f, 18.0f, 20.0f,
			1
	);

	// Fairy: очень слабо и медленно
	private static final FlapProfile FLAP_FAIRY = new FlapProfile(
			0.0f, 0.010f, 0.014f,
			0.0f, 5.0f, 8.0f,
			8.0f, 9.0f, 10.0f,
			0
	);

	private static FlapProfile profileByMode(int mode) {
		return switch (mode) {
			case 1 -> FLAP_DEMON;
			case 2 -> FLAP_GODLESS;
			case 3 -> FLAP_FAIRY;
			default -> FLAP_DEMON;
		};
	}

	public PlayerWingPhotonLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent) {
		super(parent);
	}

	@SubscribeEvent
	public static void addLayers(EntityRenderersEvent.AddLayers event) {
		for (PlayerSkin.Model skin : event.getSkins()) {
			var renderer = event.getSkin(skin);
			if (renderer instanceof PlayerRenderer playerRenderer) {
				playerRenderer.addLayer(new PlayerWingPhotonLayer(playerRenderer));
			}
		}
	}

	/**
	 * Старый “файловый” рендер: в 1st person ваниль не вызывает render(),
	 * поэтому в 1st person обновляем через onClientFrame().
	 */
	public static void onClientFrame() {
		Minecraft mc = Minecraft.getInstance();
		if (mc.player == null || mc.level == null) return;
		if (!(mc.player instanceof AbstractClientPlayer p)) return;

		if (mc.options.getCameraType() != CameraType.FIRST_PERSON) return;

		// 1st person: обновляем FX вручную (позиция/поворот/скейл)
		updateFirstPerson(p);
	}

	@Override
	public void render(PoseStack poseStack,
					   MultiBufferSource buffer,
					   int packedLight,
					   AbstractClientPlayer player,
					   float limbSwing, float limbSwingAmount, float partialTick,
					   float ageInTicks, float netHeadYaw, float headPitch) {

		// 3rd person / видимые модели: обычная привязка к торсу
		updateThirdPerson(poseStack, player, this.getParentModel());
	}

	// ===================== MODE / CONDITIONS =====================

	// 0 none, 1 demon (только в полёте), 2 godless (всегда), 3 fairy (всегда если мана>=5000)
	private static int computeMode(SinsModVariables.PlayerVariables vars) {
		boolean demon = vars.Demon >= 1 && vars.DemonUnlockFly >= 1 && vars.isFlying;
		if (demon) return 1;

		if (vars.Godless >= 1) return 2;

		if (vars.Fairy >= 1 && vars.max_mana >= MANA_MIN) return 3;

		return 0;
	}

	private static float fairyScale(float mana) {
		if (mana < MANA_MIN) return 0f;
		if (mana >= MANA_MAX) return 1f;
		float t = (mana - MANA_MIN) / (MANA_MAX - MANA_MIN);
		return Mth.lerp(t, 0.5f, 1.0f);
	}

	private static ResourceLocation fxRight(int mode, int type) {
		return switch (mode) {
			case 1 -> rl("demon_wings_" + (type + 1) + "_right");     // 0..2
			case 2 -> rl("godless_wings_" + (type + 1) + "_right");   // 0..4
			case 3 -> rl("fairy_wings_" + (type + 1) + "_right");     // 0..4
			default -> null;
		};
	}

	private static ResourceLocation fxLeft(int mode, int type) {
		return switch (mode) {
			case 1 -> rl("demon_wings_" + (type + 1) + "_left");
			case 2 -> rl("godless_wings_" + (type + 1) + "_left");
			case 3 -> rl("fairy_wings_" + (type + 1) + "_left");
			default -> null;
		};
	}

	private static int clampType(int mode, int type) {
		if (mode == 1) return clamp(type, 0, 2);
		return clamp(type, 0, 4);
	}

	// ===================== TRANSITIONS / START FX =====================

	private static void onModeTransition(AbstractClientPlayer player, int newMode, int prevMode) {
		// demon start on appear/disappear
		if (prevMode == 1 || newMode == 1) playStartFx(player, DEMON_START);

		// godless start on appear/disappear
		if (prevMode == 2 || newMode == 2) playStartFx(player, GODLESS_START);
	}

	private static void playStartFx(AbstractClientPlayer player, ResourceLocation fxId) {
		int key = player.getId();

		FxInstance old = START_FX.remove(key);
		if (old != null) old.kill(true);

		FxInstance inst = new FxInstance(player);
		START_FX.put(key, inst);

		if (inst.ensureStarted(fxId)) {
			// пусть следует за игроком (на время жизни start FX)
			Vec3 pos = player.position().add(0, 1.2, 0);
			inst.setTarget(new HandTransform(pos, new Quaternionf(), new Vector3f(1, 1, 1)));
		}
	}

	private static void tickStartFollow(AbstractClientPlayer player) {
		FxInstance s = START_FX.get(player.getId());
		if (s == null) return;
		Vec3 pos = player.position().add(0, 1.2, 0);
		s.setTarget(new HandTransform(pos, new Quaternionf(), new Vector3f(1, 1, 1)));
	}

	// ===================== FLAP =====================

	private static void tickFlap(AbstractClientPlayer player, int mode) {
		int key = player.getId();
		var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
		FlapProfile p = profileByMode(mode);

		float targetBlend;
		if (vars.flightBoosting) targetBlend = 2.0f;
		else if (vars.isFlying && !player.onGround()) targetBlend = 1.0f;
		else targetBlend = 0.0f;

		float currentBlend = FLAP_BLEND.getOrDefault(key, 0.0f);
		float blendSpeed = (targetBlend > currentBlend) ? 0.08f : 0.05f;
		currentBlend = Mth.lerp(blendSpeed, currentBlend, targetBlend);
		FLAP_BLEND.put(key, currentBlend);

		float flapSpeed;
		if (currentBlend <= 1.0f) flapSpeed = Mth.lerp(currentBlend, p.speedIdle, p.speedFly);
		else flapSpeed = Mth.lerp(currentBlend - 1.0f, p.speedFly, p.speedBoost);

		float timer = FLAP_TIMERS.getOrDefault(key, 0.0f);
		timer += flapSpeed;
		if (timer > (float) (Math.PI * 2)) timer -= (float) (Math.PI * 2);
		FLAP_TIMERS.put(key, timer);
	}

	private static float flapAngleDeg(int playerKey, boolean rightSide, int mode) {
		float timer = FLAP_TIMERS.getOrDefault(playerKey, 0.0f);
		float blend = FLAP_BLEND.getOrDefault(playerKey, 0.0f);
		FlapProfile p = profileByMode(mode);

		float amp;
		float base;

		if (blend <= 1.0f) {
			amp = Mth.lerp(blend, p.ampIdle, p.ampFly);
			base = Mth.lerp(blend, p.baseIdle, p.baseFly);
		} else {
			float t = blend - 1.0f;
			amp = Mth.lerp(t, p.ampFly, p.ampBoost);
			base = Mth.lerp(t, p.baseFly, p.baseBoost);
		}

		float s = Mth.sin(timer);

		float flap;
		if (p.style == 1) {
			// Godless: вперед сильнее, назад мягче
			if (s >= 0f) {
				float f = (float) Math.pow(s, 0.65);
				flap = base + f * amp;
			} else {
				float b = (float) Math.pow(-s, 1.8);
				flap = base - b * amp * 0.45f;
			}
		} else {
			flap = base + s * amp;
		}

		return rightSide ? -flap : flap;
	}

	// ===================== UPDATE PATHS =====================

	private static void updateThirdPerson(PoseStack poseStack, AbstractClientPlayer player, PlayerModel<?> model) {
		int key = player.getId();
		var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);

		int mode = computeMode(vars);
		int prev = PREV_MODE.getOrDefault(key, 0);

		if (mode != prev) {
			onModeTransition(player, mode, prev);
			stopWingsOnly(key, true);
			PREV_MODE.put(key, mode);
		}

		if (mode == 0) {
			stop(key, true);
			return;
		}

		tickStartFollow(player);

		int type = clampType(mode, (int) vars.wings_type);

		ResourceLocation rightId = fxRight(mode, type);
		ResourceLocation leftId = fxLeft(mode, type);

		Vector3f scale = new Vector3f(1, 1, 1);
		if (mode == 3) {
			float s = fairyScale((float) vars.max_mana);
			scale.set(s, s, s);
		}

		tickFlap(player, mode);

		FxInstance right = RIGHT_FX.computeIfAbsent(key, k -> new FxInstance(player));
		if (right.ensureStarted(rightId)) {
			HandTransform t = computeBodyTransform(poseStack, model, true, key, mode, scale);
			right.setTarget(t);
		}

		FxInstance left = LEFT_FX.computeIfAbsent(key, k -> new FxInstance(player));
		if (left.ensureStarted(leftId)) {
			HandTransform t = computeBodyTransform(poseStack, model, false, key, mode, scale);
			left.setTarget(t);
		}
	}

	private static void updateFirstPerson(AbstractClientPlayer player) {
		int key = player.getId();
		var vars = player.getData(SinsModVariables.PLAYER_VARIABLES);

		int mode = computeMode(vars);
		int prev = PREV_MODE.getOrDefault(key, 0);

		if (mode != prev) {
			onModeTransition(player, mode, prev);
			stopWingsOnly(key, true);
			PREV_MODE.put(key, mode);
		}

		if (mode == 0) {
			stop(key, true);
			return;
		}

		tickStartFollow(player);

		int type = clampType(mode, (int) vars.wings_type);

		ResourceLocation rightId = fxRight(mode, type);
		ResourceLocation leftId = fxLeft(mode, type);

		Vector3f scale = new Vector3f(1, 1, 1);
		if (mode == 3) {
			float s = fairyScale((float) vars.max_mana);
			scale.set(s, s, s);
		}

		tickFlap(player, mode);

		FxInstance right = RIGHT_FX.computeIfAbsent(key, k -> new FxInstance(player));
		if (right.ensureStarted(rightId)) {
			right.setTarget(computeFirstPersonTransform(player, true, key, mode, scale));
		}

		FxInstance left = LEFT_FX.computeIfAbsent(key, k -> new FxInstance(player));
		if (left.ensureStarted(leftId)) {
			left.setTarget(computeFirstPersonTransform(player, false, key, mode, scale));
		}
	}

	// ===================== TRANSFORMS =====================

	private static HandTransform computeBodyTransform(PoseStack poseStack,
													 PlayerModel<?> model,
													 boolean rightSide,
													 int playerKey,
													 int mode,
													 Vector3f scale) {
		poseStack.pushPose();

		poseStack.translate(0.0f, 1.5f, 0.0f);
		poseStack.mulPose(Axis.ZP.rotationDegrees(180.0f));

		ModelPart body = model.body;
		body.translateAndRotate(poseStack);

		float side = rightSide ? -1.0f : 1.0f;

		float spreadX, offY, offZ;
		if (mode == 1) { spreadX = DEMON_SPREAD_X; offY = DEMON_OFF_Y; offZ = DEMON_OFF_Z; }
		else if (mode == 2) { spreadX = GODLESS_SPREAD_X; offY = GODLESS_OFF_Y; offZ = GODLESS_OFF_Z; }
		else { spreadX = FAIRY_SPREAD_X; offY = FAIRY_OFF_Y; offZ = FAIRY_OFF_Z; }

		poseStack.translate(spreadX * side, offY, offZ);

		float flap = flapAngleDeg(playerKey, rightSide, mode);
		poseStack.mulPose(Axis.YP.rotationDegrees(flap));
		poseStack.mulPose(Axis.YP.rotationDegrees(side * 15.0f));

		Matrix4f mat = poseStack.last().pose();

		Vector3f local = new Vector3f();
		mat.getTranslation(local);

		// как у тебя работало (камера + local)
		Vec3 camWorld = Minecraft.getInstance().gameRenderer.getMainCamera().getPosition();
		Vec3 worldPos = camWorld.add(local.x, local.y, local.z);

		Quaternionf rot = new Quaternionf();
		mat.getUnnormalizedRotation(rot);
		rot.normalize();

		poseStack.popPose();
		return new HandTransform(worldPos, rot, new Vector3f(scale));
	}

	private static HandTransform computeFirstPersonTransform(AbstractClientPlayer player,
															boolean rightSide,
															int playerKey,
															int mode,
															Vector3f scale) {
		Minecraft mc = Minecraft.getInstance();
		Vec3 camPos = mc.gameRenderer.getMainCamera().getPosition();

		float yaw = player.getYRot();

		Vec3 forward = Vec3.directionFromRotation(0.0F, yaw);
		Vec3 right = Vec3.directionFromRotation(0.0F, yaw + 90.0F);
		Vec3 up = new Vec3(0, 1, 0);

		double side = rightSide ? -1.0 : 1.0;

		// можно подкрутить под твою 1st-person-body модификацию
		double backOff = -0.28;
		double sideOff = 0.22;
		double upOff = -0.10;

		Vec3 pos = camPos
				.add(forward.scale(backOff))
				.add(right.scale(sideOff * side))
				.add(up.scale(upOff));

		float flap = flapAngleDeg(playerKey, rightSide, mode);
		float spread = (float) (side * 15.0f);

		Quaternionf rot = new Quaternionf()
				.rotateZ((float) Math.toRadians(180.0f))
				.rotateY((float) Math.toRadians(-yaw + 180.0f))
				.rotateY((float) Math.toRadians(flap + spread));
		rot.normalize();

		return new HandTransform(pos, rot, new Vector3f(scale));
	}

	// ===================== STOP =====================

	private static void stop(int key, boolean force) {
		stopWingsOnly(key, force);

		FxInstance s = START_FX.remove(key);
		if (s != null) s.kill(force);

		FLAP_TIMERS.remove(key);
		FLAP_BLEND.remove(key);
		PREV_MODE.remove(key);
	}

	private static void stopWingsOnly(int key, boolean force) {
		FxInstance r = RIGHT_FX.remove(key);
		if (r != null) r.kill(force);

		FxInstance l = LEFT_FX.remove(key);
		if (l != null) l.kill(force);
	}

	// ===================== UTILS =====================

	private static ResourceLocation rl(String path) {
		return ResourceLocation.fromNamespaceAndPath("photon", path);
	}

	private static int clamp(int v, int min, int max) {
		return Math.max(min, Math.min(max, v));
	}

	// ===================== DATA =====================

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

	// ===================== FX INSTANCE =====================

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

	// ===================== PHOTON BRIDGE =====================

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
				if ((name.equals("getRandomSource") || method.getReturnType() == RandomSource.class) && method.getParameterCount() == 0)
					return rng;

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
				try { return c.getMethod(n, params); }
				catch (Exception ignored) {}
			}
			return null;
		}

		interface PosSupplier { Vec3 get(); }
		interface RotSupplier { Quaternionf get(); }
		interface ScaleSupplier { Vector3f get(); }
	}
}