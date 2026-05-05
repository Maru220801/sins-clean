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

// Made with Blockbench 4.10.3
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class ModelGodlessSkillVer<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("sins", "model_godless_skill_ver"), "main");
	public final ModelPart bone;

	public ModelGodlessSkillVer(ModelPart root) {
		this.bone = root.getChild("bone");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.9176F, 18.4919F, 1.2528F, 0.0F, 1.5708F, 0.0F));
		PartDefinition cube_r1 = bone.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(2, 13).addBox(8.0692F, -0.2625F, -5.801F, 10.075F, 0.475F, 1.375F, new CubeDeformation(0.0F)).texOffs(2, 13).addBox(8.1129F, -0.3125F, -5.6785F, 10.425F, 0.55F, 1.3F, new CubeDeformation(0.0F))
						.texOffs(2, 13).addBox(8.224F, -0.3625F, -5.4706F, 10.525F, 0.675F, 1.05F, new CubeDeformation(0.0F)).texOffs(2, 12).addBox(9.8639F, -0.1125F, -4.7902F, 10.25F, 0.325F, 0.45F, new CubeDeformation(0.0F)).texOffs(2, 12)
						.addBox(9.2928F, -0.1625F, -4.9222F, 10.55F, 0.425F, 0.575F, new CubeDeformation(0.0F)).texOffs(2, 12).addBox(9.1813F, -0.2375F, -5.0301F, 10.375F, 0.575F, 0.675F, new CubeDeformation(0.0F)).texOffs(2, 12)
						.addBox(8.6102F, -0.2875F, -5.1621F, 10.6F, 0.675F, 0.8F, new CubeDeformation(0.0F)).texOffs(2, 12).addBox(8.266F, -0.3875F, -5.3089F, 10.625F, 0.775F, 0.95F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0083F, -0.0044F, 2.6609F, -1.5708F, 0.0F, 0.3927F));
		PartDefinition cube_r2 = bone.addOrReplaceChild("cube_r2",
				CubeListBuilder.create().texOffs(2, 12).addBox(-18.1181F, -0.3125F, -5.3534F, 7.625F, 0.7F, 0.85F, new CubeDeformation(0.0F)).texOffs(2, 12).addBox(-18.4811F, -0.2625F, -5.2369F, 8.0F, 0.575F, 0.75F, new CubeDeformation(0.0F))
						.texOffs(2, 12).addBox(-18.9172F, -0.1875F, -5.129F, 8.375F, 0.425F, 0.65F, new CubeDeformation(0.0F)).texOffs(2, 12).addBox(-19.2746F, -0.1125F, -4.8904F, 8.675F, 0.275F, 0.4F, new CubeDeformation(0.0F)).texOffs(2, 12)
						.addBox(-17.811F, -0.3875F, -5.4378F, 9.2F, 0.8F, 0.925F, new CubeDeformation(0.0F)).texOffs(2, 13).addBox(-17.5633F, -0.3625F, -5.6275F, 9.05F, 0.725F, 1.0F, new CubeDeformation(0.0F)).texOffs(2, 13)
						.addBox(-17.2772F, -0.3125F, -5.8354F, 8.825F, 0.6F, 1.25F, new CubeDeformation(0.0F)).texOffs(2, 13).addBox(-16.8643F, -0.2625F, -5.9519F, 8.4F, 0.475F, 1.475F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0083F, -0.0044F, 2.6609F, -1.5708F, 0.0F, -0.3927F));
		PartDefinition cube_r3 = bone.addOrReplaceChild("cube_r3",
				CubeListBuilder.create().texOffs(2, 13).addBox(-10.0305F, -0.3875F, -1.7433F, 19.725F, 0.775F, 1.0F, new CubeDeformation(0.0F)).texOffs(2, 13).addBox(-10.0305F, -0.3625F, -1.9183F, 19.75F, 0.675F, 1.1F, new CubeDeformation(0.0F))
						.texOffs(2, 13).addBox(-10.0555F, -0.3125F, -2.1433F, 19.75F, 0.55F, 1.375F, new CubeDeformation(0.0F)).texOffs(2, 13).addBox(-10.1055F, -0.2625F, -2.2683F, 19.8F, 0.425F, 1.5F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0083F, -0.0044F, 2.6609F, -1.5708F, 0.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 46, 46);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}
}