// Made with Blockbench 5.0.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modelslayershuriken<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "slayershuriken"), "main");
	private final ModelPart centr;
	private final ModelPart group2;
	private final ModelPart group5;
	private final ModelPart group7;
	private final ModelPart group3;
	private final ModelPart group8;
	private final ModelPart group;
	private final ModelPart group4;
	private final ModelPart group6;

	public Modelslayershuriken(ModelPart root) {
		this.centr = root.getChild("centr");
		this.group2 = this.centr.getChild("group2");
		this.group5 = this.centr.getChild("group5");
		this.group7 = this.centr.getChild("group7");
		this.group3 = this.centr.getChild("group3");
		this.group8 = this.centr.getChild("group8");
		this.group = this.centr.getChild("group");
		this.group4 = this.centr.getChild("group4");
		this.group6 = this.centr.getChild("group6");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition centr = partdefinition.addOrReplaceChild("centr", CubeListBuilder.create().texOffs(33, 270)
				.mirror().addBox(-0.4773F, -0.2175F, -0.086F, 0.19F, 0.228F, 0.152F, new CubeDeformation(0.0F))
				.mirror(false).texOffs(33, 270).mirror()
				.addBox(-0.1685F, -0.2175F, -0.3948F, 0.152F, 0.228F, 0.19F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(33, 270).mirror()
				.addBox(0.1022F, -0.2175F, -0.0908F, 0.19F, 0.228F, 0.152F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(33, 270).mirror()
				.addBox(-0.1685F, -0.2175F, 0.18F, 0.152F, 0.228F, 0.19F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r1 = centr.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(33, 270).mirror()
				.addBox(-0.0607F, -0.1128F, 0.1804F, 0.152F, 0.228F, 0.19F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(33, 270).mirror()
				.addBox(0.2069F, -0.1128F, -0.0889F, 0.19F, 0.228F, 0.152F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(33, 270).mirror()
				.addBox(-0.0652F, -0.1128F, -0.3922F, 0.152F, 0.228F, 0.19F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(33, 270).mirror()
				.addBox(-0.3719F, -0.1128F, -0.0819F, 0.19F, 0.228F, 0.152F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-0.0996F, -0.1047F, 0.0019F, 0.0F, 0.3927F, 0.0F));

		PartDefinition cube_r2 = centr.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(33, 270).mirror()
				.addBox(0.1847F, -0.1128F, -0.0959F, 0.19F, 0.228F, 0.152F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(33, 270).mirror()
				.addBox(-0.083F, -0.1128F, -0.3998F, 0.152F, 0.228F, 0.19F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(33, 270).mirror()
				.addBox(-0.3863F, -0.1128F, -0.0892F, 0.19F, 0.228F, 0.152F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(33, 270).mirror()
				.addBox(-0.0796F, -0.1128F, 0.1813F, 0.152F, 0.228F, 0.19F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-0.0996F, -0.1047F, 0.0019F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r3 = centr.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(33, 270).mirror()
				.addBox(0.1949F, -0.1128F, -0.0961F, 0.19F, 0.228F, 0.152F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(33, 270).mirror()
				.addBox(-0.0755F, -0.1128F, -0.3986F, 0.152F, 0.228F, 0.19F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(33, 270).mirror()
				.addBox(-0.3828F, -0.1128F, -0.0882F, 0.19F, 0.228F, 0.152F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(33, 270).mirror()
				.addBox(-0.0738F, -0.1128F, 0.1766F, 0.152F, 0.228F, 0.19F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(-0.0996F, -0.1047F, 0.0019F, 0.0F, -0.3927F, 0.0F));

		PartDefinition group2 = centr.addOrReplaceChild("group2", CubeListBuilder.create().texOffs(0, 0).mirror()
				.addBox(11.1898F, 17.8632F, 2.6863F, 0.1947F, 0.0617F, 0.3467F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(33, 270).mirror()
				.addBox(11.166F, 17.83F, 2.9998F, 0.2993F, 0.133F, 0.152F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(33, 270).mirror()
				.addBox(11.2467F, 17.83F, 3.09F, 0.323F, 0.133F, 0.0617F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(0, 0).mirror()
				.addBox(11.1375F, 17.8632F, 2.5058F, 0.1947F, 0.0617F, 0.5082F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(0, 0).mirror()
				.addBox(10.9997F, 17.8632F, 2.1115F, 0.152F, 0.0617F, 0.9025F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(0, 0).mirror()
				.addBox(11.1517F, 17.8632F, 1.5463F, 0.1805F, 0.0617F, 0.969F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(33, 270).mirror()
				.addBox(10.8667F, 17.83F, 2.387F, 0.152F, 0.133F, 0.475F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(33, 270).mirror()
				.addBox(11.1423F, 17.83F, 1.5652F, 0.152F, 0.133F, 0.19F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offset(-11.325F, -18.0F, -1.2F));

		PartDefinition cube_r4 = group2.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(33, 270)
				.addBox(0.1247F, -0.0653F, 0.4894F, 0.152F, 0.133F, 0.741F, new CubeDeformation(0.0F)).texOffs(33, 270)
				.mirror().addBox(0.4608F, -0.0653F, 1.6756F, 0.228F, 0.133F, 0.152F, new CubeDeformation(0.0F))
				.mirror(false), PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, -0.3927F, 0.0F));

		PartDefinition cube_r5 = group2.addOrReplaceChild("cube_r5",
				CubeListBuilder.create().texOffs(33, 270).mirror()
						.addBox(-0.9668F, -0.0653F, 1.3866F, 0.152F, 0.133F, 0.228F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-0.5463F, -0.0321F, 0.7369F, 0.1425F, 0.0617F, 1.1352F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, 0.3927F, 0.0F));

		PartDefinition cube_r6 = group2.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(33, 270).mirror()
				.addBox(-1.182F, -0.0653F, 1.4389F, 0.0807F, 0.133F, 0.1282F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, 0.7854F, 0.0F));

		PartDefinition group5 = centr.addOrReplaceChild("group5", CubeListBuilder.create(),
				PartPose.offset(-11.325F, -18.0F, -1.2F));

		PartDefinition cube_r7 = group5.addOrReplaceChild("cube_r7",
				CubeListBuilder.create().texOffs(33, 270).mirror()
						.addBox(0.3634F, -0.0653F, -0.0689F, 0.19F, 0.133F, 0.152F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(1.1851F, -0.0653F, 0.2066F, 0.475F, 0.133F, 0.152F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(0.3444F, -0.0321F, -0.1069F, 0.969F, 0.0617F, 0.1805F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(0.9096F, -0.0321F, 0.0736F, 0.9025F, 0.0617F, 0.152F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(1.3039F, -0.0321F, -0.1069F, 0.5082F, 0.0617F, 0.1947F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(1.8881F, -0.0653F, -0.3444F, 0.0617F, 0.133F, 0.323F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(1.7979F, -0.0653F, -0.2399F, 0.152F, 0.133F, 0.2993F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(1.4844F, -0.0321F, -0.1591F, 0.3467F, 0.0617F, 0.1947F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, 0.6545F, 0.0F));

		PartDefinition cube_r8 = group5.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(33, 270)
				.addBox(0.4894F, -0.0653F, -0.2767F, 0.741F, 0.133F, 0.152F, new CubeDeformation(0.0F)).texOffs(33, 270)
				.mirror().addBox(1.6756F, -0.0653F, -0.6888F, 0.152F, 0.133F, 0.228F, new CubeDeformation(0.0F))
				.mirror(false), PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r9 = group5.addOrReplaceChild("cube_r9",
				CubeListBuilder.create().texOffs(33, 270).mirror()
						.addBox(0.8148F, -0.0653F, -1.6146F, 0.152F, 0.133F, 0.228F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(0.4038F, -0.0321F, -1.8722F, 0.1425F, 0.0617F, 1.1352F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r10 = group5.addOrReplaceChild("cube_r10",
				CubeListBuilder.create().texOffs(33, 270).mirror()
						.addBox(1.1013F, -0.0653F, -1.5672F, 0.0807F, 0.133F, 0.1282F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, -0.1309F, 0.0F));

		PartDefinition group7 = centr.addOrReplaceChild("group7", CubeListBuilder.create(),
				PartPose.offset(-11.325F, -18.0F, -1.2F));

		PartDefinition cube_r11 = group7.addOrReplaceChild("cube_r11",
				CubeListBuilder.create().texOffs(33, 270).mirror()
						.addBox(-0.5534F, -0.0653F, -0.0831F, 0.19F, 0.133F, 0.152F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(-1.6601F, -0.0653F, -0.3586F, 0.475F, 0.133F, 0.152F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-1.3134F, -0.0321F, -0.0736F, 0.969F, 0.0617F, 0.1805F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-1.8121F, -0.0321F, -0.2256F, 0.9025F, 0.0617F, 0.152F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-1.8121F, -0.0321F, -0.0879F, 0.5082F, 0.0617F, 0.1947F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(-1.9499F, -0.0653F, 0.0214F, 0.0617F, 0.133F, 0.323F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(-1.9499F, -0.0653F, -0.0594F, 0.152F, 0.133F, 0.2993F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-1.8311F, -0.0321F, -0.0356F, 0.3467F, 0.0617F, 0.1947F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, -0.6109F, 0.0F));

		PartDefinition cube_r12 = group7.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(33, 270)
				.addBox(-0.2767F, -0.0653F, -1.2304F, 0.152F, 0.133F, 0.741F, new CubeDeformation(0.0F))
				.texOffs(33, 270).mirror()
				.addBox(-0.6888F, -0.0653F, -1.8276F, 0.228F, 0.133F, 0.152F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, 0.5672F, 0.0F));

		PartDefinition cube_r13 = group7.addOrReplaceChild("cube_r13",
				CubeListBuilder.create().texOffs(33, 270).mirror()
						.addBox(-1.6146F, -0.0653F, -0.9668F, 0.228F, 0.133F, 0.152F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-1.8722F, -0.0321F, -0.5463F, 1.1352F, 0.0617F, 0.1425F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, -0.2182F, 0.0F));

		PartDefinition cube_r14 = group7.addOrReplaceChild("cube_r14",
				CubeListBuilder.create().texOffs(33, 270).mirror()
						.addBox(-1.5672F, -0.0653F, -1.182F, 0.1282F, 0.133F, 0.0807F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, 0.1745F, 0.0F));

		PartDefinition group3 = centr.addOrReplaceChild("group3", CubeListBuilder.create(),
				PartPose.offset(-11.325F, -18.0F, -1.2F));

		PartDefinition cube_r15 = group3.addOrReplaceChild("cube_r15",
				CubeListBuilder.create().texOffs(33, 270).mirror()
						.addBox(0.3634F, -0.0653F, -0.0689F, 0.19F, 0.133F, 0.152F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(1.1851F, -0.0653F, 0.2066F, 0.475F, 0.133F, 0.152F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(0.3444F, -0.0321F, -0.1069F, 0.969F, 0.0617F, 0.1805F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(0.9096F, -0.0321F, 0.0736F, 0.9025F, 0.0617F, 0.152F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(1.3039F, -0.0321F, -0.1069F, 0.5082F, 0.0617F, 0.1947F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(1.8881F, -0.0653F, -0.3444F, 0.0617F, 0.133F, 0.323F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(1.7979F, -0.0653F, -0.2399F, 0.152F, 0.133F, 0.2993F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(1.4844F, -0.0321F, -0.1591F, 0.3467F, 0.0617F, 0.1947F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, -0.3491F, 0.0F));

		PartDefinition cube_r16 = group3.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(33, 270)
				.addBox(0.4894F, -0.0653F, -0.2767F, 0.741F, 0.133F, 0.152F, new CubeDeformation(0.0F)).texOffs(33, 270)
				.mirror().addBox(1.6756F, -0.0653F, -0.6888F, 0.152F, 0.133F, 0.228F, new CubeDeformation(0.0F))
				.mirror(false), PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, -0.7418F, 0.0F));

		PartDefinition cube_r17 = group3.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(33, 270)
				.mirror().addBox(1.3866F, -0.0653F, 0.8148F, 0.228F, 0.133F, 0.152F, new CubeDeformation(0.0F))
				.mirror(false).texOffs(0, 0).mirror()
				.addBox(0.7369F, -0.0321F, 0.4038F, 1.1352F, 0.0617F, 0.1425F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, 0.0436F, 0.0F));

		PartDefinition cube_r18 = group3.addOrReplaceChild("cube_r18",
				CubeListBuilder.create().texOffs(33, 270).mirror()
						.addBox(1.4389F, -0.0653F, 1.1013F, 0.1282F, 0.133F, 0.0807F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, 0.4363F, 0.0F));

		PartDefinition group8 = centr.addOrReplaceChild("group8", CubeListBuilder.create(),
				PartPose.offset(-11.325F, -18.0F, -1.2F));

		PartDefinition cube_r19 = group8.addOrReplaceChild("cube_r19",
				CubeListBuilder.create().texOffs(33, 270).mirror()
						.addBox(-0.0831F, -0.0653F, 0.3634F, 0.152F, 0.133F, 0.19F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(-0.3586F, -0.0653F, 1.1851F, 0.152F, 0.133F, 0.475F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-0.0736F, -0.0321F, 0.3444F, 0.1805F, 0.0617F, 0.969F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-0.2256F, -0.0321F, 0.9096F, 0.152F, 0.0617F, 0.9025F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-0.0879F, -0.0321F, 1.3039F, 0.1947F, 0.0617F, 0.5082F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(0.0214F, -0.0653F, 1.8881F, 0.323F, 0.133F, 0.0617F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(-0.0594F, -0.0653F, 1.7979F, 0.2993F, 0.133F, 0.152F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-0.0356F, -0.0321F, 1.4844F, 0.1947F, 0.0617F, 0.3467F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, 0.6545F, 0.0F));

		PartDefinition cube_r20 = group8.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(33, 270)
				.addBox(0.1247F, -0.0653F, 0.4894F, 0.152F, 0.133F, 0.741F, new CubeDeformation(0.0F)).texOffs(33, 270)
				.mirror().addBox(0.4608F, -0.0653F, 1.6756F, 0.228F, 0.133F, 0.152F, new CubeDeformation(0.0F))
				.mirror(false), PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, 0.2618F, 0.0F));

		PartDefinition cube_r21 = group8.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(33, 270)
				.mirror().addBox(1.3866F, -0.0653F, 0.8148F, 0.228F, 0.133F, 0.152F, new CubeDeformation(0.0F))
				.mirror(false).texOffs(0, 0).mirror()
				.addBox(0.7369F, -0.0321F, 0.4038F, 1.1352F, 0.0617F, 0.1425F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r22 = group8.addOrReplaceChild("cube_r22",
				CubeListBuilder.create().texOffs(33, 270).mirror()
						.addBox(1.4389F, -0.0653F, 1.1013F, 0.1282F, 0.133F, 0.0807F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, -0.1309F, 0.0F));

		PartDefinition group = centr.addOrReplaceChild("group", CubeListBuilder.create(),
				PartPose.offset(-11.325F, -18.0F, -1.2F));

		PartDefinition cube_r23 = group.addOrReplaceChild("cube_r23",
				CubeListBuilder.create().texOffs(33, 270).mirror()
						.addBox(-0.0689F, -0.0653F, -0.5534F, 0.152F, 0.133F, 0.19F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(0.2066F, -0.0653F, -1.6601F, 0.152F, 0.133F, 0.475F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-0.1069F, -0.0321F, -1.3134F, 0.1805F, 0.0617F, 0.969F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(0.0736F, -0.0321F, -1.8121F, 0.152F, 0.0617F, 0.9025F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-0.1069F, -0.0321F, -1.8121F, 0.1947F, 0.0617F, 0.5082F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(-0.3444F, -0.0653F, -1.9499F, 0.323F, 0.133F, 0.0617F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(-0.2399F, -0.0653F, -1.9499F, 0.2993F, 0.133F, 0.152F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-0.1591F, -0.0321F, -1.8311F, 0.1947F, 0.0617F, 0.3467F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, -0.3054F, 0.0F));

		PartDefinition cube_r24 = group.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(33, 270)
				.addBox(-0.2767F, -0.0653F, -1.2304F, 0.152F, 0.133F, 0.741F, new CubeDeformation(0.0F))
				.texOffs(33, 270).mirror()
				.addBox(-0.6888F, -0.0653F, -1.8276F, 0.228F, 0.133F, 0.152F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, -0.6981F, 0.0F));

		PartDefinition cube_r25 = group.addOrReplaceChild("cube_r25",
				CubeListBuilder.create().texOffs(33, 270).mirror()
						.addBox(0.8148F, -0.0653F, -1.6146F, 0.152F, 0.133F, 0.228F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(0.4038F, -0.0321F, -1.8722F, 0.1425F, 0.0617F, 1.1352F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, 0.0873F, 0.0F));

		PartDefinition cube_r26 = group.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(33, 270).mirror()
				.addBox(1.1013F, -0.0653F, -1.5672F, 0.0807F, 0.133F, 0.1282F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, 0.48F, 0.0F));

		PartDefinition group4 = centr.addOrReplaceChild("group4", CubeListBuilder.create(),
				PartPose.offset(-11.325F, -18.0F, -1.2F));

		PartDefinition cube_r27 = group4.addOrReplaceChild("cube_r27",
				CubeListBuilder.create().texOffs(33, 270).mirror()
						.addBox(-0.0689F, -0.0653F, -0.5534F, 0.152F, 0.133F, 0.19F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(0.2066F, -0.0653F, -1.6601F, 0.152F, 0.133F, 0.475F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-0.1069F, -0.0321F, -1.3134F, 0.1805F, 0.0617F, 0.969F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(0.0736F, -0.0321F, -1.8121F, 0.152F, 0.0617F, 0.9025F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-0.1069F, -0.0321F, -1.8121F, 0.1947F, 0.0617F, 0.5082F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(-0.3444F, -0.0653F, -1.9499F, 0.323F, 0.133F, 0.0617F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(-0.2399F, -0.0653F, -1.9499F, 0.2993F, 0.133F, 0.152F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-0.1591F, -0.0321F, -1.8311F, 0.1947F, 0.0617F, 0.3467F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, 0.3054F, 0.0F));

		PartDefinition cube_r28 = group4.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(33, 270)
				.addBox(-0.2767F, -0.0653F, -1.2304F, 0.152F, 0.133F, 0.741F, new CubeDeformation(0.0F))
				.texOffs(33, 270).mirror()
				.addBox(-0.6888F, -0.0653F, -1.8276F, 0.228F, 0.133F, 0.152F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, -0.0873F, 0.0F));

		PartDefinition cube_r29 = group4.addOrReplaceChild("cube_r29",
				CubeListBuilder.create().texOffs(33, 270).mirror()
						.addBox(0.8148F, -0.0653F, -1.6146F, 0.152F, 0.133F, 0.228F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(0.4038F, -0.0321F, -1.8722F, 0.1425F, 0.0617F, 1.1352F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, 0.6981F, 0.0F));

		PartDefinition cube_r30 = group4.addOrReplaceChild("cube_r30",
				CubeListBuilder.create().texOffs(33, 270).mirror()
						.addBox(-1.5672F, -0.0653F, -1.182F, 0.1282F, 0.133F, 0.0807F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, -0.48F, 0.0F));

		PartDefinition group6 = centr.addOrReplaceChild("group6", CubeListBuilder.create().texOffs(33, 270).mirror()
				.addBox(10.0433F, 17.83F, 2.6408F, 0.0807F, 0.133F, 0.1282F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offset(-11.325F, -18.0F, -1.2F));

		PartDefinition cube_r31 = group6.addOrReplaceChild("cube_r31",
				CubeListBuilder.create().texOffs(33, 270).mirror()
						.addBox(-0.0831F, -0.0653F, 0.3634F, 0.152F, 0.133F, 0.19F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(-0.3586F, -0.0653F, 1.1851F, 0.152F, 0.133F, 0.475F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-0.0736F, -0.0321F, 0.3444F, 0.1805F, 0.0617F, 0.969F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-0.2256F, -0.0321F, 0.9096F, 0.152F, 0.0617F, 0.9025F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-0.0879F, -0.0321F, 1.3039F, 0.1947F, 0.0617F, 0.5082F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(0.0214F, -0.0653F, 1.8881F, 0.323F, 0.133F, 0.0617F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(33, 270).mirror()
						.addBox(-0.0594F, -0.0653F, 1.7979F, 0.2993F, 0.133F, 0.152F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-0.0356F, -0.0321F, 1.4844F, 0.1947F, 0.0617F, 0.3467F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r32 = group6.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(33, 270)
				.addBox(-1.2304F, -0.0653F, 0.1247F, 0.741F, 0.133F, 0.152F, new CubeDeformation(0.0F)).texOffs(33, 270)
				.mirror().addBox(-1.8276F, -0.0653F, 0.4608F, 0.152F, 0.133F, 0.228F, new CubeDeformation(0.0F))
				.mirror(false), PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, 0.3927F, 0.0F));

		PartDefinition cube_r33 = group6.addOrReplaceChild("cube_r33",
				CubeListBuilder.create().texOffs(33, 270).mirror()
						.addBox(-0.9668F, -0.0653F, 1.3866F, 0.152F, 0.133F, 0.228F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0).mirror()
						.addBox(-0.5463F, -0.0321F, 0.7369F, 0.1425F, 0.0617F, 1.1352F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offsetAndRotation(11.2254F, 17.8953F, 1.2019F, 0.0F, -0.3927F, 0.0F));

		return LayerDefinition.create(meshdefinition, 300, 300);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		centr.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}