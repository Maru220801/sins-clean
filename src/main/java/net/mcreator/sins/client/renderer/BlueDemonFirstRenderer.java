package net.mcreator.sins.client.renderer;

import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.cache.object.BakedGeoModel;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;

import net.mcreator.sins.entity.model.BlueDemonFirstModel;
import net.mcreator.sins.entity.layer.BlueDemonFirstLayer;
import net.mcreator.sins.entity.BlueDemonFirstEntity;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

public class BlueDemonFirstRenderer extends GeoEntityRenderer<BlueDemonFirstEntity> {
	public BlueDemonFirstRenderer(EntityRendererProvider.Context renderManager) {
		super(renderManager, new BlueDemonFirstModel());
		this.shadowRadius = 0.5f;
		this.addRenderLayer(new BlueDemonFirstLayer(this));
	}

	@Override
	public RenderType getRenderType(BlueDemonFirstEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
		return RenderType.entityTranslucent(getTextureLocation(animatable));
	}

	@Override
	public void preRender(PoseStack poseStack, BlueDemonFirstEntity entity, BakedGeoModel model, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, int color) {
		float scale = 1f;
		this.scaleHeight = scale;
		this.scaleWidth = scale;
		super.preRender(poseStack, entity, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, color);
	}
}