package net.mcreator.sins.client.renderer;

import net.mcreator.sins.entity.SacredBarrierDomeEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;

public class SacredBarrierDomeRenderer extends HumanoidMobRenderer<SacredBarrierDomeEntity, HumanoidModel<SacredBarrierDomeEntity>> {
	public SacredBarrierDomeRenderer(EntityRendererProvider.Context context) {
		super(context, new HumanoidModel<>(context.bakeLayer(net.minecraft.client.model.geom.ModelLayers.PLAYER)), 0f);
	}

	@Override
	public ResourceLocation getTextureLocation(SacredBarrierDomeEntity entity) {
		return ResourceLocation.parse("sins:textures/entities/air.png");
	}
}