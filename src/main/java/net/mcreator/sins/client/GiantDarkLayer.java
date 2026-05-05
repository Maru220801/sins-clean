package net.mcreator.sins.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.mcreator.sins.init.SinsModMobEffects;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;

public class GiantDarkLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {

    public GiantDarkLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent) {
        super(parent);
    }

    @Override
    public void render(
            PoseStack poseStack,
            MultiBufferSource buffer,
            int packedLight,
            AbstractClientPlayer player,
            float limbSwing,
            float limbSwingAmount,
            float partialTick,
            float ageInTicks,
            float netHeadYaw,
            float headPitch
    ) {
        if (!player.hasEffect(SinsModMobEffects.GIANT_EF)) return;

        int blockLight = packedLight & 0xFFFF;
        int skyLight = (packedLight >> 16) & 0xFFFF;

        blockLight = (int)(blockLight * 0.3);
        skyLight = (int)(skyLight * 0.3);

        int darkerLight = blockLight | (skyLight << 16);

        this.getParentModel().renderToBuffer(
                poseStack,
                buffer.getBuffer(this.getParentModel().renderType(player.getSkin().texture())),
                darkerLight,
                OverlayTexture.NO_OVERLAY
        );
    }
}