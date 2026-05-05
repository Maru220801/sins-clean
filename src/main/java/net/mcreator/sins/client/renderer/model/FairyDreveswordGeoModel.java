package net.mcreator.sins.client.renderer.model;

import net.mcreator.sins.entity.FairyDreveswordEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FairyDreveswordGeoModel extends GeoModel<FairyDreveswordEntity> {

    @Override
    public ResourceLocation getModelResource(FairyDreveswordEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("sins", "geo/fairy_spear.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FairyDreveswordEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("sins", "textures/entity/fairy_spear_verdant.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FairyDreveswordEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("sins", "animations/fairy_spear.animation.json");
    }
}
