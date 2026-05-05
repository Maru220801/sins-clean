// Made with Blockbench 4.10.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class ModelFallingStone<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			new ResourceLocation("modid", "fallingstone"), "main");
	private final ModelPart hexadecagon2;
	private final ModelPart hexadecagon3;
	private final ModelPart hexadecagon4;
	private final ModelPart hexadecagon5;
	private final ModelPart hexadecagon6;
	private final ModelPart hexadecagon7;
	private final ModelPart hexadecagon8;
	private final ModelPart hexadecagon9;
	private final ModelPart hexadecagon10;
	private final ModelPart hexadecagon11;
	private final ModelPart hexadecagon12;
	private final ModelPart hexadecagon;

	public ModelFallingStone(ModelPart root) {
		this.hexadecagon2 = root.getChild("hexadecagon2");
		this.hexadecagon3 = root.getChild("hexadecagon3");
		this.hexadecagon4 = root.getChild("hexadecagon4");
		this.hexadecagon5 = root.getChild("hexadecagon5");
		this.hexadecagon6 = root.getChild("hexadecagon6");
		this.hexadecagon7 = root.getChild("hexadecagon7");
		this.hexadecagon8 = root.getChild("hexadecagon8");
		this.hexadecagon9 = root.getChild("hexadecagon9");
		this.hexadecagon10 = root.getChild("hexadecagon10");
		this.hexadecagon11 = root.getChild("hexadecagon11");
		this.hexadecagon12 = root.getChild("hexadecagon12");
		this.hexadecagon = root.getChild("hexadecagon");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition hexadecagon2 = partdefinition.addOrReplaceChild("hexadecagon2", CubeListBuilder.create(),
				PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition hexadecagon_r1 = hexadecagon2.addOrReplaceChild("hexadecagon_r1",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-5.0F, -37.0F, -0.9946F, 10.0F, 5.0F, 1.9891F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.9946F, -37.0F, -5.0F, 1.9891F, 5.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.3927F, 3.1416F));

		PartDefinition hexadecagon_r2 = hexadecagon2.addOrReplaceChild("hexadecagon_r2",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-5.0F, -37.0F, -0.9946F, 10.0F, 5.0F, 1.9891F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.9946F, -37.0F, -5.0F, 1.9891F, 5.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.0F, 3.1416F));

		PartDefinition hexadecagon_r3 = hexadecagon2.addOrReplaceChild("hexadecagon_r3",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-5.0F, -37.0F, -0.9946F, 10.0F, 5.0F, 1.9891F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.9946F, -37.0F, -5.0F, 1.9891F, 5.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.3927F, 3.1416F));

		PartDefinition hexadecagon_r4 = hexadecagon2.addOrReplaceChild("hexadecagon_r4",
				CubeListBuilder.create().texOffs(2, 6).addBox(-0.9946F, -37.0F, -5.0F, 1.9891F, 5.0F, 10.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.7854F, 3.1416F));

		PartDefinition hexadecagon_r5 = hexadecagon2.addOrReplaceChild("hexadecagon_r5",
				CubeListBuilder.create().texOffs(2, 6).addBox(-0.9946F, -37.0F, -5.0F, 1.9891F, 5.0F, 10.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.7854F, -3.1416F));

		PartDefinition hexadecagon3 = partdefinition.addOrReplaceChild("hexadecagon3", CubeListBuilder.create(),
				PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition hexadecagon_r6 = hexadecagon3.addOrReplaceChild("hexadecagon_r6",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-6.0F, -39.5F, -1.1935F, 12.0F, 4.5F, 2.3869F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-1.1935F, -39.5F, -6.0F, 2.3869F, 4.5F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.3927F, 3.1416F));

		PartDefinition hexadecagon_r7 = hexadecagon3.addOrReplaceChild("hexadecagon_r7",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-6.0F, -39.5F, -1.1935F, 12.0F, 4.5F, 2.3869F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-1.1935F, -39.5F, -6.0F, 2.3869F, 4.5F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.0F, 3.1416F));

		PartDefinition hexadecagon_r8 = hexadecagon3.addOrReplaceChild("hexadecagon_r8",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-6.0F, -39.5F, -1.1935F, 12.0F, 4.5F, 2.3869F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-1.1935F, -39.5F, -6.0F, 2.3869F, 4.5F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.3927F, 3.1416F));

		PartDefinition hexadecagon_r9 = hexadecagon3.addOrReplaceChild("hexadecagon_r9",
				CubeListBuilder.create().texOffs(2, 6).addBox(-1.1935F, -39.5F, -6.0F, 2.3869F, 4.5F, 12.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.7854F, 3.1416F));

		PartDefinition hexadecagon_r10 = hexadecagon3.addOrReplaceChild("hexadecagon_r10",
				CubeListBuilder.create().texOffs(2, 6).addBox(-1.1935F, -39.5F, -6.0F, 2.3869F, 4.5F, 12.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.7854F, -3.1416F));

		PartDefinition hexadecagon4 = partdefinition.addOrReplaceChild("hexadecagon4", CubeListBuilder.create(),
				PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition hexadecagon_r11 = hexadecagon4.addOrReplaceChild("hexadecagon_r11",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-5.5F, -37.0F, -1.094F, 11.0F, 3.7F, 2.188F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-1.094F, -37.0F, -5.5F, 2.188F, 3.7F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.3927F, 3.1416F));

		PartDefinition hexadecagon_r12 = hexadecagon4.addOrReplaceChild("hexadecagon_r12",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-5.5F, -37.0F, -1.094F, 11.0F, 3.7F, 2.188F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-1.094F, -37.0F, -5.5F, 2.188F, 3.7F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.0F, 3.1416F));

		PartDefinition hexadecagon_r13 = hexadecagon4.addOrReplaceChild("hexadecagon_r13",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-5.5F, -37.0F, -1.094F, 11.0F, 3.7F, 2.188F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-1.094F, -37.0F, -5.5F, 2.188F, 3.7F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.3927F, 3.1416F));

		PartDefinition hexadecagon_r14 = hexadecagon4.addOrReplaceChild("hexadecagon_r14",
				CubeListBuilder.create().texOffs(2, 6).addBox(-1.094F, -37.0F, -5.5F, 2.188F, 3.7F, 11.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.7854F, 3.1416F));

		PartDefinition hexadecagon_r15 = hexadecagon4.addOrReplaceChild("hexadecagon_r15",
				CubeListBuilder.create().texOffs(2, 6).addBox(-1.094F, -37.0F, -5.5F, 2.188F, 3.7F, 11.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.7854F, -3.1416F));

		PartDefinition hexadecagon5 = partdefinition.addOrReplaceChild("hexadecagon5", CubeListBuilder.create(),
				PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition hexadecagon_r16 = hexadecagon5.addOrReplaceChild("hexadecagon_r16",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-4.5F, -33.0F, -0.8951F, 9.0F, 3.5F, 1.7902F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.8951F, -33.0F, -4.5F, 1.7902F, 3.5F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.3927F, 3.1416F));

		PartDefinition hexadecagon_r17 = hexadecagon5.addOrReplaceChild("hexadecagon_r17",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-4.5F, -33.0F, -0.8951F, 9.0F, 3.5F, 1.7902F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.8951F, -33.0F, -4.5F, 1.7902F, 3.5F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.0F, 3.1416F));

		PartDefinition hexadecagon_r18 = hexadecagon5.addOrReplaceChild("hexadecagon_r18",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-4.5F, -33.0F, -0.8951F, 9.0F, 3.5F, 1.7902F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.8951F, -33.0F, -4.5F, 1.7902F, 3.5F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.3927F, 3.1416F));

		PartDefinition hexadecagon_r19 = hexadecagon5.addOrReplaceChild("hexadecagon_r19",
				CubeListBuilder.create().texOffs(2, 6).addBox(-0.8951F, -33.0F, -4.5F, 1.7902F, 3.5F, 9.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.7854F, 3.1416F));

		PartDefinition hexadecagon_r20 = hexadecagon5.addOrReplaceChild("hexadecagon_r20",
				CubeListBuilder.create().texOffs(2, 6).addBox(-0.8951F, -33.0F, -4.5F, 1.7902F, 3.5F, 9.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.7854F, -3.1416F));

		PartDefinition hexadecagon6 = partdefinition.addOrReplaceChild("hexadecagon6", CubeListBuilder.create(),
				PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition hexadecagon_r21 = hexadecagon6.addOrReplaceChild("hexadecagon_r21",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-4.0F, -30.5F, -0.7957F, 8.0F, 4.0F, 1.5913F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.7957F, -30.5F, -4.0F, 1.5913F, 4.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.3927F, 3.1416F));

		PartDefinition hexadecagon_r22 = hexadecagon6.addOrReplaceChild("hexadecagon_r22",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-4.0F, -30.5F, -0.7957F, 8.0F, 4.0F, 1.5913F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.7957F, -30.5F, -4.0F, 1.5913F, 4.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.0F, 3.1416F));

		PartDefinition hexadecagon_r23 = hexadecagon6.addOrReplaceChild("hexadecagon_r23",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-4.0F, -30.5F, -0.7957F, 8.0F, 4.0F, 1.5913F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.7957F, -30.5F, -4.0F, 1.5913F, 4.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.3927F, 3.1416F));

		PartDefinition hexadecagon_r24 = hexadecagon6.addOrReplaceChild("hexadecagon_r24",
				CubeListBuilder.create().texOffs(2, 6).addBox(-0.7957F, -30.5F, -4.0F, 1.5913F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.7854F, 3.1416F));

		PartDefinition hexadecagon_r25 = hexadecagon6.addOrReplaceChild("hexadecagon_r25",
				CubeListBuilder.create().texOffs(2, 6).addBox(-0.7957F, -30.5F, -4.0F, 1.5913F, 4.0F, 8.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.7854F, -3.1416F));

		PartDefinition hexadecagon7 = partdefinition.addOrReplaceChild("hexadecagon7", CubeListBuilder.create(),
				PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition hexadecagon_r26 = hexadecagon7.addOrReplaceChild("hexadecagon_r26",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-3.5F, -27.0F, -0.6962F, 7.0F, 4.0F, 1.3924F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.6962F, -27.0F, -3.5F, 1.3924F, 4.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.3927F, 3.1416F));

		PartDefinition hexadecagon_r27 = hexadecagon7.addOrReplaceChild("hexadecagon_r27",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-3.5F, -27.0F, -0.6962F, 7.0F, 4.0F, 1.3924F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.6962F, -27.0F, -3.5F, 1.3924F, 4.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.0F, 3.1416F));

		PartDefinition hexadecagon_r28 = hexadecagon7.addOrReplaceChild("hexadecagon_r28",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-3.5F, -27.0F, -0.6962F, 7.0F, 4.0F, 1.3924F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.6962F, -27.0F, -3.5F, 1.3924F, 4.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.3927F, 3.1416F));

		PartDefinition hexadecagon_r29 = hexadecagon7.addOrReplaceChild("hexadecagon_r29",
				CubeListBuilder.create().texOffs(2, 6).addBox(-0.6962F, -27.0F, -3.5F, 1.3924F, 4.0F, 7.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.7854F, 3.1416F));

		PartDefinition hexadecagon_r30 = hexadecagon7.addOrReplaceChild("hexadecagon_r30",
				CubeListBuilder.create().texOffs(2, 6).addBox(-0.6962F, -27.0F, -3.5F, 1.3924F, 4.0F, 7.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.7854F, -3.1416F));

		PartDefinition hexadecagon8 = partdefinition.addOrReplaceChild("hexadecagon8", CubeListBuilder.create(),
				PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition hexadecagon_r31 = hexadecagon8.addOrReplaceChild("hexadecagon_r31",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-3.0F, -24.0F, -0.5967F, 6.0F, 6.0F, 1.1935F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.5967F, -24.0F, -3.0F, 1.1935F, 6.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.3927F, 3.1416F));

		PartDefinition hexadecagon_r32 = hexadecagon8.addOrReplaceChild("hexadecagon_r32",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-3.0F, -24.0F, -0.5967F, 6.0F, 6.0F, 1.1935F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.5967F, -24.0F, -3.0F, 1.1935F, 6.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.0F, 3.1416F));

		PartDefinition hexadecagon_r33 = hexadecagon8.addOrReplaceChild("hexadecagon_r33",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-3.0F, -24.0F, -0.5967F, 6.0F, 6.0F, 1.1935F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.5967F, -24.0F, -3.0F, 1.1935F, 6.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.3927F, 3.1416F));

		PartDefinition hexadecagon_r34 = hexadecagon8.addOrReplaceChild("hexadecagon_r34",
				CubeListBuilder.create().texOffs(2, 6).addBox(-0.5967F, -24.0F, -3.0F, 1.1935F, 6.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.7854F, 3.1416F));

		PartDefinition hexadecagon_r35 = hexadecagon8.addOrReplaceChild("hexadecagon_r35",
				CubeListBuilder.create().texOffs(2, 6).addBox(-0.5967F, -24.0F, -3.0F, 1.1935F, 6.0F, 6.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.7854F, -3.1416F));

		PartDefinition hexadecagon9 = partdefinition.addOrReplaceChild("hexadecagon9", CubeListBuilder.create(),
				PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition hexadecagon_r36 = hexadecagon9.addOrReplaceChild("hexadecagon_r36",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-2.5F, -19.0F, -0.4973F, 5.0F, 4.0F, 0.9946F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.4973F, -19.0F, -2.5F, 0.9946F, 4.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.3927F, 3.1416F));

		PartDefinition hexadecagon_r37 = hexadecagon9.addOrReplaceChild("hexadecagon_r37",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-2.5F, -19.0F, -0.4973F, 5.0F, 4.0F, 0.9946F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.4973F, -19.0F, -2.5F, 0.9946F, 4.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.0F, 3.1416F));

		PartDefinition hexadecagon_r38 = hexadecagon9.addOrReplaceChild("hexadecagon_r38",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-2.5F, -19.0F, -0.4973F, 5.0F, 4.0F, 0.9946F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.4973F, -19.0F, -2.5F, 0.9946F, 4.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.3927F, 3.1416F));

		PartDefinition hexadecagon_r39 = hexadecagon9.addOrReplaceChild("hexadecagon_r39",
				CubeListBuilder.create().texOffs(2, 6).addBox(-0.4973F, -19.0F, -2.5F, 0.9946F, 4.0F, 5.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.7854F, 3.1416F));

		PartDefinition hexadecagon_r40 = hexadecagon9.addOrReplaceChild("hexadecagon_r40",
				CubeListBuilder.create().texOffs(2, 6).addBox(-0.4973F, -19.0F, -2.5F, 0.9946F, 4.0F, 5.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.7854F, -3.1416F));

		PartDefinition hexadecagon10 = partdefinition.addOrReplaceChild("hexadecagon10", CubeListBuilder.create(),
				PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition hexadecagon_r41 = hexadecagon10.addOrReplaceChild("hexadecagon_r41",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-2.0F, -16.0F, -0.3978F, 4.0F, 5.0F, 0.7956F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.3978F, -16.0F, -2.0F, 0.7956F, 5.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.3927F, 3.1416F));

		PartDefinition hexadecagon_r42 = hexadecagon10.addOrReplaceChild("hexadecagon_r42",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-2.0F, -16.0F, -0.3978F, 4.0F, 5.0F, 0.7956F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.3978F, -16.0F, -2.0F, 0.7956F, 5.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.0F, 3.1416F));

		PartDefinition hexadecagon_r43 = hexadecagon10.addOrReplaceChild("hexadecagon_r43",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-2.0F, -16.0F, -0.3978F, 4.0F, 5.0F, 0.7956F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.3978F, -16.0F, -2.0F, 0.7956F, 5.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.3927F, 3.1416F));

		PartDefinition hexadecagon_r44 = hexadecagon10.addOrReplaceChild("hexadecagon_r44",
				CubeListBuilder.create().texOffs(2, 6).addBox(-0.3978F, -16.0F, -2.0F, 0.7956F, 5.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.7854F, 3.1416F));

		PartDefinition hexadecagon_r45 = hexadecagon10.addOrReplaceChild("hexadecagon_r45",
				CubeListBuilder.create().texOffs(2, 6).addBox(-0.3978F, -16.0F, -2.0F, 0.7956F, 5.0F, 4.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.7854F, -3.1416F));

		PartDefinition hexadecagon11 = partdefinition.addOrReplaceChild("hexadecagon11", CubeListBuilder.create(),
				PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition hexadecagon_r46 = hexadecagon11.addOrReplaceChild("hexadecagon_r46",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-1.5F, -11.75F, -0.2984F, 3.0F, 5.0F, 0.5967F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.2984F, -11.75F, -1.5F, 0.5967F, 5.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.3927F, 3.1416F));

		PartDefinition hexadecagon_r47 = hexadecagon11.addOrReplaceChild("hexadecagon_r47",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-1.5F, -11.75F, -0.2984F, 3.0F, 5.0F, 0.5967F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.2984F, -11.75F, -1.5F, 0.5967F, 5.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.0F, 3.1416F));

		PartDefinition hexadecagon_r48 = hexadecagon11.addOrReplaceChild("hexadecagon_r48",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-1.5F, -11.75F, -0.2984F, 3.0F, 5.0F, 0.5967F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.2984F, -11.75F, -1.5F, 0.5967F, 5.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.3927F, 3.1416F));

		PartDefinition hexadecagon_r49 = hexadecagon11.addOrReplaceChild("hexadecagon_r49",
				CubeListBuilder.create().texOffs(2, 6).addBox(-0.2984F, -11.75F, -1.5F, 0.5967F, 5.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.7854F, 3.1416F));

		PartDefinition hexadecagon_r50 = hexadecagon11.addOrReplaceChild("hexadecagon_r50",
				CubeListBuilder.create().texOffs(2, 6).addBox(-0.2984F, -11.75F, -1.5F, 0.5967F, 5.0F, 3.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.7854F, -3.1416F));

		PartDefinition hexadecagon12 = partdefinition.addOrReplaceChild("hexadecagon12", CubeListBuilder.create(),
				PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition hexadecagon_r51 = hexadecagon12.addOrReplaceChild("hexadecagon_r51",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-1.0F, -8.0F, -0.1989F, 2.0F, 3.5F, 0.3978F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.1989F, -8.0F, -1.0F, 0.3978F, 3.5F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.3927F, 3.1416F));

		PartDefinition hexadecagon_r52 = hexadecagon12.addOrReplaceChild("hexadecagon_r52",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-1.0F, -8.0F, -0.1989F, 2.0F, 3.5F, 0.3978F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.1989F, -8.0F, -1.0F, 0.3978F, 3.5F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.0F, 3.1416F));

		PartDefinition hexadecagon_r53 = hexadecagon12.addOrReplaceChild("hexadecagon_r53",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-1.0F, -8.0F, -0.1989F, 2.0F, 3.5F, 0.3978F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.1989F, -8.0F, -1.0F, 0.3978F, 3.5F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.3927F, 3.1416F));

		PartDefinition hexadecagon_r54 = hexadecagon12.addOrReplaceChild("hexadecagon_r54",
				CubeListBuilder.create().texOffs(2, 6).addBox(-0.1989F, -8.0F, -1.0F, 0.3978F, 3.5F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.7854F, 3.1416F));

		PartDefinition hexadecagon_r55 = hexadecagon12.addOrReplaceChild("hexadecagon_r55",
				CubeListBuilder.create().texOffs(2, 6).addBox(-0.1989F, -8.0F, -1.0F, 0.3978F, 3.5F, 2.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.7854F, -3.1416F));

		PartDefinition hexadecagon = partdefinition.addOrReplaceChild("hexadecagon", CubeListBuilder.create(),
				PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition hexadecagon_r56 = hexadecagon.addOrReplaceChild("hexadecagon_r56",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-0.5F, -5.0F, -0.0995F, 1.0F, 2.5F, 0.1989F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.0995F, -5.0F, -0.5F, 0.1989F, 2.5F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.3927F, 3.1416F));

		PartDefinition hexadecagon_r57 = hexadecagon.addOrReplaceChild("hexadecagon_r57",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-0.5F, -5.0F, -0.0995F, 1.0F, 2.5F, 0.1989F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.0995F, -5.0F, -0.5F, 0.1989F, 2.5F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.0F, 3.1416F));

		PartDefinition hexadecagon_r58 = hexadecagon.addOrReplaceChild("hexadecagon_r58",
				CubeListBuilder.create().texOffs(2, 6)
						.addBox(-0.5F, -5.0F, -0.0995F, 1.0F, 2.5F, 0.1989F, new CubeDeformation(0.0F)).texOffs(2, 6)
						.addBox(-0.0995F, -5.0F, -0.5F, 0.1989F, 2.5F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.3927F, 3.1416F));

		PartDefinition hexadecagon_r59 = hexadecagon.addOrReplaceChild("hexadecagon_r59",
				CubeListBuilder.create().texOffs(2, 6).addBox(-0.0995F, -5.0F, -0.5F, 0.1989F, 2.5F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, -0.7854F, 3.1416F));

		PartDefinition hexadecagon_r60 = hexadecagon.addOrReplaceChild("hexadecagon_r60",
				CubeListBuilder.create().texOffs(2, 6).addBox(-0.0995F, -5.0F, -0.5F, 0.1989F, 2.5F, 1.0F,
						new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -31.475F, 0.0F, 0.0F, 0.7854F, -3.1416F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw,
			float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay,
			float red, float green, float blue, float alpha) {
		hexadecagon2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		hexadecagon3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		hexadecagon4.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		hexadecagon5.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		hexadecagon6.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		hexadecagon7.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		hexadecagon8.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		hexadecagon9.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		hexadecagon10.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		hexadecagon11.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		hexadecagon12.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		hexadecagon.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}