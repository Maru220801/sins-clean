// Made with Blockbench 5.0.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Modelkureshusarm<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "kureshusarm"), "main");
	private final ModelPart kureshus2;
	private final ModelPart rightylefty2;
	private final ModelPart group17;
	private final ModelPart group18;
	private final ModelPart group19;
	private final ModelPart centrleft2;
	private final ModelPart group20;
	private final ModelPart group21;
	private final ModelPart group22;
	private final ModelPart group23;
	private final ModelPart group24;
	private final ModelPart group25;
	private final ModelPart group26;
	private final ModelPart group27;
	private final ModelPart group28;
	private final ModelPart group29;
	private final ModelPart group30;
	private final ModelPart group31;
	private final ModelPart group32;
	private final ModelPart centrright2;

	public Modelkureshusarm(ModelPart root) {
		this.kureshus2 = root.getChild("kureshus2");
		this.rightylefty2 = this.kureshus2.getChild("rightylefty2");
		this.group17 = this.rightylefty2.getChild("group17");
		this.group18 = this.rightylefty2.getChild("group18");
		this.group19 = this.group18.getChild("group19");
		this.centrleft2 = this.kureshus2.getChild("centrleft2");
		this.group20 = this.kureshus2.getChild("group20");
		this.group21 = this.group20.getChild("group21");
		this.group22 = this.group21.getChild("group22");
		this.group23 = this.group21.getChild("group23");
		this.group24 = this.group20.getChild("group24");
		this.group25 = this.group24.getChild("group25");
		this.group26 = this.group24.getChild("group26");
		this.group27 = this.group24.getChild("group27");
		this.group28 = this.group20.getChild("group28");
		this.group29 = this.group28.getChild("group29");
		this.group30 = this.group28.getChild("group30");
		this.group31 = this.group28.getChild("group31");
		this.group32 = this.group20.getChild("group32");
		this.centrright2 = this.kureshus2.getChild("centrright2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition kureshus2 = partdefinition.addOrReplaceChild("kureshus2", CubeListBuilder.create(),
				PartPose.offsetAndRotation(-11.3688F, -6.5562F, -13.125F, 0.6648F, -0.7457F, -0.159F));

		PartDefinition rightylefty2 = kureshus2.addOrReplaceChild("rightylefty2", CubeListBuilder.create(),
				PartPose.offset(0.6188F, 0.6563F, -6.425F));

		PartDefinition hexadecagon_r1 = rightylefty2.addOrReplaceChild("hexadecagon_r1", CubeListBuilder.create()
				.texOffs(18, 21).addBox(3.3023F, -2.1187F, 9.3441F, 0.2417F, 0.324F, 0.243F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(2.8156F, -2.1187F, 9.8307F, 0.243F, 0.324F, 0.2417F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(2.8954F, -2.1178F, 10.1006F, 0.1822F, 0.3222F, 0.405F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(2.8954F, -2.1178F, 10.4043F, 0.81F, 0.3222F, 0.405F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(3.7876F, -2.1187F, 9.8307F, 0.243F, 0.324F, 0.2417F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(3.3023F, -2.1187F, 10.3161F, 0.2417F, 0.324F, 0.243F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.959F, 10.3711F, 7.8619F, -0.369F, -0.2586F, 0.3458F));

		PartDefinition hexadecagon_r2 = rightylefty2.addOrReplaceChild("hexadecagon_r2", CubeListBuilder.create()
				.texOffs(18, 21).addBox(-0.7666F, -2.1187F, 9.8965F, 0.2417F, 0.324F, 0.243F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.8888F, -2.0456F, 19.495F, 0.486F, 0.0967F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.6941F, -2.2402F, 19.495F, 0.0967F, 0.486F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-1.4558F, -2.1178F, 11.0913F, 1.62F, 0.3222F, 0.4253F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-1.2533F, -2.1187F, 10.3832F, 0.243F, 0.324F, 0.2417F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.2813F, -2.1187F, 10.3832F, 0.243F, 0.324F, 0.2417F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.7666F, -2.1187F, 10.8685F, 0.2417F, 0.324F, 0.243F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.9698F, -2.0414F, 19.2925F, 0.648F, 0.1289F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.7102F, -2.301F, 19.2925F, 0.1289F, 0.648F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.0508F, -2.0373F, 19.009F, 0.81F, 0.1611F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.7263F, -2.3617F, 19.009F, 0.1611F, 0.81F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.1318F, -2.0534F, 18.604F, 0.972F, 0.1933F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.7424F, -2.4427F, 18.604F, 0.1934F, 0.972F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.2128F, -2.0695F, 18.199F, 1.134F, 0.2256F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.7585F, -2.5237F, 18.199F, 0.2256F, 1.134F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.2938F, -2.0856F, 17.794F, 1.296F, 0.2578F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.7747F, -2.6047F, 17.794F, 0.2578F, 1.296F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.3748F, -2.1017F, 17.389F, 1.458F, 0.29F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.7908F, -2.6857F, 17.389F, 0.29F, 1.458F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.4558F, -2.1178F, 11.314F, 1.62F, 0.3222F, 8.1F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.8069F, -2.7667F, 11.314F, 0.3222F, 1.62F, 8.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.959F, 10.3711F, 7.8619F, -0.3584F, 0.109F, 0.2065F));

		PartDefinition hexadecagon_r3 = rightylefty2.addOrReplaceChild("hexadecagon_r3", CubeListBuilder.create()
				.texOffs(18, 21).addBox(6.85F, -2.1187F, 7.2766F, 0.2417F, 0.324F, 0.243F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(6.85F, -2.1187F, 8.2486F, 0.2417F, 0.324F, 0.243F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.959F, 10.3711F, 7.8619F, -0.4429F, -0.6204F, 0.5162F));

		PartDefinition hexadecagon_r4 = rightylefty2.addOrReplaceChild("hexadecagon_r4", CubeListBuilder.create()
				.texOffs(18, 21).addBox(-4.2518F, -2.1187F, 9.3365F, 0.243F, 0.324F, 0.2417F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-4.7372F, -2.1187F, 8.8498F, 0.2417F, 0.324F, 0.243F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-4.8986F, -2.1178F, 9.9101F, 0.81F, 0.3222F, 0.405F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-4.2708F, -2.1178F, 9.6063F, 0.1822F, 0.3222F, 0.405F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-5.2238F, -2.1187F, 9.3365F, 0.243F, 0.324F, 0.2417F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-4.7372F, -2.1187F, 9.8218F, 0.2417F, 0.324F, 0.243F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.959F, 10.3711F, 7.8619F, -0.4027F, 0.4743F, 0.055F));

		PartDefinition hexadecagon_r5 = rightylefty2.addOrReplaceChild("hexadecagon_r5",
				CubeListBuilder.create().texOffs(18, 21)
						.addBox(-8.0049F, -2.1187F, 6.3633F, 0.2417F, 0.324F, 0.243F, new CubeDeformation(0.0F))
						.texOffs(18, 21)
						.addBox(-8.0049F, -2.1187F, 7.3353F, 0.2417F, 0.324F, 0.243F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.959F, 10.3711F, 7.8619F, -0.5403F, 0.8259F, -0.1681F));

		PartDefinition hexadecagon_r6 = rightylefty2.addOrReplaceChild("hexadecagon_r6", CubeListBuilder.create()
				.texOffs(18, 21).addBox(-0.0753F, -2.1407F, 19.495F, 0.486F, 0.0967F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.1194F, -2.3353F, 19.495F, 0.0967F, 0.486F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.164F, -2.138F, 19.2925F, 0.648F, 0.1289F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.0955F, -2.3976F, 19.2925F, 0.1289F, 0.648F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.2528F, -2.1355F, 19.009F, 0.81F, 0.1611F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.0716F, -2.4599F, 19.009F, 0.1611F, 0.81F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.3338F, -2.1516F, 18.604F, 0.972F, 0.1933F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.0555F, -2.5409F, 18.604F, 0.1934F, 0.972F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.4148F, -2.1677F, 18.199F, 1.134F, 0.2256F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.0394F, -2.6219F, 18.199F, 0.2256F, 1.134F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.4958F, -2.1838F, 17.794F, 1.296F, 0.2578F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.0233F, -2.7029F, 17.794F, 0.2578F, 1.296F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.5768F, -2.1999F, 17.389F, 1.458F, 0.29F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.0072F, -2.7839F, 17.389F, 0.29F, 1.458F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.6578F, -2.216F, 11.314F, 1.62F, 0.3222F, 8.1F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.0089F, -2.8649F, 11.314F, 0.3222F, 1.62F, 8.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.959F, 10.3711F, 7.8619F, -0.3725F, -0.0329F, -0.1603F));

		PartDefinition hexadecagon_r7 = rightylefty2.addOrReplaceChild("hexadecagon_r7", CubeListBuilder.create()
				.texOffs(18, 21).addBox(-1.6039F, -1.6464F, 19.495F, 0.486F, 0.0967F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.4093F, -1.8411F, 19.495F, 0.0967F, 0.486F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.6772F, -1.6438F, 19.2925F, 0.648F, 0.1289F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.4176F, -1.9034F, 19.2925F, 0.1289F, 0.648F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.7504F, -1.6412F, 19.009F, 0.81F, 0.1611F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.426F, -1.9656F, 19.009F, 0.1611F, 0.81F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.8314F, -1.6573F, 18.604F, 0.972F, 0.1934F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.4421F, -2.0466F, 18.604F, 0.1933F, 0.972F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.9124F, -1.6734F, 18.199F, 1.134F, 0.2256F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.4582F, -2.1276F, 18.199F, 0.2256F, 1.134F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.9934F, -1.6895F, 17.794F, 1.296F, 0.2578F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.4743F, -2.2086F, 17.794F, 0.2578F, 1.296F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-2.0744F, -1.7057F, 17.389F, 1.458F, 0.29F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.4904F, -2.2897F, 17.389F, 0.29F, 1.458F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-2.1554F, -1.7218F, 11.314F, 1.62F, 0.3222F, 8.1F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.5065F, -2.3706F, 11.314F, 0.3222F, 1.62F, 8.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.959F, 10.3711F, 7.8619F, -0.2927F, 0.2361F, 0.584F));

		PartDefinition hexadecagon_r8 = rightylefty2.addOrReplaceChild("hexadecagon_r8", CubeListBuilder.create()
				.texOffs(18, 21).addBox(0.9073F, -2.1119F, 19.495F, 0.0967F, 0.486F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.8769F, -2.1786F, 19.2925F, 0.1289F, 0.648F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.8464F, -2.2452F, 19.009F, 0.1611F, 0.81F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.8303F, -2.3262F, 18.604F, 0.1933F, 0.972F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.8142F, -2.4072F, 18.199F, 0.2256F, 1.134F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.7981F, -2.4882F, 17.794F, 0.2578F, 1.296F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.782F, -2.5692F, 17.389F, 0.29F, 1.458F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.7659F, -2.6502F, 11.314F, 0.3222F, 1.62F, 8.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.959F, 10.3711F, 7.8619F, -0.3344F, -0.1705F, -0.5303F));

		PartDefinition hexadecagon_r9 = rightylefty2.addOrReplaceChild("hexadecagon_r9", CubeListBuilder.create()
				.texOffs(18, 21).addBox(-1.9172F, -1.1986F, 19.495F, 0.0967F, 0.486F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.919F, -1.2653F, 19.2925F, 0.1289F, 0.648F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.9208F, -1.332F, 19.009F, 0.1611F, 0.81F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.9369F, -1.413F, 18.604F, 0.1934F, 0.972F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.953F, -1.494F, 18.199F, 0.2256F, 1.134F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.9691F, -1.575F, 17.794F, 0.2578F, 1.296F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-1.9853F, -1.656F, 17.389F, 0.29F, 1.458F, 2.43F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-2.0014F, -1.737F, 11.314F, 0.3222F, 1.62F, 8.1F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.959F, 10.3711F, 7.8619F, -0.1802F, 0.3294F, 0.9816F));

		PartDefinition group17 = rightylefty2.addOrReplaceChild("group17", CubeListBuilder.create(),
				PartPose.offset(-1.0651F, -9.6245F, -4.0052F));

		PartDefinition hexadecagon_r10 = group17.addOrReplaceChild("hexadecagon_r10",
				CubeListBuilder.create().texOffs(47, 49).addBox(-2.0202F, -1.7646F, 11.8246F, 0.3351F, 1.6848F, 5.304F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.1061F, 19.9956F, 11.8671F, -0.1802F, 0.3294F, 0.9816F));

		PartDefinition hexadecagon_r11 = group17.addOrReplaceChild("hexadecagon_r11",
				CubeListBuilder.create().texOffs(47, 49)
						.addBox(-1.5262F, -2.4033F, 11.8246F, 0.3351F, 1.6848F, 5.304F, new CubeDeformation(0.0F))
						.texOffs(47, 49)
						.addBox(-2.2011F, -1.7285F, 11.8246F, 1.6848F, 0.3351F, 5.304F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.1061F, 19.9956F, 11.8671F, -0.2927F, 0.2361F, 0.584F));

		PartDefinition hexadecagon_r12 = group17.addOrReplaceChild("hexadecagon_r12",
				CubeListBuilder.create().texOffs(47, 49)
						.addBox(-0.8255F, -2.8045F, 11.8246F, 0.3351F, 1.6848F, 5.304F, new CubeDeformation(0.0F))
						.texOffs(47, 49)
						.addBox(-1.5003F, -2.1296F, 11.8246F, 1.6848F, 0.3351F, 5.304F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.1061F, 19.9956F, 11.8671F, -0.3584F, 0.109F, 0.2065F));

		PartDefinition hexadecagon_r13 = group17.addOrReplaceChild("hexadecagon_r13",
				CubeListBuilder.create().texOffs(47, 49)
						.addBox(-0.0245F, -2.9069F, 11.8246F, 0.3351F, 1.6848F, 5.304F, new CubeDeformation(0.0F))
						.texOffs(47, 49)
						.addBox(-0.6994F, -2.232F, 11.8246F, 1.6848F, 0.3351F, 5.304F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.1061F, 19.9956F, 11.8671F, -0.3725F, -0.0329F, -0.1603F));

		PartDefinition hexadecagon_r14 = group17.addOrReplaceChild("hexadecagon_r14",
				CubeListBuilder.create().texOffs(47, 49).addBox(0.7546F, -2.695F, 11.8246F, 0.3351F, 1.6848F, 5.304F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.1061F, 19.9956F, 11.8671F, -0.3344F, -0.1705F, -0.5303F));

		PartDefinition group18 = rightylefty2.addOrReplaceChild("group18", CubeListBuilder.create().texOffs(18, 21)
				.addBox(-0.6075F, 20.338F, 0.6394F, 0.243F, 0.324F, 0.2417F, new CubeDeformation(0.0F)).texOffs(18, 21)
				.addBox(-0.1208F, 20.338F, 1.1247F, 0.2417F, 0.324F, 0.243F, new CubeDeformation(0.0F)).texOffs(18, 21)
				.addBox(-0.1208F, 20.338F, 0.1528F, 0.2417F, 0.324F, 0.243F, new CubeDeformation(0.0F)).texOffs(18, 21)
				.addBox(-0.1611F, 19.69F, -9.7698F, 0.3222F, 1.62F, 9.72F, new CubeDeformation(0.0F)).texOffs(18, 21)
				.addBox(-0.81F, 20.3389F, -9.7698F, 1.62F, 0.3222F, 9.72F, new CubeDeformation(0.0F)).texOffs(18, 21)
				.addBox(-0.145F, 19.771F, -10.1747F, 0.29F, 1.458F, 4.05F, new CubeDeformation(0.0F)).texOffs(18, 21)
				.addBox(-0.729F, 20.355F, -10.1747F, 1.458F, 0.29F, 4.05F, new CubeDeformation(0.0F)).texOffs(18, 21)
				.addBox(-0.1289F, 19.852F, -10.5798F, 0.2578F, 1.296F, 4.05F, new CubeDeformation(0.0F)).texOffs(18, 21)
				.addBox(-0.648F, 20.3711F, -10.5798F, 1.296F, 0.2578F, 4.05F, new CubeDeformation(0.0F)).texOffs(18, 21)
				.addBox(-0.1128F, 19.933F, -10.9848F, 0.2256F, 1.134F, 4.05F, new CubeDeformation(0.0F)).texOffs(18, 21)
				.addBox(-0.567F, 20.3872F, -10.9848F, 1.134F, 0.2256F, 4.05F, new CubeDeformation(0.0F)).texOffs(18, 21)
				.addBox(-0.0967F, 20.014F, -11.3897F, 0.1933F, 0.972F, 4.05F, new CubeDeformation(0.0F)).texOffs(18, 21)
				.addBox(-0.486F, 20.4033F, -11.3897F, 0.972F, 0.1933F, 4.05F, new CubeDeformation(0.0F)).texOffs(18, 21)
				.addBox(-0.0806F, 20.095F, -11.7947F, 0.1611F, 0.81F, 4.05F, new CubeDeformation(0.0F)).texOffs(18, 21)
				.addBox(-0.405F, 20.4194F, -11.7947F, 0.81F, 0.1611F, 4.05F, new CubeDeformation(0.0F)).texOffs(18, 21)
				.addBox(-0.0644F, 20.176F, -11.9972F, 0.1289F, 0.648F, 4.05F, new CubeDeformation(0.0F)).texOffs(18, 21)
				.addBox(-0.324F, 20.4356F, -11.9972F, 0.648F, 0.1289F, 4.05F, new CubeDeformation(0.0F)).texOffs(18, 21)
				.addBox(-0.0281F, 20.257F, -12.3212F, 0.0967F, 0.486F, 4.05F, new CubeDeformation(0.0F)).texOffs(18, 21)
				.addBox(-0.2227F, 20.4517F, -12.3212F, 0.486F, 0.0967F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.3645F, 20.338F, 0.6394F, 0.243F, 0.324F, 0.2417F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.81F, 20.3389F, -0.2523F, 1.62F, 0.3222F, 0.4252F, new CubeDeformation(0.0F)),
				PartPose.offset(-0.865F, -10.125F, -2.6902F));

		PartDefinition hexadecagon_r15 = group18.addOrReplaceChild("hexadecagon_r15", CubeListBuilder.create()
				.texOffs(18, 21)
				.addBox(-3.2959F, -0.1581F, -9.2034F, 0.243F, 0.324F, 0.2417F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-3.9426F, -0.1572F, -9.9403F, 0.81F, 0.3222F, 0.405F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-3.7812F, -0.1581F, -9.69F, 0.2417F, 0.324F, 0.243F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-3.3149F, -0.1572F, -9.6365F, 0.1822F, 0.3222F, 0.405F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-4.2679F, -0.1581F, -9.2034F, 0.243F, 0.324F, 0.2417F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-3.7812F, -0.1581F, -8.7181F, 0.2417F, 0.324F, 0.243F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.094F, 20.4961F, 10.5522F, 0.0F, -0.3927F, 0.0F));

		PartDefinition hexadecagon_r16 = group18.addOrReplaceChild("hexadecagon_r16", CubeListBuilder.create()
				.texOffs(18, 21).addBox(4.1986F, -0.1581F, -9.1314F, 0.243F, 0.324F, 0.2417F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(3.7132F, -0.1581F, -9.6181F, 0.2417F, 0.324F, 0.243F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(3.7132F, -0.1581F, -8.6461F, 0.2417F, 0.324F, 0.243F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(3.2266F, -0.1581F, -9.1314F, 0.243F, 0.324F, 0.2417F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(3.3063F, -0.1572F, -9.5646F, 0.1822F, 0.3222F, 0.405F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(3.3063F, -0.1572F, -9.8683F, 0.81F, 0.3222F, 0.405F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.094F, 20.4961F, 10.5522F, 0.0F, 0.3927F, 0.0F));

		PartDefinition hexadecagon_r17 = group18.addOrReplaceChild("hexadecagon_r17",
				CubeListBuilder.create().texOffs(18, 21)
						.addBox(-6.9783F, -0.1581F, -7.5979F, 0.2417F, 0.324F, 0.243F, new CubeDeformation(0.0F))
						.texOffs(18, 21)
						.addBox(-6.9783F, -0.1581F, -6.6259F, 0.2417F, 0.324F, 0.243F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.094F, 20.4961F, 10.5522F, 0.0F, -0.7854F, 0.0F));

		PartDefinition hexadecagon_r18 = group18.addOrReplaceChild("hexadecagon_r18", CubeListBuilder.create()
				.texOffs(18, 21).addBox(6.8696F, -0.1581F, -7.465F, 0.2417F, 0.324F, 0.243F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(6.8696F, -0.1581F, -6.493F, 0.2417F, 0.324F, 0.243F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.094F, 20.4961F, 10.5522F, 0.0F, 0.7854F, 0.0F));

		PartDefinition hexadecagon_r19 = group18.addOrReplaceChild("hexadecagon_r19", CubeListBuilder.create()
				.texOffs(18, 21).addBox(-0.136F, -0.0885F, -22.8734F, 0.486F, 0.0967F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.0587F, -0.2831F, -22.8734F, 0.0967F, 0.486F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.2357F, -0.0968F, -22.5494F, 0.648F, 0.1289F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.0239F, -0.3564F, -22.5494F, 0.1289F, 0.648F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.3167F, -0.1129F, -22.3469F, 0.81F, 0.1611F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.0078F, -0.4374F, -22.3469F, 0.1611F, 0.81F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.3977F, -0.1291F, -21.9419F, 0.972F, 0.1933F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.0084F, -0.5184F, -21.9419F, 0.1933F, 0.972F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.4787F, -0.1452F, -21.5369F, 1.134F, 0.2256F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.0245F, -0.5994F, -21.5369F, 0.2256F, 1.134F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.5597F, -0.1613F, -21.1319F, 1.296F, 0.2578F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.0406F, -0.6804F, -21.1319F, 0.2578F, 1.296F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.6407F, -0.1774F, -20.7269F, 1.458F, 0.29F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.0567F, -0.7614F, -20.7269F, 0.29F, 1.458F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.7217F, -0.1935F, -20.3219F, 1.62F, 0.3222F, 9.72F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.0728F, -0.8424F, -20.3219F, 0.3222F, 1.62F, 9.72F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.094F, 20.4961F, 10.5522F, 0.0F, 0.0F, 0.3927F));

		PartDefinition hexadecagon_r20 = group18.addOrReplaceChild("hexadecagon_r20", CubeListBuilder.create()
				.texOffs(18, 21).addBox(-0.1389F, -0.001F, -22.8734F, 0.486F, 0.0967F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.0557F, -0.1957F, -22.8734F, 0.0967F, 0.486F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.2386F, -0.0249F, -22.5494F, 0.648F, 0.1289F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.0209F, -0.2844F, -22.5494F, 0.1289F, 0.648F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.3196F, -0.041F, -22.3469F, 0.81F, 0.1611F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.0048F, -0.3654F, -22.3469F, 0.1611F, 0.81F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.4006F, -0.0571F, -21.9419F, 0.972F, 0.1933F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.0113F, -0.4464F, -21.9419F, 0.1934F, 0.972F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.4816F, -0.0732F, -21.5369F, 1.134F, 0.2256F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.0274F, -0.5274F, -21.5369F, 0.2256F, 1.134F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.5626F, -0.0893F, -21.1319F, 1.296F, 0.2578F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.0435F, -0.6084F, -21.1319F, 0.2578F, 1.296F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.6436F, -0.1054F, -20.7269F, 1.458F, 0.29F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.0596F, -0.6894F, -20.7269F, 0.29F, 1.458F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.7246F, -0.1216F, -20.3219F, 1.62F, 0.3222F, 9.72F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.0758F, -0.7704F, -20.3219F, 0.3222F, 1.62F, 9.72F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.094F, 20.4961F, 10.5522F, 0.0F, 0.0F, -0.3927F));

		PartDefinition hexadecagon_r21 = group18.addOrReplaceChild("hexadecagon_r21", CubeListBuilder.create()
				.texOffs(18, 21).addBox(0.0352F, -0.321F, -22.8734F, 0.0967F, 0.486F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(0.0048F, -0.3877F, -22.5494F, 0.1289F, 0.648F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.0114F, -0.4687F, -22.3469F, 0.1611F, 0.81F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.0275F, -0.5497F, -21.9419F, 0.1934F, 0.972F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.0436F, -0.6307F, -21.5369F, 0.2256F, 1.134F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.0597F, -0.7117F, -21.1319F, 0.2578F, 1.296F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.0758F, -0.7927F, -20.7269F, 0.29F, 1.458F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.0919F, -0.8737F, -20.3219F, 0.3222F, 1.62F, 9.72F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.094F, 20.4961F, 10.5522F, 0.0F, 0.0F, 0.7854F));

		PartDefinition hexadecagon_r22 = group18.addOrReplaceChild("hexadecagon_r22", CubeListBuilder.create()
				.texOffs(18, 21).addBox(0.0297F, -0.1595F, -22.8734F, 0.0967F, 0.486F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.0007F, -0.2548F, -22.5494F, 0.1289F, 0.648F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.0168F, -0.3358F, -22.3469F, 0.1611F, 0.81F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.0329F, -0.4168F, -21.9419F, 0.1933F, 0.972F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.0491F, -0.4978F, -21.5369F, 0.2256F, 1.134F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.0652F, -0.5788F, -21.1319F, 0.2578F, 1.296F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21).addBox(-0.0813F, -0.6598F, -20.7269F, 0.29F, 1.458F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(18, 21)
				.addBox(-0.0974F, -0.7408F, -20.3219F, 0.3222F, 1.62F, 9.72F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.094F, 20.4961F, 10.5522F, 0.0F, 0.0F, -0.7854F));

		PartDefinition group19 = group18.addOrReplaceChild("group19",
				CubeListBuilder.create().texOffs(44, 47)
						.addBox(-0.6424F, 19.843F, -6.1699F, 1.6848F, 0.3351F, 7.304F, new CubeDeformation(0.0F))
						.texOffs(44, 47).addBox(0.0324F, 19.1681F, -6.1699F, 0.3351F, 1.6848F, 7.304F,
								new CubeDeformation(0.0F)),
				PartPose.offset(-0.2001F, 0.5005F, -1.3149F));

		PartDefinition hexadecagon_r23 = group19.addOrReplaceChild("hexadecagon_r23",
				CubeListBuilder.create().texOffs(44, 47).addBox(-0.0906F, -0.8982F, -18.037F, 0.3351F, 1.6848F, 7.304F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.1061F, 19.9956F, 11.8671F, 0.0F, 0.0F, 0.7854F));

		PartDefinition hexadecagon_r24 = group19.addOrReplaceChild("hexadecagon_r24",
				CubeListBuilder.create().texOffs(44, 47)
						.addBox(-0.0751F, -0.8646F, -18.037F, 0.3351F, 1.6848F, 7.304F, new CubeDeformation(0.0F))
						.texOffs(44, 47)
						.addBox(-0.75F, -0.1897F, -18.037F, 1.6848F, 0.3351F, 7.304F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.1061F, 19.9956F, 11.8671F, 0.0F, 0.0F, 0.3927F));

		PartDefinition hexadecagon_r25 = group19.addOrReplaceChild("hexadecagon_r25",
				CubeListBuilder.create().texOffs(44, 47)
						.addBox(-0.0865F, -0.7927F, -18.037F, 0.3351F, 1.6848F, 7.304F, new CubeDeformation(0.0F))
						.texOffs(44, 47)
						.addBox(-0.7614F, -0.1179F, -18.037F, 1.6848F, 0.3351F, 7.304F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.1061F, 19.9956F, 11.8671F, 0.0F, 0.0F, -0.3927F));

		PartDefinition hexadecagon_r26 = group19.addOrReplaceChild("hexadecagon_r26",
				CubeListBuilder.create().texOffs(44, 47).addBox(-0.1117F, -0.7655F, -18.037F, 0.3351F, 1.6848F, 7.304F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.1061F, 19.9956F, 11.8671F, 0.0F, 0.0F, -0.7854F));

		PartDefinition centrleft2 = kureshus2.addOrReplaceChild("centrleft2", CubeListBuilder.create().texOffs(26, 25)
				.addBox(-0.9616F, 13.9832F, 1.5038F, 0.3222F, 1.1947F, 0.4252F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.9625F, 14.4899F, 1.2405F, 0.324F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.9625F, 14.4899F, 6.1815F, 0.324F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(26, 25)
				.addBox(-0.9616F, 13.9427F, 5.5538F, 0.3222F, 1.2353F, 0.4253F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.9496F, 13.9225F, 1.7265F, 0.2578F, 1.296F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-1.4688F, 14.4416F, 1.7265F, 1.296F, 0.2578F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.9625F, 14.8945F, 6.5059F, 0.324F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.9625F, 14.1655F, 6.5059F, 0.324F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.9625F, 14.4899F, 6.9105F, 0.324F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.9625F, 14.1655F, 0.8359F, 0.324F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.9625F, 14.4899F, 0.5115F, 0.324F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.9625F, 14.8945F, 0.8359F, 0.324F, 0.081F, 0.1611F,
						new CubeDeformation(0.0F)),
				PartPose.offset(0.5687F, -3.5938F, -5.675F));

		PartDefinition hexadecagon_r27 = centrleft2.addOrReplaceChild("hexadecagon_r27", CubeListBuilder.create()
				.texOffs(26, 25).addBox(-0.0535F, 2.6481F, -5.8238F, 0.324F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.0535F, 2.2436F, -6.1482F, 0.324F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.0535F, 1.9191F, -5.8238F, 0.324F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.0535F, 0.0738F, -0.1808F, 0.324F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(26, 25)
				.addBox(-0.0535F, -0.2507F, -0.5854F, 0.324F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(26, 25)
				.addBox(-0.0526F, -0.1962F, -1.3076F, 0.3222F, 0.729F, 0.4455F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.0535F, 0.4783F, -0.5854F, 0.324F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.0535F, 0.0738F, -0.9098F, 0.324F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.0535F, 2.2436F, -5.4192F, 0.324F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(26, 25)
				.addBox(-0.0526F, 1.9378F, -5.415F, 0.3222F, 0.729F, 0.4455F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.909F, 14.6211F, 7.1119F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r28 = centrleft2.addOrReplaceChild("hexadecagon_r28", CubeListBuilder.create()
				.texOffs(26, 25).addBox(-0.0535F, -4.4972F, -4.75F, 0.324F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(26, 25)
				.addBox(-0.0526F, -4.5953F, -3.9986F, 0.3222F, 0.1418F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.0535F, -4.4972F, -4.021F, 0.324F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(26, 25)
				.addBox(-0.0535F, -0.4879F, -0.0117F, 0.324F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(26, 25)
				.addBox(-0.0526F, -0.4956F, -0.7885F, 0.3222F, 0.2632F, 0.1215F, new CubeDeformation(0.0F))
				.texOffs(26, 25)
				.addBox(-0.0535F, -0.4879F, -0.7408F, 0.324F, 0.1611F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.909F, 14.6211F, 7.1119F, 0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r29 = centrleft2.addOrReplaceChild("hexadecagon_r29", CubeListBuilder.create()
				.texOffs(26, 25).addBox(-0.0535F, -2.0937F, -5.785F, 0.324F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(26, 25)
				.addBox(-0.0535F, -2.4982F, -6.1095F, 0.324F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.0535F, -2.8227F, -5.785F, 0.324F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(26, 25)
				.addBox(-0.0535F, -0.3284F, -0.1421F, 0.324F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.0535F, 0.0762F, -0.5466F, 0.324F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(26, 25)
				.addBox(-0.0526F, -0.6443F, -1.2643F, 0.3222F, 0.729F, 0.4455F, new CubeDeformation(0.0F))
				.texOffs(26, 25)
				.addBox(-0.0535F, -0.6528F, -0.5466F, 0.324F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(26, 25)
				.addBox(-0.0535F, -0.3284F, -0.8711F, 0.324F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(26, 25)
				.addBox(-0.0535F, -2.4982F, -5.3805F, 0.324F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(26, 25)
				.addBox(-0.0526F, -2.7408F, -5.3872F, 0.3222F, 0.729F, 0.4455F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.909F, 14.6211F, 7.1119F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r30 = centrleft2.addOrReplaceChild("hexadecagon_r30", CubeListBuilder.create()
				.texOffs(26, 25)
				.addBox(-0.0526F, 4.3766F, -4.0838F, 0.3222F, 0.162F, 0.1013F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.0535F, 4.2645F, -4.8216F, 0.324F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.0535F, 0.2552F, -0.0833F, 0.324F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(26, 25)
				.addBox(-0.0526F, 0.1471F, -0.882F, 0.3222F, 0.2025F, 0.1418F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.0535F, 0.2552F, -0.8123F, 0.324F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(26, 25)
				.addBox(-0.0535F, 4.2645F, -4.0926F, 0.324F, 0.1611F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.909F, 14.6211F, 7.1119F, -0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r31 = centrleft2.addOrReplaceChild("hexadecagon_r31",
				CubeListBuilder.create().texOffs(26, 25)
						.addBox(-0.5858F, -0.2094F, -5.3854F, 1.296F, 0.2578F, 4.05F, new CubeDeformation(0.0F))
						.texOffs(26, 25)
						.addBox(-0.0667F, -0.7285F, -5.3854F, 0.2578F, 1.296F, 4.05F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.909F, 14.6211F, 7.1119F, 0.0F, 0.0F, 0.3927F));

		PartDefinition hexadecagon_r32 = centrleft2.addOrReplaceChild("hexadecagon_r32", CubeListBuilder.create()
				.texOffs(26, 25).addBox(-0.5471F, -0.1419F, -5.3854F, 1.296F, 0.2578F, 4.05F, new CubeDeformation(0.0F))
				.texOffs(26, 25).addBox(-0.028F, -0.661F, -5.3854F, 0.2578F, 1.296F, 4.05F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.909F, 14.6211F, 7.1119F, 0.0F, 0.0F, -0.3927F));

		PartDefinition hexadecagon_r33 = centrleft2.addOrReplaceChild("hexadecagon_r33",
				CubeListBuilder.create().texOffs(26, 25).addBox(-0.1023F, -0.7462F, -5.3854F, 0.2578F, 1.296F, 4.05F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.909F, 14.6211F, 7.1119F, 0.0F, 0.0F, 0.7854F));

		PartDefinition hexadecagon_r34 = centrleft2.addOrReplaceChild("hexadecagon_r34",
				CubeListBuilder.create().texOffs(26, 25).addBox(-0.0307F, -0.6214F, -5.3854F, 0.2578F, 1.296F, 4.05F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.909F, 14.6211F, 7.1119F, 0.0F, 0.0F, -0.7854F));

		PartDefinition group20 = kureshus2.addOrReplaceChild("group20", CubeListBuilder.create(),
				PartPose.offset(-0.5563F, 4.1563F, 6.075F));

		PartDefinition group21 = group20.addOrReplaceChild("group21", CubeListBuilder.create(),
				PartPose.offset(0.5875F, -21.4306F, -2.2F));

		PartDefinition group22 = group21.addOrReplaceChild("group22", CubeListBuilder.create().texOffs(57, 18)
				.addBox(-0.6436F, 28.4533F, -1.8153F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.6436F, 28.4533F, -1.0862F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.239F, 28.4533F, -1.4908F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.968F, 28.4533F, -1.4908F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.6841F, 28.4533F, -2.767F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.6841F, 28.4533F, -2.038F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.2795F, 28.4533F, -2.4426F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-1.0085F, 28.4533F, -2.4426F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.887F, 28.5955F, -2.362F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.887F, 28.5955F, -1.633F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.887F, 29.0001F, -2.0376F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.887F, 28.271F, -2.0376F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.887F, 28.6765F, -1.4103F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.887F, 28.6765F, -0.6813F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.887F, 29.081F, -1.0858F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.887F, 28.352F, -1.0858F, 0.6075F, 0.081F, 0.1611F,
						new CubeDeformation(0.0F)),
				PartPose.offset(0.3F, -0.425F, -0.075F));

		PartDefinition hexadecagon_r35 = group22.addOrReplaceChild("hexadecagon_r35", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.2155F, 0.901F, 0.5336F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.2155F, 0.901F, 1.2626F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.2155F, 0.1708F, -0.0821F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.2155F, 0.1708F, 0.6469F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, 0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r36 = group22.addOrReplaceChild("hexadecagon_r36",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-0.2155F, -0.8965F, 1.1855F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.2155F, -0.1675F, 1.1855F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.2155F, -0.5721F, 1.5901F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.2155F, -0.5721F, 0.8611F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.2155F, -0.6072F, 0.2752F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.2155F, 0.1218F, 0.2752F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.2155F, -0.2827F, 0.6798F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.2155F, -0.2827F, -0.0492F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r37 = group22.addOrReplaceChild("hexadecagon_r37", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.2155F, 0.1427F, 1.1623F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.2155F, 0.8717F, 1.1623F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.2155F, 0.4671F, 1.5668F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.2155F, 0.4671F, 0.8378F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.2155F, -0.2964F, 0.314F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.2155F, 0.4326F, 0.314F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.2155F, 0.0281F, 0.7185F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.2155F, 0.0281F, -0.0105F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r38 = group22.addOrReplaceChild("hexadecagon_r38",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-0.2155F, -1.0192F, 1.3056F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.2155F, -1.0192F, 0.5766F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.2155F, -0.4035F, 0.5753F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.2155F, -0.4035F, -0.1537F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, -0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r39 = group22.addOrReplaceChild("hexadecagon_r39", CubeListBuilder.create()
				.texOffs(57, 18)
				.addBox(-0.3418F, -0.2734F, -0.1056F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(0.3872F, -0.2734F, -0.1056F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.0173F, -0.2734F, 0.299F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.0173F, -0.2734F, -0.43F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(0.0599F, -0.2734F, 0.7582F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(0.7889F, -0.2734F, 0.7582F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(0.3843F, -0.2734F, 1.1628F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(0.3843F, -0.2734F, 0.4338F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, 0.0F, -0.3927F, 0.0F));

		PartDefinition hexadecagon_r40 = group22.addOrReplaceChild("hexadecagon_r40", CubeListBuilder.create()
				.texOffs(57, 18)
				.addBox(-0.3426F, -0.2734F, -0.0536F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(0.3864F, -0.2734F, -0.0536F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.0182F, -0.2734F, 0.351F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.0182F, -0.2734F, -0.378F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.6694F, -0.2734F, 0.8412F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(0.0596F, -0.2734F, 0.8412F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.345F, -0.2734F, 1.2458F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.345F, -0.2734F, 0.5168F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, 0.0F, 0.3927F, 0.0F));

		PartDefinition hexadecagon_r41 = group22.addOrReplaceChild("hexadecagon_r41", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.0317F, -0.2734F, 0.2767F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.0317F, -0.2734F, -0.4523F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(0.6699F, -0.2734F, 0.921F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(0.6699F, -0.2734F, 0.192F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, 0.0F, -0.7854F, 0.0F));

		PartDefinition hexadecagon_r42 = group22.addOrReplaceChild("hexadecagon_r42", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.0332F, -0.2734F, 0.3728F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.0332F, -0.2734F, -0.3562F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.6776F, -0.2734F, 1.0745F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.6776F, -0.2734F, 0.3455F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, 0.0F, 0.7854F, 0.0F));

		PartDefinition group23 = group21.addOrReplaceChild("group23",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-0.6841F, 28.4533F, -0.8838F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18).addBox(-1.0085F, 28.4533F, -0.5593F, 0.081F, 0.405F, 0.1611F,
								new CubeDeformation(0.0F)),
				PartPose.offset(0.3F, -0.425F, -0.075F));

		PartDefinition hexadecagon_r43 = group23.addOrReplaceChild("hexadecagon_r43", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.2249F, 2.1277F, 2.0352F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.2249F, 2.1277F, 2.7642F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.2249F, 1.3974F, 1.4195F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.2249F, 1.3974F, 2.1485F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, 0.7121F, 0.0157F, 0.0442F));

		PartDefinition hexadecagon_r44 = group23.addOrReplaceChild("hexadecagon_r44", CubeListBuilder.create()
				.texOffs(57, 18)
				.addBox(-0.2249F, -1.8144F, 2.8934F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.2249F, -1.0854F, 2.8934F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.2249F, -1.49F, 3.298F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.2249F, -1.49F, 2.569F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.2249F, -1.5251F, 1.9831F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.2249F, -0.7961F, 1.9831F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.2249F, -1.2006F, 2.3877F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.2249F, -1.2006F, 1.6587F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, -0.466F, 0.0157F, 0.0442F));

		PartDefinition hexadecagon_r45 = group23.addOrReplaceChild("hexadecagon_r45", CubeListBuilder.create()
				.texOffs(57, 18)
				.addBox(-0.2249F, -0.5691F, 3.2064F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.2249F, 0.1599F, 3.2064F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.2249F, -0.2446F, 3.6109F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.2249F, -0.2446F, 2.8819F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.2249F, -0.6501F, 2.2546F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.2249F, 0.0789F, 2.2546F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.2249F, -0.3256F, 2.6592F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.2249F, -0.3256F, 1.9302F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(0.3826F, -0.4678F, 1.8496F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.0219F, -0.4678F, 2.2542F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.3059F, -0.4678F, 2.8014F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(0.4231F, -0.4678F, 2.8014F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(0.0186F, -0.4678F, 3.206F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(0.0186F, -0.4678F, 2.477F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, -0.0733F, 0.0157F, 0.0442F));

		PartDefinition hexadecagon_r46 = group23.addOrReplaceChild("hexadecagon_r46", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.2249F, 0.7013F, 3.019F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.2249F, 1.4303F, 3.019F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.2249F, 1.0257F, 3.4235F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.2249F, 1.0257F, 2.6945F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.2249F, 0.2622F, 2.1707F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.2249F, 0.9912F, 2.1707F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.2249F, 0.5867F, 2.5752F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.2249F, 0.5867F, 1.8462F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, 0.3194F, 0.0157F, 0.0442F));

		PartDefinition hexadecagon_r47 = group23.addOrReplaceChild("hexadecagon_r47",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-0.2249F, -2.5208F, 2.5322F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.2249F, -2.5208F, 1.8032F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.2249F, -1.9051F, 1.8019F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.2249F, -1.9051F, 1.073F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, -0.8587F, 0.0157F, 0.0442F));

		PartDefinition hexadecagon_r48 = group23.addOrReplaceChild("hexadecagon_r48", CubeListBuilder.create()
				.texOffs(57, 18).addBox(0.3789F, -0.2734F, 1.6343F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(0.7034F, -0.2734F, 1.3099F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, 0.0F, -0.3927F, 0.0F));

		PartDefinition hexadecagon_r49 = group23.addOrReplaceChild("hexadecagon_r49", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-1.0633F, -0.2734F, 1.6863F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.3343F, -0.2734F, 1.6863F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.7388F, -0.2734F, 1.3619F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, 0.0F, 0.3927F, 0.0F));

		PartDefinition hexadecagon_r50 = group23.addOrReplaceChild("hexadecagon_r50", CubeListBuilder.create()
				.texOffs(57, 18).addBox(1.1168F, -0.4678F, 1.6803F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(0.7123F, -0.4678F, 2.0848F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(0.7895F, -0.4678F, 2.5441F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(1.5185F, -0.4678F, 2.5441F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(1.1139F, -0.4678F, 2.9486F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(1.1139F, -0.4678F, 2.2196F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, -0.0788F, -0.3759F, 0.0743F));

		PartDefinition hexadecagon_r51 = group23.addOrReplaceChild("hexadecagon_r51", CubeListBuilder.create()
				.texOffs(57, 18).addBox(1.3258F, -0.4678F, 1.6474F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(2.0274F, -0.4678F, 2.2918F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(2.0274F, -0.4678F, 1.5628F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, -0.1018F, -0.767F, 0.1161F));

		PartDefinition hexadecagon_r52 = group23.addOrReplaceChild("hexadecagon_r52", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.7651F, -0.4678F, 2.1297F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-1.4163F, -0.4678F, 2.6199F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.6873F, -0.4678F, 2.6199F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-1.0919F, -0.4678F, 3.0245F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-1.0919F, -0.4678F, 2.2955F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, -0.0798F, 0.4073F, 0.0136F));

		PartDefinition hexadecagon_r53 = group23.addOrReplaceChild("hexadecagon_r53", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-1.404F, -0.4678F, 1.7303F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-2.0483F, -0.4678F, 2.432F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-2.0483F, -0.4678F, 1.703F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, -0.1051F, 0.7984F, -0.0301F));

		PartDefinition hexadecagon_r54 = group23.addOrReplaceChild("hexadecagon_r54",
				CubeListBuilder.create().texOffs(57, 18).addBox(1.2999F, -0.2734F, 0.8793F, 0.1611F, 0.405F, 0.081F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, 0.0F, -0.7854F, 0.0F));

		PartDefinition hexadecagon_r55 = group23.addOrReplaceChild("hexadecagon_r55",
				CubeListBuilder.create().texOffs(57, 18).addBox(-1.3649F, -0.2734F, 0.9755F, 0.1611F, 0.405F, 0.081F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6715F, 28.7267F, -2.3631F, 0.0F, 0.7854F, 0.0F));

		PartDefinition group24 = group20.addOrReplaceChild("group24", CubeListBuilder.create(),
				PartPose.offset(1.325F, -12.25F, -18.5F));

		PartDefinition group25 = group24.addOrReplaceChild("group25", CubeListBuilder.create().texOffs(57, 18)
				.addBox(-1.2435F, 14.6857F, 4.6902F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-1.2435F, 15.4147F, 4.6902F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-1.2435F, 15.0102F, 4.3658F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-1.2435F, 15.0102F, 5.0948F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-1.0406F, 14.8882F, 4.872F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-1.0406F, 14.8882F, 5.601F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.636F, 14.8882F, 5.1964F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-1.365F, 14.8882F, 5.1964F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 4.0F, 0.0F));

		PartDefinition hexadecagon_r56 = group25.addOrReplaceChild("hexadecagon_r56", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-3.5527F, -0.2329F, -8.069F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-2.8237F, -0.2329F, -8.069F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-3.2282F, -0.2329F, -7.6645F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-3.2282F, -0.2329F, -8.3935F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 15.1211F, 13.8619F, 0.0F, -0.3927F, 0.0F));

		PartDefinition hexadecagon_r57 = group25.addOrReplaceChild("hexadecagon_r57", CubeListBuilder.create()
				.texOffs(57, 18).addBox(3.018F, -0.2329F, -7.955F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(3.747F, -0.2329F, -7.955F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(3.3424F, -0.2329F, -7.5504F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(3.3424F, -0.2329F, -8.2794F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 15.1211F, 13.8619F, 0.0F, 0.3927F, 0.0F));

		PartDefinition hexadecagon_r58 = group25.addOrReplaceChild("hexadecagon_r58",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-6.0457F, -0.2329F, -5.8518F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-6.0457F, -0.2329F, -6.5808F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 15.1211F, 13.8619F, 0.0F, -0.7854F, 0.0F));

		PartDefinition hexadecagon_r59 = group25.addOrReplaceChild("hexadecagon_r59",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(6.0953F, -0.2329F, -5.6411F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(6.0953F, -0.2329F, -6.3701F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 15.1211F, 13.8619F, 0.0F, 0.7854F, 0.0F));

		PartDefinition hexadecagon_r60 = group25.addOrReplaceChild("hexadecagon_r60",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-0.1345F, 3.3704F, -8.0868F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, 3.3704F, -8.8158F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, 3.775F, -8.4914F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, 3.046F, -8.4914F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 15.1211F, 13.8619F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r61 = group25.addOrReplaceChild("hexadecagon_r61",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-0.1345F, -3.5877F, -8.0635F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, -3.5877F, -8.7925F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, -3.1831F, -8.4681F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, -3.9121F, -8.4681F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 15.1211F, 13.8619F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r62 = group25.addOrReplaceChild("hexadecagon_r62",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-0.1345F, 6.731F, -6.5305F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, 6.002F, -6.5305F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 15.1211F, 13.8619F, -0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r63 = group25.addOrReplaceChild("hexadecagon_r63",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-0.1345F, -6.1259F, -6.4875F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, -6.8549F, -6.4875F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 15.1211F, 13.8619F, 0.7854F, 0.0F, 0.0F));

		PartDefinition group26 = group24.addOrReplaceChild("group26", CubeListBuilder.create().texOffs(57, 18)
				.addBox(-1.2435F, 15.9357F, 5.5479F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-1.2435F, 16.6647F, 5.5479F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-1.2435F, 16.2602F, 5.2235F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-1.2435F, 16.2602F, 5.9525F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-1.0406F, 16.0977F, 5.669F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.636F, 16.0977F, 5.9934F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-1.365F, 16.0977F, 5.9934F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-1.0406F, 16.0977F, 6.398F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 2.75F, 0.175F));

		PartDefinition hexadecagon_r64 = group26.addOrReplaceChild("hexadecagon_r64", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-3.1807F, -0.2734F, -7.171F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-2.8563F, -0.2734F, -6.7665F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-2.4517F, -0.2734F, -7.171F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-2.8563F, -0.2734F, -7.4955F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 16.3711F, 13.6869F, 0.0F, -0.3927F, 0.0F));

		PartDefinition hexadecagon_r65 = group26.addOrReplaceChild("hexadecagon_r65", CubeListBuilder.create()
				.texOffs(57, 18).addBox(5.408F, -0.2734F, -4.9538F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(5.408F, -0.2734F, -5.6828F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 16.3711F, 13.6869F, 0.0F, 0.7854F, 0.0F));

		PartDefinition hexadecagon_r66 = group26.addOrReplaceChild("hexadecagon_r66", CubeListBuilder.create()
				.texOffs(57, 18).addBox(2.9704F, -0.2734F, -6.6524F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(3.375F, -0.2734F, -7.057F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(2.646F, -0.2734F, -7.057F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(2.9704F, -0.2734F, -7.3814F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 16.3711F, 13.6869F, 0.0F, 0.3927F, 0.0F));

		PartDefinition hexadecagon_r67 = group26.addOrReplaceChild("hexadecagon_r67",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-5.3584F, -0.2734F, -5.1645F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-5.3584F, -0.2734F, -5.8935F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 16.3711F, 13.6869F, 0.0F, -0.7854F, 0.0F));

		PartDefinition hexadecagon_r68 = group26.addOrReplaceChild("hexadecagon_r68",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-0.1345F, 2.9752F, -7.1326F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, 2.9752F, -7.8616F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, 3.3798F, -7.5372F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, 2.6508F, -7.5372F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 16.3711F, 13.6869F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r69 = group26.addOrReplaceChild("hexadecagon_r69",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-0.1345F, -3.1925F, -7.1094F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, -3.1925F, -7.8384F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, -2.7879F, -7.514F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, -3.5169F, -7.514F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 16.3711F, 13.6869F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r70 = group26.addOrReplaceChild("hexadecagon_r70",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-0.1345F, 6.0007F, -5.8002F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, 5.2717F, -5.8002F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 16.3711F, 13.6869F, -0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r71 = group26.addOrReplaceChild("hexadecagon_r71",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-0.1345F, -5.3956F, -5.7573F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, -6.1246F, -5.7573F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 16.3711F, 13.6869F, 0.7854F, 0.0F, 0.0F));

		PartDefinition group27 = group24.addOrReplaceChild("group27", CubeListBuilder.create().texOffs(57, 18)
				.addBox(-1.2435F, 17.0703F, 6.2497F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-1.2435F, 17.7993F, 6.2497F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-1.2435F, 17.3947F, 5.9252F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-1.2435F, 17.3947F, 6.6542F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-1.0406F, 17.293F, 6.3708F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-1.0406F, 17.293F, 7.0998F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.636F, 17.293F, 6.6952F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-1.365F, 17.293F, 6.6952F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 1.575F, 0.425F));

		PartDefinition hexadecagon_r72 = group27.addOrReplaceChild("hexadecagon_r72",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-2.8165F, -0.2531F, -6.2917F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-2.0875F, -0.2531F, -6.2917F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-2.492F, -0.2531F, -5.8872F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-2.492F, -0.2531F, -6.6162F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 17.5461F, 13.4369F, 0.0F, -0.3927F, 0.0F));

		PartDefinition hexadecagon_r73 = group27.addOrReplaceChild("hexadecagon_r73", CubeListBuilder.create()
				.texOffs(57, 18).addBox(2.2818F, -0.2531F, -6.1777F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(3.0108F, -0.2531F, -6.1777F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(2.6062F, -0.2531F, -5.7731F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(2.6062F, -0.2531F, -6.5021F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 17.5461F, 13.4369F, 0.0F, 0.3927F, 0.0F));

		PartDefinition hexadecagon_r74 = group27.addOrReplaceChild("hexadecagon_r74",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-4.6854F, -0.2531F, -4.4915F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-4.6854F, -0.2531F, -5.2205F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 17.5461F, 13.4369F, 0.0F, -0.7854F, 0.0F));

		PartDefinition hexadecagon_r75 = group27.addOrReplaceChild("hexadecagon_r75", CubeListBuilder.create()
				.texOffs(57, 18).addBox(4.735F, -0.2531F, -4.2808F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(4.735F, -0.2531F, -5.0098F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 17.5461F, 13.4369F, 0.0F, 0.7854F, 0.0F));

		PartDefinition hexadecagon_r76 = group27.addOrReplaceChild("hexadecagon_r76",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-0.1345F, 2.5736F, -6.2689F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, 2.5736F, -6.9978F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, 2.9781F, -6.6734F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, 2.2491F, -6.6734F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 17.5461F, 13.4369F, -0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r77 = group27.addOrReplaceChild("hexadecagon_r77",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-0.1345F, -2.8656F, -6.2146F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, -2.8656F, -6.9436F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, -2.4611F, -6.6192F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, -3.1901F, -6.6192F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 17.5461F, 13.4369F, 0.3927F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r78 = group27.addOrReplaceChild("hexadecagon_r78",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-0.1345F, 5.2991F, -5.1559F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, 4.5701F, -5.1559F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 17.5461F, 13.4369F, -0.7854F, 0.0F, 0.0F));

		PartDefinition hexadecagon_r79 = group27.addOrReplaceChild("hexadecagon_r79",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-0.1345F, -4.7513F, -5.0556F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.1345F, -5.4803F, -5.0556F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.109F, 17.5461F, 13.4369F, 0.7854F, 0.0F, 0.0F));

		PartDefinition group28 = group20.addOrReplaceChild("group28", CubeListBuilder.create(),
				PartPose.offset(0.0F, -7.7625F, 3.1125F));

		PartDefinition group29 = group28.addOrReplaceChild("group29", CubeListBuilder.create(),
				PartPose.offset(0.0F, -7.0F, 0.0F));

		PartDefinition hexadecagon_r80 = group29.addOrReplaceChild("hexadecagon_r80", CubeListBuilder.create()
				.texOffs(57, 18).addBox(2.8705F, -2.1288F, 8.4598F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(2.546F, -2.1288F, 8.7843F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(3.2751F, -2.1288F, 8.7843F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(2.8705F, -2.1288F, 9.1889F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.216F, 21.6336F, -7.7506F, -0.369F, -0.2586F, 0.3458F));

		PartDefinition hexadecagon_r81 = group29.addOrReplaceChild("hexadecagon_r81", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.7466F, -2.1288F, 8.9144F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.342F, -2.1288F, 9.2388F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-1.071F, -2.1288F, 9.2388F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.7466F, -2.1288F, 9.6434F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.99F, -2.0069F, 9.4206F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.99F, -2.0069F, 10.1496F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.99F, -2.3314F, 9.7451F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.99F, -1.6024F, 9.7451F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.216F, 21.6336F, -7.7506F, -0.3584F, 0.109F, 0.2065F));

		PartDefinition hexadecagon_r82 = group29.addOrReplaceChild("hexadecagon_r82", CubeListBuilder.create()
				.texOffs(57, 18).addBox(6.0383F, -2.1288F, 6.6557F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(6.0383F, -2.1288F, 7.3847F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.216F, 21.6336F, -7.7506F, -0.4429F, -0.6204F, 0.5162F));

		PartDefinition hexadecagon_r83 = group29.addOrReplaceChild("hexadecagon_r83", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-3.8577F, -2.1288F, 8.2745F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-4.2623F, -2.1288F, 7.9501F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-4.5867F, -2.1288F, 8.2745F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-4.2623F, -2.1288F, 8.6791F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.216F, 21.6336F, -7.7506F, -0.4027F, 0.4743F, 0.055F));

		PartDefinition hexadecagon_r84 = group29.addOrReplaceChild("hexadecagon_r84",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-7.1413F, -2.1288F, 5.7139F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-7.1413F, -2.1288F, 6.4428F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.216F, 21.6336F, -7.7506F, -0.5403F, 0.8259F, -0.1681F));

		PartDefinition hexadecagon_r85 = group29.addOrReplaceChild("hexadecagon_r85", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.99F, 5.9096F, 8.2293F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.99F, 5.1806F, 8.2293F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.216F, 21.6336F, -7.7506F, 0.427F, 0.109F, 0.2065F));

		PartDefinition hexadecagon_r86 = group29.addOrReplaceChild("hexadecagon_r86", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.99F, -5.6204F, 7.9355F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.99F, -5.6204F, 8.6645F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.99F, -5.9448F, 8.2599F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.99F, -5.2158F, 8.2599F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.216F, 21.6336F, -7.7506F, -0.7511F, 0.109F, 0.2065F));

		PartDefinition hexadecagon_r87 = group29.addOrReplaceChild("hexadecagon_r87", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.99F, 1.8998F, 9.4099F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.99F, 1.8998F, 10.1389F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.99F, 1.5754F, 9.7343F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.99F, 2.3044F, 9.7343F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.216F, 21.6336F, -7.7506F, 0.0343F, 0.109F, 0.2065F));

		PartDefinition hexadecagon_r88 = group29.addOrReplaceChild("hexadecagon_r88", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.99F, -8.7149F, 5.5051F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.99F, -7.9859F, 5.5051F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.216F, 21.6336F, -7.7506F, -1.1438F, 0.109F, 0.2065F));

		PartDefinition group30 = group28.addOrReplaceChild("group30", CubeListBuilder.create(),
				PartPose.offset(-0.15F, -7.725F, -2.65F));

		PartDefinition hexadecagon_r89 = group30.addOrReplaceChild("hexadecagon_r89",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-6.2504F, -0.8195F, 5.4917F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-6.2504F, -0.8195F, 6.2207F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, -0.3204F, 0.8173F, -0.0964F));

		PartDefinition hexadecagon_r90 = group30.addOrReplaceChild("hexadecagon_r90", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-3.5242F, -0.8195F, 7.4039F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-3.1196F, -0.8195F, 7.7284F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-3.8486F, -0.8195F, 7.7284F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, -0.2404F, 0.4393F, 0.0372F));

		PartDefinition hexadecagon_r91 = group30.addOrReplaceChild("hexadecagon_r91", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.2737F, -0.8195F, 8.1273F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(0.1308F, -0.8195F, 8.4518F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.5982F, -0.8195F, 8.4518F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.5172F, -0.6975F, 8.5728F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, -0.2175F, 0.0566F, 0.1285F));

		PartDefinition hexadecagon_r92 = group30.addOrReplaceChild("hexadecagon_r92", CubeListBuilder.create()
				.texOffs(57, 18).addBox(3.0062F, -0.8195F, 7.5518F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(3.4107F, -0.8195F, 7.8762F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(2.6817F, -0.8195F, 7.8762F, 0.081F, 0.405F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, -0.2295F, -0.3266F, 0.2158F));

		PartDefinition hexadecagon_r93 = group30.addOrReplaceChild("hexadecagon_r93",
				CubeListBuilder.create().texOffs(57, 18).addBox(5.8161F, -0.8195F, 5.7648F, 0.1611F, 0.405F, 0.081F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, -0.2873F, -0.7067F, 0.3306F));

		PartDefinition hexadecagon_r94 = group30.addOrReplaceChild("hexadecagon_r94",
				CubeListBuilder.create().texOffs(57, 18).addBox(-3.8748F, -2.1086F, 7.7437F, 0.1611F, 0.405F, 0.081F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, -0.4027F, 0.4743F, 0.055F));

		PartDefinition hexadecagon_r95 = group30.addOrReplaceChild("hexadecagon_r95", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.7466F, -2.1086F, 8.6309F, 0.1611F, 0.405F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.99F, -1.9867F, 9.0764F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.99F, -2.3111F, 8.6718F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.99F, -1.5821F, 8.6718F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, -0.3584F, 0.109F, 0.2065F));

		PartDefinition hexadecagon_r96 = group30.addOrReplaceChild("hexadecagon_r96",
				CubeListBuilder.create().texOffs(57, 18).addBox(2.483F, -1.9871F, 8.2534F, 0.1611F, 0.405F, 0.081F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, -0.369F, -0.2586F, 0.3458F));

		PartDefinition hexadecagon_r97 = group30.addOrReplaceChild("hexadecagon_r97",
				CubeListBuilder.create().texOffs(57, 18).addBox(5.3223F, -1.9871F, 6.6688F, 0.1611F, 0.405F, 0.081F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, -0.4429F, -0.6204F, 0.5162F));

		PartDefinition hexadecagon_r98 = group30.addOrReplaceChild("hexadecagon_r98",
				CubeListBuilder.create().texOffs(57, 18).addBox(-0.5172F, -4.0863F, 7.6533F, 0.6075F, 0.1611F, 0.081F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, -0.6102F, 0.0566F, 0.1285F));

		PartDefinition hexadecagon_r99 = group30.addOrReplaceChild("hexadecagon_r99",
				CubeListBuilder.create().texOffs(57, 18).addBox(-0.5172F, 2.7851F, 8.1256F, 0.6075F, 0.1611F, 0.081F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, 0.1752F, 0.0566F, 0.1285F));

		PartDefinition hexadecagon_r100 = group30.addOrReplaceChild("hexadecagon_r100", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.99F, -5.191F, 7.6807F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.99F, -5.5154F, 7.2761F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.99F, -4.7864F, 7.2761F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, -0.7511F, 0.109F, 0.2065F));

		PartDefinition hexadecagon_r101 = group30.addOrReplaceChild("hexadecagon_r101", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.99F, 1.5078F, 9.1396F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.99F, 1.1834F, 8.735F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.99F, 1.9124F, 8.735F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, 0.0343F, 0.109F, 0.2065F));

		PartDefinition hexadecagon_r102 = group30.addOrReplaceChild("hexadecagon_r102",
				CubeListBuilder.create().texOffs(57, 18).addBox(-0.99F, -7.9417F, 4.7605F, 0.6075F, 0.081F, 0.1611F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, -1.1438F, 0.109F, 0.2065F));

		PartDefinition hexadecagon_r103 = group30.addOrReplaceChild("hexadecagon_r103",
				CubeListBuilder.create().texOffs(57, 18).addBox(-0.5172F, 5.507F, 6.704F, 0.6075F, 0.081F, 0.1611F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, 0.5679F, 0.0566F, 0.1285F));

		PartDefinition hexadecagon_r104 = group30.addOrReplaceChild("hexadecagon_r104",
				CubeListBuilder.create().texOffs(57, 18).addBox(-0.5172F, -6.4606F, 5.8315F, 0.6075F, 0.081F, 0.1611F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, -1.0029F, 0.0566F, 0.1285F));

		PartDefinition hexadecagon_r105 = group30.addOrReplaceChild("hexadecagon_r105",
				CubeListBuilder.create().texOffs(57, 18).addBox(-0.99F, 5.1651F, 7.4561F, 0.6075F, 0.081F, 0.1611F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, 0.427F, 0.109F, 0.2065F));

		PartDefinition group31 = group28.addOrReplaceChild("group31", CubeListBuilder.create(),
				PartPose.offset(-0.15F, -7.725F, -2.65F));

		PartDefinition hexadecagon_r106 = group31.addOrReplaceChild("hexadecagon_r106", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.5172F, -3.722F, 7.503F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.5172F, -4.0465F, 7.0985F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.5172F, -3.3175F, 7.0985F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.5172F, -3.722F, 6.774F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, -0.6102F, 0.0566F, 0.1285F));

		PartDefinition hexadecagon_r107 = group31.addOrReplaceChild("hexadecagon_r107", CubeListBuilder.create()
				.texOffs(57, 18)
				.addBox(-0.5172F, -0.6975F, 8.3501F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.5172F, -1.022F, 7.9455F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.5172F, -0.293F, 7.9455F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.5172F, -0.6975F, 7.6211F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, -0.2175F, 0.0566F, 0.1285F));

		PartDefinition hexadecagon_r108 = group31.addOrReplaceChild("hexadecagon_r108", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.5172F, 2.4209F, 7.9752F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.5172F, 2.0964F, 7.5707F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.5172F, 2.8254F, 7.5707F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18)
				.addBox(-0.5172F, 2.4209F, 7.2462F, 0.6075F, 0.1611F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, 0.1752F, 0.0566F, 0.1285F));

		PartDefinition hexadecagon_r109 = group31.addOrReplaceChild("hexadecagon_r109",
				CubeListBuilder.create().texOffs(57, 18)
						.addBox(-0.5172F, -6.5166F, 5.1585F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
						.texOffs(57, 18)
						.addBox(-0.5172F, -5.7876F, 5.1585F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, -1.0029F, 0.0566F, 0.1285F));

		PartDefinition hexadecagon_r110 = group31.addOrReplaceChild("hexadecagon_r110", CubeListBuilder.create()
				.texOffs(57, 18).addBox(-0.5172F, 4.834F, 6.031F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(57, 18).addBox(-0.5172F, 5.563F, 6.031F, 0.6075F, 0.081F, 0.1611F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.366F, 22.3586F, -5.1006F, 0.5679F, 0.0566F, 0.1285F));

		PartDefinition group32 = group20.addOrReplaceChild("group32", CubeListBuilder.create(),
				PartPose.offset(0.15F, -0.625F, -0.075F));

		PartDefinition centrright2 = kureshus2.addOrReplaceChild("centrright2", CubeListBuilder.create(),
				PartPose.offset(-0.6312F, -1.2188F, 6.025F));

		PartDefinition hexadecagon_r111 = centrright2.addOrReplaceChild("hexadecagon_r111", CubeListBuilder.create()
				.texOffs(21, 27).addBox(2.6809F, -0.8037F, 7.3367F, 0.1611F, 0.324F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(21, 27).addBox(3.0854F, -0.8037F, 6.9321F, 0.081F, 0.324F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(21, 27).addBox(2.3564F, -0.8037F, 6.9321F, 0.081F, 0.324F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(21, 27).addBox(2.6809F, -0.8037F, 6.6076F, 0.1611F, 0.324F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.291F, 12.2461F, -4.5881F, -0.2295F, -0.3266F, 0.2158F));

		PartDefinition hexadecagon_r112 = centrright2.addOrReplaceChild("hexadecagon_r112", CubeListBuilder.create()
				.texOffs(21, 27).addBox(5.1543F, -0.8037F, 5.7461F, 0.1611F, 0.324F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(21, 27).addBox(5.1543F, -0.8037F, 5.0171F, 0.1611F, 0.324F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.291F, 12.2461F, -4.5881F, -0.2873F, -0.7067F, 0.3306F));

		PartDefinition hexadecagon_r113 = centrright2.addOrReplaceChild("hexadecagon_r113", CubeListBuilder.create()
				.texOffs(21, 27).addBox(-3.0866F, -0.8037F, 7.2353F, 0.1611F, 0.324F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(21, 27).addBox(-2.6821F, -0.8037F, 6.8308F, 0.081F, 0.324F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(21, 27).addBox(-3.4111F, -0.8037F, 6.8308F, 0.081F, 0.324F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(21, 27)
				.addBox(-3.0866F, -0.8037F, 6.5063F, 0.1611F, 0.324F, 0.081F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.291F, 12.2461F, -4.5881F, -0.2404F, 0.4393F, 0.0372F));

		PartDefinition hexadecagon_r114 = centrright2.addOrReplaceChild("hexadecagon_r114", CubeListBuilder.create()
				.texOffs(21, 27).addBox(-0.213F, -0.8037F, 7.8596F, 0.1611F, 0.324F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(21, 27).addBox(0.1916F, -0.8037F, 7.455F, 0.081F, 0.324F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(21, 27).addBox(-0.5374F, -0.8037F, 7.455F, 0.081F, 0.324F, 0.1611F, new CubeDeformation(0.0F))
				.texOffs(21, 27).addBox(-0.213F, -0.8037F, 6.9889F, 0.1611F, 0.324F, 0.2228F, new CubeDeformation(0.0F))
				.texOffs(21, 27).addBox(-0.8817F, -0.8028F, 3.7489F, 1.62F, 0.3222F, 3.24F, new CubeDeformation(0.0F))
				.texOffs(21, 27).addBox(-0.2328F, -1.4517F, 3.7489F, 0.3222F, 1.62F, 3.24F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.291F, 12.2461F, -4.5881F, -0.2175F, 0.0566F, 0.1285F));

		PartDefinition hexadecagon_r115 = centrright2.addOrReplaceChild("hexadecagon_r115", CubeListBuilder.create()
				.texOffs(21, 27).addBox(-5.5027F, -0.8037F, 5.5588F, 0.1611F, 0.324F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(21, 27).addBox(-5.5027F, -0.8037F, 4.8299F, 0.1611F, 0.324F, 0.081F, new CubeDeformation(0.0F))
				.texOffs(21, 27)
				.addBox(-5.4989F, -0.8028F, 4.385F, 0.4455F, 0.3222F, 0.5063F, new CubeDeformation(0.0F))
				.texOffs(21, 27)
				.addBox(-5.0534F, -0.8028F, 4.8306F, 0.5467F, 0.3222F, 0.5265F, new CubeDeformation(0.0F))
				.texOffs(21, 27)
				.addBox(-3.8586F, -0.8231F, 2.6436F, 1.6605F, 0.4032F, 0.5265F, new CubeDeformation(0.0F))
				.texOffs(21, 27)
				.addBox(-3.1904F, -0.8231F, 2.1981F, 0.4455F, 0.4032F, 0.5265F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.291F, 12.2461F, -4.5881F, -0.3204F, 0.8173F, -0.0964F));

		PartDefinition hexadecagon_r116 = centrright2.addOrReplaceChild("hexadecagon_r116", CubeListBuilder.create()
				.texOffs(21, 27).addBox(-1.1218F, -0.7266F, 3.7489F, 1.62F, 0.3222F, 3.24F, new CubeDeformation(0.0F))
				.texOffs(21, 27).addBox(-0.4729F, -1.3755F, 3.7489F, 0.3222F, 1.62F, 3.24F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.291F, 12.2461F, -4.5881F, -0.18F, 0.1351F, 0.5152F));

		PartDefinition hexadecagon_r117 = centrright2.addOrReplaceChild("hexadecagon_r117", CubeListBuilder.create()
				.texOffs(21, 27).addBox(-0.6306F, -0.7814F, 3.7489F, 1.62F, 0.3222F, 3.24F, new CubeDeformation(0.0F))
				.texOffs(21, 27).addBox(0.0183F, -1.4303F, 3.7489F, 0.3222F, 1.62F, 3.24F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.291F, 12.2461F, -4.5881F, -0.2226F, -0.0302F, -0.2546F));

		PartDefinition hexadecagon_r118 = centrright2.addOrReplaceChild("hexadecagon_r118",
				CubeListBuilder.create().texOffs(21, 27).addBox(-0.6655F, -1.2131F, 3.7489F, 0.3222F, 1.62F, 3.24F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.291F, 12.2461F, -4.5881F, -0.1148F, 0.1935F, 0.909F));

		PartDefinition hexadecagon_r119 = centrright2.addOrReplaceChild("hexadecagon_r119",
				CubeListBuilder.create().texOffs(21, 27).addBox(0.242F, -1.3144F, 3.7489F, 0.3222F, 1.62F, 3.24F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.291F, 12.2461F, -4.5881F, -0.1948F, -0.1126F, -0.6397F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		kureshus2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}