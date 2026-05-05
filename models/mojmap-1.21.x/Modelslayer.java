// Made with Blockbench 5.0.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modelslayer<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "slayer"), "main");
	private final ModelPart bone8;
	private final ModelPart head;
	private final ModelPart bone9;
	private final ModelPart bone11;
	private final ModelPart bone12;
	private final ModelPart body;
	private final ModelPart hexadecagon15;
	private final ModelPart hexadecagon4;
	private final ModelPart bone2;
	private final ModelPart leftArm;
	private final ModelPart bone4;
	private final ModelPart bone3;
	private final ModelPart bone;
	private final ModelPart hexadecagon;
	private final ModelPart hexadecagon2;
	private final ModelPart hexadecagon3;
	private final ModelPart rightArm;
	private final ModelPart bone7;
	private final ModelPart leftLeg;
	private final ModelPart bone6;
	private final ModelPart rightLeg;
	private final ModelPart bone5;
	private final ModelPart bone10;

	public Modelslayer(ModelPart root) {
		this.bone8 = root.getChild("bone8");
		this.head = this.bone8.getChild("head");
		this.bone9 = this.head.getChild("bone9");
		this.bone11 = this.bone9.getChild("bone11");
		this.bone12 = this.bone9.getChild("bone12");
		this.body = this.bone8.getChild("body");
		this.hexadecagon15 = this.body.getChild("hexadecagon15");
		this.hexadecagon4 = this.hexadecagon15.getChild("hexadecagon4");
		this.bone2 = this.hexadecagon4.getChild("bone2");
		this.leftArm = this.bone8.getChild("leftArm");
		this.bone4 = this.leftArm.getChild("bone4");
		this.bone3 = this.bone4.getChild("bone3");
		this.bone = this.leftArm.getChild("bone");
		this.hexadecagon = this.bone.getChild("hexadecagon");
		this.hexadecagon2 = this.hexadecagon.getChild("hexadecagon2");
		this.hexadecagon3 = this.hexadecagon.getChild("hexadecagon3");
		this.rightArm = this.bone8.getChild("rightArm");
		this.bone7 = this.rightArm.getChild("bone7");
		this.leftLeg = this.bone8.getChild("leftLeg");
		this.bone6 = this.leftLeg.getChild("bone6");
		this.rightLeg = this.bone8.getChild("rightLeg");
		this.bone5 = this.rightLeg.getChild("bone5");
		this.bone10 = root.getChild("bone10");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone8 = partdefinition.addOrReplaceChild("bone8", CubeListBuilder.create(),
				PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition head = bone8.addOrReplaceChild("head",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(-4.0F, -9.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(81, 90)
						.addBox(-4.175F, -3.6F, -4.05F, 8.225F, 2.65F, 8.15F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -24.0F, 0.0F));

		PartDefinition bone9 = head.addOrReplaceChild("bone9", CubeListBuilder.create(),
				PartPose.offset(1.2651F, -10.5202F, 3.5293F));

		PartDefinition cube_r1 = bone9.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(54, 99).mirror()
				.addBox(-1.0242F, -4.3588F, -1.1284F, 1.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(54, 99).addBox(-8.2742F, -4.3588F, -1.1284F, 1.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.9812F, 4.0105F, -4.0673F, 3.0107F, 0.0F, 0.0F));

		PartDefinition bone11 = bone9.addOrReplaceChild("bone11", CubeListBuilder.create(),
				PartPose.offset(0.0291F, -1.4627F, -1.5304F));

		PartDefinition cube_r2 = bone11.addOrReplaceChild("cube_r2",
				CubeListBuilder.create().texOffs(54, 99).addBox(0.836F, -4.9581F, -4.8094F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3036F, -0.6213F, 0.6421F));

		PartDefinition cube_r3 = bone11.addOrReplaceChild("cube_r3",
				CubeListBuilder.create().texOffs(54, 99).addBox(2.4679F, -6.1583F, -2.7269F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2933F, -0.468F, 0.9409F));

		PartDefinition cube_r4 = bone11.addOrReplaceChild("cube_r4",
				CubeListBuilder.create().texOffs(54, 99).addBox(0.5822F, -3.3035F, -2.7236F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.4637F, -0.5778F, 0.9008F));

		PartDefinition cube_r5 = bone11.addOrReplaceChild("cube_r5",
				CubeListBuilder.create().texOffs(54, 99).addBox(-3.7596F, -2.7667F, -2.2998F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7865F, -1.3262F, 0.7762F));

		PartDefinition cube_r6 = bone11.addOrReplaceChild("cube_r6",
				CubeListBuilder.create().texOffs(54, 99).addBox(-3.6182F, -3.9487F, -2.6972F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0237F, -1.3934F, 0.4831F));

		PartDefinition cube_r7 = bone11.addOrReplaceChild("cube_r7",
				CubeListBuilder.create().texOffs(54, 99).addBox(-3.2922F, -3.7407F, -0.4133F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, -1.6338F, -1.1421F, 1.5747F));

		PartDefinition cube_r8 = bone11.addOrReplaceChild("cube_r8",
				CubeListBuilder.create().texOffs(54, 99).addBox(-2.9151F, -4.2086F, -4.6856F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.4078F, -1.3505F, 0.872F));

		PartDefinition cube_r9 = bone11.addOrReplaceChild("cube_r9",
				CubeListBuilder.create().texOffs(54, 99).addBox(-2.2568F, -4.3413F, -0.4598F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.2868F, -1.123F, 1.2869F));

		PartDefinition cube_r10 = bone11.addOrReplaceChild("cube_r10",
				CubeListBuilder.create().texOffs(54, 99).addBox(-2.5202F, -3.2024F, -2.3027F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.1816F, -1.1987F, 1.1782F));

		PartDefinition cube_r11 = bone11.addOrReplaceChild("cube_r11",
				CubeListBuilder.create().texOffs(54, 99).addBox(-2.4197F, -4.2915F, -2.559F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.6434F, -1.2866F, 1.1125F));

		PartDefinition cube_r12 = bone11.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(54, 99)
				.addBox(-4.4844F, -2.1134F, -3.0655F, 1.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(54, 99)
				.addBox(-3.2696F, -3.4757F, -2.6246F, 1.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.0241F, -1.4569F, 1.3106F));

		PartDefinition cube_r13 = bone11.addOrReplaceChild("cube_r13",
				CubeListBuilder.create().texOffs(54, 99).addBox(-2.6139F, -3.4469F, -0.5263F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, -1.7659F, -1.3494F, 2.0382F));

		PartDefinition cube_r14 = bone11.addOrReplaceChild("cube_r14",
				CubeListBuilder.create().texOffs(54, 99).addBox(-2.8437F, -3.4008F, -0.1244F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0F, 1.0F, 0.0F, -2.2864F, -1.0616F, 2.017F));

		PartDefinition cube_r15 = bone11.addOrReplaceChild("cube_r15",
				CubeListBuilder.create().texOffs(54, 99).addBox(-2.3999F, -4.4639F, 1.744F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0F, 1.0F, 0.0F, -2.2232F, -0.9851F, 1.9368F));

		PartDefinition cube_r16 = bone11.addOrReplaceChild("cube_r16",
				CubeListBuilder.create().texOffs(54, 99).addBox(-3.6246F, -4.0512F, 1.7436F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0F, 1.0F, 0.0F, -2.3738F, -1.1347F, 2.1211F));

		PartDefinition cube_r17 = bone11.addOrReplaceChild("cube_r17",
				CubeListBuilder.create().texOffs(54, 99).addBox(-3.9572F, -3.3308F, -0.6017F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3754F, -1.5337F, 0.6633F));

		PartDefinition cube_r18 = bone11.addOrReplaceChild("cube_r18",
				CubeListBuilder.create().texOffs(54, 99).addBox(-4.2391F, -3.1944F, -0.174F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0F, 1.0F, 0.0F, -2.4974F, -1.2026F, 2.2613F));

		PartDefinition cube_r19 = bone11.addOrReplaceChild("cube_r19",
				CubeListBuilder.create().texOffs(54, 99).addBox(-3.2879F, -5.6241F, -4.2774F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.1708F, -1.304F, -0.726F));

		PartDefinition cube_r20 = bone11.addOrReplaceChild("cube_r20",
				CubeListBuilder.create().texOffs(54, 99).addBox(-0.2691F, -3.1063F, -1.6857F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.3003F, -0.9817F, 1.2545F));

		PartDefinition cube_r21 = bone11.addOrReplaceChild("cube_r21",
				CubeListBuilder.create().texOffs(54, 99).addBox(-0.1017F, -3.7188F, -2.1899F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.8103F, -1.0717F, 1.2382F));

		PartDefinition cube_r22 = bone11.addOrReplaceChild("cube_r22",
				CubeListBuilder.create().texOffs(54, 99).addBox(0.1657F, -4.3811F, 0.1428F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0F, 1.0F, 0.0F, -1.8295F, -0.7543F, 1.6422F));

		PartDefinition cube_r23 = bone11.addOrReplaceChild("cube_r23",
				CubeListBuilder.create().texOffs(54, 99).addBox(0.5946F, -4.274F, -4.091F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.8751F, -0.9927F, 1.3106F));

		PartDefinition cube_r24 = bone11.addOrReplaceChild("cube_r24",
				CubeListBuilder.create().texOffs(54, 99).addBox(1.0566F, -5.5685F, -0.0219F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.4324F, -0.7392F, 1.406F));

		PartDefinition cube_r25 = bone11.addOrReplaceChild("cube_r25",
				CubeListBuilder.create().texOffs(54, 99).addBox(0.8785F, -4.1395F, -1.8055F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.3982F, -0.8214F, 1.3652F));

		PartDefinition cube_r26 = bone11.addOrReplaceChild("cube_r26",
				CubeListBuilder.create().texOffs(54, 99).addBox(1.0564F, -4.6509F, -1.8783F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.9235F, -0.9118F, 1.3668F));

		PartDefinition cube_r27 = bone11.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(54, 99)
				.addBox(-2.5559F, -2.8205F, -2.7971F, 1.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(54, 99)
				.addBox(0.0936F, -3.649F, -2.4707F, 1.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.2295F, -1.0672F, 1.5102F));

		PartDefinition cube_r28 = bone11.addOrReplaceChild("cube_r28",
				CubeListBuilder.create().texOffs(54, 99).addBox(0.9586F, -3.6585F, -0.3545F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.239F, -0.9801F, 1.5183F));

		PartDefinition cube_r29 = bone11.addOrReplaceChild("cube_r29",
				CubeListBuilder.create().texOffs(54, 99).addBox(0.5595F, -4.0948F, -0.0389F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0F, 1.0F, 0.0F, -2.1045F, -0.7044F, 1.7546F));

		PartDefinition cube_r30 = bone11.addOrReplaceChild("cube_r30",
				CubeListBuilder.create().texOffs(54, 99).addBox(1.2115F, -5.2476F, 1.826F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0F, 1.0F, 0.0F, -2.0871F, -0.6223F, 1.7176F));

		PartDefinition cube_r31 = bone11.addOrReplaceChild("cube_r31",
				CubeListBuilder.create().texOffs(54, 99).addBox(-0.1108F, -4.6315F, 1.8572F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0F, 1.0F, 0.0F, -2.1275F, -0.7859F, 1.7965F));

		PartDefinition cube_r32 = bone11.addOrReplaceChild("cube_r32",
				CubeListBuilder.create().texOffs(54, 99).addBox(-0.4926F, -3.3831F, -0.4804F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, -1.5367F, -1.1445F, 1.7911F));

		PartDefinition cube_r33 = bone11.addOrReplaceChild("cube_r33",
				CubeListBuilder.create().texOffs(54, 99).addBox(-0.9074F, -3.7355F, -0.0645F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0F, 1.0F, 0.0F, -2.1579F, -0.8665F, 1.8451F));

		PartDefinition cube_r34 = bone11.addOrReplaceChild("cube_r34",
				CubeListBuilder.create().texOffs(54, 99).addBox(0.0886F, -4.5215F, -4.0331F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.4053F, -1.2805F, 0.811F));

		PartDefinition bone12 = bone9.addOrReplaceChild("bone12", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0291F, 4.5373F, 11.4696F, -1.789F, 0.0F, 0.0F));

		PartDefinition cube_r35 = bone12.addOrReplaceChild("cube_r35",
				CubeListBuilder.create().texOffs(54, 99).addBox(1.4095F, -5.0738F, -4.2912F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 9.6195F, 3.486F, -0.4257F, -0.5393F, 0.7092F));

		PartDefinition cube_r36 = bone12.addOrReplaceChild("cube_r36",
				CubeListBuilder.create().texOffs(54, 99).addBox(2.9593F, -6.3378F, -2.1464F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 8.8695F, 3.486F, -0.3756F, -0.3609F, 0.9741F));

		PartDefinition cube_r37 = bone12.addOrReplaceChild("cube_r37",
				CubeListBuilder.create().texOffs(54, 99).addBox(1.1373F, -3.5473F, -2.2304F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 8.8695F, 3.486F, -0.5549F, -0.4733F, 0.9467F));

		PartDefinition cube_r38 = bone12.addOrReplaceChild("cube_r38",
				CubeListBuilder.create().texOffs(54, 99).addBox(-2.9789F, -2.7696F, -2.2644F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 9.6195F, 3.486F, -1.0625F, -1.222F, 1.0407F));

		PartDefinition cube_r39 = bone12.addOrReplaceChild("cube_r39",
				CubeListBuilder.create().texOffs(54, 99).addBox(-2.8399F, -3.8793F, -2.7076F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 9.6195F, 3.486F, -0.4814F, -1.3061F, 0.9304F));

		PartDefinition cube_r40 = bone12.addOrReplaceChild("cube_r40",
				CubeListBuilder.create().texOffs(54, 99).addBox(-2.5141F, -3.8105F, -0.3905F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 9.6195F, 3.486F, -1.1944F, -1.1512F, 1.1769F));

		PartDefinition cube_r41 = bone12.addOrReplaceChild("cube_r41",
				CubeListBuilder.create().texOffs(54, 99).addBox(-2.1337F, -4.2045F, -4.6766F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 9.6195F, 3.486F, -0.6689F, -1.2395F, 1.1238F));

		PartDefinition cube_r42 = bone12.addOrReplaceChild("cube_r42",
				CubeListBuilder.create().texOffs(54, 99).addBox(-1.5017F, -4.5429F, -0.4629F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 9.6195F, 3.486F, -1.3541F, -0.9963F, 1.3458F));

		PartDefinition cube_r43 = bone12.addOrReplaceChild("cube_r43",
				CubeListBuilder.create().texOffs(54, 99).addBox(-1.7507F, -3.3387F, -2.2928F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 9.6195F, 3.486F, -1.2869F, -1.0753F, 1.2739F));

		PartDefinition cube_r44 = bone12.addOrReplaceChild("cube_r44",
				CubeListBuilder.create().texOffs(54, 99).addBox(-1.6411F, -4.3527F, -2.5307F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 9.6195F, 3.486F, -0.7903F, -1.1652F, 1.251F));

		PartDefinition cube_r45 = bone12.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(54, 99)
				.addBox(-3.7081F, -2.0915F, -3.1527F, 1.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(54, 99)
				.addBox(-2.4933F, -3.4539F, -2.7118F, 1.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 9.6195F, 3.486F, -1.1642F, -1.328F, 1.4488F));

		PartDefinition cube_r46 = bone12.addOrReplaceChild("cube_r46",
				CubeListBuilder.create().texOffs(54, 99).addBox(-1.8365F, -3.4899F, -0.5942F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 9.6195F, 3.486F, -1.197F, -1.2412F, 1.4803F));

		PartDefinition cube_r47 = bone12.addOrReplaceChild("cube_r47",
				CubeListBuilder.create().texOffs(54, 99).addBox(-2.0688F, -3.4768F, -0.1916F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 9.6195F, 3.486F, -1.6143F, -1.1538F, 1.4174F));

		PartDefinition cube_r48 = bone12.addOrReplaceChild("cube_r48",
				CubeListBuilder.create().texOffs(54, 99).addBox(-1.6355F, -4.6055F, 1.6639F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.1999F, 9.6195F, 3.486F, -1.6419F, -1.0674F, 1.4422F));

		PartDefinition cube_r49 = bone12.addOrReplaceChild("cube_r49",
				CubeListBuilder.create().texOffs(54, 99).addBox(-2.845F, -4.061F, 1.6889F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.1999F, 9.6195F, 3.486F, -1.5733F, -1.2398F, 1.3792F));

		PartDefinition cube_r50 = bone12.addOrReplaceChild("cube_r50",
				CubeListBuilder.create().texOffs(54, 99).addBox(-3.1878F, -3.2445F, -0.7082F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 9.6195F, 3.486F, -1.0961F, -1.4143F, 1.382F));

		PartDefinition cube_r51 = bone12.addOrReplaceChild("cube_r51",
				CubeListBuilder.create().texOffs(54, 99).addBox(-3.4608F, -3.1377F, -0.2163F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 9.6195F, 3.486F, -1.5051F, -1.3249F, 1.3137F));

		PartDefinition cube_r52 = bone12.addOrReplaceChild("cube_r52",
				CubeListBuilder.create().texOffs(54, 99).addBox(-2.554F, -5.3642F, -4.3456F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 9.6195F, 3.486F, 0.6686F, -1.3666F, -0.2368F));

		PartDefinition cube_r53 = bone12.addOrReplaceChild("cube_r53",
				CubeListBuilder.create().texOffs(54, 99).addBox(0.4523F, -3.4056F, -1.6592F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 8.8695F, 3.486F, -1.3623F, -0.8563F, 1.3039F));

		PartDefinition cube_r54 = bone12.addOrReplaceChild("cube_r54",
				CubeListBuilder.create().texOffs(54, 99).addBox(0.6438F, -3.9203F, -2.0699F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 8.8695F, 3.486F, -0.8833F, -0.9466F, 1.3001F));

		PartDefinition cube_r55 = bone12.addOrReplaceChild("cube_r55",
				CubeListBuilder.create().texOffs(54, 99).addBox(0.8592F, -4.7412F, 0.1562F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 8.8695F, 3.486F, -1.4014F, -0.7751F, 1.3502F));

		PartDefinition cube_r56 = bone12.addOrReplaceChild("cube_r56",
				CubeListBuilder.create().texOffs(54, 99).addBox(1.3175F, -4.5373F, -3.9534F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 8.8695F, 3.486F, -0.9269F, -0.8655F, 1.3522F));

		PartDefinition cube_r57 = bone12.addOrReplaceChild("cube_r57",
				CubeListBuilder.create().texOffs(54, 99).addBox(1.6786F, -6.0414F, -0.0341F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 8.8695F, 3.486F, -1.4585F, -0.6099F, 1.4223F));

		PartDefinition cube_r58 = bone12.addOrReplaceChild("cube_r58",
				CubeListBuilder.create().texOffs(54, 99).addBox(1.5388F, -4.5576F, -1.805F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 8.8695F, 3.486F, -1.4329F, -0.6929F, 1.389F));

		PartDefinition cube_r59 = bone12.addOrReplaceChild("cube_r59",
				CubeListBuilder.create().texOffs(54, 99).addBox(1.7511F, -4.9739F, -1.7238F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 8.8695F, 3.486F, -0.9608F, -0.7832F, 1.3949F));

		PartDefinition cube_r60 = bone12.addOrReplaceChild("cube_r60",
				CubeListBuilder.create().texOffs(54, 99).addBox(-1.8209F, -3.0862F, -2.8003F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 9.6195F, 3.486F, -1.2429F, -0.9365F, 1.5214F));

		PartDefinition cube_r61 = bone12.addOrReplaceChild("cube_r61",
				CubeListBuilder.create().texOffs(54, 99).addBox(1.6686F, -3.9847F, -0.3406F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 8.8695F, 3.486F, -1.2494F, -0.8493F, 1.5265F));

		PartDefinition cube_r62 = bone12.addOrReplaceChild("cube_r62",
				CubeListBuilder.create().texOffs(54, 99).addBox(1.2426F, -4.4531F, -0.1644F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 8.8695F, 3.486F, -1.6954F, -0.7636F, 1.485F));

		PartDefinition cube_r63 = bone12.addOrReplaceChild("cube_r63",
				CubeListBuilder.create().texOffs(54, 99).addBox(1.8594F, -5.6622F, 1.6877F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.1999F, 8.8695F, 3.486F, -1.7049F, -0.6766F, 1.4913F));

		PartDefinition cube_r64 = bone12.addOrReplaceChild("cube_r64",
				CubeListBuilder.create().texOffs(54, 99).addBox(0.8285F, -3.9147F, -2.4739F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 8.8695F, 3.486F, -1.2429F, -0.9365F, 1.5214F));

		PartDefinition cube_r65 = bone12.addOrReplaceChild("cube_r65",
				CubeListBuilder.create().texOffs(54, 99).addBox(0.6024F, -4.9306F, 1.7446F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.1999F, 8.8695F, 3.486F, -1.684F, -0.8505F, 1.4768F));

		PartDefinition cube_r66 = bone12.addOrReplaceChild("cube_r66",
				CubeListBuilder.create().texOffs(54, 99).addBox(0.2617F, -3.5865F, -0.5015F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 8.8695F, 3.486F, -1.2346F, -1.0236F, 1.5146F));

		PartDefinition cube_r67 = bone12.addOrReplaceChild("cube_r67",
				CubeListBuilder.create().texOffs(54, 99).addBox(-0.1695F, -3.973F, -0.1642F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 8.8695F, 3.486F, -1.6702F, -0.9373F, 1.466F));

		PartDefinition cube_r68 = bone12.addOrReplaceChild("cube_r68",
				CubeListBuilder.create().texOffs(54, 99).addBox(0.8675F, -4.53F, -3.9693F, 1.0F, 7.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1001F, 8.8695F, 3.486F, -0.641F, -1.1755F, 1.0333F));

		PartDefinition body = bone8.addOrReplaceChild("body",
				CubeListBuilder.create().texOffs(26, 27)
						.addBox(-4.0F, -1.0F, 22.0F, 8.0F, 13.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(9, 95)
						.addBox(-4.25F, -1.25F, 21.775F, 8.5F, 13.25F, 4.425F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -24.0F, -24.0F));

		PartDefinition body_r1 = body.addOrReplaceChild("body_r1", CubeListBuilder.create().texOffs(0, 44)
				.addBox(-0.8482F, -17.9355F, -0.5438F, 1.8F, 31.0F, 1.2723F, new CubeDeformation(0.0F)).texOffs(6, 44)
				.addBox(-0.8982F, -19.1355F, -0.5438F, 0.85F, 32.2F, 1.2723F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.9076F, 7.7056F, 25.9363F, 0.0791F, -0.0368F, 2.442F));

		PartDefinition body_r2 = body.addOrReplaceChild("body_r2",
				CubeListBuilder.create().texOffs(68, 12).addBox(-7.6973F, -17.5866F, -0.4938F, 0.8F, 0.5F, 1.1723F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.9076F, 7.7056F, 25.9363F, 0.059F, -0.0643F, 2.8343F));

		PartDefinition body_r3 = body.addOrReplaceChild("body_r3",
				CubeListBuilder.create().texOffs(68, 10).addBox(-13.4159F, -13.5472F, -0.4938F, 0.725F, 1.0F, 1.1723F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.9076F, 7.7056F, 25.9363F, 0.0299F, -0.082F, -3.0556F));

		PartDefinition body_r4 = body.addOrReplaceChild("body_r4",
				CubeListBuilder.create().texOffs(68, 8).addBox(6.447F, -17.0574F, -0.4938F, 1.3F, 0.8F, 1.1723F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.9076F, 7.7056F, 25.9363F, 0.0872F, -0.0038F, 2.0506F));

		PartDefinition body_r5 = body.addOrReplaceChild("body_r5",
				CubeListBuilder.create().texOffs(91, 108).addBox(-9.05F, -3.875F, -2.225F, 11.425F, 0.5F, 3.425F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.875F, 2.65F, 23.85F, 0.0F, 0.0F, -1.0036F));

		PartDefinition body_r6 = body.addOrReplaceChild("body_r6",
				CubeListBuilder.create().texOffs(103, 107).addBox(-1.625F, -3.875F, -2.225F, 4.5F, 0.5F, 3.425F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.375F, 2.375F, 23.85F, 0.0F, 0.0F, 0.7854F));

		PartDefinition hexadecagon15 = body.addOrReplaceChild("hexadecagon15", CubeListBuilder.create(),
				PartPose.offset(-0.0761F, 9.2794F, 25.2636F));

		PartDefinition hexadecagon15_r1 = hexadecagon15.addOrReplaceChild("hexadecagon15_r1",
				CubeListBuilder.create().texOffs(96, 114)
						.addBox(-3.8017F, -1.0719F, -0.3363F, 2.375F, 1.0F, 0.1989F, new CubeDeformation(0.0F))
						.texOffs(100, 115)
						.addBox(-3.8017F, -0.6714F, -0.7369F, 2.375F, 0.1989F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1697F, -0.3096F, 1.2364F, 2.2402F, 0.1298F, 0.228F));

		PartDefinition hexadecagon15_r2 = hexadecagon15.addOrReplaceChild("hexadecagon15_r2", CubeListBuilder.create()
				.texOffs(96, 114).addBox(-3.8017F, -1.119F, -0.0995F, 2.375F, 1.0F, 0.1989F, new CubeDeformation(0.0F))
				.texOffs(100, 115).addBox(-3.8017F, -0.7185F, -0.5F, 2.375F, 0.1989F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1697F, -0.3096F, 1.2364F, 2.6329F, 0.1298F, 0.228F));

		PartDefinition hexadecagon15_r3 = hexadecagon15.addOrReplaceChild("hexadecagon15_r3",
				CubeListBuilder.create().texOffs(96, 114)
						.addBox(-3.8017F, -1.0719F, 0.1374F, 2.375F, 1.0F, 0.1989F, new CubeDeformation(0.0F))
						.texOffs(100, 115)
						.addBox(-3.8017F, -0.6714F, -0.2631F, 2.375F, 0.1989F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1697F, -0.3096F, 1.2364F, 3.0256F, 0.1298F, 0.228F));

		PartDefinition hexadecagon15_r4 = hexadecagon15.addOrReplaceChild("hexadecagon15_r4",
				CubeListBuilder.create().texOffs(100, 115).addBox(-3.8017F, -0.5372F, -0.9377F, 2.375F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1697F, -0.3096F, 1.2364F, 1.8475F, 0.1298F, 0.228F));

		PartDefinition hexadecagon15_r5 = hexadecagon15.addOrReplaceChild("hexadecagon15_r5",
				CubeListBuilder.create().texOffs(100, 115).addBox(1.2922F, 0.0199F, -0.6193F, 2.9F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1697F, -0.3096F, 1.2364F, -2.8778F, 0.0479F, 0.0832F));

		PartDefinition hexadecagon15_r6 = hexadecagon15.addOrReplaceChild("hexadecagon15_r6", CubeListBuilder.create()
				.texOffs(100, 115).addBox(1.2922F, 0.0565F, -0.5646F, 2.9F, 0.1989F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(96, 114).addBox(1.2922F, -0.3441F, -0.164F, 2.9F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1697F, -0.3096F, 1.2364F, 3.0127F, 0.0479F, 0.0832F));

		PartDefinition hexadecagon15_r7 = hexadecagon15.addOrReplaceChild("hexadecagon15_r7", CubeListBuilder.create()
				.texOffs(100, 115).addBox(1.2922F, 0.0693F, -0.5F, 2.9F, 0.1989F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(96, 114).addBox(1.2922F, -0.3312F, -0.0995F, 2.9F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1697F, -0.3096F, 1.2364F, 2.62F, 0.0479F, 0.0832F));

		PartDefinition hexadecagon15_r8 = hexadecagon15.addOrReplaceChild("hexadecagon15_r8", CubeListBuilder.create()
				.texOffs(100, 115).addBox(1.2922F, 0.0565F, -0.4354F, 2.9F, 0.1989F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(96, 114).addBox(1.2922F, -0.3441F, -0.0349F, 2.9F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1697F, -0.3096F, 1.2364F, 2.2273F, 0.0479F, 0.0832F));

		PartDefinition hexadecagon15_r9 = hexadecagon15.addOrReplaceChild("hexadecagon15_r9",
				CubeListBuilder.create().texOffs(100, 115).addBox(1.2922F, 0.0199F, -0.3807F, 2.9F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1697F, -0.3096F, 1.2364F, 1.8346F, 0.0479F, 0.0832F));

		PartDefinition hexadecagon15_r10 = hexadecagon15.addOrReplaceChild("hexadecagon15_r10",
				CubeListBuilder.create().texOffs(89, 108).addBox(-1.7616F, -0.1506F, -0.4489F, 3.2F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1697F, -0.3096F, 1.2364F, -2.8781F, -0.0436F, -0.0756F));

		PartDefinition hexadecagon15_r11 = hexadecagon15.addOrReplaceChild("hexadecagon15_r11", CubeListBuilder.create()
				.texOffs(100, 108).addBox(-1.7616F, -0.1663F, -0.4723F, 3.2F, 0.1989F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(105, 109).addBox(-1.7616F, -0.5668F, -0.0718F, 3.2F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1697F, -0.3096F, 1.2364F, 3.0123F, -0.0436F, -0.0756F));

		PartDefinition hexadecagon15_r12 = hexadecagon15.addOrReplaceChild("hexadecagon15_r12", CubeListBuilder.create()
				.texOffs(98, 110).addBox(-1.7616F, -0.1718F, -0.5F, 3.2F, 0.1989F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(99, 106).addBox(-1.7616F, -0.5723F, -0.0995F, 3.2F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1697F, -0.3096F, 1.2364F, 2.6196F, -0.0436F, -0.0756F));

		PartDefinition hexadecagon15_r13 = hexadecagon15.addOrReplaceChild("hexadecagon15_r13", CubeListBuilder.create()
				.texOffs(94, 113).addBox(-1.7616F, -0.1663F, -0.5277F, 3.2F, 0.1989F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(92, 114).addBox(-1.7616F, -0.5668F, -0.1271F, 3.2F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1697F, -0.3096F, 1.2364F, 2.2269F, -0.0436F, -0.0756F));

		PartDefinition hexadecagon15_r14 = hexadecagon15.addOrReplaceChild("hexadecagon15_r14",
				CubeListBuilder.create().texOffs(109, 114).addBox(-1.7616F, -0.1506F, -0.5512F, 3.2F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1697F, -0.3096F, 1.2364F, 1.8342F, -0.0436F, -0.0756F));

		PartDefinition hexadecagon15_r15 = hexadecagon15.addOrReplaceChild("hexadecagon15_r15",
				CubeListBuilder.create().texOffs(100, 115).addBox(-3.8017F, -0.5372F, -0.0623F, 2.375F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1697F, -0.3096F, 1.2364F, -2.8649F, 0.1298F, 0.228F));

		PartDefinition hexadecagon4 = hexadecagon15.addOrReplaceChild("hexadecagon4", CubeListBuilder.create(),
				PartPose.offset(4.8261F, 6.7206F, -29.2636F));

		PartDefinition hexadecagon4_r1 = hexadecagon4.addOrReplaceChild("hexadecagon4_r1", CubeListBuilder.create()
				.texOffs(86, 114).addBox(-1.5F, -0.5F, -0.0995F, 2.5F, 1.0F, 0.1989F, new CubeDeformation(0.0F))
				.texOffs(105, 108).addBox(-1.5F, -0.0994F, -0.5F, 2.5F, 0.1989F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.5F, -7.0F, 25.5F, -0.3927F, 0.0F, -0.2618F));

		PartDefinition hexadecagon4_r2 = hexadecagon4.addOrReplaceChild("hexadecagon4_r2", CubeListBuilder.create()
				.texOffs(86, 114).addBox(-1.5F, -0.5F, -0.0995F, 2.5F, 1.0F, 0.1989F, new CubeDeformation(0.0F))
				.texOffs(105, 108).addBox(-1.5F, -0.0994F, -0.5F, 2.5F, 0.1989F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.5F, -7.0F, 25.5F, 0.0F, 0.0F, -0.2618F));

		PartDefinition hexadecagon4_r3 = hexadecagon4.addOrReplaceChild("hexadecagon4_r3", CubeListBuilder.create()
				.texOffs(86, 114).addBox(-1.5F, -0.5F, -0.0995F, 2.5F, 1.0F, 0.1989F, new CubeDeformation(0.0F))
				.texOffs(105, 108).addBox(-1.5F, -0.0994F, -0.5F, 2.5F, 0.1989F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.5F, -7.0F, 25.5F, 0.3927F, 0.0F, -0.2618F));

		PartDefinition hexadecagon4_r4 = hexadecagon4.addOrReplaceChild("hexadecagon4_r4",
				CubeListBuilder.create().texOffs(105, 108).addBox(-1.5F, -0.0994F, -0.5F, 2.5F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.5F, -7.0F, 25.5F, -0.7854F, 0.0F, -0.2618F));

		PartDefinition hexadecagon4_r5 = hexadecagon4.addOrReplaceChild("hexadecagon4_r5",
				CubeListBuilder.create().texOffs(105, 108).addBox(-1.45F, -0.0994F, -0.5F, 2.9F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.25F, -7.125F, 25.5F, 0.7854F, 0.0F, -0.096F));

		PartDefinition hexadecagon4_r6 = hexadecagon4.addOrReplaceChild("hexadecagon4_r6", CubeListBuilder.create()
				.texOffs(105, 108).addBox(-1.45F, -0.0994F, -0.5F, 2.9F, 0.1989F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(86, 114).addBox(-1.45F, -0.5F, -0.0995F, 2.9F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.25F, -7.125F, 25.5F, 0.3927F, 0.0F, -0.096F));

		PartDefinition hexadecagon4_r7 = hexadecagon4.addOrReplaceChild("hexadecagon4_r7", CubeListBuilder.create()
				.texOffs(105, 108).addBox(-1.45F, -0.0994F, -0.5F, 2.9F, 0.1989F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(86, 114).addBox(-1.45F, -0.5F, -0.0995F, 2.9F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.25F, -7.125F, 25.5F, 0.0F, 0.0F, -0.096F));

		PartDefinition hexadecagon4_r8 = hexadecagon4.addOrReplaceChild("hexadecagon4_r8", CubeListBuilder.create()
				.texOffs(105, 108).addBox(-1.45F, -0.0994F, -0.5F, 2.9F, 0.1989F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(86, 114).addBox(-1.45F, -0.5F, -0.0995F, 2.9F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.25F, -7.125F, 25.5F, -0.3927F, 0.0F, -0.096F));

		PartDefinition hexadecagon4_r9 = hexadecagon4.addOrReplaceChild("hexadecagon4_r9",
				CubeListBuilder.create().texOffs(105, 108).addBox(-1.45F, -0.0994F, -0.5F, 2.9F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.25F, -7.125F, 25.5F, -0.7854F, 0.0F, -0.096F));

		PartDefinition hexadecagon4_r10 = hexadecagon4.addOrReplaceChild("hexadecagon4_r10",
				CubeListBuilder.create().texOffs(93, 107).addBox(-1.5F, -0.0994F, -0.5F, 3.2F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.25F, -7.125F, 25.5F, 0.7854F, 0.0F, 0.0873F));

		PartDefinition hexadecagon4_r11 = hexadecagon4.addOrReplaceChild("hexadecagon4_r11", CubeListBuilder.create()
				.texOffs(93, 107).addBox(-1.5F, -0.0994F, -0.5F, 3.2F, 0.1989F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(105, 107).addBox(-1.5F, -0.5F, -0.0995F, 3.2F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.25F, -7.125F, 25.5F, 0.3927F, 0.0F, 0.0873F));

		PartDefinition hexadecagon4_r12 = hexadecagon4.addOrReplaceChild("hexadecagon4_r12", CubeListBuilder.create()
				.texOffs(93, 107).addBox(-1.5F, -0.0994F, -0.5F, 3.2F, 0.1989F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(105, 107).addBox(-1.5F, -0.5F, -0.0995F, 3.2F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.25F, -7.125F, 25.5F, 0.0F, 0.0F, 0.0873F));

		PartDefinition hexadecagon4_r13 = hexadecagon4.addOrReplaceChild("hexadecagon4_r13", CubeListBuilder.create()
				.texOffs(93, 107).addBox(-1.5F, -0.0994F, -0.5F, 3.2F, 0.1989F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(105, 107).addBox(-1.5F, -0.5F, -0.0995F, 3.2F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.25F, -7.125F, 25.5F, -0.3927F, 0.0F, 0.0873F));

		PartDefinition hexadecagon4_r14 = hexadecagon4.addOrReplaceChild("hexadecagon4_r14",
				CubeListBuilder.create().texOffs(93, 107).addBox(-1.5F, -0.0994F, -0.5F, 3.2F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.25F, -7.125F, 25.5F, -0.7854F, 0.0F, 0.0873F));

		PartDefinition hexadecagon4_r15 = hexadecagon4.addOrReplaceChild("hexadecagon4_r15",
				CubeListBuilder.create().texOffs(92, 114).addBox(-0.6F, -0.0995F, -0.5F, 1.1F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.9862F, -6.6587F, 25.9053F, 2.5723F, 0.9069F, -0.2354F));

		PartDefinition hexadecagon4_r16 = hexadecagon4.addOrReplaceChild("hexadecagon4_r16", CubeListBuilder.create()
				.texOffs(92, 114).addBox(-0.6F, -0.0995F, -0.5F, 1.1F, 0.1989F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(105, 109).addBox(-0.6F, -0.5F, -0.0995F, 1.1F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.9862F, -6.6587F, 25.9053F, 2.1796F, 0.9069F, -0.2354F));

		PartDefinition hexadecagon4_r17 = hexadecagon4.addOrReplaceChild("hexadecagon4_r17", CubeListBuilder.create()
				.texOffs(92, 114).addBox(-0.6F, -0.0995F, -0.5F, 1.1F, 0.1989F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(105, 109).addBox(-0.6F, -0.5F, -0.0995F, 1.1F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.9862F, -6.6587F, 25.9053F, 1.7869F, 0.9069F, -0.2354F));

		PartDefinition hexadecagon4_r18 = hexadecagon4.addOrReplaceChild("hexadecagon4_r18", CubeListBuilder.create()
				.texOffs(92, 114).addBox(-0.6F, -0.0995F, -0.5F, 1.1F, 0.1989F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(105, 109).addBox(-0.6F, -0.5F, -0.0995F, 1.1F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.9862F, -6.6587F, 25.9053F, 1.3942F, 0.9069F, -0.2354F));

		PartDefinition hexadecagon4_r19 = hexadecagon4.addOrReplaceChild("hexadecagon4_r19",
				CubeListBuilder.create().texOffs(92, 114).addBox(-0.6F, -0.0995F, -0.5F, 1.1F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.9862F, -6.6587F, 25.9053F, 1.0015F, 0.9069F, -0.2354F));

		PartDefinition hexadecagon4_r20 = hexadecagon4.addOrReplaceChild("hexadecagon4_r20",
				CubeListBuilder.create().texOffs(105, 108).addBox(-2.7248F, -0.2748F, -0.3247F, 2.7F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.4459F, -6.7258F, 28.375F, -0.3169F, 1.0406F, 2.4745F));

		PartDefinition hexadecagon4_r21 = hexadecagon4.addOrReplaceChild("hexadecagon4_r21",
				CubeListBuilder.create().texOffs(86, 114)
						.addBox(-0.3173F, -0.6876F, -0.1772F, 2.75F, 1.0F, 0.1989F, new CubeDeformation(0.0F))
						.texOffs(105, 108)
						.addBox(-0.3173F, -0.2871F, -0.5777F, 2.75F, 0.1989F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.3459F, -6.8258F, 28.475F, 2.5098F, 1.5294F, 0.2391F));

		PartDefinition hexadecagon4_r22 = hexadecagon4.addOrReplaceChild("hexadecagon4_r22", CubeListBuilder.create()
				.texOffs(86, 114).addBox(-0.3173F, -0.7031F, -0.0995F, 2.75F, 1.0F, 0.1989F, new CubeDeformation(0.0F))
				.texOffs(105, 108).addBox(-0.3173F, -0.3025F, -0.5F, 2.75F, 0.1989F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.3459F, -6.8258F, 28.475F, 2.9025F, 1.5294F, 0.2391F));

		PartDefinition hexadecagon4_r23 = hexadecagon4.addOrReplaceChild("hexadecagon4_r23",
				CubeListBuilder.create().texOffs(86, 114)
						.addBox(-0.3173F, -0.6876F, -0.0217F, 2.75F, 1.0F, 0.1989F, new CubeDeformation(0.0F))
						.texOffs(105, 108)
						.addBox(-0.3173F, -0.2871F, -0.4223F, 2.75F, 0.1989F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.3459F, -6.8258F, 28.475F, -2.988F, 1.5294F, 0.2391F));

		PartDefinition hexadecagon4_r24 = hexadecagon4.addOrReplaceChild("hexadecagon4_r24",
				CubeListBuilder.create().texOffs(105, 108).addBox(-0.3173F, -0.243F, -0.6436F, 2.75F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.3459F, -6.8258F, 28.475F, 2.1171F, 1.5294F, 0.2391F));

		PartDefinition hexadecagon4_r25 = hexadecagon4.addOrReplaceChild("hexadecagon4_r25",
				CubeListBuilder.create().texOffs(105, 108).addBox(-0.3173F, -0.243F, -0.3564F, 2.75F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.3459F, -6.8258F, 28.475F, -2.5953F, 1.5294F, 0.2391F));

		PartDefinition hexadecagon4_r26 = hexadecagon4.addOrReplaceChild("hexadecagon4_r26", CubeListBuilder.create()
				.texOffs(105, 108).addBox(-2.7248F, -0.3285F, -0.4051F, 2.7F, 0.1989F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(86, 114).addBox(-2.7248F, -0.729F, -0.0046F, 2.7F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.4459F, -6.7258F, 28.375F, -0.7096F, 1.0406F, 2.4745F));

		PartDefinition hexadecagon4_r27 = hexadecagon4.addOrReplaceChild("hexadecagon4_r27", CubeListBuilder.create()
				.texOffs(105, 108).addBox(-2.7248F, -0.3474F, -0.5F, 2.7F, 0.1989F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(86, 114).addBox(-2.7248F, -0.7479F, -0.0995F, 2.7F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.4459F, -6.7258F, 28.375F, -1.1023F, 1.0406F, 2.4745F));

		PartDefinition hexadecagon4_r28 = hexadecagon4.addOrReplaceChild("hexadecagon4_r28", CubeListBuilder.create()
				.texOffs(105, 108).addBox(-2.7248F, -0.3285F, -0.5949F, 2.7F, 0.1989F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(86, 114).addBox(-2.7248F, -0.729F, -0.1943F, 2.7F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.4459F, -6.7258F, 28.375F, -1.495F, 1.0406F, 2.4745F));

		PartDefinition hexadecagon4_r29 = hexadecagon4.addOrReplaceChild("hexadecagon4_r29",
				CubeListBuilder.create().texOffs(105, 108).addBox(-2.7248F, -0.2748F, -0.6753F, 2.7F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.4459F, -6.7258F, 28.375F, -1.8877F, 1.0406F, 2.4745F));

		PartDefinition hexadecagon4_r30 = hexadecagon4.addOrReplaceChild("hexadecagon4_r30",
				CubeListBuilder.create().texOffs(105, 108).addBox(-1.5F, -0.0994F, -0.5F, 2.5F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.5F, -7.0F, 25.5F, 0.7854F, 0.0F, -0.2618F));

		PartDefinition bone2 = hexadecagon4.addOrReplaceChild("bone2", CubeListBuilder.create(),
				PartPose.offset(-0.1959F, -7.0258F, 4.25F));

		PartDefinition bone2_r1 = bone2.addOrReplaceChild("bone2_r1", CubeListBuilder.create().texOffs(105, 108)
				.addBox(-1.35F, -0.0995F, -0.5F, 2.45F, 0.1989F, 1.0F, new CubeDeformation(0.0F)).texOffs(86, 114)
				.addBox(-1.35F, -0.5F, -0.0995F, 2.45F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.236F, 0.046F, 25.1865F, -1.9239F, 1.034F, -0.2717F));

		PartDefinition bone2_r2 = bone2.addOrReplaceChild("bone2_r2", CubeListBuilder.create().texOffs(86, 114)
				.addBox(-1.35F, -0.5F, -0.0995F, 2.45F, 1.0F, 0.1989F, new CubeDeformation(0.0F)).texOffs(105, 108)
				.addBox(-1.35F, -0.0995F, -0.5F, 2.45F, 0.1989F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.236F, 0.046F, 25.1865F, -2.3166F, 1.034F, -0.2717F));

		PartDefinition bone2_r3 = bone2.addOrReplaceChild("bone2_r3", CubeListBuilder.create().texOffs(86, 114)
				.addBox(-1.35F, -0.5F, -0.0995F, 2.45F, 1.0F, 0.1989F, new CubeDeformation(0.0F)).texOffs(105, 108)
				.addBox(-1.35F, -0.0995F, -0.5F, 2.45F, 0.1989F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.236F, 0.046F, 25.1865F, -1.5312F, 1.034F, -0.2717F));

		PartDefinition bone2_r4 = bone2.addOrReplaceChild("bone2_r4",
				CubeListBuilder.create().texOffs(105, 108).addBox(-1.35F, -0.0995F, -0.5F, 2.45F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.236F, 0.046F, 25.1865F, -2.7093F, 1.034F, -0.2717F));

		PartDefinition bone2_r5 = bone2.addOrReplaceChild("bone2_r5",
				CubeListBuilder.create().texOffs(105, 108).addBox(0.4827F, -0.243F, -0.3564F, 2.4F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.425F, -0.1F, 23.575F, 2.377F, 0.9942F, -3.067F));

		PartDefinition bone2_r6 = bone2.addOrReplaceChild("bone2_r6", CubeListBuilder.create().texOffs(105, 108)
				.addBox(0.4827F, -0.2871F, -0.4223F, 2.4F, 0.1989F, 1.0F, new CubeDeformation(0.0F)).texOffs(86, 114)
				.addBox(0.4827F, -0.6876F, -0.0218F, 2.4F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.425F, -0.1F, 23.575F, 1.9843F, 0.9942F, -3.067F));

		PartDefinition bone2_r7 = bone2.addOrReplaceChild("bone2_r7", CubeListBuilder.create().texOffs(105, 108)
				.addBox(0.4827F, -0.3025F, -0.5F, 2.4F, 0.1989F, 1.0F, new CubeDeformation(0.0F)).texOffs(86, 114)
				.addBox(0.4827F, -0.7031F, -0.0995F, 2.4F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.425F, -0.1F, 23.575F, 1.5916F, 0.9942F, -3.067F));

		PartDefinition bone2_r8 = bone2.addOrReplaceChild("bone2_r8", CubeListBuilder.create().texOffs(105, 108)
				.addBox(0.4827F, -0.2871F, -0.5777F, 2.4F, 0.1989F, 1.0F, new CubeDeformation(0.0F)).texOffs(86, 114)
				.addBox(0.4827F, -0.6876F, -0.1772F, 2.4F, 1.0F, 0.1989F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.425F, -0.1F, 23.575F, 1.1989F, 0.9942F, -3.067F));

		PartDefinition bone2_r9 = bone2.addOrReplaceChild("bone2_r9",
				CubeListBuilder.create().texOffs(105, 108).addBox(0.4827F, -0.243F, -0.6436F, 2.4F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.425F, -0.1F, 23.575F, 0.8062F, 0.9942F, -3.067F));

		PartDefinition bone2_r10 = bone2.addOrReplaceChild("bone2_r10", CubeListBuilder.create().texOffs(105, 109)
				.addBox(1.2077F, -0.6876F, -0.1772F, 1.675F, 1.0F, 0.1989F, new CubeDeformation(0.0F)).texOffs(92, 114)
				.addBox(1.2077F, -0.2871F, -0.5777F, 1.675F, 0.1989F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.075F, -0.025F, 25.65F, -2.8574F, 1.5168F, -0.8529F));

		PartDefinition bone2_r11 = bone2.addOrReplaceChild("bone2_r11", CubeListBuilder.create().texOffs(105, 109)
				.addBox(1.2077F, -0.7031F, -0.0995F, 1.675F, 1.0F, 0.1989F, new CubeDeformation(0.0F)).texOffs(92, 114)
				.addBox(1.2077F, -0.3025F, -0.5F, 1.675F, 0.1989F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.075F, -0.025F, 25.65F, -2.4647F, 1.5168F, -0.8529F));

		PartDefinition bone2_r12 = bone2.addOrReplaceChild("bone2_r12", CubeListBuilder.create().texOffs(105, 109)
				.addBox(1.2077F, -0.6876F, -0.0217F, 1.675F, 1.0F, 0.1989F, new CubeDeformation(0.0F)).texOffs(92, 114)
				.addBox(1.2077F, -0.2871F, -0.4223F, 1.675F, 0.1989F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.075F, -0.025F, 25.65F, -2.072F, 1.5168F, -0.8529F));

		PartDefinition bone2_r13 = bone2.addOrReplaceChild("bone2_r13",
				CubeListBuilder.create().texOffs(92, 114).addBox(1.2077F, -0.243F, -0.6436F, 1.675F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.075F, -0.025F, 25.65F, 3.0331F, 1.5168F, -0.8529F));

		PartDefinition bone2_r14 = bone2.addOrReplaceChild("bone2_r14",
				CubeListBuilder.create().texOffs(92, 114).addBox(1.2077F, -0.243F, -0.3564F, 1.675F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.075F, -0.025F, 25.65F, -1.6793F, 1.5168F, -0.8529F));

		PartDefinition bone2_r15 = bone2.addOrReplaceChild("bone2_r15",
				CubeListBuilder.create().texOffs(105, 108).addBox(-1.35F, -0.0995F, -0.5F, 2.45F, 0.1989F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.236F, 0.046F, 25.1865F, -1.1385F, 1.034F, -0.2717F));

		PartDefinition leftArm = bone8.addOrReplaceChild("leftArm", CubeListBuilder.create(),
				PartPose.offset(-5.0F, -22.0F, 0.0F));

		PartDefinition bone4 = leftArm.addOrReplaceChild("bone4",
				CubeListBuilder.create().texOffs(50, 16)
						.addBox(-1.9625F, -4.9375F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(12, 101)
						.addBox(-2.2125F, -3.1875F, -2.25F, 4.35F, 7.25F, 4.5F, new CubeDeformation(0.0F)),
				PartPose.offset(-1.0375F, 1.9375F, 0.0F));

		PartDefinition bone3 = bone4.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(32, 56)
				.addBox(-1.9625F, -1.5625F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(68, 4)
				.addBox(-2.0375F, -0.5625F, -1.75F, 2.45F, 3.15F, 0.75F, new CubeDeformation(0.0F)).texOffs(68, 4)
				.addBox(-2.0375F, -0.5625F, -0.8F, 2.45F, 3.15F, 0.75F, new CubeDeformation(0.0F)).texOffs(68, 4)
				.addBox(-2.0375F, -0.5625F, 0.075F, 2.45F, 3.15F, 0.75F, new CubeDeformation(0.0F)).texOffs(68, 4)
				.addBox(-2.0375F, -0.5625F, 1.025F, 2.45F, 3.15F, 0.75F, new CubeDeformation(0.0F)).texOffs(32, 17)
				.addBox(-2.2125F, -1.5625F, -2.25F, 4.35F, 2.25F, 4.5F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 5.625F, 0.0F));

		PartDefinition bone = leftArm.addOrReplaceChild("bone", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-2.325F, -4.825F, 4.0F, -1.5708F, 0.4363F, 1.5708F));

		PartDefinition hexadecagon = bone.addOrReplaceChild("hexadecagon", CubeListBuilder.create(),
				PartPose.offset(-0.4612F, -0.2516F, -0.7881F));

		PartDefinition hexadecagon_r1 = hexadecagon.addOrReplaceChild("hexadecagon_r1", CubeListBuilder.create()
				.texOffs(123, 1).addBox(-27.599F, -3.3404F, 13.3865F, 2.0F, 10.0F, 0.3978F, new CubeDeformation(0.0F))
				.texOffs(123, 0).addBox(-26.7979F, -3.3404F, 12.5854F, 0.3978F, 10.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(15.4075F, -5.0493F, 26.0305F, 2.09F, -0.7425F, -1.0351F));

		PartDefinition hexadecagon_r2 = hexadecagon.addOrReplaceChild("hexadecagon_r2", CubeListBuilder.create()
				.texOffs(123, 0).addBox(-30.7732F, -3.3404F, 2.1734F, 2.0F, 10.0F, 0.3978F, new CubeDeformation(0.0F))
				.texOffs(123, 0).addBox(-29.9721F, -3.3404F, 1.3723F, 0.3978F, 10.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(15.4075F, -5.0493F, 26.0305F, 1.6937F, -0.8704F, -0.4935F));

		PartDefinition hexadecagon_r3 = hexadecagon.addOrReplaceChild("hexadecagon_r3", CubeListBuilder.create()
				.texOffs(123, 0).addBox(-29.4147F, -3.3404F, -9.4009F, 2.0F, 10.0F, 0.3978F, new CubeDeformation(0.0F))
				.texOffs(123, 0).addBox(-28.6136F, -3.3404F, -10.202F, 0.3978F, 10.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(15.4075F, -5.0493F, 26.0305F, 1.2401F, -0.8281F, 0.1028F));

		PartDefinition hexadecagon_r4 = hexadecagon.addOrReplaceChild("hexadecagon_r4",
				CubeListBuilder.create().texOffs(120, 0).addBox(-19.5743F, -3.3404F, 21.7303F, 0.3978F, 10.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(15.4075F, -5.0493F, 26.0305F, 2.3213F, -0.5061F, -1.4248F));

		PartDefinition hexadecagon_r5 = hexadecagon.addOrReplaceChild("hexadecagon_r5",
				CubeListBuilder.create().texOffs(123, 0).addBox(-22.9292F, -3.3404F, -20.3754F, 0.3978F, 10.0F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(15.4075F, -5.0493F, 26.0305F, 0.9223F, -0.6391F, 0.5706F));

		PartDefinition hexadecagon2 = hexadecagon.addOrReplaceChild("hexadecagon2", CubeListBuilder.create(),
				PartPose.offset(14.4461F, -13.7605F, 49.9381F));

		PartDefinition hexadecagon2_r1 = hexadecagon2.addOrReplaceChild("hexadecagon2_r1", CubeListBuilder.create()
				.texOffs(121, 2).addBox(-1.0075F, 7.8F, -0.3491F, 2.5F, 1.0F, 0.4973F, new CubeDeformation(0.0F))
				.texOffs(117, 0).addBox(-0.0061F, 7.8F, -1.3505F, 0.4973F, 1.0F, 2.5F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.3704F, 12.7122F, -54.6657F, 2.09F, -0.7425F, -1.0351F));

		PartDefinition hexadecagon2_r2 = hexadecagon2.addOrReplaceChild("hexadecagon2_r2",
				CubeListBuilder.create().texOffs(114, 28).addBox(-0.501F, -0.0193F, -0.1986F, 1.0F, 0.8F, 0.3973F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(9.0005F, 6.6694F, -69.65F, 1.66F, -0.4798F, -0.4406F));

		PartDefinition hexadecagon2_r3 = hexadecagon2.addOrReplaceChild("hexadecagon2_r3",
				CubeListBuilder.create().texOffs(115, 29).addBox(-0.241F, -0.4694F, -0.1986F, 0.425F, 1.0F, 0.3973F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(9.0005F, 6.6694F, -69.65F, -2.3004F, -1.452F, -2.8149F));

		PartDefinition hexadecagon2_r4 = hexadecagon2.addOrReplaceChild("hexadecagon2_r4",
				CubeListBuilder.create().texOffs(115, 26).addBox(-0.5185F, -0.5199F, -0.1986F, 0.5F, 0.5F, 0.3973F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(9.0005F, 6.6694F, -69.65F, 1.8296F, -1.257F, -0.6461F));

		PartDefinition hexadecagon2_r5 = hexadecagon2.addOrReplaceChild("hexadecagon2_r5", CubeListBuilder.create()
				.texOffs(105, 26).addBox(-0.5375F, -24.4F, -0.2486F, 0.55F, 32.2F, 0.4973F, new CubeDeformation(0.0F))
				.texOffs(112, 26).addBox(-0.4875F, -23.2F, -0.1986F, 1.5F, 31.0F, 0.3973F, new CubeDeformation(0.0F))
				.texOffs(121, 2).addBox(-0.9875F, 7.8F, -0.2486F, 2.5F, 1.0F, 0.4973F, new CubeDeformation(0.0F))
				.texOffs(117, 0).addBox(0.0139F, 7.8F, -1.25F, 0.4973F, 1.0F, 2.5F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.3704F, 12.7122F, -54.6657F, 1.6937F, -0.8704F, -0.4935F));

		PartDefinition hexadecagon2_r6 = hexadecagon2.addOrReplaceChild("hexadecagon2_r6", CubeListBuilder.create()
				.texOffs(121, 2).addBox(-1.0075F, 7.8F, -0.1482F, 2.5F, 1.0F, 0.4973F, new CubeDeformation(0.0F))
				.texOffs(117, 0).addBox(-0.0061F, 7.8F, -1.1496F, 0.4973F, 1.0F, 2.5F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.3704F, 12.7122F, -54.6657F, 1.2401F, -0.8281F, 0.1028F));

		PartDefinition hexadecagon2_r7 = hexadecagon2.addOrReplaceChild("hexadecagon2_r7",
				CubeListBuilder.create().texOffs(117, 0).addBox(-0.063F, 7.8F, -1.4356F, 0.4973F, 1.0F, 2.5F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.3704F, 12.7122F, -54.6657F, 2.3213F, -0.5061F, -1.4248F));

		PartDefinition hexadecagon2_r8 = hexadecagon2.addOrReplaceChild("hexadecagon2_r8",
				CubeListBuilder.create().texOffs(117, 0).addBox(-0.063F, 7.8F, -1.0644F, 0.4973F, 1.0F, 2.5F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.3704F, 12.7122F, -54.6657F, 0.9223F, -0.6391F, 0.5706F));

		PartDefinition hexadecagon3 = hexadecagon.addOrReplaceChild("hexadecagon3", CubeListBuilder.create(),
				PartPose.offset(14.4911F, -4.4787F, 26.9381F));

		PartDefinition hexadecagon3_r1 = hexadecagon3.addOrReplaceChild("hexadecagon3_r1", CubeListBuilder.create()
				.texOffs(120, 4).addBox(-28.099F, -3.8404F, 13.287F, 3.0F, 0.5F, 0.5967F, new CubeDeformation(0.0F))
				.texOffs(120, 0).addBox(-26.8974F, -3.8404F, 12.0854F, 0.5967F, 0.5F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.9165F, -0.5706F, -0.9076F, 2.09F, -0.7425F, -1.0351F));

		PartDefinition hexadecagon3_r2 = hexadecagon3.addOrReplaceChild("hexadecagon3_r2", CubeListBuilder.create()
				.texOffs(120, 4).addBox(-31.2732F, -3.8404F, 2.0739F, 3.0F, 0.5F, 0.5967F, new CubeDeformation(0.0F))
				.texOffs(120, 0).addBox(-30.0716F, -3.8404F, 0.8723F, 0.5967F, 0.5F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.9165F, -0.5706F, -0.9076F, 1.6937F, -0.8704F, -0.4935F));

		PartDefinition hexadecagon3_r3 = hexadecagon3.addOrReplaceChild("hexadecagon3_r3", CubeListBuilder.create()
				.texOffs(120, 4).addBox(-29.9147F, -3.8404F, -9.5004F, 3.0F, 0.5F, 0.5967F, new CubeDeformation(0.0F))
				.texOffs(120, 0).addBox(-28.7131F, -3.8404F, -10.702F, 0.5967F, 0.5F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.9165F, -0.5706F, -0.9076F, 1.2401F, -0.8281F, 0.1028F));

		PartDefinition hexadecagon3_r4 = hexadecagon3.addOrReplaceChild("hexadecagon3_r4",
				CubeListBuilder.create().texOffs(120, 0).addBox(-19.6738F, -3.8404F, 21.2303F, 0.5967F, 0.5F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.9165F, -0.5706F, -0.9076F, 2.3213F, -0.5061F, -1.4248F));

		PartDefinition hexadecagon3_r5 = hexadecagon3.addOrReplaceChild("hexadecagon3_r5",
				CubeListBuilder.create().texOffs(120, 0).addBox(-23.0287F, -3.8404F, -20.8754F, 0.5967F, 0.5F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.9165F, -0.5706F, -0.9076F, 0.9223F, -0.6391F, 0.5706F));

		PartDefinition rightArm = bone8.addOrReplaceChild("rightArm",
				CubeListBuilder.create().texOffs(14, 102)
						.addBox(-1.075F, -1.25F, -2.25F, 4.325F, 7.25F, 4.5F, new CubeDeformation(0.0F)).texOffs(50, 29)
						.addBox(-1.0F, -3.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offset(5.0F, -22.0F, 0.0F));

		PartDefinition rightArm_r1 = rightArm.addOrReplaceChild("rightArm_r1",
				CubeListBuilder.create().texOffs(95, 112).addBox(-1.0405F, -0.6186F, -2.125F, 3.175F, 1.25F, 4.3F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.1894F, -2.0593F, -0.025F, 0.0F, 0.0F, 1.4399F));

		PartDefinition rightArm_r2 = rightArm.addOrReplaceChild("rightArm_r2",
				CubeListBuilder.create().texOffs(51, 8).addBox(-2.1418F, -0.6009F, -2.125F, 4.075F, 1.25F, 4.3F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.1894F, -2.0593F, -0.025F, 0.0F, 0.0F, -0.1309F));

		PartDefinition bone7 = rightArm.addOrReplaceChild("bone7", CubeListBuilder.create().texOffs(66, 1)
				.addBox(-3.4525F, -1.9694F, -2.2583F, 4.325F, 2.25F, 4.5F, new CubeDeformation(0.0F)).texOffs(32, 56)
				.addBox(-3.3775F, -1.9694F, -2.0083F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(68, 4)
				.addBox(-1.7025F, -0.9694F, -1.7583F, 2.45F, 3.15F, 0.75F, new CubeDeformation(0.0F)).texOffs(68, 4)
				.addBox(-1.7025F, -0.9694F, 0.0667F, 2.45F, 3.15F, 0.75F, new CubeDeformation(0.0F)).texOffs(68, 4)
				.addBox(-1.7025F, -0.9694F, -0.8083F, 2.45F, 3.15F, 0.75F, new CubeDeformation(0.0F)).texOffs(68, 4)
				.addBox(-1.7025F, -0.9694F, 1.0167F, 2.45F, 3.15F, 0.75F, new CubeDeformation(0.0F)),
				PartPose.offset(2.3646F, 7.9875F, 0.0083F));

		PartDefinition leftLeg = bone8.addOrReplaceChild("leftLeg",
				CubeListBuilder.create().texOffs(50, 42)
						.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 8.5F, 4.0F, new CubeDeformation(0.0F)).texOffs(32, 4)
						.addBox(-2.25F, 0.0F, -2.25F, 4.5F, 8.5F, 4.4F, new CubeDeformation(0.0F)).texOffs(94, 104)
						.addBox(-2.375F, 0.75F, -2.375F, 4.75F, 0.5F, 4.65F, new CubeDeformation(0.0F)).texOffs(96, 108)
						.addBox(-2.325F, 2.75F, -2.3F, 4.65F, 0.5F, 4.5F, new CubeDeformation(0.0F)),
				PartPose.offset(-1.9F, -12.0F, 0.0F));

		PartDefinition leftLeg_r1 = leftLeg.addOrReplaceChild("leftLeg_r1",
				CubeListBuilder.create().texOffs(97, 109).addBox(-2.35F, -9.5F, -2.3F, 0.525F, 0.5F, 3.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.175F, 12.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition leftLeg_r2 = leftLeg.addOrReplaceChild("leftLeg_r2",
				CubeListBuilder.create().texOffs(97, 109).addBox(-2.35F, -9.5F, -2.3F, 0.525F, 0.5F, 3.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.175F, 13.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition leftLeg_r3 = leftLeg.addOrReplaceChild("leftLeg_r3",
				CubeListBuilder.create().texOffs(97, 109).addBox(-2.35F, -9.5F, -2.3F, 0.525F, 0.5F, 3.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.175F, 12.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition leftLeg_r4 = leftLeg.addOrReplaceChild("leftLeg_r4",
				CubeListBuilder.create().texOffs(97, 104).addBox(-2.6F, -9.75F, -2.3F, 1.025F, 1.0F, 3.75F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.175F, 10.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition bone6 = leftLeg.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(104, 106)
				.addBox(-2.1313F, -1.3662F, -2.0525F, 4.275F, 2.05F, 4.075F, new CubeDeformation(0.0F)).texOffs(34, 33)
				.addBox(-2.0062F, -1.3162F, -2.0025F, 4.0F, 3.5F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0062F, 9.875F, -0.0063F));

		PartDefinition rightLeg = bone8.addOrReplaceChild("rightLeg", CubeListBuilder.create().texOffs(50, 55)
				.addBox(-1.925F, -4.15F, -2.625F, 4.0F, 8.5F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offset(2.475F, -7.8102F, 0.7134F));

		PartDefinition rightLeg_r1 = rightLeg.addOrReplaceChild("rightLeg_r1",
				CubeListBuilder.create().texOffs(32, 4).addBox(-2.25F, -4.25F, -2.2F, 4.5F, 8.5F, 4.4F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, -0.775F, 0.0F, 1.5708F, 0.0F));

		PartDefinition bone5 = rightLeg.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(94, 108)
				.addBox(-2.1938F, -1.3474F, -3.9297F, 4.275F, 2.05F, 4.1F, new CubeDeformation(0.0F)).texOffs(34, 33)
				.addBox(-2.0438F, -1.2974F, -3.8547F, 4.0F, 3.5F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0688F, 5.625F, 1.2687F));

		PartDefinition bone10 = partdefinition.addOrReplaceChild("bone10", CubeListBuilder.create(),
				PartPose.offsetAndRotation(3.2651F, -10.5202F, 3.5293F, 0.0F, 0.6109F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		bone8.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bone10.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {
		this.head.yRot = netHeadYaw / (180F / (float) Math.PI);
		this.head.xRot = headPitch / (180F / (float) Math.PI);
	}
}