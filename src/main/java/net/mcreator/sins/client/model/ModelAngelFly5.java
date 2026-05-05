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
public class ModelAngelFly5<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("sins", "model_angel_fly_5"), "main");
	public final ModelPart bipedBody;
	public final ModelPart armorBody;
	public final ModelPart armorBody2;
	public final ModelPart bone4;
	public final ModelPart bone;

	public ModelAngelFly5(ModelPart root) {
		this.bipedBody = root.getChild("bipedBody");
		this.armorBody = this.bipedBody.getChild("armorBody");
		this.armorBody2 = this.armorBody.getChild("armorBody2");
		this.bone4 = this.armorBody2.getChild("bone4");
		this.bone = this.armorBody2.getChild("bone");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bipedBody = partdefinition.addOrReplaceChild("bipedBody", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition armorBody = bipedBody.addOrReplaceChild("armorBody", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition armorBody2 = armorBody.addOrReplaceChild("armorBody2", CubeListBuilder.create(), PartPose.offset(0.0F, 5.0F, 2.0F));
		PartDefinition bone4 = armorBody2.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(5.3328F, 4.4971F, 0.658F, 0.0F, 0.0F, -1.0908F));
		PartDefinition cube_r1 = bone4.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(9, 45).mirror().addBox(-6.2332F, -6.908F, -1.2066F, 14.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-4.0055F, 2.9202F, 1.2F, -0.1732F, -0.3373F, 1.4119F));
		PartDefinition cube_r2 = bone4.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(4, 23).mirror().addBox(-12.0F, -9.0F, -1.0F, 24.0F, 18.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(3.8347F, 6.0097F, 1.0782F, -0.3728F, -0.2293F, 1.1339F));
		PartDefinition cube_r3 = bone4.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-6.0F, -17.5F, -1.0F, 31.0F, 21.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-0.0833F, 4.2665F, -2.3888F, -0.2673F, -0.27F, 0.7208F));
		PartDefinition bone = armorBody2.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(2.8328F, 16.6221F, -3.092F));
		PartDefinition cube_r4 = bone.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(8, 45).mirror().addBox(-6.6678F, -5.5949F, -1.5288F, 14.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-9.4901F, -8.4347F, 3.3121F, -2.9559F, -0.3242F, 2.8146F));
		PartDefinition cube_r5 = bone.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 0).addBox(-25.0F, -18.5085F, -1.0138F, 31.0F, 21.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.675F, -8.825F, 1.9F, -0.1792F, 0.3413F, 0.368F));
		PartDefinition cube_r6 = bone.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(3, 23).addBox(-12.0F, -9.0F, -1.0F, 24.0F, 18.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-14.0037F, -11.9469F, 6.127F, -0.3679F, 0.3387F, -0.1599F));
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