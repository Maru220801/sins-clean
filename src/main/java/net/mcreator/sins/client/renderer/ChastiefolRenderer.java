package net.mcreator.sins.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.sins.entity.ChastiefolEntity;
import net.mcreator.sins.client.model.animations.chastiefolAnimation;
import net.mcreator.sins.client.model.Modelchastiefol;

import com.mojang.blaze3d.vertex.PoseStack;

public class ChastiefolRenderer extends MobRenderer<ChastiefolEntity, Modelchastiefol<ChastiefolEntity>> {
	public ChastiefolRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(Modelchastiefol.LAYER_LOCATION)), 0.5f);
	}

	@Override
	protected void scale(ChastiefolEntity entity, PoseStack poseStack, float f) {
		poseStack.scale(1.7f, 1.7f, 1.7f);
	}

	@Override
	public ResourceLocation getTextureLocation(ChastiefolEntity entity) {
		return ResourceLocation.parse("sins:textures/entities/" + entity.getTexture() + ".png");
	}

	private static final class AnimatedModel extends Modelchastiefol<ChastiefolEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<ChastiefolEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(ChastiefolEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, chastiefolAnimation.defencestart, ageInTicks, 1f);
				this.animate(entity.animationState1, chastiefolAnimation.defenceactive, ageInTicks, 1f);
				this.animate(entity.animationState2, chastiefolAnimation.defencedisable, ageInTicks, 1f);
				this.animate(entity.animationState3, chastiefolAnimation.rotation, ageInTicks, 1f);
				this.animate(entity.animationState4, chastiefolAnimation.AttackRotation, ageInTicks, 1f);
				this.animate(entity.animationState5, chastiefolAnimation.AttackStop, ageInTicks, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(ChastiefolEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}