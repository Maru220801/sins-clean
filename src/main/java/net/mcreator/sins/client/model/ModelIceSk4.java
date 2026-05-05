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

// Made with Blockbench 4.12.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class ModelIceSk4<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("sins", "model_ice_sk_4"), "main");
	public final ModelPart bone;
	public final ModelPart bone2;
	public final ModelPart bone3;
	public final ModelPart bone4;
	public final ModelPart bone5;
	public final ModelPart bone6;
	public final ModelPart bone8;
	public final ModelPart bone9;

	public ModelIceSk4(ModelPart root) {
		this.bone = root.getChild("bone");
		this.bone2 = this.bone.getChild("bone2");
		this.bone3 = this.bone.getChild("bone3");
		this.bone4 = this.bone.getChild("bone4");
		this.bone5 = this.bone4.getChild("bone5");
		this.bone6 = this.bone4.getChild("bone6");
		this.bone8 = root.getChild("bone8");
		this.bone9 = this.bone8.getChild("bone9");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.9124F, 10.0199F, -0.25F));
		PartDefinition bone2 = bone.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offset(-15.0F, 0.0F, 0.0F));
		PartDefinition bone3 = bone.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offset(-33.0F, 0.0F, 0.0F));
		PartDefinition bone4 = bone.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition bone4_r1 = bone4.addOrReplaceChild("bone4_r1", CubeListBuilder.create().texOffs(113, 73).addBox(-20.794F, 12.1354F, -12.6312F, 8.0F, 8.0F, 14.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.2346F, 22.0119F, 0.0452F, -1.5509F, 0.7761F, 2.5473F));
		PartDefinition bone4_r2 = bone4.addOrReplaceChild("bone4_r2", CubeListBuilder.create().texOffs(113, 73).addBox(-16.9386F, 13.6665F, -10.4964F, 8.0F, 8.0F, 14.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.2346F, 22.0119F, 0.0452F, -1.1876F, 0.1537F, 2.7516F));
		PartDefinition bone4_r3 = bone4.addOrReplaceChild("bone4_r3", CubeListBuilder.create().texOffs(113, 73).addBox(-17.8567F, 14.5568F, -11.3873F, 8.0F, 8.0F, 14.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.2346F, 22.0119F, 0.0452F, -1.0579F, -0.1702F, 2.7659F));
		PartDefinition bone4_r4 = bone4.addOrReplaceChild("bone4_r4", CubeListBuilder.create().texOffs(113, 73).addBox(-19.543F, 14.2248F, -11.9682F, 8.0F, 8.0F, 14.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.2346F, 22.0119F, 0.0452F, -0.8771F, -0.573F, 2.718F));
		PartDefinition bone4_r5 = bone4.addOrReplaceChild("bone4_r5", CubeListBuilder.create().texOffs(113, 73).addBox(-19.3208F, 9.5957F, -9.3851F, 8.0F, 8.0F, 14.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.2346F, 22.0119F, 0.0452F, -2.8801F, 1.1392F, 1.3563F));
		PartDefinition bone4_r6 = bone4.addOrReplaceChild("bone4_r6", CubeListBuilder.create().texOffs(113, 73).addBox(-22.3508F, 11.6314F, -11.8408F, 8.0F, 8.0F, 14.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.2346F, 22.0119F, 0.0452F, 2.432F, 0.6502F, 0.52F));
		PartDefinition bone4_r7 = bone4.addOrReplaceChild("bone4_r7", CubeListBuilder.create().texOffs(113, 73).addBox(-22.5769F, 8.1618F, -10.0815F, 8.0F, 8.0F, 14.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.2346F, 22.0119F, 0.0452F, 2.7776F, 0.9652F, 0.7913F));
		PartDefinition bone4_r8 = bone4.addOrReplaceChild("bone4_r8", CubeListBuilder.create().texOffs(113, 73).addBox(-21.3228F, 13.1586F, -12.1973F, 8.0F, 8.0F, 14.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.2346F, 22.0119F, 0.0452F, 2.2171F, 0.2583F, 0.4042F));
		PartDefinition bone4_r9 = bone4.addOrReplaceChild("bone4_r9", CubeListBuilder.create().texOffs(113, 73).addBox(-20.4657F, 13.4258F, -11.9548F, 8.0F, 8.0F, 14.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.2346F, 22.0119F, 0.0452F, 2.0845F, -0.0647F, 0.3758F));
		PartDefinition bone4_r10 = bone4.addOrReplaceChild("bone4_r10", CubeListBuilder.create().texOffs(113, 73).addBox(-18.7237F, 13.0299F, -10.9585F, 8.0F, 8.0F, 14.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.2346F, 22.0119F, 0.0452F, -0.1223F, -1.1705F, 2.1371F));
		PartDefinition bone4_r11 = bone4.addOrReplaceChild("bone4_r11", CubeListBuilder.create().texOffs(113, 73).addBox(-20.8172F, 11.42F, -11.0372F, 8.0F, 8.0F, 14.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.2346F, 22.0119F, 0.0452F, -0.6202F, -0.9189F, 2.5579F));
		PartDefinition bone5 = bone4.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offset(-15.0F, 0.0F, 0.0F));
		PartDefinition bone5_r1 = bone5.addOrReplaceChild("bone5_r1", CubeListBuilder.create().texOffs(106, 66).addBox(-18.1229F, 12.9677F, -14.317F, 8.0F, 8.0F, 21.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.7654F, 22.0119F, 0.0452F, 1.6281F, -0.8969F, 0.5665F));
		PartDefinition bone5_r2 = bone5.addOrReplaceChild("bone5_r2", CubeListBuilder.create().texOffs(106, 66).addBox(-6.9985F, 19.2763F, -12.6939F, 8.0F, 8.0F, 21.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.7654F, 22.0119F, 0.0452F, -0.3623F, -1.0885F, 2.3488F));
		PartDefinition bone5_r3 = bone5.addOrReplaceChild("bone5_r3", CubeListBuilder.create().texOffs(106, 66).addBox(-25.659F, 5.3255F, -13.6097F, 8.0F, 8.0F, 21.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.7654F, 22.0119F, 0.0452F, -1.1546F, 0.0729F, 2.7591F));
		PartDefinition bone5_r4 = bone5.addOrReplaceChild("bone5_r4", CubeListBuilder.create().texOffs(106, 66).addBox(-7.8262F, 18.9809F, -12.908F, 8.0F, 8.0F, 21.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.7654F, 22.0119F, 0.0452F, 2.8971F, 1.0232F, 0.8954F));
		PartDefinition bone5_r5 = bone5.addOrReplaceChild("bone5_r5", CubeListBuilder.create().texOffs(106, 66).addBox(-26.016F, 5.9802F, -14.1216F, 8.0F, 8.0F, 21.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.7654F, 22.0119F, 0.0452F, 2.0684F, -0.1052F, 0.3752F));
		PartDefinition bone6 = bone4.addOrReplaceChild("bone6", CubeListBuilder.create(), PartPose.offset(-33.0F, 0.0F, 0.0F));
		PartDefinition bone8 = partdefinition.addOrReplaceChild("bone8", CubeListBuilder.create(), PartPose.offsetAndRotation(-78.883F, -76.9189F, 5.1978F, 0.0934F, -0.0254F, 0.1944F));
		PartDefinition bone8_r1 = bone8.addOrReplaceChild("bone8_r1", CubeListBuilder.create().texOffs(113, 71).addBox(-8.4106F, -16.6341F, -10.7979F, 4.9F, 4.6F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(94.8835F, 69.8867F, -14.4014F, 1.0995F, -0.8114F, 1.6859F));
		PartDefinition bone8_r2 = bone8.addOrReplaceChild("bone8_r2", CubeListBuilder.create().texOffs(114, 73).addBox(-13.3111F, -13.1097F, -3.5011F, 7.0F, 7.0F, 14.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(94.8835F, 69.8867F, -14.4014F, 0.3665F, -1.1579F, 2.5666F));
		PartDefinition bone8_r3 = bone8.addOrReplaceChild("bone8_r3", CubeListBuilder.create().texOffs(113, 71).addBox(-3.5222F, 16.649F, -16.6864F, 4.9F, 4.6F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(94.8835F, 69.8867F, -14.4014F, 1.3585F, 0.6888F, 0.957F));
		PartDefinition bone8_r4 = bone8.addOrReplaceChild("bone8_r4",
				CubeListBuilder.create().texOffs(114, 73).addBox(3.0081F, 10.0532F, -9.8354F, 7.0F, 7.0F, 14.75F, new CubeDeformation(0.0F)).texOffs(114, 73).addBox(6.7612F, 11.7588F, -9.7618F, 7.0F, 7.0F, 14.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(94.8835F, 69.8867F, -14.4014F, 1.4629F, 0.141F, 1.1451F));
		PartDefinition bone8_r5 = bone8.addOrReplaceChild("bone8_r5", CubeListBuilder.create().texOffs(113, 71).addBox(0.9312F, -6.7976F, -16.3595F, 4.9F, 4.6F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(94.8835F, 69.8867F, -14.4014F, 1.6578F, -0.1345F, 1.3823F));
		PartDefinition bone8_r6 = bone8.addOrReplaceChild("bone8_r6",
				CubeListBuilder.create().texOffs(107, 66).addBox(-5.6828F, -9.8143F, -20.025F, 7.0F, 7.0F, 21.75F, new CubeDeformation(0.0F)).texOffs(107, 66).addBox(-9.2788F, -8.5945F, -12.9837F, 7.0F, 7.0F, 21.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(94.8835F, 69.8867F, -14.4014F, 0.0619F, -1.1241F, 2.8481F));
		PartDefinition bone8_r7 = bone8.addOrReplaceChild("bone8_r7", CubeListBuilder.create().texOffs(113, 71).addBox(-6.9589F, -9.6776F, -19.6582F, 4.9F, 4.6F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(94.8835F, 69.8867F, -14.4014F, 0.9477F, -0.8963F, 1.8048F));
		PartDefinition bone8_r8 = bone8.addOrReplaceChild("bone8_r8", CubeListBuilder.create().texOffs(107, 66).addBox(0.0287F, 2.3629F, -7.0932F, 7.0F, 7.0F, 21.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(94.8835F, 69.8867F, -14.4014F, 1.8221F, 0.0133F, 1.5504F));
		PartDefinition bone8_r9 = bone8.addOrReplaceChild("bone8_r9", CubeListBuilder.create().texOffs(107, 66).addBox(1.0873F, 3.9579F, -13.0781F, 7.0F, 7.0F, 21.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(94.8835F, 69.8867F, -14.4014F, 1.057F, 0.1076F, 1.1684F));
		PartDefinition bone8_r10 = bone8.addOrReplaceChild("bone8_r10", CubeListBuilder.create().texOffs(113, 71).addBox(-3.9445F, -0.5367F, -21.3838F, 4.9F, 7.6F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(94.8835F, 69.8867F, -14.4014F, 1.9173F, 0.6536F, 0.9767F));
		PartDefinition bone8_r11 = bone8.addOrReplaceChild("bone8_r11", CubeListBuilder.create().texOffs(107, 66).addBox(1.3652F, -7.4193F, -8.8233F, 7.0F, 7.0F, 21.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(94.8835F, 69.8867F, -14.4014F, 1.6684F, -0.7069F, 1.4172F));
		PartDefinition bone9 = bone8.addOrReplaceChild("bone9", CubeListBuilder.create(), PartPose.offset(-83.2046F, -98.0612F, -5.4478F));
		return LayerDefinition.create(meshdefinition, 64, 32);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
		bone8.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}
}