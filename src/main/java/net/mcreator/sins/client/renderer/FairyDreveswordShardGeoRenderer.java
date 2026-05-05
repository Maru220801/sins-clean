package net.mcreator.sins.client.renderer;

import net.mcreator.sins.client.renderer.model.FairyDreveswordShardGeoModel;
import net.mcreator.sins.entity.FairyDreveswordShardEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FairyDreveswordShardGeoRenderer extends GeoEntityRenderer<FairyDreveswordShardEntity> {
    public FairyDreveswordShardGeoRenderer(net.minecraft.client.renderer.entity.EntityRendererProvider.Context ctx) {
        super(ctx, new FairyDreveswordShardGeoModel());
    }
}
