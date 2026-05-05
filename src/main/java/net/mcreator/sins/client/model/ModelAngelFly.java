package net.mcreator.sins.client.model;

import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.EntityModel;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

// Made with Blockbench 5.0.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class ModelAngelFly<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("sins", "model_angel_fly"), "main");
	public final ModelPart bone5;

	public ModelAngelFly(ModelPart root) {
		this.bone5 = root.getChild("bone5");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bone5 = partdefinition.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition cube_r1 = bone5.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 45).addBox(-5.4484F, -4.7852F, -1.0632F, 9.55F, 8.325F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.0366F, 9.4995F, 2.7753F, 0.4877F, -0.2943F, -0.71F));
		PartDefinition cube_r2 = bone5.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(1, 45).addBox(-4.5416F, -3.2755F, -0.9368F, 9.55F, 8.325F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.7866F, 10.7495F, 3.2753F, 0.2572F, -0.5071F, -0.1361F));
		PartDefinition cube_r3 = bone5.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 45).mirror().addBox(-5.05F, -6.5085F, -1.0138F, 9.55F, 8.325F, 2.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-7.4172F, 12.2471F, 2.933F, 0.2373F, 0.2114F, 0.5932F));
		PartDefinition cube_r4 = bone5.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 45).mirror().addBox(-5.05F, -6.5085F, -1.0138F, 9.55F, 8.325F, 2.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-5.6672F, 14.2471F, 2.683F, 0.0852F, 0.3051F, 0.0138F));
		PartDefinition cube_r5 = bone5.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(20, 0).addBox(-14.0F, -16.5085F, -1.0138F, 20.0F, 27.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.9172F, 5.7471F, 4.808F, 0.2373F, 0.2114F, 0.5932F));
		PartDefinition cube_r6 = bone5.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, -16.5F, -1.0F, 20.0F, 27.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(13.7246F, 5.7386F, 5.0442F, 0.2391F, -0.2093F, -0.5743F));
		PartDefinition cube_r7 = bone5.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, -16.5F, -1.0F, 20.0F, 27.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.7245F, 9.2386F, 3.1942F, 0.0852F, -0.3051F, 0.0138F));
		PartDefinition cube_r8 = bone5.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-14.0F, -16.5085F, -1.0138F, 20.0F, 27.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-6.6672F, 9.0221F, 3.208F, 0.0852F, 0.3051F, 0.0138F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		bone5.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}
}