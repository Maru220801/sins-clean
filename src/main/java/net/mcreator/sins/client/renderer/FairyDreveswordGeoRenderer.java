package net.mcreator.sins.client.renderer;

import net.mcreator.sins.client.renderer.model.FairyDreveswordGeoModel;
import net.mcreator.sins.entity.FairyDreveswordEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FairyDreveswordGeoRenderer extends GeoEntityRenderer<FairyDreveswordEntity> {
    public FairyDreveswordGeoRenderer(net.minecraft.client.renderer.entity.EntityRendererProvider.Context ctx) {
        super(ctx, new FairyDreveswordGeoModel());
    }
}
