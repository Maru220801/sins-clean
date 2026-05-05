// Made with Blockbench 4.12.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class ModelIceSpearsUpShift2<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "icespearsupshift2"), "main");
	private final ModelPart bone13;
	private final ModelPart bone;
	private final ModelPart bone2;
	private final ModelPart bone3;
	private final ModelPart bone4;
	private final ModelPart bone5;
	private final ModelPart bone6;
	private final ModelPart bone7;
	private final ModelPart bone12;
	private final ModelPart bone8;
	private final ModelPart bone9;

	public ModelIceSpearsUpShift2(ModelPart root) {
		this.bone13 = root.getChild("bone13");
		this.bone = root.getChild("bone");
		this.bone2 = this.bone.getChild("bone2");
		this.bone3 = this.bone.getChild("bone3");
		this.bone4 = this.bone.getChild("bone4");
		this.bone5 = this.bone4.getChild("bone5");
		this.bone6 = this.bone4.getChild("bone6");
		this.bone7 = root.getChild("bone7");
		this.bone12 = this.bone7.getChild("bone12");
		this.bone8 = root.getChild("bone8");
		this.bone9 = this.bone8.getChild("bone9");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone13 = partdefinition.addOrReplaceChild("bone13", CubeListBuilder.create(),
				PartPose.offset(10.5803F, -75.4903F, -1.9316F));

		PartDefinition bone13_r1 = bone13.addOrReplaceChild("bone13_r1",
				CubeListBuilder.create().texOffs(106, 66).addBox(-11.1643F, 9.9218F, -5.2516F, 8.0F, 8.0F, 21.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 2.0277F, -0.0892F, 2.8663F));

		PartDefinition bone13_r2 = bone13.addOrReplaceChild("bone13_r2",
				CubeListBuilder.create().texOffs(112, 71).addBox(-17.1482F, 5.0632F, -17.2854F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 2.036F, 0.4577F, 3.0432F));

		PartDefinition bone13_r3 = bone13.addOrReplaceChild("bone13_r3",
				CubeListBuilder.create().texOffs(121, 79).addBox(-11.4197F, 14.6097F, -19.129F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 1.8033F, -0.0228F, 2.6817F));

		PartDefinition bone13_r4 = bone13.addOrReplaceChild("bone13_r4",
				CubeListBuilder.create().texOffs(28, 86).addBox(-7.8923F, 16.4931F, -28.129F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 1.8077F, -0.1926F, 2.6409F));

		PartDefinition bone13_r5 = bone13.addOrReplaceChild("bone13_r5",
				CubeListBuilder.create().texOffs(29, 29).addBox(-13.7914F, 13.4272F, -34.129F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 1.8076F, 0.1894F, 2.7325F));

		PartDefinition bone13_r6 = bone13.addOrReplaceChild("bone13_r6",
				CubeListBuilder.create().texOffs(106, 66).addBox(-13.1228F, 5.2941F, -3.6508F, 8.0F, 8.0F, 21.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, -0.3F, -1.0566F, -1.502F));

		PartDefinition bone13_r7 = bone13.addOrReplaceChild("bone13_r7",
				CubeListBuilder.create().texOffs(112, 71).addBox(-16.1772F, 0.1078F, -15.7634F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 0.7155F, -1.0165F, -2.6769F));

		PartDefinition bone13_r8 = bone13.addOrReplaceChild("bone13_r8",
				CubeListBuilder.create().texOffs(121, 79).addBox(-13.1368F, 9.6943F, -18.2898F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, -0.7507F, -1.2272F, -1.2656F));

		PartDefinition bone13_r9 = bone13.addOrReplaceChild("bone13_r9",
				CubeListBuilder.create().texOffs(28, 86).addBox(-10.4369F, 11.9505F, -27.2898F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, -1.0072F, -1.0916F, -0.9867F));

		PartDefinition bone13_r10 = bone13.addOrReplaceChild("bone13_r10",
				CubeListBuilder.create().texOffs(29, 29).addBox(-14.4039F, 8.2566F, -33.2898F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, -0.0832F, -1.321F, -1.9605F));

		PartDefinition bone13_r11 = bone13.addOrReplaceChild("bone13_r11",
				CubeListBuilder.create().texOffs(29, 29).addBox(-11.4127F, 8.1224F, -30.4187F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 1.602F, -0.571F, 2.7746F));

		PartDefinition bone13_r12 = bone13.addOrReplaceChild("bone13_r12",
				CubeListBuilder.create().texOffs(28, 86).addBox(-7.7248F, 10.6818F, -24.4187F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 1.6167F, -0.9635F, 2.7537F));

		PartDefinition bone13_r13 = bone13.addOrReplaceChild("bone13_r13",
				CubeListBuilder.create().texOffs(112, 71).addBox(-13.9566F, 1.2985F, -12.4681F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 1.6427F, -0.2282F, 2.9948F));

		PartDefinition bone13_r14 = bone13.addOrReplaceChild("bone13_r14",
				CubeListBuilder.create().texOffs(113, 73).addBox(-10.8595F, 5.264F, -0.1745F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 1.6426F, -0.7998F, 3.0446F));

		PartDefinition bone13_r15 = bone13.addOrReplaceChild("bone13_r15",
				CubeListBuilder.create().texOffs(113, 73).addBox(-2.4959F, 16.9478F, -1.4564F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 1.9949F, -0.1702F, 2.8705F));

		PartDefinition bone13_r16 = bone13.addOrReplaceChild("bone13_r16",
				CubeListBuilder.create().texOffs(112, 71).addBox(-13.2951F, 15.6463F, -13.8128F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 1.9863F, 0.3832F, 3.0229F));

		PartDefinition bone13_r17 = bone13.addOrReplaceChild("bone13_r17",
				CubeListBuilder.create().texOffs(28, 86).addBox(3.252F, 21.1942F, -24.5102F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 1.7938F, -0.2788F, 2.6441F));

		PartDefinition bone13_r18 = bone13.addOrReplaceChild("bone13_r18",
				CubeListBuilder.create().texOffs(121, 79).addBox(-1.261F, 21.1746F, -15.5102F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 1.7863F, -0.1084F, 2.6828F));

		PartDefinition bone13_r19 = bone13.addOrReplaceChild("bone13_r19",
				CubeListBuilder.create().texOffs(29, 29).addBox(-5.2944F, 22.0352F, -30.5102F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 1.7863F, 0.1048F, 2.7293F));

		PartDefinition bone13_r20 = bone13.addOrReplaceChild("bone13_r20",
				CubeListBuilder.create().texOffs(113, 73).addBox(-3.9241F, 22.9199F, -5.3026F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 2.1248F, 0.1541F, 2.8695F));

		PartDefinition bone13_r21 = bone13.addOrReplaceChild("bone13_r21",
				CubeListBuilder.create().texOffs(112, 71).addBox(-18.0269F, 19.9158F, -17.2597F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 2.2117F, 0.6739F, 3.1382F));

		PartDefinition bone13_r22 = bone13.addOrReplaceChild("bone13_r22",
				CubeListBuilder.create().texOffs(28, 86).addBox(2.4314F, 28.105F, -26.5266F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 1.8474F, 0.0662F, 2.6384F));

		PartDefinition bone13_r23 = bone13.addOrReplaceChild("bone13_r23",
				CubeListBuilder.create().texOffs(121, 79).addBox(-3.2692F, 27.8379F, -17.5266F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 1.8548F, 0.234F, 2.6871F));

		PartDefinition bone13_r24 = bone13.addOrReplaceChild("bone13_r24",
				CubeListBuilder.create().texOffs(29, 29).addBox(-8.6973F, 28.1059F, -32.5266F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 1.8772F, 0.4428F, 2.7543F));

		PartDefinition bone13_r25 = bone13.addOrReplaceChild("bone13_r25",
				CubeListBuilder.create().texOffs(113, 73).addBox(-20.5267F, -3.8117F, 1.5634F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 0.237F, -1.1818F, -1.9883F));

		PartDefinition bone13_r26 = bone13.addOrReplaceChild("bone13_r26",
				CubeListBuilder.create().texOffs(112, 71).addBox(-17.0695F, -11.5499F, -10.4512F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 1.0832F, -0.8662F, -2.9762F));

		PartDefinition bone13_r27 = bone13.addOrReplaceChild("bone13_r27",
				CubeListBuilder.create().texOffs(28, 86).addBox(-17.7555F, 3.2676F, -22.927F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, -0.6531F, -1.325F, -1.3204F));

		PartDefinition bone13_r28 = bone13.addOrReplaceChild("bone13_r28",
				CubeListBuilder.create().texOffs(121, 79).addBox(-18.8364F, -0.1276F, -13.927F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 0.1174F, -1.3749F, -2.1079F));

		PartDefinition bone13_r29 = bone13.addOrReplaceChild("bone13_r29",
				CubeListBuilder.create().texOffs(29, 29).addBox(-17.8426F, -2.566F, -28.927F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 0.8815F, -1.262F, -2.8935F));

		PartDefinition bone13_r30 = bone13.addOrReplaceChild("bone13_r30",
				CubeListBuilder.create().texOffs(113, 73).addBox(-34.2508F, 0.0933F, -6.7082F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, -0.7579F, -0.6713F, -1.1448F));

		PartDefinition bone13_r31 = bone13.addOrReplaceChild("bone13_r31",
				CubeListBuilder.create().texOffs(113, 73).addBox(-29.19F, -5.3864F, -1.4911F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, -0.4204F, -0.9955F, -1.399F));

		PartDefinition bone13_r32 = bone13.addOrReplaceChild("bone13_r32",
				CubeListBuilder.create().texOffs(112, 71).addBox(-31.4113F, -15.6305F, -17.4997F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, -0.2371F, -1.0358F, -1.8458F));

		PartDefinition bone13_r33 = bone13.addOrReplaceChild("bone13_r33",
				CubeListBuilder.create().texOffs(112, 71).addBox(-23.7715F, -17.5329F, -12.9311F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 0.5574F, -1.0493F, -2.541F));

		PartDefinition bone13_r34 = bone13.addOrReplaceChild("bone13_r34",
				CubeListBuilder.create().texOffs(121, 79).addBox(-27.9603F, -1.1534F, -15.5284F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, -0.8742F, -1.1529F, -1.1509F));

		PartDefinition bone13_r35 = bone13.addOrReplaceChild("bone13_r35",
				CubeListBuilder.create().texOffs(28, 86).addBox(-26.9189F, 3.8417F, -24.5284F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, -1.0605F, -1.0084F, -0.9404F));

		PartDefinition bone13_r36 = bone13.addOrReplaceChild("bone13_r36",
				CubeListBuilder.create().texOffs(29, 29).addBox(-26.5282F, -5.5423F, -30.5284F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, -0.387F, -1.2857F, -1.6674F));

		PartDefinition bone13_r37 = bone13.addOrReplaceChild("bone13_r37",
				CubeListBuilder.create().texOffs(29, 29).addBox(-34.2824F, -1.1045F, -33.3199F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, -1.0075F, -0.9784F, -1.096F));

		PartDefinition bone13_r38 = bone13.addOrReplaceChild("bone13_r38",
				CubeListBuilder.create().texOffs(28, 86).addBox(-32.3846F, 10.9091F, -27.3199F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, -1.1941F, -0.6259F, -0.8411F));

		PartDefinition bone13_r39 = bone13.addOrReplaceChild("bone13_r39",
				CubeListBuilder.create().texOffs(121, 79).addBox(-34.5702F, 4.8575F, -18.3199F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, -1.1351F, -0.7864F, -0.9316F));

		PartDefinition bone13_r40 = bone13.addOrReplaceChild("bone13_r40",
				CubeListBuilder.create().texOffs(121, 79).addBox(-10.2456F, 8.9158F, -15.4187F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0F, 69.0F, 0.0F, 1.608F, -0.7891F, 2.765F));

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create(),
				PartPose.offset(0.9124F, 10.0199F, -0.25F));

		PartDefinition bone2 = bone.addOrReplaceChild("bone2", CubeListBuilder.create(),
				PartPose.offset(-15.0F, 0.0F, 0.0F));

		PartDefinition bone3 = bone.addOrReplaceChild("bone3", CubeListBuilder.create(),
				PartPose.offset(-33.0F, 0.0F, 0.0F));

		PartDefinition bone4 = bone.addOrReplaceChild("bone4", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone4_r1 = bone4.addOrReplaceChild("bone4_r1",
				CubeListBuilder.create().texOffs(29, 29).addBox(-2.8317F, 0.7057F, -27.373F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(28.2804F, -2.0102F, -0.0028F, 1.602F, -0.571F, -2.8541F));

		PartDefinition bone4_r2 = bone4.addOrReplaceChild("bone4_r2",
				CubeListBuilder.create().texOffs(28, 86).addBox(-2.6352F, 0.5458F, -21.373F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(28.2804F, -2.0102F, -0.0028F, 1.6167F, -0.9635F, -2.875F));

		PartDefinition bone4_r3 = bone4.addOrReplaceChild("bone4_r3",
				CubeListBuilder.create().texOffs(112, 71).addBox(-4.2149F, -2.303F, -6.9866F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(28.2804F, -2.0102F, -0.0028F, 1.6427F, -0.2282F, -2.6339F));

		PartDefinition bone4_r4 = bone4.addOrReplaceChild("bone4_r4",
				CubeListBuilder.create().texOffs(113, 73).addBox(-5.0128F, -2.7311F, 6.1352F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(28.2804F, -2.0102F, -0.0028F, 1.6426F, -0.7998F, -2.5841F));

		PartDefinition bone4_r5 = bone4.addOrReplaceChild("bone4_r5",
				CubeListBuilder.create().texOffs(121, 79).addBox(-1.9111F, -2.0397F, -15.8125F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 3.0F, 30.0F, 1.9613F, 0.6599F, -2.8944F));

		PartDefinition bone4_r6 = bone4.addOrReplaceChild("bone4_r6",
				CubeListBuilder.create().texOffs(28, 86).addBox(-1.4193F, -1.5546F, -24.8125F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 3.0F, 30.0F, 1.92F, 0.4971F, -2.9697F));

		PartDefinition bone4_r7 = bone4.addOrReplaceChild("bone4_r7",
				CubeListBuilder.create().texOffs(29, 29).addBox(-0.9046F, -0.7696F, -30.8125F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 3.0F, 30.0F, 2.0487F, 0.8582F, -2.7681F));

		PartDefinition bone4_r8 = bone4.addOrReplaceChild("bone4_r8",
				CubeListBuilder.create().texOffs(113, 73).addBox(-5.4252F, -2.977F, 6.0815F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(16.8324F, -1.0102F, 19.7687F, 1.9949F, -0.1702F, -2.7582F));

		PartDefinition bone4_r9 = bone4.addOrReplaceChild("bone4_r9",
				CubeListBuilder.create().texOffs(112, 71).addBox(-4.4345F, -2.7319F, -7.0214F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(16.8324F, -1.0102F, 19.7687F, 1.9863F, 0.3832F, -2.6057F));

		PartDefinition bone4_r10 = bone4.addOrReplaceChild("bone4_r10",
				CubeListBuilder.create().texOffs(28, 86).addBox(-2.269F, 0.6541F, -21.3448F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(16.8324F, -1.0102F, 19.7687F, 1.7938F, -0.2788F, -2.9846F));

		PartDefinition bone4_r11 = bone4.addOrReplaceChild("bone4_r11",
				CubeListBuilder.create().texOffs(121, 79).addBox(-3.1314F, -0.0121F, -12.3448F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(16.8324F, -1.0102F, 19.7687F, 1.7863F, -0.1084F, -2.9459F));

		PartDefinition bone4_r12 = bone4.addOrReplaceChild("bone4_r12",
				CubeListBuilder.create().texOffs(29, 29).addBox(-2.5348F, 0.9459F, -27.3448F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(16.8324F, -1.0102F, 19.7687F, 1.7863F, 0.1048F, -2.8993F));

		PartDefinition bone4_r13 = bone4.addOrReplaceChild("bone4_r13",
				CubeListBuilder.create().texOffs(113, 73).addBox(-3.911F, -4.0397F, 2.4375F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(10.0F, 3.0F, 25.0F, 2.1248F, 0.1541F, -2.7592F));

		PartDefinition bone4_r14 = bone4.addOrReplaceChild("bone4_r14",
				CubeListBuilder.create().texOffs(112, 71).addBox(-2.911F, -2.8147F, -10.8125F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(10.0F, 3.0F, 25.0F, 2.2117F, 0.6739F, -2.4905F));

		PartDefinition bone4_r15 = bone4.addOrReplaceChild("bone4_r15",
				CubeListBuilder.create().texOffs(28, 86).addBox(-1.4193F, -1.5546F, -24.8125F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(10.0F, 3.0F, 27.0F, 1.8474F, 0.0662F, -2.9903F));

		PartDefinition bone4_r16 = bone4.addOrReplaceChild("bone4_r16",
				CubeListBuilder.create().texOffs(121, 79).addBox(-1.911F, -2.0397F, -15.8125F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(10.0F, 3.0F, 27.0F, 1.8548F, 0.234F, -2.9416F));

		PartDefinition bone4_r17 = bone4.addOrReplaceChild("bone4_r17",
				CubeListBuilder.create().texOffs(29, 29).addBox(-0.9045F, -0.7696F, -30.8125F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(10.0F, 3.0F, 27.0F, 1.8772F, 0.4428F, -2.8744F));

		PartDefinition bone4_r18 = bone4.addOrReplaceChild("bone4_r18",
				CubeListBuilder.create().texOffs(113, 73).addBox(-3.9111F, -4.0397F, 2.4375F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 3.0F, 28.0F, 2.3113F, 0.5545F, -2.693F));

		PartDefinition bone4_r19 = bone4.addOrReplaceChild("bone4_r19",
				CubeListBuilder.create().texOffs(113, 73).addBox(3.0286F, 12.51F, 1.5793F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, 0.237F, -1.1818F, -1.3338F));

		PartDefinition bone4_r20 = bone4.addOrReplaceChild("bone4_r20",
				CubeListBuilder.create().texOffs(112, 71).addBox(-6.0137F, 14.8718F, -11.4025F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, 1.0832F, -0.8662F, -2.3217F));

		PartDefinition bone4_r21 = bone4.addOrReplaceChild("bone4_r21",
				CubeListBuilder.create().texOffs(28, 86).addBox(8.2175F, 15.3525F, -23.7051F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, -0.6531F, -1.325F, -0.6659F));

		PartDefinition bone4_r22 = bone4.addOrReplaceChild("bone4_r22",
				CubeListBuilder.create().texOffs(121, 79).addBox(4.6434F, 16.2839F, -14.7051F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, 0.1174F, -1.3749F, -1.4534F));

		PartDefinition bone4_r23 = bone4.addOrReplaceChild("bone4_r23",
				CubeListBuilder.create().texOffs(29, 29).addBox(1.5286F, 18.5384F, -29.7051F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, 0.8815F, -1.262F, -2.239F));

		PartDefinition bone4_r24 = bone4.addOrReplaceChild("bone4_r24",
				CubeListBuilder.create().texOffs(113, 73).addBox(-7.7109F, -1.086F, 4.0384F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, -0.7579F, -0.6713F, -0.4903F));

		PartDefinition bone4_r25 = bone4.addOrReplaceChild("bone4_r25",
				CubeListBuilder.create().texOffs(113, 73).addBox(-2.4516F, 3.3098F, 4.0477F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, -0.4204F, -0.9955F, -0.7445F));

		PartDefinition bone4_r26 = bone4.addOrReplaceChild("bone4_r26",
				CubeListBuilder.create().texOffs(112, 71).addBox(-7.5451F, -2.3652F, -8.8001F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, -0.2371F, -1.0358F, -1.1913F));

		PartDefinition bone4_r27 = bone4.addOrReplaceChild("bone4_r27",
				CubeListBuilder.create().texOffs(112, 71).addBox(-5.4783F, 4.168F, -8.9715F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, 0.5574F, -1.0493F, -1.8865F));

		PartDefinition bone4_r28 = bone4.addOrReplaceChild("bone4_r28",
				CubeListBuilder.create().texOffs(121, 79).addBox(-0.4645F, 6.6401F, -13.411F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, -0.8742F, -1.1529F, -0.4964F));

		PartDefinition bone4_r29 = bone4.addOrReplaceChild("bone4_r29",
				CubeListBuilder.create().texOffs(28, 86).addBox(1.5126F, 6.7422F, -22.411F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, -1.0605F, -1.0084F, -0.2859F));

		PartDefinition bone4_r30 = bone4.addOrReplaceChild("bone4_r30",
				CubeListBuilder.create().texOffs(29, 29).addBox(-1.3709F, 8.0176F, -28.411F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, -0.387F, -1.2857F, -1.0129F));

		PartDefinition bone4_r31 = bone4.addOrReplaceChild("bone4_r31",
				CubeListBuilder.create().texOffs(29, 29).addBox(-6.2122F, 2.0273F, -28.4722F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, -1.0075F, -0.9784F, -0.4415F));

		PartDefinition bone4_r32 = bone4.addOrReplaceChild("bone4_r32",
				CubeListBuilder.create().texOffs(28, 86).addBox(-5.2526F, 3.0605F, -22.4722F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, -1.1941F, -0.6259F, -0.1866F));

		PartDefinition bone4_r33 = bone4.addOrReplaceChild("bone4_r33",
				CubeListBuilder.create().texOffs(121, 79).addBox(-6.4876F, 1.8396F, -13.4722F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, -1.1351F, -0.7864F, -0.2771F));

		PartDefinition bone4_r34 = bone4.addOrReplaceChild("bone4_r34",
				CubeListBuilder.create().texOffs(113, 73).addBox(-15.4757F, -5.8264F, 3.0863F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, -0.9662F, -0.2753F, -0.3932F));

		PartDefinition bone4_r35 = bone4.addOrReplaceChild("bone4_r35",
				CubeListBuilder.create().texOffs(112, 71).addBox(-11.6146F, -10.5352F, -9.3998F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, -0.8189F, -0.7752F, -0.7248F));

		PartDefinition bone4_r36 = bone4.addOrReplaceChild("bone4_r36",
				CubeListBuilder.create().texOffs(28, 86).addBox(-13.013F, 0.2018F, -22.9151F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, -1.2741F, -0.1956F, -0.1539F));

		PartDefinition bone4_r37 = bone4.addOrReplaceChild("bone4_r37",
				CubeListBuilder.create().texOffs(121, 79).addBox(-13.6336F, -2.3233F, -13.9151F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, -1.2591F, -0.3622F, -0.2082F));

		PartDefinition bone4_r38 = bone4.addOrReplaceChild("bone4_r38",
				CubeListBuilder.create().texOffs(29, 29).addBox(-23.1667F, 35.6474F, 9.588F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.5368F, -47.508F, 0.9626F, -1.2235F, -0.5687F, -0.2871F));

		PartDefinition bone4_r39 = bone4.addOrReplaceChild("bone4_r39",
				CubeListBuilder.create().texOffs(113, 73).addBox(-22.6319F, -7.9261F, 0.9916F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, -1.0978F, 0.0486F, -0.3781F));

		PartDefinition bone4_r40 = bone4.addOrReplaceChild("bone4_r40",
				CubeListBuilder.create().texOffs(112, 71).addBox(-16.6858F, -16.1511F, -11.0587F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, -1.0795F, -0.4947F, -0.5681F));

		PartDefinition bone4_r41 = bone4.addOrReplaceChild("bone4_r41",
				CubeListBuilder.create().texOffs(121, 79).addBox(-21.1056F, -4.0465F, -15.0132F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, -1.3299F, -0.02F, -0.1946F));

		PartDefinition bone4_r42 = bone4.addOrReplaceChild("bone4_r42",
				CubeListBuilder.create().texOffs(28, 86).addBox(-20.6707F, -0.1978F, -24.0132F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0122F, -1.0102F, -24.9361F, -1.3271F, 0.1494F, -0.1526F));

		PartDefinition bone4_r43 = bone4.addOrReplaceChild("bone4_r43",
				CubeListBuilder.create().texOffs(29, 29).addBox(-19.7155F, 30.9021F, 11.3621F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.5368F, -47.508F, 0.9626F, -1.3232F, -0.2318F, -0.2476F));

		PartDefinition bone4_r44 = bone4.addOrReplaceChild("bone4_r44",
				CubeListBuilder.create().texOffs(113, 73).addBox(-4.9547F, -2.1843F, 5.8681F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.5364F, -1.0102F, 20.0639F, 3.0746F, 1.1331F, -2.0866F));

		PartDefinition bone4_r45 = bone4.addOrReplaceChild("bone4_r45",
				CubeListBuilder.create().texOffs(112, 71).addBox(-4.482F, -1.8107F, -7.2314F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.5364F, -1.0102F, 20.0639F, -2.223F, 0.9493F, -0.9499F));

		PartDefinition bone4_r46 = bone4.addOrReplaceChild("bone4_r46",
				CubeListBuilder.create().texOffs(28, 86).addBox(-1.6931F, 1.3964F, -21.4567F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.5364F, -1.0102F, 20.0639F, 2.2562F, 1.213F, -2.6979F));

		PartDefinition bone4_r47 = bone4.addOrReplaceChild("bone4_r47",
				CubeListBuilder.create().texOffs(121, 79).addBox(-2.6931F, 0.8188F, -12.4567F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.5364F, -1.0102F, 20.0639F, 2.7015F, 1.3232F, -2.2328F));

		PartDefinition bone4_r48 = bone4.addOrReplaceChild("bone4_r48",
				CubeListBuilder.create().texOffs(29, 29).addBox(-2.2867F, 1.852F, -27.4567F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.5364F, -1.0102F, 20.0639F, -2.6885F, 1.3216F, -1.3152F));

		PartDefinition bone4_r49 = bone4.addOrReplaceChild("bone4_r49",
				CubeListBuilder.create().texOffs(113, 73).addBox(-12.143F, -7.8021F, 5.646F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.5364F, -1.0102F, 22.0639F, 2.5795F, 0.894F, -2.5121F));

		PartDefinition bone4_r50 = bone4.addOrReplaceChild("bone4_r50",
				CubeListBuilder.create().texOffs(112, 71).addBox(-7.534F, -10.4109F, -7.1873F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.5364F, -1.0102F, 22.0639F, -2.8483F, 1.0755F, -1.4861F));

		PartDefinition bone4_r51 = bone4.addOrReplaceChild("bone4_r51",
				CubeListBuilder.create().texOffs(28, 86).addBox(-9.7738F, -2.8427F, -21.5731F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.5364F, -1.0102F, 22.0639F, 2.0231F, 0.8819F, -2.9028F));

		PartDefinition bone4_r52 = bone4.addOrReplaceChild("bone4_r52",
				CubeListBuilder.create().texOffs(121, 79).addBox(-9.9149F, -4.759F, -12.5731F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.5364F, -1.0102F, 22.0639F, 2.1455F, 1.0343F, -2.7538F));

		PartDefinition bone4_r53 = bone4.addOrReplaceChild("bone4_r53",
				CubeListBuilder.create().texOffs(29, 29).addBox(-8.1301F, -5.1567F, -27.5731F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.5364F, -1.0102F, 22.0639F, 2.4442F, 1.1999F, -2.4232F));

		PartDefinition bone4_r54 = bone4.addOrReplaceChild("bone4_r54",
				CubeListBuilder.create().texOffs(112, 71).addBox(-2.9111F, -2.8147F, -10.8125F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 3.0F, 28.0F, 2.6865F, 0.976F, -2.1348F));

		PartDefinition bone4_r55 = bone4.addOrReplaceChild("bone4_r55",
				CubeListBuilder.create().texOffs(121, 79).addBox(-3.4733F, -0.1824F, -12.373F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(28.2804F, -2.0102F, -0.0028F, 1.608F, -0.7891F, -2.8637F));

		PartDefinition bone5 = bone4.addOrReplaceChild("bone5", CubeListBuilder.create(),
				PartPose.offset(-15.0F, 0.0F, 0.0F));

		PartDefinition bone5_r1 = bone5.addOrReplaceChild("bone5_r1",
				CubeListBuilder.create().texOffs(29, 29).addBox(-0.9046F, -0.7696F, -30.8125F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.0F, 0.0F, 0.0F, -1.5708F, 0.6545F, -0.3054F));

		PartDefinition bone5_r2 = bone5.addOrReplaceChild("bone5_r2",
				CubeListBuilder.create().texOffs(28, 86).addBox(-1.4193F, -1.5546F, -24.8125F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.0F, 0.0F, 0.0F, -1.5708F, 1.0472F, -0.3054F));

		PartDefinition bone5_r3 = bone5.addOrReplaceChild("bone5_r3",
				CubeListBuilder.create().texOffs(112, 71).addBox(-2.911F, -2.8148F, -10.8125F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-13.0F, 0.0F, 0.0F, -1.5433F, 0.3042F, -0.5194F));

		PartDefinition bone5_r4 = bone5.addOrReplaceChild("bone5_r4",
				CubeListBuilder.create().texOffs(106, 66).addBox(-3.911F, -4.0398F, 2.4375F, 8.0F, 8.0F, 21.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-13.0F, 0.0F, 0.0F, -1.5708F, 0.8727F, -0.6109F));

		PartDefinition bone5_r5 = bone5.addOrReplaceChild("bone5_r5",
				CubeListBuilder.create().texOffs(121, 79).addBox(-3.8115F, 0.2208F, -14.042F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.7158F, -2.5767F, 12.9972F, 2.3909F, 1.2272F, -2.5304F));

		PartDefinition bone5_r6 = bone5.addOrReplaceChild("bone5_r6",
				CubeListBuilder.create().texOffs(28, 86).addBox(-2.8984F, 1.0016F, -23.042F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.7158F, -2.5767F, 12.9972F, 2.1344F, 1.0916F, -2.8094F));

		PartDefinition bone5_r7 = bone5.addOrReplaceChild("bone5_r7",
				CubeListBuilder.create().texOffs(29, 29).addBox(-3.2492F, 1.026F, -29.042F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.7158F, -2.5767F, 12.9972F, 3.0584F, 1.321F, -1.8356F));

		PartDefinition bone5_r8 = bone5.addOrReplaceChild("bone5_r8",
				CubeListBuilder.create().texOffs(106, 66).addBox(-5.0128F, -2.7311F, 4.3852F, 8.0F, 8.0F, 21.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.7158F, -2.5767F, 12.9972F, 2.8416F, 1.0566F, -2.2941F));

		PartDefinition bone5_r9 = bone5.addOrReplaceChild("bone5_r9",
				CubeListBuilder.create().texOffs(112, 71).addBox(-4.3674F, -2.303F, -8.73F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.7158F, -2.5767F, 12.9972F, -2.4261F, 1.0165F, -1.1192F));

		PartDefinition bone5_r10 = bone5.addOrReplaceChild("bone5_r10",
				CubeListBuilder.create().texOffs(121, 79).addBox(-3.8115F, 0.2208F, -14.042F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.7158F, -2.5767F, -14.0028F, -1.3383F, 0.0228F, -0.1946F));

		PartDefinition bone5_r11 = bone5.addOrReplaceChild("bone5_r11",
				CubeListBuilder.create().texOffs(28, 86).addBox(-2.8984F, 1.0016F, -23.042F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.7158F, -2.5767F, -14.0028F, -1.3339F, 0.1926F, -0.1538F));

		PartDefinition bone5_r12 = bone5.addOrReplaceChild("bone5_r12",
				CubeListBuilder.create().texOffs(29, 29).addBox(-24.5787F, 21.6203F, 8.7816F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.5368F, -47.508F, 0.9626F, -1.334F, -0.1894F, -0.2454F));

		PartDefinition bone5_r13 = bone5.addOrReplaceChild("bone5_r13",
				CubeListBuilder.create().texOffs(106, 66).addBox(-4.0286F, 9.4559F, -1.7088F, 8.0F, 8.0F, 21.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(39.535F, -2.5767F, -0.3439F, 2.0277F, -0.0892F, -2.7624F));

		PartDefinition bone5_r14 = bone5.addOrReplaceChild("bone5_r14",
				CubeListBuilder.create().texOffs(112, 71).addBox(-10.5948F, 8.5042F, -14.3024F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(39.535F, -2.5767F, -0.3439F, 2.036F, 0.4577F, -2.5855F));

		PartDefinition bone5_r15 = bone5.addOrReplaceChild("bone5_r15",
				CubeListBuilder.create().texOffs(121, 79).addBox(-3.7463F, 13.503F, -17.2368F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(39.535F, -2.5767F, -0.3439F, 1.8033F, -0.0228F, -2.947F));

		PartDefinition bone5_r16 = bone5.addOrReplaceChild("bone5_r16",
				CubeListBuilder.create().texOffs(28, 86).addBox(-0.5277F, 14.0707F, -26.2368F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(39.535F, -2.5767F, -0.3439F, 1.8077F, -0.1926F, -2.9878F));

		PartDefinition bone5_r17 = bone5.addOrReplaceChild("bone5_r17",
				CubeListBuilder.create().texOffs(29, 29).addBox(-6.0604F, 14.0075F, -32.2368F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(39.535F, -2.5767F, -0.3439F, 1.8076F, 0.1894F, -2.8962F));

		PartDefinition bone5_r18 = bone5.addOrReplaceChild("bone5_r18",
				CubeListBuilder.create().texOffs(106, 66).addBox(-16.8728F, -1.4562F, -1.6366F, 8.0F, 8.0F, 21.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(39.535F, -2.5767F, -0.3439F, -0.3F, -1.0566F, -0.8475F));

		PartDefinition bone5_r19 = bone5.addOrReplaceChild("bone5_r19",
				CubeListBuilder.create().texOffs(112, 71).addBox(-15.5392F, -7.6001F, -13.7974F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(39.535F, -2.5767F, -0.3439F, 0.7155F, -1.0165F, -2.0224F));

		PartDefinition bone5_r20 = bone5.addOrReplaceChild("bone5_r20",
				CubeListBuilder.create().texOffs(121, 79).addBox(-16.5796F, 2.5779F, -17.199F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(39.535F, -2.5767F, -0.3439F, -0.7507F, -1.2272F, -0.6111F));

		PartDefinition bone5_r21 = bone5.addOrReplaceChild("bone5_r21",
				CubeListBuilder.create().texOffs(28, 86).addBox(-15.0631F, 5.5401F, -26.199F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(39.535F, -2.5767F, -0.3439F, -1.0072F, -1.0916F, -0.3322F));

		PartDefinition bone5_r22 = bone5.addOrReplaceChild("bone5_r22",
				CubeListBuilder.create().texOffs(29, 29).addBox(-16.2248F, 0.5638F, -32.199F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(39.535F, -2.5767F, -0.3439F, -0.0832F, -1.321F, -1.306F));

		PartDefinition bone5_r23 = bone5.addOrReplaceChild("bone5_r23",
				CubeListBuilder.create().texOffs(106, 66).addBox(-5.0128F, -2.7311F, 4.3852F, 8.0F, 8.0F, 21.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.7158F, -2.5767F, -14.0028F, -1.1139F, 0.0892F, -0.3792F));

		PartDefinition bone5_r24 = bone5.addOrReplaceChild("bone5_r24",
				CubeListBuilder.create().texOffs(112, 71).addBox(-4.3674F, -2.303F, -8.73F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.7158F, -2.5767F, -14.0028F, -1.1056F, -0.4577F, -0.5561F));

		PartDefinition bone5_r25 = bone5.addOrReplaceChild("bone5_r25",
				CubeListBuilder.create().texOffs(121, 79).addBox(-1.911F, -2.0398F, -15.8125F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.0F, 0.0F, 0.0F, -1.5708F, 0.8727F, -0.3054F));

		PartDefinition bone6 = bone4.addOrReplaceChild("bone6", CubeListBuilder.create(),
				PartPose.offset(-33.0F, 0.0F, 0.0F));

		PartDefinition bone7 = partdefinition.addOrReplaceChild("bone7", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-8.883F, -76.9189F, 5.1978F, 0.0934F, -0.0254F, 0.1944F));

		PartDefinition bone7_r1 = bone7.addOrReplaceChild("bone7_r1",
				CubeListBuilder.create().texOffs(29, 29).addBox(-46.7029F, -31.1478F, 28.0948F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, 2.4442F, 1.1999F, -2.0305F));

		PartDefinition bone7_r2 = bone7.addOrReplaceChild("bone7_r2",
				CubeListBuilder.create().texOffs(121, 79).addBox(-53.1989F, -21.7854F, 43.0947F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, 2.1455F, 1.0343F, -2.3611F));

		PartDefinition bone7_r3 = bone7.addOrReplaceChild("bone7_r3",
				CubeListBuilder.create().texOffs(28, 86).addBox(-55.3567F, -12.0942F, 34.0947F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, 2.0231F, 0.8819F, -2.5101F));

		PartDefinition bone7_r4 = bone7.addOrReplaceChild("bone7_r4",
				CubeListBuilder.create().texOffs(112, 71).addBox(-45.8013F, -43.1992F, 44.9936F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -2.8483F, 1.0755F, -1.0934F));

		PartDefinition bone7_r5 = bone7.addOrReplaceChild("bone7_r5",
				CubeListBuilder.create().texOffs(113, 73).addBox(-65.7473F, -12.5291F, 54.2931F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, 2.5795F, 0.894F, -2.1194F));

		PartDefinition bone7_r6 = bone7.addOrReplaceChild("bone7_r6",
				CubeListBuilder.create().texOffs(29, 29).addBox(-25.5841F, -27.8062F, 32.7361F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -2.6885F, 1.3216F, -0.9225F));

		PartDefinition bone7_r7 = bone7.addOrReplaceChild("bone7_r7",
				CubeListBuilder.create().texOffs(28, 86).addBox(-34.5667F, -17.0887F, 38.7361F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, 2.2562F, 1.213F, -2.3052F));

		PartDefinition bone7_r8 = bone7.addOrReplaceChild("bone7_r8",
				CubeListBuilder.create().texOffs(112, 71).addBox(-28.3719F, -32.2115F, 52.3555F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -2.223F, 0.9493F, -0.5572F));

		PartDefinition bone7_r9 = bone7.addOrReplaceChild("bone7_r9",
				CubeListBuilder.create().texOffs(113, 73).addBox(-45.741F, -12.2466F, 63.1461F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, 3.0746F, 1.1331F, -1.6939F));

		PartDefinition bone7_r10 = bone7.addOrReplaceChild("bone7_r10",
				CubeListBuilder.create().texOffs(29, 29).addBox(13.6328F, 50.1853F, 27.5761F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -1.3232F, -0.2318F, 0.1451F));

		PartDefinition bone7_r11 = bone7.addOrReplaceChild("bone7_r11",
				CubeListBuilder.create().texOffs(28, 86).addBox(31.511F, 39.9584F, 33.5761F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -1.3271F, 0.1494F, 0.2401F));

		PartDefinition bone7_r12 = bone7.addOrReplaceChild("bone7_r12",
				CubeListBuilder.create().texOffs(121, 79).addBox(23.3104F, 44.5608F, 42.5761F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -1.3299F, -0.02F, 0.1981F));

		PartDefinition bone7_r13 = bone7.addOrReplaceChild("bone7_r13",
				CubeListBuilder.create().texOffs(112, 71).addBox(-16.8975F, 53.7952F, 41.4717F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -1.0795F, -0.4947F, -0.1754F));

		PartDefinition bone7_r14 = bone7.addOrReplaceChild("bone7_r14",
				CubeListBuilder.create().texOffs(113, 73).addBox(10.9111F, 53.6393F, 53.3038F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -1.0978F, 0.0486F, 0.0146F));

		PartDefinition bone7_r15 = bone7.addOrReplaceChild("bone7_r15",
				CubeListBuilder.create().texOffs(29, 29).addBox(2.7368F, 66.0904F, 21.7977F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -1.2235F, -0.5687F, 0.1056F));

		PartDefinition bone7_r16 = bone7.addOrReplaceChild("bone7_r16",
				CubeListBuilder.create().texOffs(121, 79).addBox(16.1151F, 62.4472F, 36.7977F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -1.2591F, -0.3622F, 0.1845F));

		PartDefinition bone7_r17 = bone7.addOrReplaceChild("bone7_r17",
				CubeListBuilder.create().texOffs(28, 86).addBox(27.531F, 58.8225F, 27.7977F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -1.2741F, -0.1956F, 0.2388F));

		PartDefinition bone7_r18 = bone7.addOrReplaceChild("bone7_r18",
				CubeListBuilder.create().texOffs(113, 73).addBox(5.3779F, 69.5448F, 42.2818F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -0.9662F, -0.2753F, -0.0005F));

		PartDefinition bone7_r19 = bone7.addOrReplaceChild("bone7_r19",
				CubeListBuilder.create().texOffs(29, 29).addBox(-67.3911F, -21.9689F, 21.1579F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, 2.0487F, 0.8582F, -2.3754F));

		PartDefinition bone7_r20 = bone7.addOrReplaceChild("bone7_r20",
				CubeListBuilder.create().texOffs(28, 86).addBox(-70.9575F, 4.303F, 27.1579F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, 1.92F, 0.4971F, -2.577F));

		PartDefinition bone7_r21 = bone7.addOrReplaceChild("bone7_r21",
				CubeListBuilder.create().texOffs(121, 79).addBox(-71.4099F, -8.3463F, 36.1579F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, 1.9613F, 0.6599F, -2.5017F));

		PartDefinition bone7_r22 = bone7.addOrReplaceChild("bone7_r22",
				CubeListBuilder.create().texOffs(29, 29).addBox(10.424F, 0.1549F, 33.2308F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -1.5708F, 0.6545F, 0.0873F));

		PartDefinition bone7_r23 = bone7.addOrReplaceChild("bone7_r23",
				CubeListBuilder.create().texOffs(28, 86).addBox(9.4007F, -5.0357F, 39.2308F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -1.5708F, 1.0472F, 0.0873F));

		PartDefinition bone7_r24 = bone7.addOrReplaceChild("bone7_r24",
				CubeListBuilder.create().texOffs(112, 71).addBox(-4.0879F, 7.3443F, 54.2975F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -1.5433F, 0.3042F, -0.1267F));

		PartDefinition bone7_r25 = bone7.addOrReplaceChild("bone7_r25",
				CubeListBuilder.create().texOffs(121, 79).addBox(-28.6709F, -16.4579F, 43.6335F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, 2.3909F, 1.2272F, -2.1377F));

		PartDefinition bone7_r26 = bone7.addOrReplaceChild("bone7_r26",
				CubeListBuilder.create().texOffs(28, 86).addBox(-30.2763F, -11.1069F, 34.6335F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, 2.1344F, 1.0916F, -2.4167F));

		PartDefinition bone7_r27 = bone7.addOrReplaceChild("bone7_r27",
				CubeListBuilder.create().texOffs(29, 29).addBox(-23.9094F, -20.6378F, 28.6335F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, 3.0584F, 1.321F, -1.4429F));

		PartDefinition bone7_r28 = bone7.addOrReplaceChild("bone7_r28",
				CubeListBuilder.create().texOffs(106, 66).addBox(-40.925F, -6.2375F, 58.4282F, 8.0F, 8.0F, 21.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, 2.8416F, 1.0566F, -1.9014F));

		PartDefinition bone7_r29 = bone7.addOrReplaceChild("bone7_r29",
				CubeListBuilder.create().texOffs(112, 71).addBox(-27.9532F, -24.5559F, 47.5829F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -2.4261F, 1.0165F, -0.7265F));

		PartDefinition bone7_r30 = bone7.addOrReplaceChild("bone7_r30",
				CubeListBuilder.create().texOffs(121, 79).addBox(16.8365F, 34.8783F, 40.4571F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -1.3383F, 0.0228F, 0.1981F));

		PartDefinition bone7_r31 = bone7.addOrReplaceChild("bone7_r31",
				CubeListBuilder.create().texOffs(28, 86).addBox(23.4542F, 31.5471F, 31.4571F, 2.75F, 3.0F, 20.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -1.3339F, 0.1926F, 0.2389F));

		PartDefinition bone7_r32 = bone7.addOrReplaceChild("bone7_r32",
				CubeListBuilder.create().texOffs(29, 29).addBox(9.4081F, 39.3311F, 25.4571F, 1.75F, 1.75F, 28.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -1.334F, -0.1894F, 0.1473F));

		PartDefinition bone7_r33 = bone7.addOrReplaceChild("bone7_r33",
				CubeListBuilder.create().texOffs(106, 66).addBox(5.4961F, 44.0097F, 52.3694F, 8.0F, 8.0F, 21.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -1.1139F, 0.0892F, 0.0135F));

		PartDefinition bone7_r34 = bone7.addOrReplaceChild("bone7_r34",
				CubeListBuilder.create().texOffs(112, 71).addBox(-16.3742F, 42.7642F, 40.4881F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -1.1056F, -0.4577F, -0.1634F));

		PartDefinition bone7_r35 = bone7.addOrReplaceChild("bone7_r35",
				CubeListBuilder.create().texOffs(121, 79).addBox(9.3491F, -3.5891F, 48.2308F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -1.5708F, 0.8727F, 0.0873F));

		PartDefinition bone7_r36 = bone7.addOrReplaceChild("bone7_r36",
				CubeListBuilder.create().texOffs(106, 66).addBox(-4.2274F, 8.2072F, 67.1972F, 8.0F, 8.0F, 21.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -1.5708F, 0.8727F, -0.2182F));

		PartDefinition bone7_r37 = bone7.addOrReplaceChild("bone7_r37",
				CubeListBuilder.create().texOffs(113, 73).addBox(-81.2169F, -1.0423F, 41.169F, 8.0F, 8.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, 2.3113F, 0.5545F, -2.3003F));

		PartDefinition bone7_r38 = bone7.addOrReplaceChild("bone7_r38",
				CubeListBuilder.create().texOffs(112, 71).addBox(-31.0205F, 64.2368F, 31.6433F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, -0.8189F, -0.7752F, -0.3321F));

		PartDefinition bone7_r39 = bone7.addOrReplaceChild("bone7_r39",
				CubeListBuilder.create().texOffs(121, 79).addBox(-31.8574F, -23.0939F, 47.7361F, 4.0F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, 2.7015F, 1.3232F, -1.8401F));

		PartDefinition bone7_r40 = bone7.addOrReplaceChild("bone7_r40",
				CubeListBuilder.create().texOffs(112, 71).addBox(-66.0908F, -41.8231F, 33.5945F, 5.9F, 5.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7414F, -0.5714F, -4.4852F, 2.6865F, 0.976F, -1.7421F));

		PartDefinition bone12 = bone7.addOrReplaceChild("bone12", CubeListBuilder.create(),
				PartPose.offset(-83.2046F, -98.0612F, -5.4478F));

		PartDefinition bone8 = partdefinition.addOrReplaceChild("bone8", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-78.883F, -76.9189F, 5.1978F, 0.0934F, -0.0254F, 0.1944F));

		PartDefinition bone8_r1 = bone8.addOrReplaceChild("bone8_r1",
				CubeListBuilder.create().texOffs(113, 71).addBox(-18.9224F, -7.1523F, -18.1154F, 4.9F, 4.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(102.9727F, 75.3003F, -20.9225F, -2.0416F, 0.7657F, -2.0774F));

		PartDefinition bone8_r2 = bone8.addOrReplaceChild("bone8_r2",
				CubeListBuilder.create().texOffs(114, 73).addBox(-18.9975F, 1.0654F, -6.3202F, 7.0F, 7.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(96.9727F, 75.3003F, -20.9225F, -2.6923F, 1.1277F, -2.883F));

		PartDefinition bone8_r3 = bone8.addOrReplaceChild("bone8_r3",
				CubeListBuilder.create().texOffs(113, 71).addBox(-16.9994F, 11.5098F, -20.7877F, 4.9F, 4.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(104.9727F, 77.3003F, -12.9225F, -1.8233F, -0.7227F, -1.3227F));

		PartDefinition bone8_r4 = bone8.addOrReplaceChild("bone8_r4",
				CubeListBuilder.create().texOffs(114, 73).addBox(-7.1581F, 15.6505F, -8.8148F, 7.0F, 7.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(98.9727F, 77.3003F, -10.9225F, -1.7023F, -0.1803F, -1.5331F));

		PartDefinition bone8_r5 = bone8.addOrReplaceChild("bone8_r5",
				CubeListBuilder.create().texOffs(114, 73).addBox(-8.8869F, 19.0671F, -11.4256F, 7.0F, 7.0F, 14.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(98.9727F, 77.3003F, -10.9225F, -1.6318F, -0.4508F, -1.3443F));

		PartDefinition bone8_r6 = bone8.addOrReplaceChild("bone8_r6",
				CubeListBuilder.create().texOffs(113, 71).addBox(-12.997F, 1.6626F, -20.1003F, 4.9F, 4.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(98.9727F, 75.3003F, -9.9225F, -1.4972F, 0.0908F, -1.7756F));

		PartDefinition bone8_r7 = bone8.addOrReplaceChild("bone8_r7",
				CubeListBuilder.create().texOffs(107, 66).addBox(-8.8034F, 7.3234F, -8.7511F, 7.0F, 7.0F, 21.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(84.9727F, 75.3003F, -13.9225F, -2.9859F, 1.1045F, 3.1274F));

		PartDefinition bone8_r8 = bone8.addOrReplaceChild("bone8_r8",
				CubeListBuilder.create().texOffs(107, 66).addBox(-8.8034F, 7.3234F, -8.7511F, 7.0F, 7.0F, 21.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(92.9727F, 75.3003F, -13.9225F, -2.9859F, 1.1045F, 3.1274F));

		PartDefinition bone8_r9 = bone8.addOrReplaceChild("bone8_r9",
				CubeListBuilder.create().texOffs(113, 71).addBox(-13.9191F, 3.6028F, -20.9933F, 4.9F, 4.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(98.9727F, 75.3003F, -15.9225F, -2.1851F, 0.8509F, -2.1899F));

		PartDefinition bone8_r10 = bone8.addOrReplaceChild("bone8_r10",
				CubeListBuilder.create().texOffs(107, 66).addBox(-3.5F, -3.5F, -10.875F, 7.0F, 7.0F, 21.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(102.2789F, 84.896F, -21.8892F, -1.3253F, -0.0586F, -1.942F));

		PartDefinition bone8_r11 = bone8.addOrReplaceChild("bone8_r11",
				CubeListBuilder.create().texOffs(107, 66).addBox(-12.7005F, 7.7121F, -10.7136F, 7.0F, 7.0F, 21.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(98.9727F, 77.3003F, -10.9225F, -2.1072F, -0.1475F, -1.5573F));

		PartDefinition bone8_r12 = bone8.addOrReplaceChild("bone8_r12",
				CubeListBuilder.create().texOffs(113, 71).addBox(-2.45F, -2.3F, -8.0F, 4.9F, 7.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(87.5633F, 85.1201F, -22.7204F, -1.2625F, -0.6882F, -1.3448F));

		PartDefinition bone8_r13 = bone8.addOrReplaceChild("bone8_r13",
				CubeListBuilder.create().texOffs(107, 66).addBox(-9.1369F, 5.2353F, -7.7812F, 7.0F, 7.0F, 21.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(92.9727F, 75.3003F, -13.9225F, -1.4881F, 0.6626F, -1.8185F));

		PartDefinition bone8_r14 = bone8.addOrReplaceChild("bone8_r14",
				CubeListBuilder.create().texOffs(113, 71).addBox(-20.5081F, 13.4625F, -23.1015F, 4.9F, 4.6F, 16.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(104.9727F, 77.3003F, -12.9225F, -1.8119F, -1.0013F, -1.1206F));

		PartDefinition bone9 = bone8.addOrReplaceChild("bone9", CubeListBuilder.create(),
				PartPose.offset(-83.2046F, -98.0612F, -5.4478F));

		return LayerDefinition.create(meshdefinition, 64, 32);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		bone13.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bone7.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bone8.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}