// Made with Blockbench 5.0.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class ModelDemonAssaault<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "demonassaault"), "main");
	private final ModelPart bipedHead;
	private final ModelPart bipedBody;
	private final ModelPart bipedRightArm;
	private final ModelPart bipedLeftArm;
	private final ModelPart bipedLeftLeg;
	private final ModelPart bipedRightLeg;

	public ModelDemonAssaault(ModelPart root) {
		this.bipedHead = root.getChild("bipedHead");
		this.bipedBody = root.getChild("bipedBody");
		this.bipedRightArm = root.getChild("bipedRightArm");
		this.bipedLeftArm = root.getChild("bipedLeftArm");
		this.bipedLeftLeg = root.getChild("bipedLeftLeg");
		this.bipedRightLeg = root.getChild("bipedRightLeg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bipedHead = partdefinition.addOrReplaceChild("bipedHead",
				CubeListBuilder.create().texOffs(58, 16)
						.addBox(3.8213F, -2.6377F, -4.1944F, 1.3647F, 2.1836F, 8.6708F, new CubeDeformation(0.0F))
						.texOffs(38, 69)
						.addBox(-3.1787F, -7.5627F, -5.1944F, 6.3647F, 7.1836F, 0.6708F, new CubeDeformation(0.0F))
						.texOffs(62, 35)
						.addBox(-4.0942F, -2.6377F, 1.4739F, 7.9428F, 2.1836F, 3.0024F, new CubeDeformation(0.0F))
						.texOffs(58, 16).addBox(-5.459F, -2.6377F, -4.1944F, 1.3647F, 2.1836F, 8.6708F,
								new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r1 = bipedHead.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(62, 47).addBox(4.9989F, 1.3629F, -2.1149F, 4.3672F, 0.2729F, 3.0025F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.3927F, -0.6109F));

		PartDefinition cube_r2 = bipedHead.addOrReplaceChild("cube_r2",
				CubeListBuilder.create().texOffs(24, 57).addBox(7.2247F, 4.5392F, 0.8882F, 3.8213F, 0.273F, 2.1836F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2442F, 0.7007F, -1.112F));

		PartDefinition cube_r3 = bipedHead.addOrReplaceChild("cube_r3",
				CubeListBuilder.create().texOffs(62, 47).addBox(4.627F, 1.411F, 0.0107F, 4.3672F, 0.273F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 3.1416F, 0.2618F, -2.5307F));

		PartDefinition cube_r4 = bipedHead.addOrReplaceChild("cube_r4",
				CubeListBuilder.create().texOffs(11, 125).addBox(8.1445F, 3.556F, 0.1603F, 3.8213F, 0.2729F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -3.0761F, 0.3257F, -2.2524F));

		PartDefinition bipedBody = partdefinition.addOrReplaceChild("bipedBody",
				CubeListBuilder.create().texOffs(41, 112).addBox(-4.4218F, -1.0273F, -2.2109F, 8.8709F, 13.0F, 4.6718F,
						new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r5 = bipedBody.addOrReplaceChild("cube_r5",
				CubeListBuilder.create().texOffs(0, 0).addBox(-21.4396F, -7.3008F, -3.4566F, 17.4688F, 30.5704F,
						2.1836F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.8362F, 0.0F));

		PartDefinition cube_r6 = bipedBody.addOrReplaceChild("cube_r6",
				CubeListBuilder.create().texOffs(0, 0).addBox(-20.7335F, -7.3008F, -0.6406F, 17.4688F, 30.5704F,
						2.1836F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.3054F, 0.0F));

		PartDefinition cube_r7 = bipedBody.addOrReplaceChild("cube_r7",
				CubeListBuilder.create().texOffs(2, 53).addBox(-2.6318F, 2.4251F, 8.2051F, 5.459F, 1.9107F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.9894F, 0.2164F, -0.1669F));

		PartDefinition cube_r8 = bipedBody.addOrReplaceChild("cube_r8",
				CubeListBuilder.create().texOffs(20, 68).addBox(-2.5907F, 13.0116F, 10.5966F, 3.5484F, 1.6377F, 4.6402F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.1635F, -0.2873F, 0.0926F));

		PartDefinition cube_r9 = bipedBody.addOrReplaceChild("cube_r9",
				CubeListBuilder.create().texOffs(66, 0).addBox(-3.0312F, 6.789F, 10.4081F, 4.3672F, 1.6377F, 5.459F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.5999F, -0.2873F, 0.0926F));

		PartDefinition cube_r10 = bipedBody.addOrReplaceChild("cube_r10",
				CubeListBuilder.create().texOffs(2, 53).addBox(-5.3178F, 3.9952F, 7.9749F, 5.459F, 1.9107F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7947F, -0.1966F, -0.0046F));

		PartDefinition cube_r11 = bipedBody.addOrReplaceChild("cube_r11",
				CubeListBuilder.create().texOffs(66, 0).addBox(-1.7933F, 5.2524F, 10.7307F, 4.3672F, 1.6377F, 5.459F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7712F, 0.2164F, -0.1669F));

		PartDefinition cube_r12 = bipedBody.addOrReplaceChild("cube_r12",
				CubeListBuilder.create().texOffs(20, 68).addBox(-1.323F, 11.7869F, 11.5252F, 3.5484F, 1.6377F, 4.6402F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3349F, 0.2164F, -0.1669F));

		PartDefinition bipedRightArm = partdefinition
				.addOrReplaceChild(
						"bipedRightArm", CubeListBuilder.create().texOffs(48, 80).addBox(-2.9967F, 2.1861F, -2.6882F,
								4.6718F, 6.5508F, 4.9491F, new CubeDeformation(0.0F)),
						PartPose.offset(-5.0F, 2.0F, 0.0F));

		PartDefinition bipedLeftArm = partdefinition
				.addOrReplaceChild(
						"bipedLeftArm", CubeListBuilder.create().texOffs(47, 80).addBox(-1.6751F, 2.1861F, -2.6882F,
								4.6718F, 6.5508F, 4.9491F, new CubeDeformation(0.0F)),
						PartPose.offset(5.0F, 2.0F, 0.0F));

		PartDefinition bipedLeftLeg = partdefinition.addOrReplaceChild("bipedLeftLeg", CubeListBuilder.create()
				.texOffs(111, 0)
				.addBox(-1.8087F, 10.1373F, -5.3348F, 2.4945F, 2.1827F, 5.6127F, new CubeDeformation(0.0F))
				.texOffs(107, 35)
				.addBox(-1.8462F, 9.0771F, -1.9956F, 5.5192F, 3.1182F, 4.6773F, new CubeDeformation(0.0F))
				.texOffs(121, 0).addBox(0.7473F, 9.7631F, -6.457F, 0.7484F, 1.029F, 2.5257F, new CubeDeformation(0.0F))
				.texOffs(111, 0)
				.addBox(0.0622F, 10.2932F, -5.3348F, 2.4945F, 2.1827F, 5.6127F, new CubeDeformation(0.0F))
				.texOffs(121, 0).addBox(-1.1236F, 9.576F, -6.457F, 0.7484F, 1.029F, 2.5257F, new CubeDeformation(0.0F))
				.texOffs(107, 110).addBox(-1.9854F, -1.6965F, -2.283F, 4.5102F, 12.192F, 4.8084F,
						new CubeDeformation(0.0F)),
				PartPose.offset(2.0F, 12.0F, 0.0F));

		PartDefinition cube_r13 = bipedLeftLeg.addOrReplaceChild("cube_r13",
				CubeListBuilder.create().texOffs(115, 0).addBox(-1.2421F, 7.4375F, 3.7929F, 2.4945F, 2.4946F, 3.7418F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.5672F, 0.6109F, 0.0F));

		PartDefinition cube_r14 = bipedLeftLeg.addOrReplaceChild("cube_r14",
				CubeListBuilder.create().texOffs(115, 0)
						.addBox(0.3308F, 5.9457F, -9.8337F, 2.4945F, 2.4946F, 3.7418F, new CubeDeformation(0.0F))
						.texOffs(123, 0)
						.addBox(1.1128F, 4.9369F, -12.1488F, 0.8107F, 1.2785F, 1.2473F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.5672F, -0.6109F, 0.0F));

		PartDefinition cube_r15 = bipedLeftLeg.addOrReplaceChild("cube_r15",
				CubeListBuilder.create().texOffs(111, 0)
						.addBox(0.3344F, 10.2932F, -5.0858F, 2.4945F, 2.1827F, 5.6127F, new CubeDeformation(0.0F))
						.texOffs(121, 0)
						.addBox(1.121F, 10.1997F, -6.6177F, 0.7484F, 1.029F, 2.5257F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.6109F, 0.0F));

		PartDefinition cube_r16 = bipedLeftLeg.addOrReplaceChild("cube_r16",
				CubeListBuilder.create().texOffs(115, 0)
						.addBox(-1.8123F, 6.0548F, -10.1984F, 2.4945F, 2.4945F, 3.7418F, new CubeDeformation(0.0F))
						.texOffs(123, 0)
						.addBox(-1.1318F, 4.4973F, -11.6782F, 0.8107F, 1.2784F, 1.2473F, new CubeDeformation(0.0F))
						.texOffs(115, 0)
						.addBox(0.0586F, 5.7065F, -9.9766F, 2.4945F, 2.4945F, 3.7418F, new CubeDeformation(0.0F))
						.texOffs(123, 0)
						.addBox(0.7391F, 4.655F, -11.7788F, 0.8107F, 1.2785F, 1.2473F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r17 = bipedLeftLeg.addOrReplaceChild("cube_r17",
				CubeListBuilder.create().texOffs(123, 2)
						.addBox(-0.954F, -2.9004F, -13.6709F, 0.4677F, 0.8419F, 1.5591F, new CubeDeformation(0.0F))
						.texOffs(123, 2)
						.addBox(0.9169F, -2.8288F, -13.8437F, 0.4677F, 0.8419F, 1.5591F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.1781F, 0.0F, 0.0F));

		PartDefinition cube_r18 = bipedLeftLeg.addOrReplaceChild("cube_r18",
				CubeListBuilder.create().texOffs(123, 2)
						.addBox(-0.8645F, -6.1511F, -13.4791F, 0.3742F, 0.5613F, 1.3408F, new CubeDeformation(0.0F))
						.texOffs(123, 2)
						.addBox(1.0064F, -6.1267F, -13.6646F, 0.3742F, 0.5613F, 1.3408F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.4399F, 0.0F, 0.0F));

		PartDefinition cube_r19 = bipedLeftLeg.addOrReplaceChild("cube_r19",
				CubeListBuilder.create().texOffs(123, 2).addBox(1.2906F, -2.8102F, -14.3085F, 0.4677F, 0.8419F, 1.5591F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.1781F, -0.6109F, 0.0F));

		PartDefinition cube_r20 = bipedLeftLeg.addOrReplaceChild("cube_r20",
				CubeListBuilder.create().texOffs(123, 2).addBox(1.3801F, -6.229F, -14.1183F, 0.3742F, 0.5613F, 1.3408F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.4399F, -0.6109F, 0.0F));

		PartDefinition cube_r21 = bipedLeftLeg.addOrReplaceChild("cube_r21",
				CubeListBuilder.create().texOffs(115, 0)
						.addBox(-1.8014F, 8.2722F, 2.7394F, 2.4946F, 2.4945F, 3.7418F, new CubeDeformation(0.0F))
						.texOffs(115, 0)
						.addBox(0.0695F, 8.1559F, 2.6653F, 2.4945F, 2.4945F, 3.7418F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r22 = bipedLeftLeg.addOrReplaceChild("cube_r22",
				CubeListBuilder.create().texOffs(115, 0)
						.addBox(0.6209F, 5.9448F, -9.8352F, 2.4945F, 2.4945F, 3.7418F, new CubeDeformation(0.0F))
						.texOffs(123, 0)
						.addBox(1.6085F, 4.7588F, -11.6159F, 0.8107F, 1.2785F, 1.2473F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.5672F, -0.1745F, 0.0F));

		PartDefinition cube_r23 = bipedLeftLeg.addOrReplaceChild("cube_r23",
				CubeListBuilder.create().texOffs(115, 0).addBox(0.9389F, 8.0522F, 2.8282F, 2.4946F, 2.4945F, 3.7418F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.5672F, -0.1745F, 0.0F));

		PartDefinition cube_r24 = bipedLeftLeg.addOrReplaceChild("cube_r24",
				CubeListBuilder.create().texOffs(111, 0)
						.addBox(0.6245F, 10.2932F, -5.0875F, 2.4945F, 2.1827F, 5.6127F, new CubeDeformation(0.0F))
						.texOffs(121, 0)
						.addBox(1.6167F, 9.7631F, -6.2639F, 0.7484F, 1.029F, 2.5257F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r25 = bipedLeftLeg.addOrReplaceChild("cube_r25",
				CubeListBuilder.create().texOffs(123, 2).addBox(1.7863F, -2.6503F, -13.7698F, 0.4677F, 0.8419F, 1.5591F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.1781F, -0.1745F, 0.0F));

		PartDefinition cube_r26 = bipedLeftLeg.addOrReplaceChild("cube_r26",
				CubeListBuilder.create().texOffs(123, 2).addBox(1.8758F, -5.9352F, -13.6393F, 0.3742F, 0.5613F, 1.3408F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.4399F, -0.1745F, 0.0F));

		PartDefinition bipedRightLeg = partdefinition.addOrReplaceChild("bipedRightLeg", CubeListBuilder.create()
				.texOffs(111, 0)
				.addBox(-2.7978F, 10.1373F, -5.3348F, 2.4945F, 2.1827F, 5.6127F, new CubeDeformation(0.0F))
				.texOffs(107, 0)
				.addBox(-2.8353F, 9.0771F, -1.9956F, 5.5192F, 3.1182F, 4.6773F, new CubeDeformation(0.0F))
				.texOffs(121, 0).addBox(-0.2418F, 9.7631F, -6.457F, 0.7484F, 1.029F, 2.5257F, new CubeDeformation(0.0F))
				.texOffs(111, 0)
				.addBox(-0.9269F, 10.2932F, -5.3348F, 2.4945F, 2.1827F, 5.6127F, new CubeDeformation(0.0F))
				.texOffs(121, 0).addBox(-2.1127F, 9.576F, -6.457F, 0.7484F, 1.029F, 2.5257F, new CubeDeformation(0.0F))
				.texOffs(107, 110).addBox(-2.44F, -1.6965F, -2.283F, 4.5102F, 12.192F, 4.8084F,
						new CubeDeformation(0.0F)),
				PartPose.offset(-2.0F, 12.0F, 0.0F));

		PartDefinition cube_r27 = bipedRightLeg.addOrReplaceChild("cube_r27",
				CubeListBuilder.create().texOffs(115, 0).addBox(-2.045F, 7.7531F, 3.3008F, 2.4945F, 2.4946F, 3.7418F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.5672F, 0.6109F, 0.0F));

		PartDefinition cube_r28 = bipedRightLeg.addOrReplaceChild("cube_r28",
				CubeListBuilder.create().texOffs(115, 0)
						.addBox(-2.0559F, 6.2383F, -9.3276F, 2.4946F, 2.4945F, 3.7418F, new CubeDeformation(0.0F))
						.texOffs(123, 0)
						.addBox(-1.274F, 5.2295F, -11.6427F, 0.8107F, 1.2785F, 1.2473F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.5672F, 0.6109F, 0.0F));

		PartDefinition cube_r29 = bipedRightLeg.addOrReplaceChild("cube_r29",
				CubeListBuilder.create().texOffs(111, 0)
						.addBox(-2.0524F, 10.2932F, -4.5381F, 2.4945F, 2.1827F, 5.6127F, new CubeDeformation(0.0F))
						.texOffs(121, 0)
						.addBox(-1.2658F, 10.1997F, -6.07F, 0.7484F, 1.029F, 2.5257F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.6109F, 0.0F));

		PartDefinition cube_r30 = bipedRightLeg.addOrReplaceChild("cube_r30",
				CubeListBuilder.create().texOffs(115, 0)
						.addBox(-2.8014F, 5.6525F, -9.899F, 2.4945F, 2.4945F, 3.7418F, new CubeDeformation(0.0F))
						.texOffs(123, 0)
						.addBox(-2.1209F, 4.4956F, -11.634F, 0.8107F, 1.2784F, 1.2473F, new CubeDeformation(0.0F))
						.texOffs(115, 0)
						.addBox(-0.9305F, 5.8102F, -9.9995F, 2.4946F, 2.4945F, 3.7418F, new CubeDeformation(0.0F))
						.texOffs(123, 0)
						.addBox(-0.25F, 4.6533F, -11.7346F, 0.8107F, 1.2785F, 1.2473F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r31 = bipedRightLeg.addOrReplaceChild("cube_r31",
				CubeListBuilder.create().texOffs(123, 2)
						.addBox(-1.9431F, -2.8772F, -13.5861F, 0.4677F, 0.8419F, 1.5591F, new CubeDeformation(0.0F))
						.texOffs(123, 2)
						.addBox(-0.0722F, -2.8056F, -13.759F, 0.4677F, 0.8419F, 1.5591F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.1781F, 0.0F, 0.0F));

		PartDefinition cube_r32 = bipedRightLeg.addOrReplaceChild("cube_r32",
				CubeListBuilder.create().texOffs(123, 2)
						.addBox(-1.8536F, -6.1107F, -13.383F, 0.3742F, 0.5613F, 1.3408F, new CubeDeformation(0.0F))
						.texOffs(123, 2)
						.addBox(0.0173F, -6.0863F, -13.5685F, 0.3742F, 0.5613F, 1.3408F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.4399F, 0.0F, 0.0F));

		PartDefinition cube_r33 = bipedRightLeg.addOrReplaceChild("cube_r33",
				CubeListBuilder.create().texOffs(123, 2).addBox(-1.0961F, -2.281F, -14.0142F, 0.4677F, 0.8419F, 1.5591F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.1781F, 0.6109F, 0.0F));

		PartDefinition cube_r34 = bipedRightLeg.addOrReplaceChild("cube_r34",
				CubeListBuilder.create().texOffs(123, 2).addBox(-1.0067F, -5.6456F, -13.9507F, 0.3742F, 0.5613F,
						1.3408F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.4399F, 0.6109F, 0.0F));

		PartDefinition cube_r35 = bipedRightLeg.addOrReplaceChild("cube_r35",
				CubeListBuilder.create().texOffs(115, 0)
						.addBox(-2.7905F, 8.0233F, 2.5284F, 2.4946F, 2.4946F, 3.7418F, new CubeDeformation(0.0F))
						.texOffs(115, 0)
						.addBox(-0.9196F, 8.1811F, 2.6289F, 2.4945F, 2.4946F, 3.7418F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r36 = bipedRightLeg.addOrReplaceChild("cube_r36",
				CubeListBuilder.create().texOffs(115, 0)
						.addBox(-0.3581F, 6.032F, -9.6515F, 2.4946F, 2.4945F, 3.7418F, new CubeDeformation(0.0F))
						.texOffs(123, 0)
						.addBox(0.6295F, 4.846F, -11.4322F, 0.8107F, 1.2785F, 1.2473F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.5672F, -0.1745F, 0.0F));

		PartDefinition cube_r37 = bipedRightLeg.addOrReplaceChild("cube_r37",
				CubeListBuilder.create().texOffs(115, 0).addBox(-0.0401F, 7.9885F, 2.9312F, 2.4946F, 2.4946F, 3.7418F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.5672F, -0.1745F, 0.0F));

		PartDefinition cube_r38 = bipedRightLeg.addOrReplaceChild("cube_r38",
				CubeListBuilder.create().texOffs(111, 0)
						.addBox(-0.3545F, 10.2932F, -4.9222F, 2.4945F, 2.1827F, 5.6127F, new CubeDeformation(0.0F))
						.texOffs(121, 0)
						.addBox(0.6377F, 9.7631F, -6.0986F, 0.7484F, 1.029F, 2.5257F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r39 = bipedRightLeg.addOrReplaceChild("cube_r39",
				CubeListBuilder.create().texOffs(123, 2).addBox(0.8073F, -2.4744F, -13.6218F, 0.4677F, 0.8419F, 1.5591F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.1781F, -0.1745F, 0.0F));

		PartDefinition cube_r40 = bipedRightLeg.addOrReplaceChild("cube_r40",
				CubeListBuilder.create().texOffs(124, 0).addBox(0.8968F, -5.7308F, -13.5217F, 0.3742F, 0.5613F, 1.3408F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.4399F, -0.1745F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		bipedHead.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bipedBody.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bipedRightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bipedLeftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bipedLeftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bipedRightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}