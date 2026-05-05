// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modelbluedemonfirst<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "bluedemonfirst"), "main");
	private final ModelPart bone12;
	private final ModelPart body;
	private final ModelPart bone3;
	private final ModelPart bone10;
	private final ModelPart bone6;
	private final ModelPart bone5;
	private final ModelPart bone;
	private final ModelPart bone7;
	private final ModelPart bone13;
	private final ModelPart bone14;
	private final ModelPart bone19;
	private final ModelPart bone21;
	private final ModelPart bone20;
	private final ModelPart bone11;
	private final ModelPart bone8;
	private final ModelPart bone27;
	private final ModelPart bone22;
	private final ModelPart bone23;
	private final ModelPart bone24;
	private final ModelPart bone25;
	private final ModelPart bone26;
	private final ModelPart bone9;
	private final ModelPart bone28;
	private final ModelPart bone29;
	private final ModelPart bone30;
	private final ModelPart bone32;
	private final ModelPart bone31;
	private final ModelPart bone33;
	private final ModelPart head2;
	private final ModelPart bone55;
	private final ModelPart RArm;
	private final ModelPart bone34;
	private final ModelPart bone36;
	private final ModelPart bone38;
	private final ModelPart bone39;
	private final ModelPart bone40;
	private final ModelPart bone41;
	private final ModelPart bone43;
	private final ModelPart bone42;
	private final ModelPart bone44;
	private final ModelPart bone45;
	private final ModelPart bone46;
	private final ModelPart bone48;
	private final ModelPart bone53;
	private final ModelPart bone52;
	private final ModelPart bone50;
	private final ModelPart bone51;
	private final ModelPart bone49;
	private final ModelPart Lleg;
	private final ModelPart bone2;
	private final ModelPart LeftArm2;
	private final ModelPart RLeg;
	private final ModelPart RightArm2;
	private final ModelPart bone4;

	public Modelbluedemonfirst(ModelPart root) {
		this.bone12 = root.getChild("bone12");
		this.body = this.bone12.getChild("body");
		this.bone3 = this.body.getChild("bone3");
		this.bone10 = this.bone3.getChild("bone10");
		this.bone6 = this.bone3.getChild("bone6");
		this.bone5 = this.bone3.getChild("bone5");
		this.bone = this.body.getChild("bone");
		this.bone7 = this.bone.getChild("bone7");
		this.bone13 = this.bone7.getChild("bone13");
		this.bone14 = this.bone13.getChild("bone14");
		this.bone19 = this.bone14.getChild("bone19");
		this.bone21 = this.bone19.getChild("bone21");
		this.bone20 = this.bone21.getChild("bone20");
		this.bone11 = this.bone20.getChild("bone11");
		this.bone8 = this.bone.getChild("bone8");
		this.bone27 = this.bone8.getChild("bone27");
		this.bone22 = this.bone27.getChild("bone22");
		this.bone23 = this.bone22.getChild("bone23");
		this.bone24 = this.bone23.getChild("bone24");
		this.bone25 = this.bone24.getChild("bone25");
		this.bone26 = this.bone25.getChild("bone26");
		this.bone9 = this.bone.getChild("bone9");
		this.bone28 = this.bone9.getChild("bone28");
		this.bone29 = this.bone28.getChild("bone29");
		this.bone30 = this.bone29.getChild("bone30");
		this.bone32 = this.bone30.getChild("bone32");
		this.bone31 = this.bone32.getChild("bone31");
		this.bone33 = this.bone31.getChild("bone33");
		this.head2 = this.body.getChild("head2");
		this.bone55 = this.body.getChild("bone55");
		this.RArm = this.bone55.getChild("RArm");
		this.bone34 = this.RArm.getChild("bone34");
		this.bone36 = this.bone34.getChild("bone36");
		this.bone38 = this.bone36.getChild("bone38");
		this.bone39 = this.bone38.getChild("bone39");
		this.bone40 = this.bone39.getChild("bone40");
		this.bone41 = this.RArm.getChild("bone41");
		this.bone43 = this.bone41.getChild("bone43");
		this.bone42 = this.bone43.getChild("bone42");
		this.bone44 = this.bone42.getChild("bone44");
		this.bone45 = this.bone44.getChild("bone45");
		this.bone46 = this.bone45.getChild("bone46");
		this.bone48 = this.RArm.getChild("bone48");
		this.bone53 = this.bone48.getChild("bone53");
		this.bone52 = this.bone53.getChild("bone52");
		this.bone50 = this.bone52.getChild("bone50");
		this.bone51 = this.bone50.getChild("bone51");
		this.bone49 = this.bone51.getChild("bone49");
		this.Lleg = this.bone12.getChild("Lleg");
		this.bone2 = this.Lleg.getChild("bone2");
		this.LeftArm2 = this.Lleg.getChild("LeftArm2");
		this.RLeg = this.bone12.getChild("RLeg");
		this.RightArm2 = this.RLeg.getChild("RightArm2");
		this.bone4 = this.RLeg.getChild("bone4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone12 = partdefinition.addOrReplaceChild("bone12", CubeListBuilder.create(),
				PartPose.offsetAndRotation(0.0F, 23.0F, 2.0F, 3.0543F, 0.0F, 3.1416F));

		PartDefinition body = bone12.addOrReplaceChild("body", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-1.3824F, -46.4779F, -4.2662F, 0.1309F, 0.0F, 0.0F));

		PartDefinition bone3 = body.addOrReplaceChild("bone3", CubeListBuilder.create().texOffs(0, 53)
				.addBox(-4.0617F, 4.9981F, -2.3535F, 6.9443F, 6.9443F, 3.4621F, new CubeDeformation(0.0F))
				.texOffs(52, 0)
				.addBox(-5.3276F, 8.1683F, -3.7469F, 9.3061F, 3.8852F, 4.3533F, new CubeDeformation(0.0F))
				.texOffs(44, 42)
				.addBox(-5.0196F, 3.6604F, -4.7092F, 8.7451F, 6.0412F, 4.8483F, new CubeDeformation(0.0F))
				.texOffs(64, 70).addBox(-4.2105F, 3.2534F, -4.7092F, 7.0F, 0.3542F, 4.8483F, new CubeDeformation(0.0F))
				.texOffs(20, 48)
				.addBox(-4.5488F, 10.9918F, -3.2232F, 7.8035F, 9.0407F, 3.387F, new CubeDeformation(0.0F))
				.texOffs(82, 75).addBox(-0.2085F, 4.755F, -1.113F, 4.9239F, 3.7664F, 3.0339F, new CubeDeformation(0.0F))
				.texOffs(24, 81).addBox(-6.1345F, 4.755F, -1.234F, 5.0534F, 3.7664F, 3.1516F,
						new CubeDeformation(0.0F)),
				PartPose.offset(0.7588F, -0.3136F, -0.1421F));

		PartDefinition bone3_r1 = bone3.addOrReplaceChild("bone3_r1",
				CubeListBuilder.create().texOffs(20, 101).addBox(62.9271F, -6.8554F, -18.6933F, 0.8239F, 0.9365F,
						3.0602F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-57.8677F, 19.6353F, -37.7211F, 1.9075F, -0.6137F, -0.5839F));

		PartDefinition bone3_r2 = bone3.addOrReplaceChild("bone3_r2",
				CubeListBuilder.create().texOffs(100, 100).addBox(58.6575F, -28.247F, -13.5828F, 0.8239F, 0.9365F,
						3.0602F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-57.8677F, 19.6353F, -37.7211F, 1.9309F, -0.9712F, -0.6376F));

		PartDefinition bone3_r3 = bone3.addOrReplaceChild("bone3_r3",
				CubeListBuilder.create().texOffs(100, 62).addBox(-0.4751F, -67.1071F, 1.0296F, 0.8239F, 0.9365F,
						3.0602F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-57.8677F, 19.6353F, -37.7211F, -1.0586F, -0.8997F, 2.3132F));

		PartDefinition bone3_r4 = bone3.addOrReplaceChild("bone3_r4",
				CubeListBuilder.create().texOffs(28, 101).addBox(-22.9423F, -63.1803F, -0.9237F, 0.8239F, 0.9365F,
						3.0602F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-57.8677F, 19.6353F, -37.7211F, -1.146F, -0.5491F, 2.4201F));

		PartDefinition bone3_r5 = bone3.addOrReplaceChild("bone3_r5",
				CubeListBuilder.create().texOffs(100, 96).addBox(31.1209F, -59.0759F, -4.8745F, 0.8239F, 0.9365F,
						3.0602F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-57.8677F, 19.6353F, -37.7211F, -1.5074F, -1.4785F, 2.765F));

		PartDefinition bone3_r6 = bone3.addOrReplaceChild("bone3_r6",
				CubeListBuilder.create().texOffs(0, 63).addBox(-2.8837F, 8.7205F, -3.1712F, 5.9243F, 5.0941F, 4.1329F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.5676F, -5.7599F, 4.3929F, -0.4363F, 0.0F, 0.0F));

		PartDefinition bone3_r7 = bone3.addOrReplaceChild("bone3_r7",
				CubeListBuilder.create().texOffs(88, 90).addBox(-1.7837F, 6.6268F, -1.2302F, 3.5043F, 3.3341F, 3.0769F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.5676F, -5.7599F, 4.3929F, -0.6109F, 0.0F, 0.0F));

		PartDefinition bone3_r8 = bone3.addOrReplaceChild("bone3_r8",
				CubeListBuilder.create().texOffs(20, 60).addBox(-2.2214F, -5.3104F, -0.9018F, 6.2028F, 8.1008F, 3.5636F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.4799F, 16.8003F, -2.1512F, -0.0436F, 0.0F, 0.0F));

		PartDefinition bone3_r9 = bone3.addOrReplaceChild("bone3_r9",
				CubeListBuilder.create().texOffs(44, 30).addBox(-2.4999F, -6.8986F, -2.1645F, 7.1787F, 6.0588F, 6.1038F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.0254F, 10.7725F, -2.5079F, 0.0F, 0.0F, -0.2618F));

		PartDefinition bone3_r10 = bone3.addOrReplaceChild("bone3_r10",
				CubeListBuilder.create().texOffs(44, 30).mirror()
						.addBox(-2.7347F, -7.2567F, -2.2807F, 7.1787F, 6.0478F, 6.1258F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offsetAndRotation(2.6535F, 10.7075F, -2.4137F, 0.0F, 0.0F, 0.2618F));

		PartDefinition bone10 = bone3.addOrReplaceChild("bone10", CubeListBuilder.create(),
				PartPose.offset(1.9171F, 1.433F, -6.7788F));

		PartDefinition bone6 = bone3.addOrReplaceChild("bone6", CubeListBuilder.create(),
				PartPose.offset(2.7971F, 1.433F, -6.7788F));

		PartDefinition bone5 = bone3.addOrReplaceChild("bone5", CubeListBuilder.create(),
				PartPose.offsetAndRotation(1.3624F, 12.9728F, -1.0616F, 3.1416F, 0.0F, 0.0F));

		PartDefinition bone5_r1 = bone5.addOrReplaceChild("bone5_r1",
				CubeListBuilder.create().texOffs(88, 102).addBox(-6.7721F, 4.2849F, 3.8097F, 1.0004F, 2.127F, 1.6478F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.8421F, 6.9878F, 0.5129F, -1.7743F, 0.8252F, 2.0421F));

		PartDefinition bone = body.addOrReplaceChild("bone", CubeListBuilder.create(),
				PartPose.offset(-7.962F, 6.9615F, -1.6888F));

		PartDefinition bone3_r11 = bone.addOrReplaceChild("bone3_r11", CubeListBuilder.create().texOffs(64, 75)
				.addBox(-4.6691F, 39.96F, -4.0647F, 5.0887F, 2.6488F, 3.9918F, new CubeDeformation(0.0F)).texOffs(0, 72)
				.addBox(-2.1771F, 39.9497F, -4.2872F, 5.9687F, 3.6388F, 4.3218F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-44.3124F, 20.1635F, 3.3633F, -0.0095F, 0.216F, -1.6135F));

		PartDefinition bone3_r12 = bone.addOrReplaceChild("bone3_r12",
				CubeListBuilder.create().texOffs(48, 24).addBox(8.0976F, 39.3849F, -4.9999F, 10.0387F, 2.9788F, 3.0018F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-44.3124F, 20.1635F, 3.3633F, 0.0188F, 0.0408F, -1.4828F));

		PartDefinition bone3_r13 = bone.addOrReplaceChild("bone3_r13",
				CubeListBuilder.create().texOffs(40, 63).addBox(15.5891F, 34.0397F, -1.7555F, 7.1787F, 2.9788F, 4.3218F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-40.9209F, 7.6522F, -0.2365F, 0.0167F, 0.0403F, -1.1778F));

		PartDefinition bone7 = bone.addOrReplaceChild("bone7", CubeListBuilder.create(),
				PartPose.offset(-3.258F, 24.5706F, 4.1668F));

		PartDefinition bone13 = bone7.addOrReplaceChild("bone13", CubeListBuilder.create(),
				PartPose.offset(0.0104F, 0.8709F, 0.3133F));

		PartDefinition bone14 = bone13.addOrReplaceChild("bone14", CubeListBuilder.create(),
				PartPose.offset(0.0128F, 1.001F, 0.3578F));

		PartDefinition RArm_r1 = bone14.addOrReplaceChild("RArm_r1",
				CubeListBuilder.create().texOffs(0, 0).addBox(1.9715F, -41.6929F, -0.5856F, 8.0F, 1.4379F, 1.3565F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-41.0776F, -6.279F, -1.4747F, 0.0246F, -0.3296F, 1.5519F));

		PartDefinition bone19 = bone14.addOrReplaceChild("bone19", CubeListBuilder.create(),
				PartPose.offset(0.0208F, 1.7419F, 0.6267F));

		PartDefinition bone21 = bone19.addOrReplaceChild("bone21", CubeListBuilder.create(),
				PartPose.offset(0.0929F, 0.8537F, 0.3389F));

		PartDefinition RightFinger79_r1 = bone21.addOrReplaceChild("RightFinger79_r1",
				CubeListBuilder.create().texOffs(87, 18).addBox(-22.8986F, 35.266F, -5.0791F, 1.3362F, 0.7588F, 0.8494F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-41.1913F, -8.8746F, -2.4403F, -0.0878F, 0.4436F, -1.9409F));

		PartDefinition bone20 = bone21.addOrReplaceChild("bone20", CubeListBuilder.create(),
				PartPose.offset(0.4517F, 0.6343F, 0.3582F));

		PartDefinition RightFinger79_r2 = bone20.addOrReplaceChild("RightFinger79_r2",
				CubeListBuilder.create().texOffs(87, 18).addBox(-33.3426F, 26.9757F, -4.9494F, 1.136F, 0.5322F, 0.6228F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-41.6431F, -9.5089F, -2.7984F, -0.2236F, 0.3957F, -2.2715F));

		PartDefinition bone11 = bone20.addOrReplaceChild("bone11", CubeListBuilder.create(),
				PartPose.offset(0.5689F, 0.4958F, 0.3002F));

		PartDefinition RightFinger79_r3 = bone11.addOrReplaceChild("RightFinger79_r3",
				CubeListBuilder.create().texOffs(87, 18).addBox(-40.8186F, 15.7994F, -4.8334F, 1.136F, 0.3872F, 0.4216F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-42.212F, -10.0047F, -3.0986F, -0.3328F, 0.3111F, -2.5846F));

		PartDefinition bone8 = bone.addOrReplaceChild("bone8", CubeListBuilder.create(),
				PartPose.offset(-2.8425F, 28.1382F, 3.1408F));

		PartDefinition bone27 = bone8.addOrReplaceChild("bone27", CubeListBuilder.create(),
				PartPose.offset(-0.3426F, -3.3549F, -0.9591F));

		PartDefinition bone22 = bone27.addOrReplaceChild("bone22", CubeListBuilder.create(),
				PartPose.offset(0.0063F, 0.2668F, 0.0663F));

		PartDefinition RArm_r2 = bone22.addOrReplaceChild("RArm_r2",
				CubeListBuilder.create().texOffs(0, 0).addBox(2.0808F, -41.7919F, -1.5896F, 8.0F, 1.4379F, 1.3565F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-41.1335F, -4.8866F, 1.1153F, 0.0385F, -0.2433F, 1.5473F));

		PartDefinition bone23 = bone22.addOrReplaceChild("bone23", CubeListBuilder.create(),
				PartPose.offset(0.0606F, 3.5784F, 0.9489F));

		PartDefinition bone24 = bone23.addOrReplaceChild("bone24", CubeListBuilder.create(),
				PartPose.offset(0.098F, 0.8795F, 0.263F));

		PartDefinition RightFinger79_r4 = bone24.addOrReplaceChild("RightFinger79_r4",
				CubeListBuilder.create().texOffs(87, 18).addBox(-22.8937F, 35.2767F, -6.0707F, 1.3362F, 0.7588F,
						0.8494F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-41.2921F, -9.3445F, -0.0965F, -0.0697F, 0.3579F, -1.9345F));

		PartDefinition bone25 = bone24.addOrReplaceChild("bone25", CubeListBuilder.create(),
				PartPose.offset(0.4571F, 0.6621F, 0.2955F));

		PartDefinition RightFinger79_r5 = bone25.addOrReplaceChild("RightFinger79_r5",
				CubeListBuilder.create().texOffs(87, 18).addBox(-33.3411F, 26.9873F, -5.941F, 1.136F, 0.5322F, 0.6228F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-41.7493F, -10.0066F, -0.392F, -0.1774F, 0.3199F, -2.256F));

		PartDefinition bone26 = bone25.addOrReplaceChild("bone26", CubeListBuilder.create(),
				PartPose.offset(0.5734F, 0.519F, 0.2479F));

		PartDefinition RightFinger79_r6 = bone26.addOrReplaceChild("RightFinger79_r6",
				CubeListBuilder.create().texOffs(87, 18).addBox(-40.8207F, 15.811F, -5.825F, 1.136F, 0.3872F, 0.4215F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-42.3227F, -10.5256F, -0.6399F, -0.2658F, 0.2522F, -2.5666F));

		PartDefinition bone9 = bone.addOrReplaceChild("bone9", CubeListBuilder.create(),
				PartPose.offset(-2.7519F, 28.0757F, 0.7521F));

		PartDefinition bone28 = bone9.addOrReplaceChild("bone28", CubeListBuilder.create(),
				PartPose.offset(-0.3759F, -2.1281F, -0.2536F));

		PartDefinition bone29 = bone28.addOrReplaceChild("bone29", CubeListBuilder.create(),
				PartPose.offset(0.0251F, 1.059F, 0.0899F));

		PartDefinition RArm_r3 = bone29.addOrReplaceChild("RArm_r3",
				CubeListBuilder.create().texOffs(0, 0).addBox(2.6346F, -41.8563F, -1.3901F, 8.0F, 1.4379F, 1.3565F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-41.2097F, -6.8431F, 2.7748F, 0.0646F, -0.0707F, 1.5419F));

		PartDefinition bone30 = bone29.addOrReplaceChild("bone30", CubeListBuilder.create(),
				PartPose.offset(0.2948F, 2.5132F, 0.2628F));

		PartDefinition bone32 = bone30.addOrReplaceChild("bone32", CubeListBuilder.create(),
				PartPose.offset(0.2525F, -0.2035F, 0.1469F));

		PartDefinition RightFinger80_r1 = bone32.addOrReplaceChild("RightFinger80_r1",
				CubeListBuilder.create().texOffs(87, 18).addBox(-0.917F, -0.4696F, -0.3758F, 1.3362F, 0.7588F, 0.8495F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.3548F, 0.3238F, -0.1784F, -0.0659F, 0.1402F, -1.9193F));

		PartDefinition bone31 = bone32.addOrReplaceChild("bone31", CubeListBuilder.create(),
				PartPose.offset(0.3549F, 1.4221F, 0.0894F));

		PartDefinition RightFinger79_r7 = bone31.addOrReplaceChild("RightFinger79_r7",
				CubeListBuilder.create().texOffs(87, 18).addBox(-33.8492F, 26.7174F, -5.7681F, 1.136F, 0.5322F, 0.6228F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-42.1118F, -10.5749F, 2.2757F, -0.0911F, 0.1668F, -2.2365F));

		PartDefinition bone33 = bone31.addOrReplaceChild("bone33", CubeListBuilder.create(),
				PartPose.offset(0.29F, 0.2758F, 0.0691F));

		PartDefinition RightFinger79_r8 = bone33.addOrReplaceChild("RightFinger79_r8",
				CubeListBuilder.create().texOffs(87, 18).addBox(-41.2241F, 15.4008F, -5.6522F, 1.136F, 0.3872F, 0.4215F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-42.4018F, -10.8506F, 2.2067F, -0.1371F, 0.1317F, -2.5433F));

		PartDefinition head2 = body.addOrReplaceChild("head2", CubeListBuilder.create().texOffs(41, 76)
				.addBox(-1.0829F, -2.4501F, -7.5686F, 3.8335F, 2.618F, 7.3865F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-0.7089F, -1.7956F, -6.3531F, 3.025F, 2.8985F, 6.171F, new CubeDeformation(0.0F)).texOffs(0, 0)
				.addBox(-1.1379F, -5.6291F, -8.5531F, 4.0865F, 3.927F, 5.731F, new CubeDeformation(0.0F))
				.texOffs(41, 74).addBox(-1.2699F, -6.7511F, -7.5686F, 4.114F, 4.301F, 8.228F, new CubeDeformation(0.0F))
				.texOffs(0, 33).addBox(0.7941F, -11.57F, -5.634F, 0.014F, 9.5803F, 9.7904F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.8959F, -0.0919F, -1.9882F, -3.0543F, 0.0F, 3.1416F));

		PartDefinition head2_r1 = head2.addOrReplaceChild("head2_r1",
				CubeListBuilder.create().texOffs(88, 40).addBox(-4.0554F, 9.2006F, 0.0388F, 4.114F, 4.5446F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0776F, -15.7734F, -3.8365F, 3.0099F, -0.1719F, -3.1017F));

		PartDefinition head2_r2 = head2.addOrReplaceChild("head2_r2", CubeListBuilder.create().texOffs(88, 40).mirror()
				.addBox(-0.0586F, 9.2006F, 0.0388F, 4.114F, 4.5446F, 3.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(1.3646F, -15.7734F, -3.8365F, 3.0099F, 0.1719F, 3.1017F));

		PartDefinition cube_r1 = head2.addOrReplaceChild("cube_r1",
				CubeListBuilder.create().texOffs(85, 60).addBox(-0.5857F, 0.7409F, 0.2503F, 1.0F, 1.25F, 5.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.7722F, -2.2114F, -10.5305F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r2 = head2.addOrReplaceChild("cube_r2",
				CubeListBuilder.create().texOffs(83, 58).addBox(-0.7663F, 0.5386F, -0.2285F, 1.62F, 2.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.7722F, -1.1614F, -11.2555F, 0.0F, 0.0F, 3.1416F));

		PartDefinition cube_r3 = head2.addOrReplaceChild("cube_r3",
				CubeListBuilder.create().texOffs(83, 58).addBox(-0.7663F, -0.4614F, -0.2285F, 1.62F, 4.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.7722F, -1.1614F, -10.0805F, 0.0F, 0.0F, 3.1416F));

		PartDefinition cube_r4 = head2.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(84, 59)
				.addBox(-0.7663F, 0.5386F, 0.1715F, 1.62F, 2.0F, 5.6F, new CubeDeformation(0.0F)).texOffs(84, 59)
				.addBox(-0.4963F, 0.42F, -1.1718F, 1.12F, 1.4F, 5.6F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.7722F, -2.2114F, -10.5305F, -0.3491F, 0.0F, 3.1416F));

		PartDefinition cube_r5 = head2.addOrReplaceChild("cube_r5",
				CubeListBuilder.create().texOffs(87, 62).addBox(-0.4963F, 0.3703F, -2.4343F, 1.12F, 1.4F, 2.52F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.7722F, -2.2114F, -10.5305F, -0.5236F, 0.0F, 3.1416F));

		PartDefinition cube_r6 = head2.addOrReplaceChild("cube_r6",
				CubeListBuilder.create().texOffs(88, 63).addBox(-0.3463F, 1.7383F, -2.7346F, 0.745F, 0.784F, 2.212F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.7722F, -2.2114F, -10.5305F, -1.2217F, 0.0F, 3.1416F));

		PartDefinition cube_r7 = head2.addOrReplaceChild("cube_r7",
				CubeListBuilder.create().texOffs(88, 64).addBox(-0.5857F, 0.794F, -1.3279F, 1.0F, 0.7F, 1.975F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.7722F, -2.2114F, -10.5305F, -0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r8 = head2.addOrReplaceChild("cube_r8",
				CubeListBuilder.create().texOffs(88, 62).addBox(-0.5857F, 0.4658F, -0.8331F, 1.0F, 1.25F, 2.25F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.7722F, -2.2114F, -10.5305F, -0.2618F, 0.0F, 0.0F));

		PartDefinition bone55 = body.addOrReplaceChild("bone55", CubeListBuilder.create(),
				PartPose.offset(8.2274F, 7.5611F, -2.2126F));

		PartDefinition RArm = bone55.addOrReplaceChild("RArm", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bone4_r1 = RArm.addOrReplaceChild("bone4_r1",
				CubeListBuilder.create().texOffs(78, 0).addBox(-6.4513F, -41.6987F, -3.7086F, 5.0887F, 2.6488F, 3.9918F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-37.9031F, 21.7639F, 3.8871F, -0.0173F, -0.2163F, 1.6153F));

		PartDefinition bone4_r2 = RArm.addOrReplaceChild("bone4_r2",
				CubeListBuilder.create().texOffs(72, 8).addBox(-2.9844F, -1.8194F, -2.1609F, 5.9687F, 3.6388F, 4.3218F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.4585F, 16.6991F, 1.3635F, -0.0173F, -0.2163F, 1.6153F));

		PartDefinition bone4_r3 = RArm.addOrReplaceChild("bone4_r3",
				CubeListBuilder.create().texOffs(64, 53).addBox(-10.9703F, -42.1349F, -4.0634F, 9.0487F, 2.9788F,
						3.0018F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-37.9031F, 19.5639F, 3.8871F, 0.0113F, -0.0421F, 1.4833F));

		PartDefinition bone4_r4 = RArm.addOrReplaceChild("bone4_r4",
				CubeListBuilder.create().texOffs(62, 63).addBox(4.5689F, -40.6274F, -1.7555F, 7.1787F, 2.9788F, 4.3218F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-39.0946F, 7.0526F, 0.2873F, 0.0131F, -0.0416F, 1.2651F));

		PartDefinition bone34 = RArm.addOrReplaceChild("bone34", CubeListBuilder.create(),
				PartPose.offset(2.6861F, 27.1011F, 5.8947F));

		PartDefinition bone36 = bone34.addOrReplaceChild("bone36", CubeListBuilder.create(),
				PartPose.offset(0.3237F, -3.2602F, -1.2486F));

		PartDefinition RArm_r4 = bone36.addOrReplaceChild("RArm_r4",
				CubeListBuilder.create().texOffs(-2, 0).addBox(-9.9715F, -41.6929F, -0.5856F, 8.0F, 1.4379F, 1.3565F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(41.052F, -4.277F, -0.759F, 0.0246F, 0.3296F, -1.5519F));

		PartDefinition bone38 = bone36.addOrReplaceChild("bone38", CubeListBuilder.create(),
				PartPose.offset(-0.1394F, 4.5976F, 1.6812F));

		PartDefinition LeftFinger80_r1 = bone38.addOrReplaceChild("LeftFinger80_r1",
				CubeListBuilder.create().texOffs(87, 18).addBox(-1.4519F, -0.6505F, -0.4406F, 1.3362F, 0.7588F, 0.8494F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.5353F, 0.8094F, 0.1934F, -0.0878F, -0.4436F, 1.9409F));

		PartDefinition bone39 = bone38.addOrReplaceChild("bone39", CubeListBuilder.create(),
				PartPose.offset(-0.4517F, 0.6343F, 0.3582F));

		PartDefinition LeftFinger80_r2 = bone39.addOrReplaceChild("LeftFinger80_r2",
				CubeListBuilder.create().texOffs(87, 18).addBox(-0.5429F, -0.358F, -0.3109F, 1.136F, 0.5322F, 0.6228F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0836F, 0.1751F, -0.1648F, -0.2236F, -0.3957F, 2.2715F));

		PartDefinition bone40 = bone39.addOrReplaceChild("bone40", CubeListBuilder.create(),
				PartPose.offset(-0.5689F, 0.4958F, 0.3002F));

		PartDefinition LeftFinger80_r3 = bone40.addOrReplaceChild("LeftFinger80_r3",
				CubeListBuilder.create().texOffs(87, 18).addBox(0.2295F, -0.4212F, -0.1949F, 1.136F, 0.3872F, 0.4216F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.4853F, -0.3207F, -0.465F, -0.3328F, -0.3111F, 2.5846F));

		PartDefinition bone41 = RArm.addOrReplaceChild("bone41", CubeListBuilder.create(),
				PartPose.offset(2.5919F, 27.5386F, 3.6646F));

		PartDefinition bone43 = bone41.addOrReplaceChild("bone43", CubeListBuilder.create(),
				PartPose.offset(0.3363F, -3.0881F, -0.8929F));

		PartDefinition RArm_r5 = bone43.addOrReplaceChild("RArm_r5",
				CubeListBuilder.create().texOffs(-2, 0).addBox(-10.0808F, -41.7919F, -1.5896F, 8.0F, 1.4379F, 1.3565F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(41.1335F, -4.8866F, 1.1153F, 0.0385F, 0.2433F, -1.5473F));

		PartDefinition bone42 = bone43.addOrReplaceChild("bone42", CubeListBuilder.create(),
				PartPose.offset(-0.0606F, 3.5784F, 0.9489F));

		PartDefinition bone44 = bone42.addOrReplaceChild("bone44", CubeListBuilder.create(),
				PartPose.offset(-0.098F, 0.8795F, 0.263F));

		PartDefinition LeftFinger80_r4 = bone44.addOrReplaceChild("LeftFinger80_r4",
				CubeListBuilder.create().texOffs(87, 18).addBox(21.4784F, 35.3181F, -6.2787F, 1.3362F, 0.7588F, 0.8494F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(41.2921F, -9.3445F, -0.0965F, -0.0697F, -0.3579F, 1.9345F));

		PartDefinition bone45 = bone44.addOrReplaceChild("bone45", CubeListBuilder.create(),
				PartPose.offset(-0.4571F, 0.6621F, 0.2955F));

		PartDefinition LeftFinger80_r5 = bone45.addOrReplaceChild("LeftFinger80_r5",
				CubeListBuilder.create().texOffs(87, 18).addBox(32.1422F, 27.0506F, -6.149F, 1.136F, 0.5322F, 0.6228F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(41.7493F, -10.0066F, -0.392F, -0.1774F, -0.3199F, 2.256F));

		PartDefinition bone46 = bone45.addOrReplaceChild("bone46", CubeListBuilder.create(),
				PartPose.offset(-0.5734F, 0.519F, 0.2479F));

		PartDefinition LeftFinger80_r6 = bone46.addOrReplaceChild("LeftFinger80_r6",
				CubeListBuilder.create().texOffs(87, 18).addBox(39.6843F, 15.9193F, -6.036F, 1.136F, 0.3872F, 0.4215F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(42.3227F, -10.5256F, -0.6399F, -0.2658F, -0.2522F, 2.5666F));

		PartDefinition bone48 = RArm.addOrReplaceChild("bone48", CubeListBuilder.create(),
				PartPose.offset(2.5594F, 27.9578F, 1.3052F));

		PartDefinition bone53 = bone48.addOrReplaceChild("bone53", CubeListBuilder.create(),
				PartPose.offset(0.2926F, -1.5508F, -0.1929F));

		PartDefinition RArm_r6 = bone53.addOrReplaceChild("RArm_r6",
				CubeListBuilder.create().texOffs(-2, 0).addBox(-10.6346F, -41.8563F, -1.3901F, 8.0F, 1.4379F, 1.3565F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(41.2097F, -6.8431F, 2.7748F, 0.0646F, 0.0707F, -1.5419F));

		PartDefinition bone52 = bone53.addOrReplaceChild("bone52", CubeListBuilder.create(),
				PartPose.offset(-0.211F, 2.4747F, 0.2541F));

		PartDefinition bone50 = bone52.addOrReplaceChild("bone50", CubeListBuilder.create(),
				PartPose.offset(-0.1687F, 0.6308F, 0.0938F));

		PartDefinition LeftFinger80_r7 = bone50.addOrReplaceChild("LeftFinger80_r7",
				CubeListBuilder.create().texOffs(87, 18).addBox(22.0811F, 35.207F, -6.1175F, 1.3362F, 0.7588F, 0.8494F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(41.5893F, -9.9486F, 2.4269F, -0.0363F, -0.1864F, 1.9268F));

		PartDefinition bone51 = bone50.addOrReplaceChild("bone51", CubeListBuilder.create(),
				PartPose.offset(-0.5225F, 0.6263F, 0.1511F));

		PartDefinition LeftFinger80_r8 = bone51.addOrReplaceChild("LeftFinger80_r8",
				CubeListBuilder.create().texOffs(87, 18).addBox(32.6835F, 26.7633F, -5.9878F, 1.136F, 0.5322F, 0.6228F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(42.1118F, -10.5749F, 2.2757F, -0.0911F, -0.1668F, 2.2365F));

		PartDefinition bone49 = bone51.addOrReplaceChild("bone49", CubeListBuilder.create(),
				PartPose.offset(-0.29F, 0.2758F, 0.0691F));

		PartDefinition LeftFinger80_r9 = bone49.addOrReplaceChild("LeftFinger80_r9",
				CubeListBuilder.create().texOffs(87, 18).addBox(40.0736F, 15.4535F, -5.8718F, 1.136F, 0.3872F, 0.4215F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(42.4018F, -10.8506F, 2.2067F, -0.1371F, -0.1317F, 2.5433F));

		PartDefinition Lleg = bone12.addOrReplaceChild("Lleg", CubeListBuilder.create(),
				PartPose.offsetAndRotation(2.1449F, -26.5292F, -3.0688F, 0.1191F, 0.0597F, -0.1619F));

		PartDefinition Lleg_r1 = Lleg.addOrReplaceChild("Lleg_r1",
				CubeListBuilder.create().texOffs(0, 80).addBox(-1.748F, -4.5324F, -2.5038F, 3.1974F, 8.7559F, 2.7302F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.4823F, 17.2878F, -1.9243F, 0.1983F, -0.0162F, 0.1216F));

		PartDefinition Lleg_r2 = Lleg.addOrReplaceChild("Lleg_r2",
				CubeListBuilder.create().texOffs(0, 0).addBox(-2.5063F, -6.2819F, -2.8286F, 5.0126F, 12.3889F, 5.6572F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.4037F, 8.0147F, 1.2684F, 0.1106F, 0.095F, 0.0099F));

		PartDefinition Lleg_r3 = Lleg.addOrReplaceChild("Lleg_r3",
				CubeListBuilder.create().texOffs(64, 82)
						.addBox(-1.0879F, -3.7624F, -2.0638F, 1.9874F, 13.5959F, 1.7402F, new CubeDeformation(0.0F))
						.texOffs(72, 40)
						.addBox(-0.9209F, -4.1585F, -1.1957F, 1.9874F, 2.5959F, 6.1402F, new CubeDeformation(0.0F))
						.texOffs(24, 88)
						.addBox(-1.3609F, -4.4885F, -1.1957F, 2.7574F, 3.2559F, 4.3802F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.4835F, 17.2864F, -2.0067F, 0.2102F, -0.0583F, 0.0917F));

		PartDefinition Lleg_r4 = Lleg.addOrReplaceChild("Lleg_r4",
				CubeListBuilder.create().texOffs(0, 0).addBox(3.3466F, -9.1983F, -1.2335F, 3.2956F, 13.9689F, 2.8292F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.4688F, 7.4062F, 1.0683F, 0.1046F, 0.0761F, 0.0355F));

		PartDefinition Lleg_r5 = Lleg.addOrReplaceChild("Lleg_r5",
				CubeListBuilder.create().texOffs(22, 15).addBox(2.1384F, -3.6807F, -3.0899F, 6.0126F, 7.5889F, 6.5802F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.4688F, 7.4062F, 1.4973F, 0.1046F, 0.0761F, 0.0355F));

		PartDefinition bone2 = Lleg.addOrReplaceChild("bone2", CubeListBuilder.create(),
				PartPose.offset(-3.6381F, 26.1878F, 2.2705F));

		PartDefinition LeftFinger77_r1 = bone2.addOrReplaceChild("LeftFinger77_r1",
				CubeListBuilder.create().texOffs(87, 18).addBox(0.629F, -1.2669F, -0.8745F, 1.136F, 0.4642F, 0.5095F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.5844F, 0.4561F, 0.5414F, -1.123F, -0.496F, 1.4867F));

		PartDefinition LeftFinger77_r2 = bone2.addOrReplaceChild("LeftFinger77_r2",
				CubeListBuilder.create().texOffs(87, 18).addBox(0.2333F, -0.762F, -0.9448F, 1.136F, 0.5322F, 0.6229F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.5844F, 0.4561F, 0.5414F, -0.8258F, -0.9744F, 1.0596F));

		PartDefinition LeftFinger77_r3 = bone2.addOrReplaceChild("LeftFinger77_r3",
				CubeListBuilder.create().texOffs(87, 18).addBox(-0.5902F, -0.8024F, -1.0745F, 1.3362F, 0.7588F, 0.8494F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.5844F, 0.4561F, 0.5414F, -0.3639F, -1.1511F, 0.5357F));

		PartDefinition LeftFinger77_r4 = bone2.addOrReplaceChild("LeftFinger77_r4",
				CubeListBuilder.create().texOffs(0, 0).addBox(-1.464F, -0.9678F, -1.1964F, 1.5892F, 0.9627F, 1.1893F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.5844F, 0.4561F, 0.5414F, 0.4409F, -1.1011F, -0.3374F));

		PartDefinition LeftFinger77_r5 = bone2.addOrReplaceChild("LeftFinger77_r5",
				CubeListBuilder.create().texOffs(50, 96).addBox(-2.1305F, -1.3461F, -0.4267F, 1.4865F, 0.9627F, 1.1894F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 2.1183F, -0.8386F, -1.7207F));

		PartDefinition LeftFinger75_r1 = bone2.addOrReplaceChild("LeftFinger75_r1",
				CubeListBuilder.create().texOffs(80, 59).addBox(-2.4749F, -1.344F, -0.6585F, 1.4865F, 0.9627F, 1.1893F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.3896F, 0.0043F, 0.6266F, 1.5839F, -0.8812F, -1.3256F));

		PartDefinition LeftFinger77_r6 = bone2.addOrReplaceChild("LeftFinger77_r6",
				CubeListBuilder.create().texOffs(46, 80).addBox(-1.7433F, -0.4814F, -1.5947F, 3.0F, 0.9627F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.4061F, 0.5967F, -4.1556F, 0.0F, 0.0F, 0.1745F));

		PartDefinition LeftFinger76_r1 = bone2.addOrReplaceChild("LeftFinger76_r1",
				CubeListBuilder.create().texOffs(20, 99).addBox(-2.302F, -1.6036F, -1.2994F, 1.4865F, 0.9627F, 1.1893F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.5844F, 0.4561F, 0.5414F, 0.9205F, -0.7265F, -0.8575F));

		PartDefinition LeftFinger76_r2 = bone2.addOrReplaceChild("LeftFinger76_r2",
				CubeListBuilder.create().texOffs(0, 0).addBox(-1.4008F, -0.9828F, -0.6133F, 1.5892F, 0.9627F, 1.1893F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.2631F, 0.2691F, 0.6284F, 1.8341F, -1.3467F, -1.6582F));

		PartDefinition LeftFinger76_r3 = bone2.addOrReplaceChild("LeftFinger76_r3",
				CubeListBuilder.create().texOffs(87, 18).addBox(-1.3528F, -0.6935F, -0.4405F, 1.3362F, 0.7588F, 0.8495F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.2456F, 0.2392F, 1.4766F, -2.1083F, -1.3966F, 2.2629F));

		PartDefinition LeftFinger76_r4 = bone2.addOrReplaceChild("LeftFinger76_r4",
				CubeListBuilder.create().texOffs(87, 18).addBox(-0.4613F, -0.4288F, -0.3108F, 1.136F, 0.5322F, 0.6228F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.2456F, 0.2392F, 1.4766F, -1.7706F, -1.1073F, 1.9114F));

		PartDefinition LeftFinger76_r5 = bone2.addOrReplaceChild("LeftFinger76_r5",
				CubeListBuilder.create().texOffs(87, 18).addBox(0.2223F, -0.6127F, -0.2405F, 1.136F, 0.4642F, 0.5095F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.2456F, 0.2392F, 1.4766F, -1.6748F, -0.5457F, 1.7863F));

		PartDefinition LeftFinger78_r1 = bone2.addOrReplaceChild("LeftFinger78_r1",
				CubeListBuilder.create().texOffs(87, 18).addBox(0.8257F, -1.5755F, -0.0239F, 1.136F, 0.4642F, 0.5095F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.0721F, -0.4908F, 1.9992F));

		PartDefinition LeftFinger78_r2 = bone2.addOrReplaceChild("LeftFinger78_r2",
				CubeListBuilder.create().texOffs(87, 18).addBox(0.5649F, -0.9166F, -0.0942F, 1.136F, 0.5322F, 0.6228F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.3863F, -0.9495F, 2.4588F));

		PartDefinition LeftFinger78_r3 = bone2.addOrReplaceChild("LeftFinger78_r3",
				CubeListBuilder.create().texOffs(87, 18).addBox(-0.2275F, -0.8501F, -0.2239F, 1.3362F, 0.7588F, 0.8495F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.8309F, -1.1095F, 2.973F));

		PartDefinition LeftFinger78_r4 = bone2.addOrReplaceChild("LeftFinger78_r4",
				CubeListBuilder.create().texOffs(0, 0).addBox(-1.1358F, -0.8809F, -0.335F, 1.5892F, 0.9627F, 1.1894F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 2.6855F, -1.1146F, -2.4569F));

		PartDefinition LeftArm2 = Lleg.addOrReplaceChild("LeftArm2", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-4.6161F, 27.5499F, -2.2996F, -1.1863F, -1.0281F, 2.7682F));

		PartDefinition RLeg = bone12.addOrReplaceChild("RLeg", CubeListBuilder.create(),
				PartPose.offset(-4.6565F, -27.1565F, -1.7416F));

		PartDefinition Lleg_r6 = RLeg.addOrReplaceChild("Lleg_r6",
				CubeListBuilder.create().texOffs(0, 0).mirror()
						.addBox(-7.651F, -5.6807F, -2.6669F, 5.0126F, 12.2139F, 5.6572F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(0, 0)
						.addBox(-8.151F, -3.6807F, -3.1669F, 6.0126F, 7.5889F, 6.6572F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0581F, 8.5666F, 1.3621F, 0.2266F, -0.131F, 0.1173F));

		PartDefinition Lleg_r7 = RLeg.addOrReplaceChild("Lleg_r7",
				CubeListBuilder.create().texOffs(0, 0).addBox(-6.6422F, -9.1983F, -1.2335F, 3.2956F, 13.9689F, 2.8292F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0749F, 8.621F, 0.9369F, 0.2266F, -0.131F, 0.1173F));

		PartDefinition Lleg_r8 = RLeg.addOrReplaceChild("Lleg_r8",
				CubeListBuilder.create().texOffs(40, 87)
						.addBox(-1.3965F, -4.4885F, -1.1957F, 2.7574F, 3.2559F, 4.3802F, new CubeDeformation(0.0F))
						.texOffs(74, 16)
						.addBox(-1.0665F, -4.1585F, -1.1957F, 1.9874F, 2.5959F, 6.1402F, new CubeDeformation(0.0F))
						.texOffs(72, 82)
						.addBox(-0.8994F, -3.7624F, -2.0638F, 1.9874F, 13.5959F, 1.7402F, new CubeDeformation(0.0F))
						.texOffs(12, 81)
						.addBox(-1.4494F, -4.5324F, -2.5038F, 3.1974F, 8.7559F, 2.7302F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.3811F, 18.0402F, -1.1764F, 0.3341F, 0.0093F, 0.078F));

		PartDefinition RightArm2 = RLeg.addOrReplaceChild("RightArm2", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-0.0331F, 28.5156F, -0.0697F, -1.391F, 1.1193F, -2.783F));

		PartDefinition bone4 = RLeg.addOrReplaceChild("bone4", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-0.7006F, 26.6276F, 4.2739F, 0.1191F, -0.0597F, 0.1619F));

		PartDefinition RightFinger78_r1 = bone4.addOrReplaceChild("RightFinger78_r1",
				CubeListBuilder.create().texOffs(87, 18).addBox(-1.7651F, -1.2669F, -0.8745F, 1.136F, 0.4642F, 0.5095F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.5844F, 0.4561F, 0.5414F, -1.123F, 0.496F, -1.4867F));

		PartDefinition RightFinger78_r2 = bone4.addOrReplaceChild("RightFinger78_r2",
				CubeListBuilder.create().texOffs(87, 18).addBox(-1.3693F, -0.762F, -0.9448F, 1.136F, 0.5322F, 0.6229F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.5844F, 0.4561F, 0.5414F, -0.8258F, 0.9744F, -1.0596F));

		PartDefinition RightFinger78_r3 = bone4.addOrReplaceChild("RightFinger78_r3",
				CubeListBuilder.create().texOffs(87, 18).addBox(-0.746F, -0.8024F, -1.0745F, 1.3362F, 0.7588F, 0.8495F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.5844F, 0.4561F, 0.5414F, -0.3639F, 1.1511F, -0.5357F));

		PartDefinition RightFinger78_r4 = bone4.addOrReplaceChild("RightFinger78_r4",
				CubeListBuilder.create().texOffs(0, 0).addBox(-0.1253F, -0.9678F, -1.1964F, 1.5892F, 0.9627F, 1.1894F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.5844F, 0.4561F, 0.5414F, 0.4409F, 1.1011F, 0.3374F));

		PartDefinition RightFinger78_r5 = bone4.addOrReplaceChild("RightFinger78_r5",
				CubeListBuilder.create().texOffs(50, 94).addBox(0.644F, -1.3461F, -0.4267F, 1.4865F, 0.9627F, 1.1894F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 2.1183F, 0.8386F, 1.7207F));

		PartDefinition RightFinger76_r1 = bone4.addOrReplaceChild("RightFinger76_r1",
				CubeListBuilder.create().texOffs(70, 65).addBox(0.9884F, -1.344F, -0.6585F, 1.4865F, 0.9627F, 1.1894F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.3896F, 0.0043F, 0.6266F, 1.5839F, 0.8812F, 1.3256F));

		PartDefinition RightFinger77_r1 = bone4.addOrReplaceChild("RightFinger77_r1",
				CubeListBuilder.create().texOffs(80, 61).addBox(0.8155F, -1.6036F, -1.2994F, 1.4865F, 0.9627F, 1.1894F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.5844F, 0.4561F, 0.5414F, 0.9205F, 0.7265F, 0.8575F));

		PartDefinition RightFinger77_r2 = bone4.addOrReplaceChild("RightFinger77_r2",
				CubeListBuilder.create().texOffs(0, 0).addBox(-0.1883F, -0.9828F, -0.6133F, 1.5892F, 0.9627F, 1.1894F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.2631F, 0.2692F, 0.6284F, 1.8341F, 1.3467F, 1.6582F));

		PartDefinition RightFinger77_r3 = bone4.addOrReplaceChild("RightFinger77_r3",
				CubeListBuilder.create().texOffs(87, 18).addBox(0.0166F, -0.6935F, -0.4405F, 1.3362F, 0.7588F, 0.8495F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.2457F, 0.2392F, 1.4765F, -2.1083F, 1.3966F, -2.2629F));

		PartDefinition RightFinger77_r4 = bone4.addOrReplaceChild("RightFinger77_r4",
				CubeListBuilder.create().texOffs(87, 18).addBox(-0.6747F, -0.4288F, -0.3108F, 1.136F, 0.5322F, 0.6228F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.2457F, 0.2392F, 1.4765F, -1.7706F, 1.1073F, -1.9114F));

		PartDefinition RightFinger77_r5 = bone4.addOrReplaceChild("RightFinger77_r5",
				CubeListBuilder.create().texOffs(87, 18).addBox(-1.3583F, -0.6127F, -0.2405F, 1.136F, 0.4642F, 0.5096F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.2457F, 0.2392F, 1.4765F, -1.6748F, 0.5457F, -1.7863F));

		PartDefinition RightFinger79_r9 = bone4.addOrReplaceChild("RightFinger79_r9",
				CubeListBuilder.create().texOffs(87, 18).addBox(-1.9617F, -1.5755F, -0.0239F, 1.136F, 0.4642F, 0.5095F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.0721F, 0.4908F, -1.9992F));

		PartDefinition RightFinger79_r10 = bone4.addOrReplaceChild("RightFinger79_r10",
				CubeListBuilder.create().texOffs(87, 18).addBox(-1.7009F, -0.9166F, -0.0942F, 1.136F, 0.5322F, 0.6228F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.3863F, 0.9495F, -2.4588F));

		PartDefinition RightFinger79_r11 = bone4.addOrReplaceChild("RightFinger79_r11",
				CubeListBuilder.create().texOffs(87, 18).addBox(-1.1087F, -0.8501F, -0.2239F, 1.3362F, 0.7588F, 0.8495F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -2.8309F, 1.1095F, -2.973F));

		PartDefinition RightFinger77_r6 = bone4.addOrReplaceChild("RightFinger77_r6",
				CubeListBuilder.create().texOffs(46, 80).mirror()
						.addBox(-1.2567F, -0.4814F, -1.5947F, 3.0F, 0.9627F, 4.0F, new CubeDeformation(0.0F))
						.mirror(false),
				PartPose.offsetAndRotation(-1.6558F, 0.7842F, -4.3111F, 0.0F, 0.0F, -0.1745F));

		PartDefinition RightFinger79_r12 = bone4.addOrReplaceChild("RightFinger79_r12",
				CubeListBuilder.create().texOffs(0, 0).addBox(-0.4535F, -0.8809F, -0.335F, 1.5892F, 0.9627F, 1.1894F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 2.6855F, 1.1146F, 2.4569F));

		return LayerDefinition.create(meshdefinition, 100, 100);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		bone12.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}