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
public class ModelGolemGS5<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("sins", "model_golem_gs_5"), "main");
	public final ModelPart bone9;
	public final ModelPart head;
	public final ModelPart bone6;
	public final ModelPart body;
	public final ModelPart bone5;
	public final ModelPart leftArm;
	public final ModelPart bone7;
	public final ModelPart bone4;
	public final ModelPart rightArm;
	public final ModelPart bone8;
	public final ModelPart bone3;
	public final ModelPart leftLeg;
	public final ModelPart bone12;
	public final ModelPart bone13;
	public final ModelPart rightLeg;
	public final ModelPart bone14;
	public final ModelPart bone15;

	public ModelGolemGS5(ModelPart root) {
		this.bone9 = root.getChild("bone9");
		this.head = this.bone9.getChild("head");
		this.bone6 = this.head.getChild("bone6");
		this.body = this.bone9.getChild("body");
		this.bone5 = this.body.getChild("bone5");
		this.leftArm = this.bone9.getChild("leftArm");
		this.bone7 = this.leftArm.getChild("bone7");
		this.bone4 = this.leftArm.getChild("bone4");
		this.rightArm = this.bone9.getChild("rightArm");
		this.bone8 = this.rightArm.getChild("bone8");
		this.bone3 = this.rightArm.getChild("bone3");
		this.leftLeg = this.bone9.getChild("leftLeg");
		this.bone12 = this.leftLeg.getChild("bone12");
		this.bone13 = this.leftLeg.getChild("bone13");
		this.rightLeg = this.bone9.getChild("rightLeg");
		this.bone14 = this.rightLeg.getChild("bone14");
		this.bone15 = this.rightLeg.getChild("bone15");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition bone9 = partdefinition.addOrReplaceChild("bone9", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition head = bone9.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -107.0F, -12.0F, 0.0436F, 0.0F, 0.0F));
		PartDefinition bone6 = head.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(62, 97).addBox(-14.25F, -9.25F, -17.5F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offset(7.25F, -1.3179F, 4.3011F));
		PartDefinition bone6_r1 = bone6.addOrReplaceChild("bone6_r1", CubeListBuilder.create().texOffs(18, 40).addBox(-1.0F, -15.0F, -1.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-11.0F, 5.0F, -12.0F, -0.1745F, 0.2618F, -0.6545F));
		PartDefinition bone6_r2 = bone6.addOrReplaceChild("bone6_r2", CubeListBuilder.create().texOffs(26, 53).addBox(-1.0F, -15.0F, -1.0F, 15.0F, 15.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-13.0F, 5.75F, -8.5F, -0.1745F, 0.5672F, 0.0F));
		PartDefinition body = bone9.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -83.0F, 0.0F, 0.0436F, 0.0F, 0.0F));
		PartDefinition bone5 = body.addOrReplaceChild(
				"bone5", CubeListBuilder.create().texOffs(13, 55).addBox(-9.6521F, -9.8564F, -12.9144F, 34.0F, 27.0F, 23.875F, new CubeDeformation(0.0F)).texOffs(13, 55)
						.addBox(-23.6521F, -9.8564F, -12.1894F, 31.0F, 27.0F, 23.875F, new CubeDeformation(0.0F)).texOffs(20, 40).mirror().addBox(-17.6521F, 12.1936F, -6.8144F, 34.0F, 20.0F, 18.65F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(2.1521F, 0.7878F, -6.2262F, 0.1309F, 0.0F, 0.0F));
		PartDefinition bone5_r1 = bone5.addOrReplaceChild("bone5_r1", CubeListBuilder.create().texOffs(0, 34).addBox(-24.25F, -43.25F, -1.0F, 31.25F, 16.25F, 29.125F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(13.5979F, 45.8936F, -10.1644F, 0.0F, -0.1309F, 0.0F));
		PartDefinition bone5_r2 = bone5.addOrReplaceChild("bone5_r2", CubeListBuilder.create().texOffs(0, 46).addBox(-20.0F, -43.25F, -1.0F, 27.0F, 16.25F, 29.125F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-14.9021F, 37.3936F, -13.1644F, 0.0F, 0.0873F, 0.3054F));
		PartDefinition bone5_r3 = bone5.addOrReplaceChild("bone5_r3", CubeListBuilder.create().texOffs(45, 42).addBox(-7.125F, -8.625F, -11.9375F, 23.25F, 17.25F, 23.875F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.1823F, -10.7758F, -0.1477F, -0.286F, 0.5633F, -0.5699F));
		PartDefinition bone5_r4 = bone5.addOrReplaceChild("bone5_r4", CubeListBuilder.create().texOffs(0, 43).addBox(-23.0F, -43.0F, -1.0F, 48.25F, 17.25F, 23.875F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.1521F, 14.1436F, -25.6644F, -0.5672F, -0.3927F, 0.3054F));
		PartDefinition bone5_r5 = bone5.addOrReplaceChild("bone5_r5", CubeListBuilder.create().texOffs(-3, 16).addBox(-26.0F, -43.0F, -1.0F, 54.0F, 17.25F, 23.875F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.1521F, 14.1436F, -25.6644F, -0.3927F, 0.0F, 0.0F));
		PartDefinition leftArm = bone9.addOrReplaceChild("leftArm", CubeListBuilder.create(), PartPose.offsetAndRotation(27.0F, -102.0F, -8.0F, 0.2559F, 0.056F, -0.211F));
		PartDefinition bone7 = leftArm.addOrReplaceChild("bone7", CubeListBuilder.create(), PartPose.offsetAndRotation(6.0925F, 42.3288F, -23.0004F, 0.0F, 0.0F, 0.1309F));
		PartDefinition bone7_r1 = bone7.addOrReplaceChild("bone7_r1",
				CubeListBuilder.create().texOffs(83, 76).addBox(56.166F, -23.3318F, -7.1971F, 7.25F, 7.75F, 4.25F, new CubeDeformation(0.0F)).texOffs(83, 76).addBox(40.6329F, -19.0946F, -7.3987F, 4.75F, 13.25F, 4.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.069F, -38.6637F, 14.1912F, -0.2833F, 0.4587F, 1.82F));
		PartDefinition bone7_r2 = bone7.addOrReplaceChild("bone7_r2", CubeListBuilder.create().texOffs(83, 76).addBox(13.418F, -21.1578F, -2.8871F, 26.75F, 8.5F, 9.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.069F, -38.6637F, 14.1912F, -0.7854F, 0.6545F, 1.6144F));
		PartDefinition bone7_r3 = bone7.addOrReplaceChild("bone7_r3", CubeListBuilder.create().texOffs(50, 75).addBox(21.1959F, -7.8081F, -5.2761F, 11.0F, 18.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.069F, -38.6637F, 14.1912F, -0.5236F, 0.1745F, 1.0472F));
		PartDefinition bone7_r4 = bone7.addOrReplaceChild("bone7_r4", CubeListBuilder.create().texOffs(83, 76).addBox(24.3442F, -24.112F, -0.8492F, 16.5F, 13.25F, 13.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-18.069F, -38.6637F, 7.1912F, -0.554F, 0.5264F, 1.3336F));
		PartDefinition bone7_r5 = bone7.addOrReplaceChild("bone7_r5", CubeListBuilder.create().texOffs(83, 76).addBox(24.3442F, -24.112F, -0.8492F, 16.5F, 13.25F, 13.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.069F, -38.6637F, 14.1912F, -0.3345F, 0.6786F, 1.7165F));
		PartDefinition bone7_r6 = bone7.addOrReplaceChild("bone7_r6", CubeListBuilder.create().texOffs(50, 75).addBox(36.4229F, -26.0001F, -18.0435F, 20.75F, 19.5F, 13.5F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.069F, -38.6637F, 14.1912F, -0.676F, 0.4587F, 1.82F));
		PartDefinition bone4 = leftArm.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offset(16.7871F, 71.7972F, -31.0431F));
		PartDefinition bone4_r1 = bone4.addOrReplaceChild("bone4_r1", CubeListBuilder.create().texOffs(83, 76).addBox(6.984F, -11.2515F, -2.6134F, 16.5F, 14.5F, 13.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.7636F, -68.1321F, 22.2339F, -0.4742F, 0.1954F, 1.2143F));
		PartDefinition bone4_r2 = bone4.addOrReplaceChild("bone4_r2",
				CubeListBuilder.create().texOffs(83, 76).addBox(-2.5292F, -6.7698F, 0.6295F, 26.75F, 8.5F, 9.25F, new CubeDeformation(0.0F)).texOffs(50, 75).addBox(-5.0292F, -12.0198F, -4.8705F, 13.5F, 17.0F, 18.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.7636F, -68.1321F, 22.2339F, -0.7854F, 0.1745F, 1.0472F));
		PartDefinition rightArm = bone9.addOrReplaceChild("rightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.0F, -97.0F, -6.0F, 0.215F, -0.0376F, 0.1705F));
		PartDefinition bone8 = rightArm.addOrReplaceChild("bone8", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.4764F, 32.6764F, -22.2932F, 0.0F, 0.0F, -0.1745F));
		PartDefinition bone8_r1 = bone8.addOrReplaceChild("bone8_r1", CubeListBuilder.create().texOffs(22, 65).addBox(4.1995F, -15.5061F, -6.5341F, 24.0F, 17.5F, 18.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.3868F, 0.4795F, 1.4813F));
		PartDefinition bone8_r2 = bone8.addOrReplaceChild("bone8_r2", CubeListBuilder.create().texOffs(32, 78).addBox(10.1638F, -9.0061F, -6.5777F, 15.75F, 14.0F, 14.5F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, -15.0F, 13.0F, -1.2829F, 0.4283F, 1.7174F));
		PartDefinition bone8_r3 = bone8.addOrReplaceChild("bone8_r3", CubeListBuilder.create().texOffs(32, 64).addBox(3.7814F, -12.6311F, -10.2266F, 11.0F, 20.125F, 21.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, -15.0F, 13.0F, -1.197F, 0.3571F, 1.9407F));
		PartDefinition bone3 = rightArm.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offset(1.5236F, 41.6764F, -22.2932F));
		PartDefinition bone3_r1 = bone3.addOrReplaceChild("bone3_r1", CubeListBuilder.create().texOffs(0, 61).addBox(-10.7796F, -11.3249F, -6.5178F, 17.0F, 14.5F, 13.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.25F, -24.0F, 13.0F, -1.2119F, 0.4368F, 1.9022F));
		PartDefinition bone3_r2 = bone3.addOrReplaceChild("bone3_r2",
				CubeListBuilder.create().texOffs(83, 76).addBox(-19.9437F, -8.3388F, -4.8241F, 26.75F, 8.5F, 9.25F, new CubeDeformation(0.0F)).texOffs(9, 53).addBox(-27.1937F, -13.0888F, -8.0741F, 18.25F, 20.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.25F, -24.0F, 13.0F, -1.197F, 0.3571F, 1.9407F));
		PartDefinition leftLeg = bone9.addOrReplaceChild("leftLeg", CubeListBuilder.create(), PartPose.offset(13.1F, -54.0F, 5.1F));
		PartDefinition bone12 = leftLeg.addOrReplaceChild("bone12", CubeListBuilder.create(), PartPose.offset(-1.1537F, 8.1243F, 0.0141F));
		PartDefinition bone_r1 = bone12.addOrReplaceChild("bone_r1", CubeListBuilder.create().texOffs(32, 62).mirror().addBox(-3.8525F, -8.3343F, -9.3475F, 9.0F, 10.0F, 15.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(4.8802F, 7.5233F, -14.1117F, 0.0873F, 0.0F, 0.0F));
		PartDefinition bone_r2 = bone12.addOrReplaceChild("bone_r2", CubeListBuilder.create().texOffs(32, 62).mirror().addBox(-9.6625F, -10.1058F, -6.0226F, 18.0F, 27.0F, 15.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(4.8802F, 9.5533F, -13.5317F, 0.2182F, 0.0F, 0.0F));
		PartDefinition bone_r3 = bone12.addOrReplaceChild("bone_r3", CubeListBuilder.create().texOffs(32, 62).mirror().addBox(-5.4132F, -14.2138F, -6.95F, 8.0F, 9.0F, 19.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(5.1746F, 2.7948F, -5.824F, -0.1487F, 0.1603F, 0.8171F));
		PartDefinition bone_r4 = bone12.addOrReplaceChild("bone_r4", CubeListBuilder.create().texOffs(32, 62).mirror().addBox(-5.2242F, -16.3662F, -9.357F, 8.0F, 9.0F, 18.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(0.5346F, 2.7948F, -5.824F, -0.1942F, -0.1001F, -0.4702F));
		PartDefinition bone_r5 = bone12.addOrReplaceChild("bone_r5", CubeListBuilder.create().texOffs(32, 62).mirror().addBox(-7.7539F, -5.2764F, -11.1377F, 16.0F, 10.0F, 18.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(5.1746F, 2.7948F, -5.824F, -0.4363F, 0.0F, 0.0F));
		PartDefinition bone_r6 = bone12.addOrReplaceChild("bone_r6", CubeListBuilder.create().texOffs(32, 62).mirror().addBox(-7.1469F, -13.2491F, -8.4F, 12.0F, 9.0F, 13.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(32, 62).mirror()
				.addBox(-7.1169F, -11.2191F, -10.14F, 14.0F, 9.0F, 16.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(5.1746F, 2.7948F, -5.824F, -0.2182F, 0.0F, 0.0F));
		PartDefinition bone13 = leftLeg.addOrReplaceChild("bone13", CubeListBuilder.create().texOffs(32, 62).mirror().addBox(-1.6F, -1.49F, -17.98F, 19.0F, 7.0F, 34.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(32, 62).mirror()
				.addBox(-0.919F, 0.365F, -23.78F, 18.0F, 5.0F, 29.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-3.596F, 49.01F, -10.44F));
		PartDefinition bone10_r1 = bone13.addOrReplaceChild("bone10_r1", CubeListBuilder.create().texOffs(32, 62).mirror().addBox(-10.3667F, 0.1643F, -12.4788F, 15.0F, 9.0F, 19.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(9.8667F, -8.9142F, 2.2477F, 0.5236F, 0.0F, 0.0F));
		PartDefinition bone10_r2 = bone13.addOrReplaceChild("bone10_r2", CubeListBuilder.create().texOffs(44, 74).mirror().addBox(4.2361F, -3.054F, -5.0342F, 15.0F, 5.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(20.789F, -22.2364F, -4.1745F, 0.1751F, -0.0632F, -0.7427F));
		PartDefinition bone10_r3 = bone13.addOrReplaceChild("bone10_r3", CubeListBuilder.create().texOffs(13, 70).mirror().addBox(-3.978F, -2.7508F, -5.4884F, 14.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(20.789F, -22.2364F, -4.1745F, 0.1751F, 0.0657F, -0.7199F));
		PartDefinition bone10_r4 = bone13.addOrReplaceChild("bone10_r4", CubeListBuilder.create().texOffs(32, 83).mirror().addBox(-13.5782F, -3.6606F, -8.4465F, 14.0F, 8.0F, 14.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(20.789F, -22.2364F, -4.1745F, 0.1799F, 0.2375F, -0.6888F));
		PartDefinition bone10_r5 = bone13.addOrReplaceChild("bone10_r5", CubeListBuilder.create().texOffs(32, 62).mirror().addBox(-19.5871F, -4.7339F, -11.0079F, 15.0F, 10.0F, 19.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(20.789F, -22.2364F, -4.1745F, 0.1844F, 0.3233F, -0.6724F));
		PartDefinition bone10_r6 = bone13.addOrReplaceChild("bone10_r6", CubeListBuilder.create().texOffs(32, 62).mirror().addBox(-12.1767F, -7.7558F, -9.7877F, 20.0F, 10.0F, 17.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(32, 62).mirror()
				.addBox(-11.3367F, 4.9442F, -10.6577F, 18.0F, 6.0F, 21.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(9.8667F, -8.9142F, 2.2477F, 0.3054F, 0.0F, 0.0F));
		PartDefinition rightLeg = bone9.addOrReplaceChild("rightLeg", CubeListBuilder.create(), PartPose.offset(-14.292F, -51.68F, 1.62F));
		PartDefinition bone14 = rightLeg.addOrReplaceChild("bone14", CubeListBuilder.create(), PartPose.offset(-4.2017F, 5.5722F, -4.9071F));
		PartDefinition bone_r7 = bone14.addOrReplaceChild("bone_r7", CubeListBuilder.create().texOffs(19, 95).mirror().addBox(-7.1469F, -13.2491F, -8.4F, 12.0F, 9.0F, 13.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(0.3346F, 3.027F, 2.5771F, -0.2182F, 0.0F, 0.0F));
		PartDefinition bone_r8 = bone14.addOrReplaceChild("bone_r8", CubeListBuilder.create().texOffs(19, 95).mirror().addBox(-5.4132F, -14.2138F, -6.95F, 8.0F, 9.0F, 19.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(0.3346F, 3.027F, 2.5771F, -0.1487F, 0.1603F, 0.8171F));
		PartDefinition bone_r9 = bone14.addOrReplaceChild("bone_r9", CubeListBuilder.create().texOffs(19, 95).mirror().addBox(-7.1169F, -11.2191F, -10.14F, 14.0F, 9.0F, 16.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(0.3346F, 3.027F, 0.2571F, -0.2182F, 0.0F, 0.0F));
		PartDefinition bone_r10 = bone14.addOrReplaceChild("bone_r10", CubeListBuilder.create().texOffs(19, 95).mirror().addBox(-7.7539F, -5.2764F, -11.1377F, 16.0F, 10.0F, 18.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(0.3346F, 3.027F, 0.2571F, -0.4363F, 0.0F, 0.0F));
		PartDefinition bone_r11 = bone14.addOrReplaceChild("bone_r11", CubeListBuilder.create().texOffs(19, 95).mirror().addBox(-5.2242F, -16.3662F, -9.357F, 8.0F, 9.0F, 18.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(0.3346F, 3.027F, 0.2571F, -0.1942F, -0.1001F, -0.4702F));
		PartDefinition bone_r12 = bone14.addOrReplaceChild("bone_r12", CubeListBuilder.create().texOffs(19, 95).mirror().addBox(-6.9825F, -8.1058F, -1.9626F, 13.0F, 25.0F, 11.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(0.0402F, 9.7854F, -7.4505F, 0.2182F, 0.0F, 0.0F));
		PartDefinition bone_r13 = bone14.addOrReplaceChild("bone_r13", CubeListBuilder.create().texOffs(19, 95).mirror().addBox(-5.5625F, -9.3343F, -9.3475F, 11.0F, 11.0F, 15.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(0.0402F, 9.7854F, -5.4205F, -0.1745F, 0.0F, 0.0F));
		PartDefinition bone15 = rightLeg.addOrReplaceChild("bone15", CubeListBuilder.create().texOffs(19, 95).mirror().addBox(-5.66F, -1.49F, -20.3F, 19.0F, 7.0F, 31.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(32, 62).mirror()
				.addBox(-5.4F, 1.278F, -25.81F, 17.0F, 4.0F, 34.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-7.424F, 46.69F, -2.32F));
		PartDefinition bone10_r7 = bone15.addOrReplaceChild("bone10_r7", CubeListBuilder.create().texOffs(19, 95).mirror().addBox(-11.3367F, 4.9442F, -10.6577F, 18.0F, 6.0F, 21.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(19, 95).mirror()
				.addBox(-12.1767F, -7.7558F, -9.7877F, 20.0F, 10.0F, 17.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(5.8067F, -8.9142F, -2.3923F, 0.3054F, 0.0F, 0.0F));
		PartDefinition bone10_r8 = bone15.addOrReplaceChild("bone10_r8", CubeListBuilder.create().texOffs(19, 95).mirror().addBox(-0.4664F, -10.3173F, -7.7577F, 12.0F, 10.0F, 12.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-3.4733F, -21.6742F, -0.0723F, 0.4439F, 0.828F, 0.6108F));
		PartDefinition bone10_r9 = bone15.addOrReplaceChild("bone10_r9", CubeListBuilder.create().texOffs(19, 95).mirror().addBox(-10.3667F, 0.1643F, -12.4788F, 15.0F, 9.0F, 19.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(5.8067F, -8.9142F, -2.3923F, 0.5236F, 0.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		bone9.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}
}