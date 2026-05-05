package net.mcreator.sins.client.renderer.model;

import net.mcreator.sins.entity.FairyDreveswordShardEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FairyDreveswordShardGeoModel extends GeoModel<FairyDreveswordShardEntity> {

    @Override
    public ResourceLocation getModelResource(FairyDreveswordShardEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("sins", "geo/fairy_spear_shard.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FairyDreveswordShardEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("sins", "textures/entity/fairy_spear_shard.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FairyDreveswordShardEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath("sins", "animations/fairy_spear_shard.animation.json");
    }
}
