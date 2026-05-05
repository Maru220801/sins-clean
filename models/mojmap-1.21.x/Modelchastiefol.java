// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modelchastiefol<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "chastiefol"), "main");
	private final ModelPart bone2;
	private final ModelPart bone;
	private final ModelPart group2;
	private final ModelPart hexadecagon2;
	private final ModelPart group;
	private final ModelPart hexadecagon12;
	private final ModelPart hexadecagon13;
	private final ModelPart hexadecagon14;
	private final ModelPart hexadecagon15;
	private final ModelPart hexadecagon16;
	private final ModelPart hexadecagon17;
	private final ModelPart hexadecagon18;
	private final ModelPart hexadecagon19;
	private final ModelPart hexadecagon;
	private final ModelPart group4;
	private final ModelPart group3;
	private final ModelPart hexadecagon8;
	private final ModelPart hexadecagon9;
	private final ModelPart hexadecagon10;
	private final ModelPart hexadecagon11;
	private final ModelPart ruc;
	private final ModelPart hexadecagon3;
	private final ModelPart hexadecagon4;
	private final ModelPart hexadecagon5;
	private final ModelPart hexadecagon6;
	private final ModelPart hexadecagon7;

	public Modelchastiefol(ModelPart root) {
		this.bone2 = root.getChild("bone2");
		this.bone = this.bone2.getChild("bone");
		this.group2 = this.bone.getChild("group2");
		this.hexadecagon2 = this.group2.getChild("hexadecagon2");
		this.group = this.bone.getChild("group");
		this.hexadecagon12 = this.group.getChild("hexadecagon12");
		this.hexadecagon13 = this.hexadecagon12.getChild("hexadecagon13");
		this.hexadecagon14 = this.group.getChild("hexadecagon14");
		this.hexadecagon15 = this.group.getChild("hexadecagon15");
		this.hexadecagon16 = this.hexadecagon15.getChild("hexadecagon16");
		this.hexadecagon17 = this.group.getChild("hexadecagon17");
		this.hexadecagon18 = this.group.getChild("hexadecagon18");
		this.hexadecagon19 = this.group.getChild("hexadecagon19");
		this.hexadecagon = this.group.getChild("hexadecagon");
		this.group4 = this.bone.getChild("group4");
		this.group3 = this.bone.getChild("group3");
		this.hexadecagon8 = this.group3.getChild("hexadecagon8");
		this.hexadecagon9 = this.group3.getChild("hexadecagon9");
		this.hexadecagon10 = this.group3.getChild("hexadecagon10");
		this.hexadecagon11 = this.group3.getChild("hexadecagon11");
		this.ruc = this.bone.getChild("ruc");
		this.hexadecagon3 = this.ruc.getChild("hexadecagon3");
		this.hexadecagon4 = this.ruc.getChild("hexadecagon4");
		this.hexadecagon5 = this.ruc.getChild("hexadecagon5");
		this.hexadecagon6 = this.ruc.getChild("hexadecagon6");
		this.hexadecagon7 = this.ruc.getChild("hexadecagon7");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone2 = partdefinition.addOrReplaceChild("bone2", CubeListBuilder.create(),
				PartPose.offset(0.0F, 17.0F, -23.0F));

		PartDefinition bone = bone2.addOrReplaceChild("bone", CubeListBuilder.create(),
				PartPose.offset(0.0037F, 0.181F, 23.8457F));

		PartDefinition group2 = bone.addOrReplaceChild("group2", CubeListBuilder.create().texOffs(115, 116)
				.addBox(-0.1478F, -0.745F, 3.3181F, 0.3086F, 1.1F, 1.175F, new CubeDeformation(0.0F)).texOffs(116, 117)
				.addBox(-0.1478F, -1.87F, 0.3431F, 0.3086F, 3.475F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0023F, 0.014F, -14.2706F));

		PartDefinition hexadecagon_r1 = group2.addOrReplaceChild("hexadecagon_r1",
				CubeListBuilder.create().texOffs(0, 0).addBox(-0.0995F, -0.5F, -1.5F, 0.1989F, 1.0F, 1.5F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0065F, -0.195F, 9.4431F, 0.0F, 0.0F, 0.3927F));

		PartDefinition hexadecagon_r2 = group2.addOrReplaceChild("hexadecagon_r2",
				CubeListBuilder.create().texOffs(115, 116).addBox(-0.1543F, -1.6625F, -1.0F, 0.3086F, 2.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0065F, 1.2175F, -0.5819F, -0.0436F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r3 = group2.addOrReplaceChild("hexadecagon_r3",
				CubeListBuilder.create().texOffs(115, 116).addBox(-0.1543F, -1.6625F, -1.0F, 0.3086F, 2.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0065F, 1.0425F, -2.5069F, -0.1309F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r4 = group2.addOrReplaceChild("hexadecagon_r4",
				CubeListBuilder.create().texOffs(115, 116).addBox(-0.1543F, -0.5F, -1.0F, 0.3086F, 1.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0065F, -0.1551F, -3.6243F, 0.1745F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r5 = group2.addOrReplaceChild("hexadecagon_r5",
				CubeListBuilder.create().texOffs(116, 117).addBox(-0.1543F, -0.5F, 0.0F, 0.3086F, 1.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0065F, 0.2949F, -4.3743F, -0.4363F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r6 = group2.addOrReplaceChild("hexadecagon_r6",
				CubeListBuilder.create().texOffs(116, 117).addBox(-0.1543F, -0.5F, 0.0F, 0.3086F, 1.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0065F, 0.3699F, -4.2243F, -0.4363F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r7 = group2.addOrReplaceChild("hexadecagon_r7",
				CubeListBuilder.create().texOffs(116, 117).addBox(-0.1543F, -0.5F, 0.0F, 0.3086F, 1.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0065F, -0.5801F, -4.3493F, 0.48F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r8 = group2.addOrReplaceChild("hexadecagon_r8",
				CubeListBuilder.create().texOffs(116, 117).addBox(-0.1543F, -0.5F, 0.0F, 0.3086F, 1.0F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0065F, -0.6051F, -4.2993F, 0.48F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r9 = group2.addOrReplaceChild("hexadecagon_r9",
				CubeListBuilder.create().texOffs(115, 116).addBox(-0.1543F, -1.6625F, -1.0F, 0.3086F, 2.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0065F, 0.0175F, -2.4319F, 0.1309F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r10 = group2.addOrReplaceChild("hexadecagon_r10",
				CubeListBuilder.create().texOffs(115, 116).addBox(-0.1543F, -1.6625F, -1.0F, 0.3086F, 2.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0065F, -0.1575F, -0.5819F, 0.0436F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r11 = group2.addOrReplaceChild("hexadecagon_r11",
				CubeListBuilder.create().texOffs(115, 116).addBox(-0.1543F, -3.225F, -0.625F, 0.3086F, 1.475F, 0.95F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0065F, 0.88F, 3.3181F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r12 = group2.addOrReplaceChild("hexadecagon_r12", CubeListBuilder.create()
				.texOffs(115, 116).addBox(-0.1543F, 0.65F, -1.075F, 0.3086F, 1.625F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(115, 116).addBox(-0.1543F, -0.65F, -0.6F, 0.3086F, 1.1F, 0.775F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0065F, -0.12F, 3.3181F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r13 = group2.addOrReplaceChild("hexadecagon_r13", CubeListBuilder.create()
				.texOffs(115, 116).addBox(-0.1543F, -1.15F, -0.875F, 0.3086F, 0.775F, 1.25F, new CubeDeformation(0.0F))
				.texOffs(115, 116).addBox(-0.1543F, -0.725F, -1.025F, 0.3086F, 1.0F, 0.775F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0065F, -0.12F, 3.3181F, 0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r14 = group2.addOrReplaceChild("hexadecagon_r14",
				CubeListBuilder.create().texOffs(115, 116).addBox(-0.1543F, -0.575F, -0.525F, 0.3086F, 1.1F, 0.775F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0065F, -0.12F, 3.3181F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon2 = group2.addOrReplaceChild("hexadecagon2", CubeListBuilder.create()
				.texOffs(115, 116).addBox(-0.1438F, 0.6409F, -0.4805F, 0.3F, 0.325F, 0.3091F, new CubeDeformation(0.0F))
				.texOffs(115, 116)
				.addBox(-0.1438F, -0.6091F, -0.0555F, 0.3F, 1.175F, 0.3341F, new CubeDeformation(0.0F))
				.texOffs(115, 116).addBox(-0.1438F, -0.4341F, -0.5055F, 0.3F, 1.1F, 0.3091F, new CubeDeformation(0.0F))
				.texOffs(115, 116).addBox(-0.1438F, -1.0091F, -0.5055F, 0.3F, 2.0F, 0.3341F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0003F, -0.1109F, -5.0809F));

		PartDefinition hexadecagon_r15 = hexadecagon2.addOrReplaceChild("hexadecagon_r15",
				CubeListBuilder.create().texOffs(115, 116).addBox(-0.15F, 0.6204F, -0.4F, 0.3F, 1.4091F, 1.4F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0063F, -1.1591F, 0.2241F, -0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r16 = hexadecagon2.addOrReplaceChild("hexadecagon_r16",
				CubeListBuilder.create().texOffs(115, 116).addBox(-0.15F, -1.775F, -0.3046F, 0.3F, 0.925F, 0.8091F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0063F, 1.1659F, 0.1491F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r17 = hexadecagon2.addOrReplaceChild("hexadecagon_r17",
				CubeListBuilder.create().texOffs(115, 116).addBox(-0.15F, -0.2046F, -0.5F, 0.3F, 0.3841F, 0.15F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0063F, 0.9159F, 0.1491F, -0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r18 = hexadecagon2.addOrReplaceChild("hexadecagon_r18",
				CubeListBuilder.create().texOffs(115, 116).addBox(-0.15F, -0.65F, -0.0796F, 0.3F, 0.3F, 0.4091F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0063F, 0.9159F, 0.1491F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r19 = hexadecagon2.addOrReplaceChild("hexadecagon_r19",
				CubeListBuilder.create().texOffs(115, 116).addBox(-0.15F, -1.1046F, 0.35F, 0.3F, 1.1841F, 0.5F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0063F, 0.9159F, 0.1491F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r20 = hexadecagon2.addOrReplaceChild("hexadecagon_r20", CubeListBuilder.create()
				.texOffs(115, 116).addBox(-0.15F, 0.35F, -0.6046F, 0.3F, 0.35F, 0.6841F, new CubeDeformation(0.0F))
				.texOffs(115, 116).addBox(-0.15F, -0.0796F, -0.425F, 0.3F, 0.2091F, 0.075F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0063F, -0.9591F, 0.1491F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r21 = hexadecagon2.addOrReplaceChild("hexadecagon_r21", CubeListBuilder.create()
				.texOffs(115, 116).addBox(-0.15F, 0.4F, -0.0796F, 0.3F, 0.75F, 0.2591F, new CubeDeformation(0.0F))
				.texOffs(115, 116).addBox(-0.15F, -0.0796F, 0.35F, 0.3F, 0.9841F, 0.5F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0063F, -0.9591F, 0.1491F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r22 = hexadecagon2.addOrReplaceChild("hexadecagon_r22",
				CubeListBuilder.create().texOffs(115, 116).addBox(-0.15F, -0.0796F, -0.6F, 0.3F, 0.3591F, 0.25F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0063F, -0.9591F, 0.1491F, 0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r23 = hexadecagon2.addOrReplaceChild("hexadecagon_r23",
				CubeListBuilder.create().texOffs(115, 116).addBox(-0.15F, -0.0796F, 0.35F, 0.3F, 0.2091F, 0.15F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0063F, -0.9591F, 0.1491F, -0.7854F, 0.0F, 0.0F));

		PartDefinition group = bone.addOrReplaceChild("group", CubeListBuilder.create(),
				PartPose.offset(-0.0037F, 5.844F, -27.2068F));

		PartDefinition hexadecagon12 = group.addOrReplaceChild("hexadecagon12", CubeListBuilder.create().texOffs(0, 0)
				.addBox(-0.5625F, -6.1841F, 18.7043F, 1.125F, 0.3183F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.5625F, -6.825F, 17.9451F, 1.125F, 0.2F, 0.3183F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.5625F, -5.425F, 17.9451F, 1.125F, 0.2F, 0.3183F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.5625F, -6.1841F, 17.3043F, 1.125F, 0.3183F, 0.2F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r24 = hexadecagon12.addOrReplaceChild("hexadecagon_r24",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.55F, -0.1591F, 0.6F, 1.125F, 0.3183F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.55F, -0.1591F, -0.8F, 1.125F, 0.3183F, 0.2F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0125F, -6.025F, 18.1043F, 0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r25 = hexadecagon12.addOrReplaceChild("hexadecagon_r25",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.55F, -0.1591F, 0.6F, 1.125F, 0.3183F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.55F, -0.1591F, -0.8F, 1.125F, 0.3183F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.55F, 0.6F, -0.1591F, 1.125F, 0.2F, 0.3183F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.55F, -0.8F, -0.1591F, 1.125F, 0.2F, 0.3183F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0125F, -6.025F, 18.1043F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r26 = hexadecagon12.addOrReplaceChild("hexadecagon_r26",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.55F, -0.1591F, -0.8F, 1.125F, 0.3183F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.55F, -0.1591F, 0.6F, 1.125F, 0.3183F, 0.2F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0125F, -6.025F, 18.1043F, -0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r27 = hexadecagon12.addOrReplaceChild("hexadecagon_r27",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.55F, -0.1591F, -0.8F, 1.125F, 0.3183F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.55F, 0.6F, -0.1591F, 1.125F, 0.2F, 0.3183F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.55F, -0.8F, -0.1591F, 1.125F, 0.2F, 0.3183F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.55F, -0.1591F, 0.6F, 1.125F, 0.3183F, 0.2F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0125F, -6.025F, 18.1043F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon13 = hexadecagon12.addOrReplaceChild("hexadecagon13", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.3375F, -4.3142F, 18.6293F, 0.65F, 0.2785F, 0.2F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-0.3375F, -4.3142F, 17.4293F, 0.65F, 0.2785F, 0.2F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-0.3375F, -3.675F, 17.99F, 0.65F, 0.2F, 0.2785F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-0.3375F, -4.875F, 17.99F, 0.65F, 0.2F, 0.2785F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r28 = hexadecagon13.addOrReplaceChild("hexadecagon_r28",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.325F, -0.7F, -0.1392F, 0.65F, 0.2F, 0.2785F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.325F, 0.5F, -0.1392F, 0.65F, 0.2F, 0.2785F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.325F, -0.1392F, -0.7F, 0.65F, 0.2785F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.325F, -0.1392F, 0.5F, 0.65F, 0.2785F, 0.2F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0125F, -4.175F, 18.1293F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r29 = hexadecagon13.addOrReplaceChild("hexadecagon_r29",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.325F, -0.7F, -0.1392F, 0.65F, 0.2F, 0.2785F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.325F, 0.5F, -0.1392F, 0.65F, 0.2F, 0.2785F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.325F, -0.1392F, -0.7F, 0.65F, 0.2785F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.325F, -0.1392F, 0.5F, 0.65F, 0.2785F, 0.2F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0125F, -4.175F, 18.1293F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r30 = hexadecagon13.addOrReplaceChild("hexadecagon_r30",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.325F, -0.1392F, -0.7F, 0.65F, 0.2785F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.325F, -0.1392F, 0.5F, 0.65F, 0.2785F, 0.2F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0125F, -4.175F, 18.1293F, 0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r31 = hexadecagon13.addOrReplaceChild("hexadecagon_r31",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.325F, -0.1392F, -0.7F, 0.65F, 0.2785F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.325F, -0.1392F, 0.5F, 0.65F, 0.2785F, 0.2F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0125F, -4.175F, 18.1293F, -0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon14 = group.addOrReplaceChild("hexadecagon14", CubeListBuilder.create().texOffs(0, 0)
				.addBox(-0.4375F, -6.204F, 18.8043F, 0.875F, 0.358F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.4375F, -6.204F, 17.2043F, 0.875F, 0.358F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.4375F, -5.325F, 17.9252F, 0.875F, 0.2F, 0.358F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.4375F, -6.925F, 17.9252F, 0.875F, 0.2F, 0.358F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r32 = hexadecagon14.addOrReplaceChild("hexadecagon_r32",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.425F, -0.9F, -0.179F, 0.875F, 0.2F, 0.358F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.425F, 0.7F, -0.179F, 0.875F, 0.2F, 0.358F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.425F, -0.179F, -0.9F, 0.875F, 0.358F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.425F, -0.179F, 0.7F, 0.875F, 0.358F, 0.2F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0125F, -6.025F, 18.1043F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r33 = hexadecagon14.addOrReplaceChild("hexadecagon_r33",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.425F, -0.9F, -0.179F, 0.875F, 0.2F, 0.358F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.425F, 0.7F, -0.179F, 0.875F, 0.2F, 0.358F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.425F, -0.179F, -0.9F, 0.875F, 0.358F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.425F, -0.179F, 0.7F, 0.875F, 0.358F, 0.2F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0125F, -6.025F, 18.1043F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r34 = hexadecagon14.addOrReplaceChild("hexadecagon_r34",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.425F, -0.179F, -0.9F, 0.875F, 0.358F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.425F, -0.179F, 0.7F, 0.875F, 0.358F, 0.2F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0125F, -6.025F, 18.1043F, 0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r35 = hexadecagon14.addOrReplaceChild("hexadecagon_r35",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.425F, -0.179F, -0.9F, 0.875F, 0.358F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.425F, -0.179F, 0.7F, 0.875F, 0.358F, 0.2F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0125F, -6.025F, 18.1043F, -0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon15 = group.addOrReplaceChild("hexadecagon15", CubeListBuilder.create().texOffs(0, 0)
				.addBox(-0.3125F, -6.2239F, 18.9043F, 0.625F, 0.3978F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.3125F, -6.2239F, 17.1043F, 0.625F, 0.3978F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.3125F, -5.225F, 17.9053F, 0.625F, 0.2F, 0.3978F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.3125F, -7.025F, 17.9053F, 0.625F, 0.2F, 0.3978F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r36 = hexadecagon15.addOrReplaceChild("hexadecagon_r36",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.3F, -1.0F, -0.1989F, 0.625F, 0.2F, 0.3978F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.3F, 0.8F, -0.1989F, 0.625F, 0.2F, 0.3978F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.3F, -0.1989F, -1.0F, 0.625F, 0.3978F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.3F, -0.1989F, 0.8F, 0.625F, 0.3978F, 0.2F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0125F, -6.025F, 18.1043F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r37 = hexadecagon15.addOrReplaceChild("hexadecagon_r37",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.3F, -1.0F, -0.1989F, 0.625F, 0.2F, 0.3978F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.3F, 0.8F, -0.1989F, 0.625F, 0.2F, 0.3978F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.3F, -0.1989F, -1.0F, 0.625F, 0.3978F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.3F, -0.1989F, 0.8F, 0.625F, 0.3978F, 0.2F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0125F, -6.025F, 18.1043F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r38 = hexadecagon15.addOrReplaceChild("hexadecagon_r38",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.3F, -0.1989F, -1.0F, 0.625F, 0.3978F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.3F, -0.1989F, 0.8F, 0.625F, 0.3978F, 0.2F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0125F, -6.025F, 18.1043F, 0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r39 = hexadecagon15.addOrReplaceChild("hexadecagon_r39",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.3F, -0.1989F, -1.0F, 0.625F, 0.3978F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.3F, -0.1989F, 0.8F, 0.625F, 0.3978F, 0.2F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0125F, -6.025F, 18.1043F, -0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon16 = hexadecagon15.addOrReplaceChild("hexadecagon16", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.3375F, -7.9642F, 18.6543F, 0.65F, 0.2785F, 0.2F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-0.3375F, -7.9642F, 17.4543F, 0.65F, 0.2785F, 0.2F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-0.3375F, -7.325F, 18.015F, 0.65F, 0.2F, 0.2785F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-0.3375F, -8.525F, 18.015F, 0.65F, 0.2F, 0.2785F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r40 = hexadecagon16.addOrReplaceChild("hexadecagon_r40",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.325F, -0.7F, -0.1392F, 0.65F, 0.2F, 0.2785F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.325F, 0.5F, -0.1392F, 0.65F, 0.2F, 0.2785F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.325F, -0.1392F, -0.7F, 0.65F, 0.2785F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.325F, -0.1392F, 0.5F, 0.65F, 0.2785F, 0.2F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0125F, -7.825F, 18.1543F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r41 = hexadecagon16.addOrReplaceChild("hexadecagon_r41",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.325F, -0.7F, -0.1392F, 0.65F, 0.2F, 0.2785F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.325F, 0.5F, -0.1392F, 0.65F, 0.2F, 0.2785F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.325F, -0.1392F, -0.7F, 0.65F, 0.2785F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.325F, -0.1392F, 0.5F, 0.65F, 0.2785F, 0.2F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0125F, -7.825F, 18.1543F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r42 = hexadecagon16.addOrReplaceChild("hexadecagon_r42",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.325F, -0.1392F, -0.7F, 0.65F, 0.2785F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.325F, -0.1392F, 0.5F, 0.65F, 0.2785F, 0.2F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0125F, -7.825F, 18.1543F, 0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r43 = hexadecagon16.addOrReplaceChild("hexadecagon_r43",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.325F, -0.1392F, -0.7F, 0.65F, 0.2785F, 0.2F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.325F, -0.1392F, 0.5F, 0.65F, 0.2785F, 0.2F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0125F, -7.825F, 18.1543F, -0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon17 = group.addOrReplaceChild("hexadecagon17", CubeListBuilder.create().texOffs(0, 0)
				.addBox(-0.3875F, -7.9344F, 18.6043F, 0.75F, 0.2188F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.3875F, -7.9344F, 17.6043F, 0.75F, 0.2188F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.3875F, -7.375F, 18.0449F, 0.75F, 0.1F, 0.2188F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.3875F, -8.375F, 18.0449F, 0.75F, 0.1F, 0.2188F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.3875F, -4.2844F, 18.5793F, 0.75F, 0.2188F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.3875F, -4.2844F, 17.5793F, 0.75F, 0.2188F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.3875F, -3.725F, 18.0199F, 0.75F, 0.1F, 0.2188F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.3875F, -4.725F, 18.0199F, 0.75F, 0.1F, 0.2188F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r44 = hexadecagon17.addOrReplaceChild("hexadecagon_r44",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.4F, -0.55F, -0.1094F, 0.75F, 0.1F, 0.2188F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.4F, 0.45F, -0.1094F, 0.75F, 0.1F, 0.2188F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.4F, -0.1094F, -0.55F, 0.75F, 0.2188F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.4F, -0.1094F, 0.45F, 0.75F, 0.2188F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -4.175F, 18.1293F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r45 = hexadecagon17.addOrReplaceChild("hexadecagon_r45",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.4F, -0.55F, -0.1094F, 0.75F, 0.1F, 0.2188F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.4F, 0.45F, -0.1094F, 0.75F, 0.1F, 0.2188F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.4F, -0.1094F, -0.55F, 0.75F, 0.2188F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.4F, -0.1094F, 0.45F, 0.75F, 0.2188F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -4.175F, 18.1293F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r46 = hexadecagon17.addOrReplaceChild("hexadecagon_r46",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.4F, -0.1094F, -0.55F, 0.75F, 0.2188F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.4F, -0.1094F, 0.45F, 0.75F, 0.2188F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -4.175F, 18.1293F, 0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r47 = hexadecagon17.addOrReplaceChild("hexadecagon_r47",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.4F, -0.1094F, -0.55F, 0.75F, 0.2188F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.4F, -0.1094F, 0.45F, 0.75F, 0.2188F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -4.175F, 18.1293F, -0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r48 = hexadecagon17.addOrReplaceChild("hexadecagon_r48",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.4F, -0.55F, -0.1094F, 0.75F, 0.1F, 0.2188F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.4F, 0.45F, -0.1094F, 0.75F, 0.1F, 0.2188F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.4F, -0.1094F, -0.55F, 0.75F, 0.2188F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.4F, -0.1094F, 0.45F, 0.75F, 0.2188F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -7.825F, 18.1543F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r49 = hexadecagon17.addOrReplaceChild("hexadecagon_r49",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.4F, -0.55F, -0.1094F, 0.75F, 0.1F, 0.2188F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.4F, 0.45F, -0.1094F, 0.75F, 0.1F, 0.2188F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.4F, -0.1094F, -0.55F, 0.75F, 0.2188F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.4F, -0.1094F, 0.45F, 0.75F, 0.2188F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -7.825F, 18.1543F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r50 = hexadecagon17.addOrReplaceChild("hexadecagon_r50",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.4F, -0.1094F, -0.55F, 0.75F, 0.2188F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.4F, -0.1094F, 0.45F, 0.75F, 0.2188F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -7.825F, 18.1543F, 0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r51 = hexadecagon17.addOrReplaceChild("hexadecagon_r51",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.4F, -0.1094F, -0.55F, 0.75F, 0.2188F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.4F, -0.1094F, 0.45F, 0.75F, 0.2188F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -7.825F, 18.1543F, -0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon18 = group.addOrReplaceChild("hexadecagon18", CubeListBuilder.create().texOffs(0, 0)
				.addBox(-0.4375F, -7.9145F, 18.5043F, 0.85F, 0.179F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.4375F, -7.9145F, 17.7043F, 0.85F, 0.179F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.4375F, -7.475F, 18.0648F, 0.85F, 0.1F, 0.179F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.4375F, -8.275F, 18.0648F, 0.85F, 0.1F, 0.179F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.4375F, -4.2645F, 18.4793F, 0.85F, 0.179F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.4375F, -4.2645F, 17.6793F, 0.85F, 0.179F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.4375F, -3.825F, 18.0398F, 0.85F, 0.1F, 0.179F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.4375F, -4.625F, 18.0398F, 0.85F, 0.1F, 0.179F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r52 = hexadecagon18.addOrReplaceChild("hexadecagon_r52",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.45F, -0.45F, -0.0895F, 0.85F, 0.1F, 0.179F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.45F, 0.35F, -0.0895F, 0.85F, 0.1F, 0.179F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.45F, -0.0895F, -0.45F, 0.85F, 0.179F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.45F, -0.0895F, 0.35F, 0.85F, 0.179F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -4.175F, 18.1293F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r53 = hexadecagon18.addOrReplaceChild("hexadecagon_r53",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.45F, -0.45F, -0.0895F, 0.85F, 0.1F, 0.179F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.45F, 0.35F, -0.0895F, 0.85F, 0.1F, 0.179F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.45F, -0.0895F, -0.45F, 0.85F, 0.179F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.45F, -0.0895F, 0.35F, 0.85F, 0.179F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -4.175F, 18.1293F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r54 = hexadecagon18.addOrReplaceChild("hexadecagon_r54",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.45F, -0.0895F, -0.45F, 0.85F, 0.179F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.45F, -0.0895F, 0.35F, 0.85F, 0.179F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -4.175F, 18.1293F, 0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r55 = hexadecagon18.addOrReplaceChild("hexadecagon_r55",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.45F, -0.0895F, -0.45F, 0.85F, 0.179F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.45F, -0.0895F, 0.35F, 0.85F, 0.179F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -4.175F, 18.1293F, -0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r56 = hexadecagon18.addOrReplaceChild("hexadecagon_r56",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.45F, -0.45F, -0.0895F, 0.85F, 0.1F, 0.179F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.45F, 0.35F, -0.0895F, 0.85F, 0.1F, 0.179F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.45F, -0.0895F, -0.45F, 0.85F, 0.179F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.45F, -0.0895F, 0.35F, 0.85F, 0.179F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -7.825F, 18.1543F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r57 = hexadecagon18.addOrReplaceChild("hexadecagon_r57",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.45F, -0.45F, -0.0895F, 0.85F, 0.1F, 0.179F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.45F, 0.35F, -0.0895F, 0.85F, 0.1F, 0.179F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.45F, -0.0895F, -0.45F, 0.85F, 0.179F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.45F, -0.0895F, 0.35F, 0.85F, 0.179F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -7.825F, 18.1543F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r58 = hexadecagon18.addOrReplaceChild("hexadecagon_r58",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.45F, -0.0895F, -0.45F, 0.85F, 0.179F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.45F, -0.0895F, 0.35F, 0.85F, 0.179F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -7.825F, 18.1543F, 0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r59 = hexadecagon18.addOrReplaceChild("hexadecagon_r59",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.45F, -0.0895F, -0.45F, 0.85F, 0.179F, 0.1F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.45F, -0.0895F, 0.35F, 0.85F, 0.179F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -7.825F, 18.1543F, -0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon19 = group.addOrReplaceChild("hexadecagon19", CubeListBuilder.create().texOffs(0, 0)
				.addBox(-0.4875F, -4.2446F, 18.3793F, 0.95F, 0.1392F, 0.1F, new CubeDeformation(0.0F)).texOffs(12, 92)
				.addBox(-0.4875F, -4.2446F, 17.7793F, 0.95F, 0.1392F, 0.6F, new CubeDeformation(0.0F)).texOffs(92, 38)
				.addBox(-0.4875F, -4.425F, 18.0596F, 0.95F, 0.6F, 0.1392F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.4875F, -4.525F, 18.0596F, 0.95F, 0.1F, 0.1392F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r60 = hexadecagon19.addOrReplaceChild("hexadecagon_r60",
				CubeListBuilder.create().texOffs(38, 92)
						.addBox(-0.5F, -0.35F, -0.0696F, 0.95F, 0.6F, 0.1392F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.5F, 0.25F, -0.0696F, 0.95F, 0.1F, 0.1392F, new CubeDeformation(0.0F)).texOffs(92, 12)
						.addBox(-0.5F, -0.0696F, -0.35F, 0.95F, 0.1392F, 0.6F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.5F, -0.0696F, 0.25F, 0.95F, 0.1392F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -4.175F, 18.1293F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r61 = hexadecagon19.addOrReplaceChild("hexadecagon_r61", CubeListBuilder.create()
				.texOffs(32, 92).addBox(-0.5F, -0.35F, -0.0696F, 0.95F, 0.675F, 0.1392F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-0.5F, 0.25F, -0.0696F, 0.95F, 0.1F, 0.1392F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-0.5F, -0.0696F, -0.35F, 0.95F, 0.1392F, 0.1F, new CubeDeformation(0.0F))
				.texOffs(92, 9).addBox(-0.5F, -0.0696F, -0.25F, 0.95F, 0.1392F, 0.6F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -4.175F, 18.1293F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r62 = hexadecagon19.addOrReplaceChild("hexadecagon_r62",
				CubeListBuilder.create().texOffs(92, 2)
						.addBox(-0.5F, -0.0696F, -0.35F, 0.95F, 0.1392F, 0.625F, new CubeDeformation(0.0F))
						.texOffs(0, 0).addBox(-0.5F, -0.0696F, 0.25F, 0.95F, 0.1392F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -4.175F, 18.1293F, 0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r63 = hexadecagon19.addOrReplaceChild("hexadecagon_r63",
				CubeListBuilder.create().texOffs(82, 91)
						.addBox(-0.5F, -0.0696F, -0.35F, 0.95F, 0.1392F, 0.65F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.5F, -0.0696F, 0.25F, 0.95F, 0.1392F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -4.175F, 18.1293F, -0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon = group.addOrReplaceChild("hexadecagon", CubeListBuilder.create().texOffs(0, 0)
				.addBox(-0.4875F, -7.8946F, 18.4043F, 0.95F, 0.1392F, 0.1F, new CubeDeformation(0.0F)).texOffs(92, 10)
				.addBox(-0.4875F, -7.8946F, 17.8043F, 0.95F, 0.1392F, 0.6F, new CubeDeformation(0.0F)).texOffs(92, 33)
				.addBox(-0.4875F, -8.075F, 18.0846F, 0.95F, 0.6F, 0.1392F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.4875F, -8.175F, 18.0846F, 0.95F, 0.1F, 0.1392F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r64 = hexadecagon.addOrReplaceChild("hexadecagon_r64",
				CubeListBuilder.create().texOffs(36, 92)
						.addBox(-0.5F, -0.35F, -0.0696F, 0.95F, 0.6F, 0.1392F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.5F, 0.25F, -0.0696F, 0.95F, 0.1F, 0.1392F, new CubeDeformation(0.0F)).texOffs(92, 11)
						.addBox(-0.5F, -0.0696F, -0.35F, 0.95F, 0.1392F, 0.6F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.5F, -0.0696F, 0.25F, 0.95F, 0.1392F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -7.825F, 18.1543F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r65 = hexadecagon.addOrReplaceChild("hexadecagon_r65", CubeListBuilder.create()
				.texOffs(88, 54).addBox(-0.5F, -0.35F, -0.0696F, 0.95F, 0.675F, 0.1392F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-0.5F, 0.25F, -0.0696F, 0.95F, 0.1F, 0.1392F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-0.5F, -0.0696F, -0.35F, 0.95F, 0.1392F, 0.1F, new CubeDeformation(0.0F))
				.texOffs(92, 13).addBox(-0.5F, -0.0696F, -0.25F, 0.95F, 0.1392F, 0.6F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -7.825F, 18.1543F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r66 = hexadecagon.addOrReplaceChild("hexadecagon_r66",
				CubeListBuilder.create().texOffs(92, 8)
						.addBox(-0.5F, -0.0696F, -0.35F, 0.95F, 0.1392F, 0.625F, new CubeDeformation(0.0F))
						.texOffs(0, 0).addBox(-0.5F, -0.0696F, 0.25F, 0.95F, 0.1392F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -7.825F, 18.1543F, 0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r67 = hexadecagon.addOrReplaceChild("hexadecagon_r67",
				CubeListBuilder.create().texOffs(74, 91)
						.addBox(-0.5F, -0.0696F, -0.35F, 0.95F, 0.1392F, 0.65F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.5F, -0.0696F, 0.25F, 0.95F, 0.1392F, 0.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -7.825F, 18.1543F, -0.7854F, 0.0F, 0.0F));

		PartDefinition group4 = bone.addOrReplaceChild("group4", CubeListBuilder.create().texOffs(32, 113)
				.addBox(-0.1293F, 1.5651F, -0.4434F, 0.2586F, 1.5F, 1.0F, new CubeDeformation(0.0F)).texOffs(32, 113)
				.addBox(-0.1293F, 1.5651F, -0.3684F, 0.2586F, 2.0F, 0.85F, new CubeDeformation(0.0F)).texOffs(32, 113)
				.addBox(-0.1293F, 2.0651F, -0.2934F, 0.2586F, 2.0F, 0.7F, new CubeDeformation(0.0F)).texOffs(32, 113)
				.addBox(-0.1293F, 2.5651F, -0.2184F, 0.2586F, 2.0F, 0.55F, new CubeDeformation(0.0F)).texOffs(32, 113)
				.addBox(-0.1293F, 2.8151F, -0.1434F, 0.2586F, 2.0F, 0.4F, new CubeDeformation(0.0F)).texOffs(32, 113)
				.addBox(-0.1293F, -3.1349F, -0.4684F, 0.2586F, 2.35F, 1.0F, new CubeDeformation(0.0F)).texOffs(32, 113)
				.addBox(-0.1293F, -3.6349F, -0.3934F, 0.2586F, 2.0F, 0.85F, new CubeDeformation(0.0F)).texOffs(32, 113)
				.addBox(-0.1293F, -4.1349F, -0.3184F, 0.2586F, 2.0F, 0.7F, new CubeDeformation(0.0F)).texOffs(32, 113)
				.addBox(-0.1293F, -4.6349F, -0.2434F, 0.2586F, 2.0F, 0.55F, new CubeDeformation(0.0F)).texOffs(32, 113)
				.addBox(-0.1293F, -4.8849F, -0.1684F, 0.2586F, 2.0F, 0.4F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0088F, -0.1711F, -9.1091F));

		PartDefinition hexadecagon_r68 = group4.addOrReplaceChild("hexadecagon_r68",
				CubeListBuilder.create().texOffs(32, 113).addBox(-0.1293F, -4.7F, 0.975F, 0.2586F, 2.075F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.8901F, -3.1684F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r69 = group4.addOrReplaceChild("hexadecagon_r69",
				CubeListBuilder.create().texOffs(32, 113).addBox(-0.1293F, 0.325F, 0.475F, 0.2586F, 1.325F, 2.875F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -0.1099F, -3.4184F, 0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r70 = group4.addOrReplaceChild("hexadecagon_r70",
				CubeListBuilder.create().texOffs(32, 113).addBox(-0.1293F, -0.675F, -0.25F, 0.2586F, 1.0F, 2.3F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0651F, -3.3684F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r71 = group4.addOrReplaceChild("hexadecagon_r71",
				CubeListBuilder.create().texOffs(32, 113).addBox(-0.1293F, 0.75F, -0.5F, 0.2586F, 1.5F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.3151F, -0.8434F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r72 = group4.addOrReplaceChild("hexadecagon_r72",
				CubeListBuilder.create().texOffs(32, 113).addBox(-0.1293F, -0.625F, -0.5F, 0.2586F, 0.925F, 2.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.3651F, -3.2684F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r73 = group4.addOrReplaceChild("hexadecagon_r73",
				CubeListBuilder.create().texOffs(32, 113).addBox(-0.1293F, 0.0F, 0.525F, 0.2586F, 3.3F, 1.1F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.3151F, -3.2684F, 0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r74 = group4.addOrReplaceChild("hexadecagon_r74",
				CubeListBuilder.create().texOffs(32, 113).addBox(-0.1293F, -4.25F, -1.25F, 0.2586F, 2.5F, 0.775F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.7151F, 2.6066F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r75 = group4.addOrReplaceChild("hexadecagon_r75",
				CubeListBuilder.create().texOffs(32, 113).addBox(-0.1293F, -0.175F, -2.175F, 0.2586F, 1.425F, 2.45F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -0.2849F, 2.3816F, -0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r76 = group4.addOrReplaceChild("hexadecagon_r76",
				CubeListBuilder.create().texOffs(32, 113).addBox(-0.1293F, 1.6F, -1.15F, 0.2586F, 1.75F, 0.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -0.4099F, 2.2066F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r77 = group4.addOrReplaceChild("hexadecagon_r77",
				CubeListBuilder.create().texOffs(32, 113).addBox(-0.1293F, -0.95F, -1.9F, 0.2586F, 1.275F, 1.85F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.5901F, 1.7066F, 0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r78 = group4.addOrReplaceChild("hexadecagon_r78",
				CubeListBuilder.create().texOffs(32, 113).addBox(-0.1293F, -0.475F, -1.5F, 0.2586F, 1.2F, 1.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -0.1849F, 2.7566F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r79 = group4.addOrReplaceChild("hexadecagon_r79",
				CubeListBuilder.create().texOffs(32, 113).addBox(-0.1293F, -0.725F, -1.5F, 0.2586F, 0.975F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -0.0099F, 2.7566F, -0.3927F, 0.0F, 0.0F));

		PartDefinition group3 = bone.addOrReplaceChild("group3", CubeListBuilder.create(),
				PartPose.offset(-0.0037F, 5.844F, -27.2068F));

		PartDefinition hexadecagon8 = group3.addOrReplaceChild("hexadecagon8", CubeListBuilder.create().texOffs(0, 0)
				.addBox(-0.0472F, -6.325F, 19.3543F, 0.1193F, 0.6F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.2875F, -6.0847F, 19.3543F, 0.6F, 0.1193F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r80 = hexadecagon8.addOrReplaceChild("hexadecagon_r80",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.3F, -0.0597F, -0.5F, 0.6F, 0.1193F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.0597F, -0.3F, -0.5F, 0.1193F, 0.6F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 19.8543F, 0.0F, 0.0F, -0.3927F));

		PartDefinition hexadecagon_r81 = hexadecagon8.addOrReplaceChild("hexadecagon_r81",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.3F, -0.0597F, -0.5F, 0.6F, 0.1193F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.0597F, -0.3F, -0.5F, 0.1193F, 0.6F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 19.8543F, 0.0F, 0.0F, 0.3927F));

		PartDefinition hexadecagon_r82 = hexadecagon8.addOrReplaceChild("hexadecagon_r82",
				CubeListBuilder.create().texOffs(0, 0).addBox(-0.0597F, -0.3F, -0.5F, 0.1193F, 0.6F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 19.8543F, 0.0F, 0.0F, -0.7854F));

		PartDefinition hexadecagon_r83 = hexadecagon8.addOrReplaceChild("hexadecagon_r83",
				CubeListBuilder.create().texOffs(0, 0).addBox(-0.0597F, -0.3F, -0.5F, 0.1193F, 0.6F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 19.8543F, 0.0F, 0.0F, 0.7854F));

		PartDefinition hexadecagon9 = group3.addOrReplaceChild("hexadecagon9", CubeListBuilder.create().texOffs(0, 0)
				.addBox(-0.0671F, -6.425F, 19.6043F, 0.1591F, 0.8F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.3875F, -6.1046F, 19.6043F, 0.8F, 0.1591F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r84 = hexadecagon9.addOrReplaceChild("hexadecagon_r84",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.4F, -0.0796F, -0.5F, 0.8F, 0.1591F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.0796F, -0.4F, -0.5F, 0.1591F, 0.8F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 20.1043F, 0.0F, 0.0F, -0.3927F));

		PartDefinition hexadecagon_r85 = hexadecagon9.addOrReplaceChild("hexadecagon_r85",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.4F, -0.0796F, -0.5F, 0.8F, 0.1591F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.0796F, -0.4F, -0.5F, 0.1591F, 0.8F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 20.1043F, 0.0F, 0.0F, 0.3927F));

		PartDefinition hexadecagon_r86 = hexadecagon9.addOrReplaceChild("hexadecagon_r86",
				CubeListBuilder.create().texOffs(0, 0).addBox(-0.0796F, -0.4F, -0.5F, 0.1591F, 0.8F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 20.1043F, 0.0F, 0.0F, -0.7854F));

		PartDefinition hexadecagon_r87 = hexadecagon9.addOrReplaceChild("hexadecagon_r87",
				CubeListBuilder.create().texOffs(0, 0).addBox(-0.0796F, -0.4F, -0.5F, 0.1591F, 0.8F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 20.1043F, 0.0F, 0.0F, 0.7854F));

		PartDefinition hexadecagon10 = group3.addOrReplaceChild("hexadecagon10", CubeListBuilder.create().texOffs(0, 0)
				.addBox(-0.087F, -6.525F, 20.1043F, 0.1989F, 1.0F, 1.5F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.4875F, -6.1245F, 20.1043F, 1.0F, 0.1989F, 1.5F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r88 = hexadecagon10.addOrReplaceChild("hexadecagon_r88",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.5F, -0.0995F, -1.5F, 1.0F, 0.1989F, 1.5F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.0995F, -0.5F, -1.5F, 0.1989F, 1.0F, 1.5F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 21.6043F, 0.0F, 0.0F, -0.3927F));

		PartDefinition hexadecagon_r89 = hexadecagon10.addOrReplaceChild("hexadecagon_r89",
				CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -0.0995F, -1.5F, 1.0F, 0.1989F, 1.5F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 21.6043F, 0.0F, 0.0F, 0.3927F));

		PartDefinition hexadecagon_r90 = hexadecagon10.addOrReplaceChild("hexadecagon_r90",
				CubeListBuilder.create().texOffs(0, 0).addBox(-0.0995F, -0.5F, -1.5F, 0.1989F, 1.0F, 1.5F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 21.6043F, 0.0F, 0.0F, -0.7854F));

		PartDefinition hexadecagon_r91 = hexadecagon10.addOrReplaceChild("hexadecagon_r91",
				CubeListBuilder.create().texOffs(0, 0).addBox(-0.0995F, -0.5F, -1.5F, 0.1989F, 1.0F, 1.5F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 21.6043F, 0.0F, 0.0F, 0.7854F));

		PartDefinition hexadecagon11 = group3.addOrReplaceChild("hexadecagon11", CubeListBuilder.create().texOffs(0, 0)
				.addBox(-0.1069F, -6.015F, 20.6043F, 0.2387F, 0.59F, 1.5F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.1069F, -6.625F, 20.6043F, 0.2387F, 0.59F, 1.5F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.5875F, -6.1444F, 20.6043F, 0.59F, 0.2387F, 1.5F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(0.0225F, -6.1444F, 20.6043F, 0.59F, 0.2387F, 1.5F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r92 = hexadecagon11.addOrReplaceChild("hexadecagon_r92",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(0.01F, -0.1193F, -1.5F, 0.59F, 0.2387F, 1.5F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.6F, -0.1193F, -1.5F, 0.59F, 0.2387F, 1.5F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.1193F, -0.6F, -1.5F, 0.2387F, 0.59F, 1.5F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.1193F, 0.01F, -1.5F, 0.2387F, 0.59F, 1.5F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 22.1043F, 0.0F, 0.0F, -0.3927F));

		PartDefinition hexadecagon_r93 = hexadecagon11.addOrReplaceChild("hexadecagon_r93",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(0.01F, -0.1193F, -1.5F, 0.59F, 0.2387F, 1.5F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.6F, -0.1193F, -1.5F, 0.59F, 0.2387F, 1.5F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.1193F, -0.6F, -1.5F, 0.2387F, 0.59F, 1.5F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.1193F, 0.01F, -1.5F, 0.2387F, 0.59F, 1.5F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 22.1043F, 0.0F, 0.0F, 0.3927F));

		PartDefinition hexadecagon_r94 = hexadecagon11.addOrReplaceChild("hexadecagon_r94",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.1193F, -0.6F, -1.5F, 0.2387F, 0.59F, 1.5F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.1193F, 0.01F, -1.5F, 0.2387F, 0.59F, 1.5F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 22.1043F, 0.0F, 0.0F, -0.7854F));

		PartDefinition hexadecagon_r95 = hexadecagon11.addOrReplaceChild("hexadecagon_r95",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.1193F, -0.6F, -1.5F, 0.2387F, 0.59F, 1.5F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.1193F, 0.01F, -1.5F, 0.2387F, 0.59F, 1.5F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 22.1043F, 0.0F, 0.0F, 0.7854F));

		PartDefinition ruc = bone.addOrReplaceChild("ruc", CubeListBuilder.create(),
				PartPose.offset(-0.0037F, 5.844F, -27.2068F));

		PartDefinition hexadecagon3 = ruc.addOrReplaceChild("hexadecagon3", CubeListBuilder.create().texOffs(92, 20)
				.addBox(-0.2375F, -6.4739F, 47.4543F, 0.5F, 0.8478F, 0.65F, new CubeDeformation(0.0F)).texOffs(114, 60)
				.addBox(-0.4875F, -6.2239F, 47.2043F, 1.0F, 0.3978F, 0.4F, new CubeDeformation(0.0F)).texOffs(114, 60)
				.addBox(-0.4875F, -6.2239F, 45.6043F, 1.0F, 0.3978F, 0.4F, new CubeDeformation(0.0F)).texOffs(114, 60)
				.addBox(-0.4875F, -5.425F, 46.4053F, 1.0F, 0.4F, 0.3978F, new CubeDeformation(0.0F)).texOffs(114, 60)
				.addBox(-0.4875F, -7.025F, 46.4053F, 1.0F, 0.4F, 0.3978F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r96 = hexadecagon3.addOrReplaceChild("hexadecagon_r96",
				CubeListBuilder.create().texOffs(114, 60)
						.addBox(0.5F, -1.0F, -0.1989F, 1.0F, 0.4F, 0.3978F, new CubeDeformation(0.0F)).texOffs(114, 60)
						.addBox(0.5F, 0.6F, -0.1989F, 1.0F, 0.4F, 0.3978F, new CubeDeformation(0.0F)).texOffs(114, 60)
						.addBox(0.5F, -0.1989F, -1.0F, 1.0F, 0.3978F, 0.4F, new CubeDeformation(0.0F)).texOffs(114, 60)
						.addBox(0.5F, -0.1989F, 0.6F, 1.0F, 0.3978F, 0.4F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.9875F, -6.025F, 46.6043F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r97 = hexadecagon3.addOrReplaceChild("hexadecagon_r97",
				CubeListBuilder.create().texOffs(114, 60)
						.addBox(0.5F, -1.0F, -0.1989F, 1.0F, 0.4F, 0.3978F, new CubeDeformation(0.0F)).texOffs(114, 60)
						.addBox(0.5F, 0.6F, -0.1989F, 1.0F, 0.4F, 0.3978F, new CubeDeformation(0.0F)).texOffs(114, 60)
						.addBox(0.5F, -0.1989F, -1.0F, 1.0F, 0.3978F, 0.4F, new CubeDeformation(0.0F)).texOffs(114, 60)
						.addBox(0.5F, -0.1989F, 0.6F, 1.0F, 0.3978F, 0.4F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.9875F, -6.025F, 46.6043F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r98 = hexadecagon3.addOrReplaceChild("hexadecagon_r98",
				CubeListBuilder.create().texOffs(114, 60)
						.addBox(0.5F, -0.1989F, -1.0F, 1.0F, 0.3978F, 0.4F, new CubeDeformation(0.0F)).texOffs(114, 60)
						.addBox(0.5F, -0.1989F, 0.6F, 1.0F, 0.3978F, 0.4F, new CubeDeformation(0.0F)).texOffs(92, 29)
						.addBox(0.75F, 0.7511F, 0.775F, 0.5F, 0.5978F, 0.6F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.9875F, -6.025F, 46.6043F, 0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r99 = hexadecagon3.addOrReplaceChild("hexadecagon_r99",
				CubeListBuilder.create().texOffs(114, 60)
						.addBox(0.5F, -0.1989F, -1.0F, 1.0F, 0.3978F, 0.4F, new CubeDeformation(0.0F)).texOffs(114, 60)
						.addBox(0.5F, -0.1989F, 0.6F, 1.0F, 0.3978F, 0.4F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.9875F, -6.025F, 46.6043F, -0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon4 = ruc.addOrReplaceChild("hexadecagon4", CubeListBuilder.create().texOffs(42, 42)
				.addBox(-0.077F, -6.475F, 26.1043F, 0.179F, 0.9F, 19.575F, new CubeDeformation(0.0F)).texOffs(0, 20)
				.addBox(-0.4375F, -6.1145F, 26.1043F, 0.9F, 0.179F, 19.575F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r100 = hexadecagon4.addOrReplaceChild("hexadecagon_r100", CubeListBuilder.create()
				.texOffs(0, 40).addBox(-0.45F, -0.0895F, -13.075F, 0.9F, 0.179F, 19.575F, new CubeDeformation(0.0F))
				.texOffs(0, 60).addBox(-0.0895F, -0.45F, -13.075F, 0.179F, 0.9F, 19.575F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 39.1793F, 0.0F, 0.0F, -0.3927F));

		PartDefinition hexadecagon_r101 = hexadecagon4.addOrReplaceChild("hexadecagon_r101", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-0.45F, -0.0895F, -13.075F, 0.9F, 0.179F, 19.575F, new CubeDeformation(0.0F))
				.texOffs(42, 21).addBox(-0.0895F, -0.45F, -13.075F, 0.179F, 0.9F, 19.575F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 39.1793F, 0.0F, 0.0F, 0.3927F));

		PartDefinition hexadecagon_r102 = hexadecagon4.addOrReplaceChild("hexadecagon_r102",
				CubeListBuilder.create().texOffs(40, 63).addBox(-0.0895F, -0.45F, -13.075F, 0.179F, 0.9F, 19.575F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 39.1793F, 0.0F, 0.0F, -0.7854F));

		PartDefinition hexadecagon_r103 = hexadecagon4.addOrReplaceChild("hexadecagon_r103",
				CubeListBuilder.create().texOffs(42, 0).addBox(-0.0895F, -0.45F, -13.075F, 0.179F, 0.9F, 19.575F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 39.1793F, 0.0F, 0.0F, 0.7854F));

		PartDefinition hexadecagon5 = ruc.addOrReplaceChild("hexadecagon5", CubeListBuilder.create().texOffs(113, 58)
				.addBox(-0.077F, -6.475F, 22.8543F, 0.179F, 0.9F, 2.325F, new CubeDeformation(0.0F)).texOffs(113, 58)
				.addBox(-0.4375F, -6.1145F, 22.8543F, 0.9F, 0.179F, 2.325F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r104 = hexadecagon5.addOrReplaceChild("hexadecagon_r104", CubeListBuilder.create()
				.texOffs(113, 58).addBox(-0.45F, -0.0895F, -2.825F, 0.9F, 0.179F, 2.325F, new CubeDeformation(0.0F))
				.texOffs(113, 58).addBox(-0.0895F, -0.45F, -2.825F, 0.179F, 0.9F, 2.325F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 25.6793F, 0.0F, 0.0F, -0.3927F));

		PartDefinition hexadecagon_r105 = hexadecagon5.addOrReplaceChild("hexadecagon_r105", CubeListBuilder.create()
				.texOffs(113, 58).addBox(-0.45F, -0.0895F, -2.825F, 0.9F, 0.179F, 2.325F, new CubeDeformation(0.0F))
				.texOffs(113, 58).addBox(-0.0895F, -0.45F, -2.825F, 0.179F, 0.9F, 2.325F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 25.6793F, 0.0F, 0.0F, 0.3927F));

		PartDefinition hexadecagon_r106 = hexadecagon5.addOrReplaceChild("hexadecagon_r106",
				CubeListBuilder.create().texOffs(113, 58).addBox(-0.0895F, -0.45F, -2.825F, 0.179F, 0.9F, 2.325F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 25.6793F, 0.0F, 0.0F, -0.7854F));

		PartDefinition hexadecagon_r107 = hexadecagon5.addOrReplaceChild("hexadecagon_r107",
				CubeListBuilder.create().texOffs(113, 58).addBox(-0.0895F, -0.45F, -2.825F, 0.179F, 0.9F, 2.325F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 25.6793F, 0.0F, 0.0F, 0.7854F));

		PartDefinition hexadecagon6 = ruc.addOrReplaceChild("hexadecagon6", CubeListBuilder.create().texOffs(0, 0)
				.addBox(-0.1168F, -6.675F, 21.8543F, 0.2586F, 1.3F, 1.25F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.6375F, -6.1543F, 21.8543F, 1.3F, 0.2586F, 1.25F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r108 = hexadecagon6.addOrReplaceChild("hexadecagon_r108",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.65F, -0.1293F, 0.25F, 1.3F, 0.2586F, 1.25F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.1293F, -0.65F, 0.25F, 0.2586F, 1.3F, 1.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 21.6043F, 0.0F, 0.0F, -0.3927F));

		PartDefinition hexadecagon_r109 = hexadecagon6.addOrReplaceChild("hexadecagon_r109",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.65F, -0.1293F, 0.25F, 1.3F, 0.2586F, 1.25F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.1293F, -0.65F, 0.25F, 0.2586F, 1.3F, 1.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 21.6043F, 0.0F, 0.0F, 0.3927F));

		PartDefinition hexadecagon_r110 = hexadecagon6.addOrReplaceChild("hexadecagon_r110",
				CubeListBuilder.create().texOffs(0, 0).addBox(-0.1293F, -0.65F, 0.25F, 0.2586F, 1.3F, 1.25F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 21.6043F, 0.0F, 0.0F, -0.7854F));

		PartDefinition hexadecagon_r111 = hexadecagon6.addOrReplaceChild("hexadecagon_r111",
				CubeListBuilder.create().texOffs(0, 0).addBox(-0.1293F, -0.65F, 0.25F, 0.2586F, 1.3F, 1.25F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 21.6043F, 0.0F, 0.0F, 0.7854F));

		PartDefinition hexadecagon7 = ruc.addOrReplaceChild("hexadecagon7", CubeListBuilder.create().texOffs(0, 0)
				.addBox(-0.1168F, -6.675F, 25.1043F, 0.2586F, 1.3F, 1.25F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.6375F, -6.1543F, 25.1043F, 1.3F, 0.2586F, 1.25F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r112 = hexadecagon7.addOrReplaceChild("hexadecagon_r112",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.65F, -0.1293F, 0.25F, 1.3F, 0.2586F, 1.25F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.1293F, -0.65F, 0.25F, 0.2586F, 1.3F, 1.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 24.8543F, 0.0F, 0.0F, -0.3927F));

		PartDefinition hexadecagon_r113 = hexadecagon7.addOrReplaceChild("hexadecagon_r113",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-0.65F, -0.1293F, 0.25F, 1.3F, 0.2586F, 1.25F, new CubeDeformation(0.0F)).texOffs(0, 0)
						.addBox(-0.1293F, -0.65F, 0.25F, 0.2586F, 1.3F, 1.25F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 24.8543F, 0.0F, 0.0F, 0.3927F));

		PartDefinition hexadecagon_r114 = hexadecagon7.addOrReplaceChild("hexadecagon_r114",
				CubeListBuilder.create().texOffs(0, 0).addBox(-0.1293F, -0.65F, 0.25F, 0.2586F, 1.3F, 1.25F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 24.8543F, 0.0F, 0.0F, -0.7854F));

		PartDefinition hexadecagon_r115 = hexadecagon7.addOrReplaceChild("hexadecagon_r115",
				CubeListBuilder.create().texOffs(0, 0).addBox(-0.1293F, -0.65F, 0.25F, 0.2586F, 1.3F, 1.25F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0125F, -6.025F, 24.8543F, 0.0F, 0.0F, 0.7854F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		bone2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {
		this.bone2.yRot = netHeadYaw / (180F / (float) Math.PI);
		this.bone2.xRot = headPitch / (180F / (float) Math.PI);
	}
}