package net.mcreator.sins.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.sins.entity.BlueDemonFirstEntity;

public class BlueDemonFirstModel extends GeoModel<BlueDemonFirstEntity> {
	@Override
	public ResourceLocation getAnimationResource(BlueDemonFirstEntity entity) {
		return ResourceLocation.parse("sins:animations/bluedemonfirst.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(BlueDemonFirstEntity entity) {
		return ResourceLocation.parse("sins:geo/bluedemonfirst.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(BlueDemonFirstEntity entity) {
		return ResourceLocation.parse("sins:textures/entities/" + entity.getTexture() + ".png");
	}

}