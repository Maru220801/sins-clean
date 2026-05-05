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

// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class ModelFairySKil<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("sins", "model_fairy_s_kil"), "main");
	public final ModelPart group;
	public final ModelPart bone;

	public ModelFairySKil(ModelPart root) {
		this.group = root.getChild("group");
		this.bone = root.getChild("bone");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition group = partdefinition.addOrReplaceChild("group", CubeListBuilder.create(), PartPose.offset(0.6875F, 17.6555F, -7.2567F));
		PartDefinition cube_r1 = group.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(4, 29).addBox(-0.2125F, 2.9513F, -7.1662F, 0.325F, 10.55F, 0.575F, new CubeDeformation(0.0F)).texOffs(19, 28).addBox(-0.1625F, 3.5225F, -7.0343F, 0.225F, 10.25F, 0.45F, new CubeDeformation(0.0F))
						.texOffs(15, 26).addBox(-0.2875F, 2.8398F, -7.2742F, 0.475F, 10.375F, 0.675F, new CubeDeformation(0.0F)).texOffs(3, 24).mirror().addBox(-0.2625F, 2.2687F, -7.4061F, 0.5F, 10.6F, 0.8F, new CubeDeformation(0.0F)).mirror(false)
						.texOffs(20, 22).addBox(-0.2875F, 1.8552F, -7.5243F, 0.675F, 10.625F, 0.95F, new CubeDeformation(0.0F)).texOffs(18, 20).addBox(-0.2625F, 1.8133F, -7.686F, 0.575F, 10.525F, 1.05F, new CubeDeformation(0.0F)).texOffs(14, 18)
						.mirror().addBox(-0.2125F, 1.7022F, -7.8938F, 0.45F, 10.425F, 1.3F, new CubeDeformation(0.0F)).mirror(false).texOffs(8, 16).addBox(-0.1625F, 1.7277F, -8.045F, 0.325F, 10.075F, 1.375F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.125F, 8.0F, 7.25F, 0.0F, 1.5708F, 1.1781F));
		PartDefinition cube_r2 = group.addOrReplaceChild("cube_r2",
				CubeListBuilder.create().texOffs(27, 14).addBox(-0.0625F, -12.9331F, -7.1345F, 0.175F, 8.675F, 0.4F, new CubeDeformation(0.0F)).texOffs(30, 12).addBox(-0.1375F, -12.5757F, -7.3731F, 0.325F, 8.375F, 0.65F, new CubeDeformation(0.0F))
						.texOffs(29, 10).addBox(-0.2125F, -12.1396F, -7.4809F, 0.475F, 8.0F, 0.75F, new CubeDeformation(0.0F)).texOffs(28, 8).addBox(-0.2875F, -11.7767F, -7.5974F, 0.6F, 7.625F, 0.85F, new CubeDeformation(0.0F)).texOffs(25, 6)
						.addBox(-0.3125F, -11.5388F, -7.7105F, 0.7F, 9.2F, 0.925F, new CubeDeformation(0.0F)).texOffs(24, 4).addBox(-0.1625F, -10.5921F, -8.2246F, 0.35F, 8.475F, 1.475F, new CubeDeformation(0.0F)).texOffs(24, 2)
						.addBox(-0.2125F, -11.005F, -8.1081F, 0.45F, 8.875F, 1.25F, new CubeDeformation(0.0F)).texOffs(23, 0).addBox(-0.2625F, -11.2911F, -7.9002F, 0.6F, 9.05F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.125F, 8.0F, 7.25F, 0.0F, 1.5708F, 1.9635F));
		PartDefinition cube_r3 = group.addOrReplaceChild("cube_r3",
				CubeListBuilder.create().texOffs(15, 29).addBox(-0.2875F, -5.1055F, -6.2433F, 0.675F, 9.725F, 1.0F, new CubeDeformation(0.0F)).texOffs(11, 27).addBox(-0.2625F, -5.1305F, -6.4183F, 0.575F, 9.75F, 1.1F, new CubeDeformation(0.0F))
						.texOffs(7, 25).addBox(-0.2125F, -5.1055F, -6.6433F, 0.45F, 9.75F, 1.375F, new CubeDeformation(0.0F)).texOffs(0, 29).addBox(-0.1625F, -5.1055F, -6.7683F, 0.325F, 9.8F, 1.5F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.125F, 8.0F, 7.25F, 0.0F, 1.5708F, 1.5708F));
		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(8.0F, 24.0F, -8.0F));
		PartDefinition cube_r4 = bone.addOrReplaceChild("cube_r4",
				CubeListBuilder.create().texOffs(4, 29).addBox(-0.3875F, 8.8773F, -8.5384F, 0.675F, 10.55F, 0.575F, new CubeDeformation(0.0F)).texOffs(19, 28).addBox(-0.3375F, 9.4484F, -8.4065F, 0.575F, 10.25F, 0.45F, new CubeDeformation(0.0F))
						.texOffs(15, 26).addBox(-0.4625F, 8.7658F, -8.6464F, 0.825F, 10.375F, 0.675F, new CubeDeformation(0.0F)).texOffs(3, 24).mirror().addBox(-0.4375F, 8.1946F, -8.7783F, 0.85F, 10.6F, 0.8F, new CubeDeformation(0.0F)).mirror(false)
						.texOffs(20, 22).addBox(-0.4625F, 7.7812F, -8.8965F, 1.025F, 10.625F, 0.95F, new CubeDeformation(0.0F)).texOffs(18, 20).addBox(-0.4375F, 7.7392F, -9.0582F, 0.925F, 10.525F, 1.05F, new CubeDeformation(0.0F)).texOffs(14, 18)
						.mirror().addBox(-0.3875F, 7.6281F, -9.2661F, 0.8F, 10.425F, 1.3F, new CubeDeformation(0.0F)).mirror(false).texOffs(8, 16).addBox(-0.3375F, 7.6537F, -9.4173F, 0.675F, 10.075F, 1.375F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.1875F, 1.6555F, 7.9933F, 0.0F, 1.5708F, 1.1781F));
		PartDefinition cube_r5 = bone.addOrReplaceChild("cube_r5",
				CubeListBuilder.create().texOffs(27, 14).addBox(-0.2375F, -18.8591F, -8.5067F, 0.525F, 8.675F, 0.4F, new CubeDeformation(0.0F)).texOffs(30, 12).addBox(-0.3125F, -18.5017F, -8.7453F, 0.675F, 8.375F, 0.65F, new CubeDeformation(0.0F))
						.texOffs(29, 10).addBox(-0.3875F, -18.0656F, -8.8531F, 0.825F, 8.0F, 0.75F, new CubeDeformation(0.0F)).texOffs(28, 8).addBox(-0.4625F, -17.7026F, -8.9696F, 0.95F, 7.625F, 0.85F, new CubeDeformation(0.0F)).texOffs(25, 6)
						.addBox(-0.4875F, -17.4648F, -9.0828F, 1.05F, 9.2F, 0.925F, new CubeDeformation(0.0F)).texOffs(24, 4).addBox(-0.3375F, -16.518F, -9.5968F, 0.7F, 8.475F, 1.475F, new CubeDeformation(0.0F)).texOffs(24, 2)
						.addBox(-0.3875F, -16.931F, -9.4803F, 0.8F, 8.875F, 1.25F, new CubeDeformation(0.0F)).texOffs(23, 0).addBox(-0.4375F, -17.2171F, -9.2725F, 0.95F, 9.05F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.1875F, 1.6555F, 7.9933F, 0.0F, 1.5708F, 1.9635F));
		PartDefinition cube_r6 = bone.addOrReplaceChild("cube_r6",
				CubeListBuilder.create().texOffs(15, 29).addBox(-0.4625F, -11.1055F, -5.2433F, 1.025F, 21.725F, 1.0F, new CubeDeformation(0.0F)).texOffs(11, 27).addBox(-0.4375F, -11.1305F, -5.4183F, 0.925F, 21.75F, 1.1F, new CubeDeformation(0.0F))
						.texOffs(7, 25).addBox(-0.3875F, -11.1055F, -5.6433F, 0.8F, 21.75F, 1.375F, new CubeDeformation(0.0F)).texOffs(0, 29).addBox(-0.3375F, -11.1055F, -5.7683F, 0.675F, 21.8F, 1.5F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.1875F, 1.6555F, 7.9933F, 0.0F, 1.5708F, 1.5708F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		group.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}
}