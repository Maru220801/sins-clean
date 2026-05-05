// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class ModelFs8<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "fs8"),
			"main");
	private final ModelPart bone5;
	private final ModelPart hexadecagon;
	private final ModelPart hexadecagon2;
	private final ModelPart hexadecagon3;
	private final ModelPart hexadecagon4;
	private final ModelPart hexadecagon5;
	private final ModelPart hexadecagon6;
	private final ModelPart hexadecagon7;
	private final ModelPart hexadecagon8;
	private final ModelPart hexadecagon9;

	public ModelFs8(ModelPart root) {
		this.bone5 = root.getChild("bone5");
		this.hexadecagon = root.getChild("hexadecagon");
		this.hexadecagon2 = root.getChild("hexadecagon2");
		this.hexadecagon3 = root.getChild("hexadecagon3");
		this.hexadecagon4 = root.getChild("hexadecagon4");
		this.hexadecagon5 = root.getChild("hexadecagon5");
		this.hexadecagon6 = root.getChild("hexadecagon6");
		this.hexadecagon7 = root.getChild("hexadecagon7");
		this.hexadecagon8 = root.getChild("hexadecagon8");
		this.hexadecagon9 = root.getChild("hexadecagon9");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone5 = partdefinition.addOrReplaceChild("bone5", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hexadecagon = bone5.addOrReplaceChild("hexadecagon",
				CubeListBuilder.create().texOffs(1, 1)
						.addBox(0.0716F, -0.5F, -1.5302F, 0.1989F, 1.0F, 3.25F, new CubeDeformation(0.0F)).texOffs(1, 1)
						.addBox(-0.329F, -0.0995F, -1.5302F, 1.0F, 0.1989F, 3.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.7293F, 11.0F, 2.0139F, 0.0F, 1.2217F, 0.0F));

		PartDefinition hexadecagon_r1 = hexadecagon.addOrReplaceChild("hexadecagon_r1", CubeListBuilder.create()
				.texOffs(1, 1).addBox(-0.342F, -0.1649F, -1.5302F, 1.0F, 0.1989F, 3.25F, new CubeDeformation(0.0F))
				.texOffs(1, 1).addBox(0.0585F, -0.5654F, -1.5302F, 0.1989F, 1.0F, 3.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition hexadecagon_r2 = hexadecagon.addOrReplaceChild("hexadecagon_r2", CubeListBuilder.create()
				.texOffs(1, 1).addBox(-0.342F, -0.034F, -1.5302F, 1.0F, 0.1989F, 3.25F, new CubeDeformation(0.0F))
				.texOffs(1, 1).addBox(0.0585F, -0.4346F, -1.5302F, 0.1989F, 1.0F, 3.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition hexadecagon_r3 = hexadecagon.addOrReplaceChild(
				"hexadecagon_r3", CubeListBuilder.create().texOffs(1, 1).addBox(0.0215F, -0.6209F, -1.5302F, 0.1989F,
						1.0F, 3.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition hexadecagon_r4 = hexadecagon.addOrReplaceChild(
				"hexadecagon_r4", CubeListBuilder.create().texOffs(1, 1).addBox(0.0215F, -0.3791F, -1.5302F, 0.1989F,
						1.0F, 3.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition hexadecagon2 = bone5.addOrReplaceChild("hexadecagon2", CubeListBuilder.create().texOffs(1, 1)
				.addBox(0.0632F, -0.3053F, -1.5692F, 0.1989F, 1.0F, 3.25F, new CubeDeformation(0.0F)).texOffs(1, 1)
				.addBox(-0.3373F, 0.0953F, -1.5692F, 1.0F, 0.1989F, 3.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0043F, 10.125F, 2.8639F, 0.7977F, 1.2168F, 0.352F));

		PartDefinition hexadecagon_r5 = hexadecagon2.addOrReplaceChild("hexadecagon_r5", CubeListBuilder.create()
				.texOffs(1, 1).addBox(-0.2752F, 0.0182F, -1.5692F, 1.0F, 0.1989F, 3.25F, new CubeDeformation(0.0F))
				.texOffs(1, 1).addBox(0.1254F, -0.3824F, -1.5692F, 0.1989F, 1.0F, 3.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition hexadecagon_r6 = hexadecagon2.addOrReplaceChild("hexadecagon_r6", CubeListBuilder.create()
				.texOffs(1, 1).addBox(-0.4242F, 0.1427F, -1.5692F, 1.0F, 0.1989F, 3.25F, new CubeDeformation(0.0F))
				.texOffs(1, 1).addBox(-0.0237F, -0.2578F, -1.5692F, 0.1989F, 1.0F, 3.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition hexadecagon_r7 = hexadecagon2.addOrReplaceChild(
				"hexadecagon_r7", CubeListBuilder.create().texOffs(1, 1).addBox(0.1533F, -0.4773F, -1.5692F, 0.1989F,
						1.0F, 3.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition hexadecagon_r8 = hexadecagon2.addOrReplaceChild(
				"hexadecagon_r8", CubeListBuilder.create().texOffs(1, 1).addBox(-0.1221F, -0.2473F, -1.5692F, 0.1989F,
						1.0F, 3.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition hexadecagon3 = bone5.addOrReplaceChild("hexadecagon3", CubeListBuilder.create().texOffs(1, 1)
				.addBox(-0.0538F, -0.1765F, -1.6215F, 0.1989F, 1.0F, 3.25F, new CubeDeformation(0.0F)).texOffs(1, 1)
				.addBox(-0.4544F, 0.2241F, -1.6215F, 1.0F, 0.1989F, 3.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.4207F, 8.375F, 2.9639F, 1.9123F, 1.3199F, 1.1943F));

		PartDefinition hexadecagon_r9 = hexadecagon3.addOrReplaceChild("hexadecagon_r9", CubeListBuilder.create()
				.texOffs(1, 1).addBox(-0.334F, 0.182F, -1.6215F, 1.0F, 0.1989F, 3.25F, new CubeDeformation(0.0F))
				.texOffs(1, 1).addBox(0.0665F, -0.2186F, -1.6215F, 0.1989F, 1.0F, 3.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition hexadecagon_r10 = hexadecagon3.addOrReplaceChild("hexadecagon_r10", CubeListBuilder.create()
				.texOffs(1, 1).addBox(-0.5816F, 0.2169F, -1.6215F, 1.0F, 0.1989F, 3.25F, new CubeDeformation(0.0F))
				.texOffs(1, 1).addBox(-0.1811F, -0.1837F, -1.6215F, 0.1989F, 1.0F, 3.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition hexadecagon_r11 = hexadecagon3.addOrReplaceChild(
				"hexadecagon_r11", CubeListBuilder.create().texOffs(1, 1).addBox(0.1616F, -0.3035F, -1.6215F, 0.1989F,
						1.0F, 3.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition hexadecagon_r12 = hexadecagon3.addOrReplaceChild(
				"hexadecagon_r12", CubeListBuilder.create().texOffs(1, 1).addBox(-0.2959F, -0.239F, -1.6215F, 0.1989F,
						1.0F, 3.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition hexadecagon4 = hexadecagon3.addOrReplaceChild("hexadecagon4", CubeListBuilder.create()
				.texOffs(1, 1).addBox(-0.2933F, -0.1472F, -1.7035F, 0.1989F, 1.0F, 3.25F, new CubeDeformation(0.0F))
				.texOffs(1, 1).addBox(-0.6938F, 0.2534F, -1.7035F, 1.0F, 0.1989F, 3.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.225F, -0.4F, 3.075F, 0.2363F, 0.0408F, -0.7183F));

		PartDefinition hexadecagon_r13 = hexadecagon4.addOrReplaceChild("hexadecagon_r13", CubeListBuilder.create()
				.texOffs(1, 1).addBox(-0.5441F, 0.3007F, -1.7035F, 1.0F, 0.1989F, 3.25F, new CubeDeformation(0.0F))
				.texOffs(1, 1).addBox(-0.1435F, -0.0998F, -1.7035F, 0.1989F, 1.0F, 3.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition hexadecagon_r14 = hexadecagon4.addOrReplaceChild("hexadecagon_r14", CubeListBuilder.create()
				.texOffs(1, 1).addBox(-0.8141F, 0.1523F, -1.7035F, 1.0F, 0.1989F, 3.25F, new CubeDeformation(0.0F))
				.texOffs(1, 1).addBox(-0.4136F, -0.2482F, -1.7035F, 0.1989F, 1.0F, 3.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition hexadecagon_r15 = hexadecagon4.addOrReplaceChild(
				"hexadecagon_r15", CubeListBuilder.create().texOffs(1, 1).addBox(0.013F, -0.1134F, -1.7035F, 0.1989F,
						1.0F, 3.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition hexadecagon_r16 = hexadecagon4.addOrReplaceChild(
				"hexadecagon_r16", CubeListBuilder.create().texOffs(1, 1).addBox(-0.486F, -0.3876F, -1.7035F, 0.1989F,
						1.0F, 3.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition hexadecagon5 = hexadecagon4.addOrReplaceChild("hexadecagon5",
				CubeListBuilder.create().texOffs(1, 1)
						.addBox(-0.5437F, -0.3F, -1.8877F, 0.1989F, 1.0F, 4.5F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.9443F, 0.1005F, -1.8877F, 1.0F, 0.1989F, 4.5F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.2F, -0.75F, 2.925F, 0.2505F, 0.3374F, -0.6436F));

		PartDefinition hexadecagon_r17 = hexadecagon5.addOrReplaceChild("hexadecagon_r17", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.8339F, 0.2553F, -1.8877F, 1.0F, 0.1989F, 4.5F, new CubeDeformation(0.0F))
				.texOffs(1, 1).addBox(-0.4334F, -0.1452F, -1.8877F, 0.1989F, 1.0F, 4.5F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition hexadecagon_r18 = hexadecagon5.addOrReplaceChild("hexadecagon_r18", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.987F, -0.0847F, -1.8877F, 1.0F, 0.1989F, 4.5F, new CubeDeformation(0.0F))
				.texOffs(1, 1).addBox(-0.5865F, -0.4852F, -1.8877F, 0.1989F, 1.0F, 4.5F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition hexadecagon_r19 = hexadecagon5.addOrReplaceChild(
				"hexadecagon_r19", CubeListBuilder.create().texOffs(1, 1).addBox(-0.2722F, -0.0444F, -1.8877F, 0.1989F,
						1.0F, 4.5F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition hexadecagon_r20 = hexadecagon5.addOrReplaceChild(
				"hexadecagon_r20", CubeListBuilder.create().texOffs(1, 1).addBox(-0.555F, -0.6727F, -1.8877F, 0.1989F,
						1.0F, 4.5F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition hexadecagon6 = hexadecagon5.addOrReplaceChild("hexadecagon6", CubeListBuilder.create()
				.texOffs(4, 4).addBox(-0.5852F, -0.5521F, -2.1063F, 0.1989F, 1.0F, 1.75F, new CubeDeformation(0.0F))
				.texOffs(4, 4).addBox(-0.9858F, -0.1516F, -2.1063F, 1.0F, 0.1989F, 1.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.1F, 0.625F, 3.675F, -0.6658F, 0.3374F, -0.6436F));

		PartDefinition hexadecagon_r21 = hexadecagon6.addOrReplaceChild("hexadecagon_r21", CubeListBuilder.create()
				.texOffs(4, 4).addBox(-0.9688F, 0.0383F, -2.1063F, 1.0F, 0.1989F, 1.75F, new CubeDeformation(0.0F))
				.texOffs(4, 4).addBox(-0.5682F, -0.3622F, -2.1063F, 0.1989F, 1.0F, 1.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3927F));

		PartDefinition hexadecagon_r22 = hexadecagon6.addOrReplaceChild("hexadecagon_r22", CubeListBuilder.create()
				.texOffs(4, 4).addBox(-0.9289F, -0.3335F, -2.1063F, 1.0F, 0.1989F, 1.75F, new CubeDeformation(0.0F))
				.texOffs(4, 4).addBox(-0.5283F, -0.734F, -2.1063F, 0.1989F, 1.0F, 1.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3927F));

		PartDefinition hexadecagon_r23 = hexadecagon6.addOrReplaceChild(
				"hexadecagon_r23", CubeListBuilder.create().texOffs(4, 4).addBox(-0.4798F, -0.1933F, -2.1063F, 0.1989F,
						1.0F, 1.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition hexadecagon_r24 = hexadecagon6.addOrReplaceChild(
				"hexadecagon_r24", CubeListBuilder.create().texOffs(4, 4).addBox(-0.4061F, -0.8804F, -2.1063F, 0.1989F,
						1.0F, 1.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition hexadecagon7 = hexadecagon6.addOrReplaceChild("hexadecagon7", CubeListBuilder.create()
				.texOffs(3, 3).addBox(-1.5071F, 0.648F, -1.6693F, 0.1989F, 1.0F, 2.75F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-1.9076F, 1.0485F, -1.6693F, 1.0F, 0.1989F, 2.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 1.75F, -0.6966F, -0.4313F, -0.0529F));

		PartDefinition hexadecagon_r25 = hexadecagon7.addOrReplaceChild("hexadecagon_r25", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.9945F, -0.0321F, -1.9693F, 1.0F, 0.1989F, 2.75F, new CubeDeformation(0.0F))
				.texOffs(3, 3).addBox(-0.5939F, -0.4327F, -1.9693F, 0.1989F, 1.0F, 2.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.925F, 1.275F, 0.3F, 0.0F, 0.0F, 0.3927F));

		PartDefinition hexadecagon_r26 = hexadecagon7.addOrReplaceChild("hexadecagon_r26", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.8973F, -0.4015F, -1.9693F, 1.0F, 0.1989F, 2.75F, new CubeDeformation(0.0F))
				.texOffs(3, 3).addBox(-0.4967F, -0.8021F, -1.9693F, 0.1989F, 1.0F, 2.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.925F, 1.275F, 0.3F, 0.0F, 0.0F, -0.3927F));

		PartDefinition hexadecagon_r27 = hexadecagon7.addOrReplaceChild("hexadecagon_r27",
				CubeListBuilder.create().texOffs(3, 3).addBox(-0.5305F, -0.2486F, -1.9693F, 0.1989F, 1.0F, 2.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.925F, 1.275F, 0.3F, 0.0F, 0.0F, 0.7854F));

		PartDefinition hexadecagon_r28 = hexadecagon7.addOrReplaceChild("hexadecagon_r28",
				CubeListBuilder.create().texOffs(3, 3).addBox(-0.3509F, -0.9311F, -1.9693F, 0.1989F, 1.0F, 2.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.925F, 1.275F, 0.3F, 0.0F, 0.0F, -0.7854F));

		PartDefinition hexadecagon8 = hexadecagon7.addOrReplaceChild("hexadecagon8", CubeListBuilder.create()
				.texOffs(3, 3).addBox(-1.5071F, 0.6448F, -1.7117F, 0.1989F, 1.0F, 2.75F, new CubeDeformation(0.0F))
				.texOffs(0, 2).addBox(-1.9076F, 1.0454F, -1.7117F, 1.0F, 0.1989F, 2.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.575F, 2.875F, -0.3272F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r29 = hexadecagon8.addOrReplaceChild("hexadecagon_r29", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.9957F, -0.035F, -2.0117F, 1.0F, 0.1989F, 2.75F, new CubeDeformation(0.0F))
				.texOffs(3, 3).addBox(-0.5952F, -0.4356F, -2.0117F, 0.1989F, 1.0F, 2.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.925F, 1.275F, 0.3F, 0.0F, 0.0F, 0.3927F));

		PartDefinition hexadecagon_r30 = hexadecagon8.addOrReplaceChild("hexadecagon_r30", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.8961F, -0.4044F, -2.0117F, 1.0F, 0.1989F, 2.75F, new CubeDeformation(0.0F))
				.texOffs(3, 3).addBox(-0.4955F, -0.805F, -2.0117F, 0.1989F, 1.0F, 2.75F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.925F, 1.275F, 0.3F, 0.0F, 0.0F, -0.3927F));

		PartDefinition hexadecagon_r31 = hexadecagon8.addOrReplaceChild("hexadecagon_r31",
				CubeListBuilder.create().texOffs(3, 3).addBox(-0.5328F, -0.2508F, -2.0117F, 0.1989F, 1.0F, 2.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.925F, 1.275F, 0.3F, 0.0F, 0.0F, 0.7854F));

		PartDefinition hexadecagon_r32 = hexadecagon8.addOrReplaceChild("hexadecagon_r32",
				CubeListBuilder.create().texOffs(3, 3).addBox(-0.3487F, -0.9333F, -2.0117F, 0.1989F, 1.0F, 2.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.925F, 1.275F, 0.3F, 0.0F, 0.0F, -0.7854F));

		PartDefinition hexadecagon9 = bone5.addOrReplaceChild("hexadecagon9",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-2.0F, -0.0796F, 0.1F, 4.0F, 0.1591F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-2.0F, -0.0796F, 0.8F, 4.0F, 0.1591F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-2.0F, 0.3F, 0.4204F, 4.0F, 0.1F, 0.1591F, new CubeDeformation(0.0F)).texOffs(15, 15)
						.addBox(-4.15F, 10.8F, -8.3F, 0.15F, 0.25F, 0.1F, new CubeDeformation(0.0F)).texOffs(12, 13)
						.addBox(-4.175F, 10.95F, -8.35F, 0.2F, 0.25F, 0.2F, new CubeDeformation(0.0F)).texOffs(9, 11)
						.addBox(-4.225F, 11.175F, -8.4F, 0.3F, 0.25F, 0.3F, new CubeDeformation(0.0F)).texOffs(9, 11)
						.addBox(-4.275F, 11.325F, -8.45F, 0.4F, 0.25F, 0.4F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-2.0F, -0.4F, 0.4204F, 4.0F, 0.1F, 0.1591F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.9F, -0.95F, -2.0F, 0.0F, 1.5708F, 0.0F));

		PartDefinition hexadecagon_r33 = hexadecagon9.addOrReplaceChild("hexadecagon_r33",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-2.0F, -0.5913F, 0.3824F, 4.0F, 0.1F, 0.1591F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-2.0F, 0.1087F, 0.3824F, 4.0F, 0.1F, 0.1591F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-2.0F, -0.2709F, 0.7619F, 4.0F, 0.1591F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-2.0F, -0.2709F, 0.0619F, 4.0F, 0.1591F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r34 = hexadecagon9.addOrReplaceChild("hexadecagon_r34",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-2.0F, -0.2087F, 0.3824F, 4.0F, 0.1F, 0.1591F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-2.0F, 0.4913F, 0.3824F, 4.0F, 0.1F, 0.1591F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-2.0F, 0.1118F, 0.7619F, 4.0F, 0.1591F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-2.0F, 0.1118F, 0.0619F, 4.0F, 0.1591F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r1 = hexadecagon9.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(9, 11)
						.addBox(-0.2F, 0.1375F, -0.2F, 0.4F, 0.25F, 0.4F, new CubeDeformation(0.0F)).texOffs(9, 11)
						.addBox(-0.15F, -0.0125F, -0.15F, 0.3F, 0.25F, 0.3F, new CubeDeformation(0.0F)).texOffs(12, 13)
						.addBox(-0.1F, -0.2375F, -0.1F, 0.2F, 0.25F, 0.2F, new CubeDeformation(0.0F)).texOffs(15, 15)
						.addBox(-0.075F, -0.3875F, -0.05F, 0.15F, 0.25F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.6F, 10.3625F, -4.725F, 0.0F, 0.0F, -0.9163F));

		PartDefinition cube_r2 = hexadecagon9.addOrReplaceChild("cube_r2",
				CubeListBuilder.create().texOffs(9, 11)
						.addBox(-0.2F, 0.1375F, -0.2F, 0.4F, 0.25F, 0.4F, new CubeDeformation(0.0F)).texOffs(12, 13)
						.addBox(-0.1F, -0.2375F, -0.1F, 0.2F, 0.25F, 0.2F, new CubeDeformation(0.0F)).texOffs(9, 11)
						.addBox(-0.15F, -0.0125F, -0.15F, 0.3F, 0.25F, 0.3F, new CubeDeformation(0.0F)).texOffs(15, 15)
						.addBox(-0.075F, -0.3875F, -0.05F, 0.15F, 0.25F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.475F, 10.8375F, -3.625F, -0.6545F, 0.0F, -2.1817F));

		PartDefinition cube_r3 = hexadecagon9.addOrReplaceChild("cube_r3",
				CubeListBuilder.create().texOffs(9, 11)
						.addBox(-0.2F, 0.1375F, -0.2F, 0.4F, 0.25F, 0.4F, new CubeDeformation(0.0F)).texOffs(9, 11)
						.addBox(-0.15F, -0.0125F, -0.15F, 0.3F, 0.25F, 0.3F, new CubeDeformation(0.0F)).texOffs(12, 13)
						.addBox(-0.1F, -0.2375F, -0.1F, 0.2F, 0.25F, 0.2F, new CubeDeformation(0.0F)).texOffs(15, 15)
						.addBox(-0.075F, -0.3875F, -0.05F, 0.15F, 0.25F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.525F, 11.4375F, -5.125F, -0.6545F, 0.0F, -2.1817F));

		PartDefinition cube_r4 = hexadecagon9.addOrReplaceChild("cube_r4",
				CubeListBuilder.create().texOffs(15, 15)
						.addBox(-0.075F, -0.3875F, -0.05F, 0.15F, 0.25F, 0.1F, new CubeDeformation(0.0F))
						.texOffs(12, 13).addBox(-0.1F, -0.2375F, -0.1F, 0.2F, 0.25F, 0.2F, new CubeDeformation(0.0F))
						.texOffs(9, 11).addBox(-0.15F, -0.0125F, -0.15F, 0.3F, 0.25F, 0.3F, new CubeDeformation(0.0F))
						.texOffs(9, 11).addBox(-0.2F, 0.1375F, -0.2F, 0.4F, 0.25F, 0.4F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.075F, 11.1875F, -6.5F, 0.0F, 0.0F, -0.9599F));

		PartDefinition cube_r5 = hexadecagon9.addOrReplaceChild("cube_r5",
				CubeListBuilder.create().texOffs(9, 11)
						.addBox(-0.2F, 0.1375F, -0.2F, 0.4F, 0.25F, 0.4F, new CubeDeformation(0.0F)).texOffs(9, 11)
						.addBox(-0.15F, -0.0125F, -0.15F, 0.3F, 0.25F, 0.3F, new CubeDeformation(0.0F)).texOffs(12, 13)
						.addBox(-0.1F, -0.2375F, -0.1F, 0.2F, 0.25F, 0.2F, new CubeDeformation(0.0F)).texOffs(15, 15)
						.addBox(-0.075F, -0.3875F, -0.05F, 0.15F, 0.25F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.075F, 12.1875F, -7.0F, 0.0F, 0.0F, -2.2253F));

		PartDefinition cube_r6 = hexadecagon9.addOrReplaceChild("cube_r6",
				CubeListBuilder.create().texOffs(9, 11)
						.addBox(-0.2F, 0.1375F, -0.2F, 0.4F, 0.25F, 0.4F, new CubeDeformation(0.0F)).texOffs(9, 11)
						.addBox(-0.15F, -0.0125F, -0.15F, 0.3F, 0.25F, 0.3F, new CubeDeformation(0.0F)).texOffs(12, 13)
						.addBox(-0.1F, -0.2375F, -0.1F, 0.2F, 0.25F, 0.2F, new CubeDeformation(0.0F)).texOffs(15, 15)
						.addBox(-0.075F, -0.3875F, -0.05F, 0.15F, 0.25F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.825F, 8.4375F, -3.0F, 0.8995F, -0.2068F, 0.1617F));

		PartDefinition cube_r7 = hexadecagon9.addOrReplaceChild("cube_r7",
				CubeListBuilder.create().texOffs(15, 15)
						.addBox(-0.075F, -0.3875F, -0.05F, 0.15F, 0.25F, 0.1F, new CubeDeformation(0.0F))
						.texOffs(12, 13).addBox(-0.1F, -0.2375F, -0.1F, 0.2F, 0.25F, 0.2F, new CubeDeformation(0.0F))
						.texOffs(9, 11).addBox(-0.15F, -0.0125F, -0.15F, 0.3F, 0.25F, 0.3F, new CubeDeformation(0.0F))
						.texOffs(9, 11).addBox(-0.2F, 0.1375F, -0.2F, 0.4F, 0.25F, 0.4F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.575F, 9.4375F, -3.5F, 0.7219F, 0.6248F, -0.5864F));

		PartDefinition cube_r8 = hexadecagon9.addOrReplaceChild("cube_r8",
				CubeListBuilder.create().texOffs(15, 15)
						.addBox(-0.075F, -0.3875F, -0.05F, 0.15F, 0.25F, 0.1F, new CubeDeformation(0.0F))
						.texOffs(12, 13).addBox(-0.1F, -0.2375F, -0.1F, 0.2F, 0.25F, 0.2F, new CubeDeformation(0.0F))
						.texOffs(9, 11).addBox(-0.15F, -0.0125F, -0.15F, 0.3F, 0.25F, 0.3F, new CubeDeformation(0.0F))
						.texOffs(9, 11).addBox(-0.2F, 0.1375F, -0.2F, 0.4F, 0.25F, 0.4F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.4F, 8.4375F, -1.625F, -0.6419F, 0.7074F, -2.4259F));

		PartDefinition cube_r9 = hexadecagon9.addOrReplaceChild("cube_r9",
				CubeListBuilder.create().texOffs(9, 11)
						.addBox(-0.2F, 0.1375F, -0.2F, 0.4F, 0.25F, 0.4F, new CubeDeformation(0.0F)).texOffs(12, 13)
						.addBox(-0.1F, -0.2375F, -0.1F, 0.2F, 0.25F, 0.2F, new CubeDeformation(0.0F)).texOffs(9, 11)
						.addBox(-0.15F, -0.0125F, -0.15F, 0.3F, 0.25F, 0.3F, new CubeDeformation(0.0F)).texOffs(15, 15)
						.addBox(-0.075F, -0.3875F, -0.05F, 0.15F, 0.25F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.425F, 2.9375F, -0.225F, 1.2481F, 0.284F, -0.6799F));

		PartDefinition cube_r10 = hexadecagon9.addOrReplaceChild("cube_r10",
				CubeListBuilder.create().texOffs(9, 11)
						.addBox(-0.15F, -0.0125F, -0.15F, 0.3F, 0.25F, 0.3F, new CubeDeformation(0.0F)).texOffs(9, 11)
						.addBox(-0.2F, 0.1375F, -0.2F, 0.4F, 0.25F, 0.4F, new CubeDeformation(0.0F)).texOffs(12, 13)
						.addBox(-0.1F, -0.2375F, -0.1F, 0.2F, 0.25F, 0.2F, new CubeDeformation(0.0F)).texOffs(15, 15)
						.addBox(-0.075F, -0.3875F, -0.05F, 0.15F, 0.25F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.425F, 3.9375F, -0.225F, 1.1897F, 0.6123F, -0.8129F));

		PartDefinition cube_r11 = hexadecagon9.addOrReplaceChild("cube_r11",
				CubeListBuilder.create().texOffs(9, 11)
						.addBox(-0.2F, 0.1375F, -0.2F, 0.4F, 0.25F, 0.4F, new CubeDeformation(0.0F)).texOffs(9, 11)
						.addBox(-0.15F, -0.0125F, -0.15F, 0.3F, 0.25F, 0.3F, new CubeDeformation(0.0F)).texOffs(12, 13)
						.addBox(-0.1F, -0.2375F, -0.1F, 0.2F, 0.25F, 0.2F, new CubeDeformation(0.0F)).texOffs(15, 15)
						.addBox(-0.075F, -0.3875F, -0.05F, 0.15F, 0.25F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.575F, 3.1125F, 0.825F, -1.8319F, 1.012F, 3.0915F));

		PartDefinition cube_r12 = hexadecagon9.addOrReplaceChild("cube_r12",
				CubeListBuilder.create().texOffs(12, 13)
						.addBox(-0.1F, -0.2375F, -0.1F, 0.2F, 0.25F, 0.2F, new CubeDeformation(0.0F)).texOffs(15, 15)
						.addBox(-0.075F, -0.3875F, -0.05F, 0.15F, 0.25F, 0.1F, new CubeDeformation(0.0F)).texOffs(9, 11)
						.addBox(-0.15F, -0.0125F, -0.15F, 0.3F, 0.25F, 0.3F, new CubeDeformation(0.0F)).texOffs(9, 11)
						.addBox(-0.2F, 0.1375F, -0.2F, 0.4F, 0.25F, 0.4F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.25F, 0.6125F, 0.8F, -2.2246F, 1.012F, 3.0915F));

		PartDefinition cube_r13 = hexadecagon9.addOrReplaceChild("cube_r13",
				CubeListBuilder.create().texOffs(15, 15)
						.addBox(-0.075F, -0.3875F, -0.05F, 0.15F, 0.25F, 0.1F, new CubeDeformation(0.0F))
						.texOffs(12, 13).addBox(-0.1F, -0.2375F, -0.1F, 0.2F, 0.25F, 0.2F, new CubeDeformation(0.0F))
						.texOffs(9, 11).addBox(-0.2F, 0.1375F, -0.2F, 0.4F, 0.25F, 0.4F, new CubeDeformation(0.0F))
						.texOffs(9, 11).addBox(-0.15F, -0.0125F, -0.15F, 0.3F, 0.25F, 0.3F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.0F, -0.3875F, 0.4F, -3.0758F, 0.3783F, -2.9662F));

		PartDefinition cube_r14 = hexadecagon9.addOrReplaceChild("cube_r14",
				CubeListBuilder.create().texOffs(15, 15)
						.addBox(-0.075F, -0.3875F, -0.05F, 0.15F, 0.25F, 0.1F, new CubeDeformation(0.0F))
						.texOffs(12, 13).addBox(-0.1F, -0.2375F, -0.1F, 0.2F, 0.25F, 0.2F, new CubeDeformation(0.0F))
						.texOffs(9, 11).addBox(-0.2F, 0.1375F, -0.2F, 0.4F, 0.25F, 0.4F, new CubeDeformation(0.0F))
						.texOffs(9, 11).addBox(-0.15F, -0.0125F, -0.15F, 0.3F, 0.25F, 0.3F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.75F, 0.3625F, 1.15F, -1.7668F, 0.3783F, -2.9662F));

		PartDefinition cube_r15 = hexadecagon9.addOrReplaceChild("cube_r15",
				CubeListBuilder.create().texOffs(9, 11)
						.addBox(-0.2F, 0.1375F, -0.2F, 0.4F, 0.25F, 0.4F, new CubeDeformation(0.0F)).texOffs(12, 13)
						.addBox(-0.1F, -0.2375F, -0.1F, 0.2F, 0.25F, 0.2F, new CubeDeformation(0.0F)).texOffs(9, 11)
						.addBox(-0.15F, -0.0125F, -0.15F, 0.3F, 0.25F, 0.3F, new CubeDeformation(0.0F)).texOffs(15, 15)
						.addBox(-0.075F, -0.3875F, -0.05F, 0.15F, 0.25F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.275F, 5.9375F, 0.275F, -1.0812F, 0.1295F, -2.6147F));

		PartDefinition cube_r16 = hexadecagon9.addOrReplaceChild("cube_r16",
				CubeListBuilder.create().texOffs(9, 11)
						.addBox(-0.2F, 0.1375F, -0.2F, 0.4F, 0.25F, 0.4F, new CubeDeformation(0.0F)).texOffs(9, 11)
						.addBox(-0.15F, -0.0125F, -0.15F, 0.3F, 0.25F, 0.3F, new CubeDeformation(0.0F)).texOffs(12, 13)
						.addBox(-0.1F, -0.2375F, -0.1F, 0.2F, 0.25F, 0.2F, new CubeDeformation(0.0F)).texOffs(15, 15)
						.addBox(-0.075F, -0.3875F, -0.05F, 0.15F, 0.25F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.4F, 5.1125F, 0.425F, -0.9432F, 0.6532F, -2.2681F));

		PartDefinition cube_r17 = hexadecagon9.addOrReplaceChild("cube_r17",
				CubeListBuilder.create().texOffs(9, 11)
						.addBox(-0.2F, 0.1375F, -0.2F, 0.4F, 0.25F, 0.4F, new CubeDeformation(0.0F)).texOffs(12, 13)
						.addBox(-0.1F, -0.2375F, -0.1F, 0.2F, 0.25F, 0.2F, new CubeDeformation(0.0F)).texOffs(9, 11)
						.addBox(-0.15F, -0.0125F, -0.15F, 0.3F, 0.25F, 0.3F, new CubeDeformation(0.0F)).texOffs(15, 15)
						.addBox(-0.075F, -0.3875F, -0.05F, 0.15F, 0.25F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.4F, 7.1875F, -0.825F, -0.1879F, 0.9612F, -2.0843F));

		PartDefinition cube_r18 = hexadecagon9.addOrReplaceChild("cube_r18",
				CubeListBuilder.create().texOffs(9, 11)
						.addBox(-0.2F, 0.1375F, -0.2F, 0.4F, 0.25F, 0.4F, new CubeDeformation(0.0F)).texOffs(9, 11)
						.addBox(-0.15F, -0.0125F, -0.15F, 0.3F, 0.25F, 0.3F, new CubeDeformation(0.0F)).texOffs(12, 13)
						.addBox(-0.1F, -0.2375F, -0.1F, 0.2F, 0.25F, 0.2F, new CubeDeformation(0.0F)).texOffs(15, 15)
						.addBox(-0.075F, -0.3875F, -0.05F, 0.15F, 0.25F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.525F, 6.3625F, -0.675F, 0.5975F, 0.8227F, -1.1082F));

		PartDefinition cube_r19 = hexadecagon9.addOrReplaceChild("cube_r19",
				CubeListBuilder.create().texOffs(15, 15)
						.addBox(-0.075F, -0.3875F, -0.05F, 0.15F, 0.25F, 0.1F, new CubeDeformation(0.0F))
						.texOffs(12, 13).addBox(-0.1F, -0.2375F, -0.1F, 0.2F, 0.25F, 0.2F, new CubeDeformation(0.0F))
						.texOffs(9, 11).addBox(-0.15F, -0.0125F, -0.15F, 0.3F, 0.25F, 0.3F, new CubeDeformation(0.0F))
						.texOffs(9, 11).addBox(-0.2F, 0.1375F, -0.2F, 0.4F, 0.25F, 0.4F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.525F, 7.6125F, -1.475F, 0.0F, 0.9163F, -1.5708F));

		PartDefinition hexadecagon_r35 = hexadecagon9.addOrReplaceChild("hexadecagon_r35",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-2.0F, -0.4331F, 0.6536F, 4.0F, 0.1591F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-2.0F, -0.4331F, -0.0464F, 4.0F, 0.1591F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r36 = hexadecagon9.addOrReplaceChild("hexadecagon_r36",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-2.0F, 0.274F, 0.6536F, 4.0F, 0.1591F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-2.0F, 0.274F, -0.0464F, 4.0F, 0.1591F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.7854F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 16, 16);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		bone5.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}