package net.mcreator.sins.client.mark;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.init.SinsModItems;
import net.mcreator.sins.network.SinsModVariables;
import net.mcreator.sins.network.frenzy.SinsFrenzyClientState;

@EventBusSubscriber(modid = SinsMod.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class SinsDemonMarkFaceRenderer {

	@SubscribeEvent
	public static void addLayers(EntityRenderersEvent.AddLayers event) {
		for (PlayerSkin.Model skin : event.getSkins()) {
			PlayerRenderer renderer = event.getSkin(skin);
			if (renderer != null) {
				renderer.addLayer(new DemonMarkLayer(renderer));
			}
		}
	}

	private static class DemonMarkLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
		private final ItemStack dummyHelmet;

		public DemonMarkLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent) {
			super(parent);
			this.dummyHelmet = new ItemStack(SinsModItems.DMS_1_V_1_HELMET.get());
		}

		@Override
		@SuppressWarnings({"rawtypes", "unchecked"})
		public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight,
				AbstractClientPlayer player, float limbSwing, float limbSwingAmount, float partialTicks,
				float ageInTicks, float netHeadYaw, float headPitch) {

			if (player == null) return;
			if (player.isSpectator()) return;
			if (player.isInvisible()) return;

			SinsModVariables.PlayerVariables vars = player.getData(SinsModVariables.PLAYER_VARIABLES);
			if ((int) vars.Demon != 1) return;
			if (vars.DmStage <= 0) return;

			// ordinary mark only outside Frenzy
			if (SinsFrenzyClientState.frenzyActive) return;

			double p = vars.DemonMark;
			if (p <= 0.0) return;

			float a1 = calcS1Alpha(p);
			float a2 = calcS2Alpha(p);
			float a3 = calcS3Alpha(p);

			if (a1 <= 0.003f && a2 <= 0.003f && a3 <= 0.003f) return;

			// visual type 1..5
			int visualType = Mth.clamp((int) Math.round(vars.DmVisualType), 1, 5);

			ResourceLocation texS1 = textureFor(visualType, 1);
			ResourceLocation texS2 = textureFor(visualType, 2);
			ResourceLocation texS3 = textureFor(visualType, 3);

			HumanoidModel armorModel = (HumanoidModel) IClientItemExtensions.of(dummyHelmet)
					.getHumanoidArmorModel(player, dummyHelmet, EquipmentSlot.HEAD, this.getParentModel());

			if (armorModel == null) return;

			HumanoidModel parent = (HumanoidModel) this.getParentModel();
			parent.copyPropertiesTo(armorModel);

			armorModel.crouching = player.isShiftKeyDown();
			armorModel.riding = parent.riding;
			armorModel.young = player.isBaby();

			int overlay = LivingEntityRenderer.getOverlayCoords(player, 0.0f);

			poseStack.pushPose();

			if (a1 > 0.003f) {
				VertexConsumer vc = buffer.getBuffer(RenderType.entityTranslucent(texS1));
				armorModel.renderToBuffer(poseStack, vc, packedLight, overlay, colorFromFloat(a1, 1.0f, 1.0f, 1.0f));
			}

			if (a2 > 0.003f) {
				VertexConsumer vc = buffer.getBuffer(RenderType.entityTranslucent(texS2));
				armorModel.renderToBuffer(poseStack, vc, packedLight, overlay, colorFromFloat(a2, 1.0f, 1.0f, 1.0f));
			}

			if (a3 > 0.003f) {
				VertexConsumer vc = buffer.getBuffer(RenderType.entityTranslucent(texS3));
				armorModel.renderToBuffer(poseStack, vc, packedLight, overlay, colorFromFloat(a3, 1.0f, 1.0f, 1.0f));
			}

			poseStack.popPose();
		}
	}

	private static ResourceLocation textureFor(int visualType, int stage) {
		// sins:textures/entities/dmv1s1.png ... dmv5s3.png
		return ResourceLocation.fromNamespaceAndPath(
				SinsMod.MODID,
				"textures/entities/dmv" + visualType + "s" + stage + ".png"
		);
	}

	// 75..100 fade in, then fades out by 150
	private static float calcS1Alpha(double p) {
		float in = smoothstep(75.0, 100.0, p);
		float out = 1.0f - smoothstep(112.5, 150.0, p);
		return clamp01(in * out);
	}

	// 112.5..150 fade in, then fades out by 200
	private static float calcS2Alpha(double p) {
		float in = smoothstep(112.5, 150.0, p);
		float out = 1.0f - smoothstep(150.0, 200.0, p);
		return clamp01(in * out);
	}

	// 150..200 fade in, then stays
	private static float calcS3Alpha(double p) {
		return smoothstep(150.0, 200.0, p);
	}

	private static float smoothstep(double edge0, double edge1, double x) {
		if (edge0 == edge1) return x >= edge1 ? 1.0f : 0.0f;
		float t = (float) ((x - edge0) / (edge1 - edge0));
		t = Mth.clamp(t, 0.0f, 1.0f);
		return t * t * (3.0f - 2.0f * t);
	}

	private static float clamp01(float v) {
		return Mth.clamp(v, 0.0f, 1.0f);
	}

	private static int colorFromFloat(float a, float r, float g, float b) {
		int ai = Mth.clamp((int) (a * 255.0f), 0, 255);
		int ri = Mth.clamp((int) (r * 255.0f), 0, 255);
		int gi = Mth.clamp((int) (g * 255.0f), 0, 255);
		int bi = Mth.clamp((int) (b * 255.0f), 0, 255);
		return (ai << 24) | (ri << 16) | (gi << 8) | bi;
	}
}