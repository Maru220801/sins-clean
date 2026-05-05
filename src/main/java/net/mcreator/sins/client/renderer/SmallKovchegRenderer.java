package net.mcreator.sins.client.renderer;

import net.mcreator.sins.entity.SmallKovchegEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;

public class SmallKovchegRenderer extends HumanoidMobRenderer<SmallKovchegEntity, HumanoidModel<SmallKovchegEntity>> {
	public SmallKovchegRenderer(EntityRendererProvider.Context context) {
		super(context, new HumanoidModel<>(context.bakeLayer(net.minecraft.client.model.geom.ModelLayers.PLAYER)), 0f);
	}

	@Override
	public ResourceLocation getTextureLocation(SmallKovchegEntity entity) {
		return ResourceLocation.parse("sins:textures/entities/air.png");
	}
}