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

// Made with Blockbench 4.12.3
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class Modelfairywing2<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("sins", "modelfairywing_2"), "main");
	public final ModelPart armorBody;
	public final ModelPart bone2;
	public final ModelPart bone;

	public Modelfairywing2(ModelPart root) {
		this.armorBody = root.getChild("armorBody");
		this.bone2 = this.armorBody.getChild("bone2");
		this.bone = this.armorBody.getChild("bone");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition armorBody = partdefinition.addOrReplaceChild("armorBody", CubeListBuilder.create(), PartPose.offset(0.0F, 5.0F, 2.0F));
		PartDefinition bone2 = armorBody.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offset(-1.6896F, 0.6946F, -0.3565F));
		PartDefinition cube_r1 = bone2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(23, 45).mirror().addBox(-14.0F, -16.5085F, -1.0138F, 20.0F, 32.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-4.9776F, 2.0525F, 1.5645F, 0.0852F, 0.3051F, 0.0138F));
		PartDefinition bone = armorBody.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(1.8517F, 0.5F, -0.4658F));
		PartDefinition cube_r2 = bone.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(24, 45).addBox(-6.0F, -16.5F, -1.0F, 20.0F, 32.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.8729F, 2.2386F, 1.66F, 0.0852F, -0.3051F, 0.0138F));
		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		armorBody.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}
}