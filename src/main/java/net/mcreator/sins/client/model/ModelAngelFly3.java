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
public class ModelAngelFly3<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("sins", "model_angel_fly_3"), "main");
	public final ModelPart bipedBody;
	public final ModelPart armorBody;
	public final ModelPart armorBody2;
	public final ModelPart bone2;
	public final ModelPart bone;
	public final ModelPart bone3;
	public final ModelPart bone4;
	public final ModelPart bone5;
	public final ModelPart bone6;

	public ModelAngelFly3(ModelPart root) {
		this.bipedBody = root.getChild("bipedBody");
		this.armorBody = this.bipedBody.getChild("armorBody");
		this.armorBody2 = this.armorBody.getChild("armorBody2");
		this.bone2 = this.armorBody2.getChild("bone2");
		this.bone = this.armorBody2.getChild("bone");
		this.bone3 = this.armorBody2.getChild("bone3");
		this.bone4 = this.armorBody2.getChild("bone4");
		this.bone5 = this.armorBody2.getChild("bone5");
		this.bone6 = this.armorBody2.getChild("bone6");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bipedBody = partdefinition.addOrReplaceChild("bipedBody", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition armorBody = bipedBody.addOrReplaceChild("armorBody", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 1.0F));
		PartDefinition armorBody2 = armorBody.addOrReplaceChild("armorBody2", CubeListBuilder.create(), PartPose.offset(0.0F, 5.0F, 2.0F));
		PartDefinition bone2 = armorBody2.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offset(-1.6896F, 0.6946F, -0.3565F));
		PartDefinition cube_r1 = bone2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(3, 24).addBox(-18.0F, -16.5085F, -1.0138F, 24.0F, 16.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.3776F, 9.0525F, 1.1645F, 0.0292F, 0.3151F, -0.1692F));
		PartDefinition bone = armorBody2.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(2.6017F, 0.5F, -0.4658F));
		PartDefinition cube_r2 = bone.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(4, 24).mirror().addBox(-6.0F, -16.5F, -1.0F, 24.0F, 16.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(0.5979F, 8.9886F, 1.385F, 0.032F, -0.3149F, 0.1876F));
		PartDefinition bone3 = armorBody2.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offset(5.7245F, 3.7386F, 0.6692F));
		PartDefinition cube_r3 = bone3.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-6.0F, -21.5F, -1.0F, 38.0F, 23.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(0.5F, 2.0F, 0.0F, 0.0879F, -0.3044F, 0.0046F));
		PartDefinition bone4 = armorBody2.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offset(-6.6672F, 3.9971F, 0.808F));
		PartDefinition cube_r4 = bone4.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 0).addBox(-32.0F, -21.5085F, -1.0138F, 38.0F, 23.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0852F, 0.3051F, 0.0138F));
		PartDefinition bone5 = armorBody2.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offset(-4.2422F, 9.7471F, 0.808F));
		PartDefinition cube_r5 = bone5.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(7, 41).addBox(-10.0F, -16.5085F, -1.0138F, 16.0F, 16.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.5F, 3.75F, 0.0F, -0.0279F, 0.3152F, -0.3528F));
		PartDefinition bone6 = armorBody2.addOrReplaceChild("bone6", CubeListBuilder.create(), PartPose.offset(3.1496F, 14.4886F, 1.4192F));
		PartDefinition cube_r6 = bone6.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(7, 41).mirror().addBox(-6.0F, -16.5F, -1.0F, 16.0F, 16.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-1.1F, -1.0F, 0.0F, -0.0251F, -0.3155F, 0.3712F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		bipedBody.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}
}