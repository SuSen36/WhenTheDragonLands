package susen36.dragonlands.client.model;


import com.mojang.math.Quaternion;
import com.mojang.math.Vector3f;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.enderdragon.phases.EnderDragonPhase;
import susen36.dragonlands.EpicDragonFight;
import susen36.dragonlands.client.anim.DragonAnimKeyFrames;
import susen36.dragonlands.entitypatch.IDragonPatch;
import susen36.dragonlands.entitypatch.enderdragon.PatchedPhases;

public class EnderDragonModel extends HierarchicalModel<EnderDragon> {
	public static final ModelLayerLocation DRAGON = new ModelLayerLocation(new ResourceLocation(EpicDragonFight.MODID, "dragon"), "main");
	private final ModelPart root;
	private float partialTick;
	private final ModelPart body;
	private final ModelPart jaw;
	private final ModelPart left_wing;
	private final ModelPart left_wing_tip;
	private final ModelPart right_wing;
	private final ModelPart right_wing_tip;
	private final ModelPart front_left_leg;
	private final ModelPart front_left_shin;
	private final ModelPart front_left_foot;
	private final ModelPart front_right_leg;
	private final ModelPart front_right_shin;
	private final ModelPart front_right_foot;
	private final ModelPart back_left_leg;
	private final ModelPart back_left_shin;
	private final ModelPart back_left_foot;
	private final ModelPart back_right_leg;
	private final ModelPart back_right_shin;
	private final ModelPart back_right_foot;

	private final ModelPart[] neck = new ModelPart[6]; // Five neck segments followed by the head.
	private final ModelPart[] tail = new ModelPart[12];

	public EnderDragonModel(ModelPart root) {
		this.root = root;
		this.body = root.getChild("root").getChild("body");
		ModelPart parent = this.body;
		for (int i = 0; i < 5; ++i) {
			parent = parent.getChild("neck" + (i + 1));
			this.neck[i] = parent;
		}
		this.neck[5] = parent.getChild("head");
		this.jaw = this.neck[5].getChild("jaw");
		this.left_wing = this.body.getChild("left_wing");
		this.left_wing_tip = this.left_wing.getChild("left_wing_tip");
		this.right_wing = this.body.getChild("right_wing");
		this.right_wing_tip = this.right_wing.getChild("right_wing_tip");
		this.front_left_leg = this.body.getChild("front_left_leg");
		this.front_left_shin = this.front_left_leg.getChild("front_left_shin");
		this.front_left_foot = this.front_left_shin.getChild("front_left_foot");
		this.front_right_leg = this.body.getChild("front_right_leg");
		this.front_right_shin = this.front_right_leg.getChild("front_right_shin");
		this.front_right_foot = this.front_right_shin.getChild("front_right_foot");
		this.back_left_leg = this.body.getChild("back_left_leg");
		this.back_left_shin = this.back_left_leg.getChild("back_left_shin");
		this.back_left_foot = this.back_left_shin.getChild("back_left_foot");
		this.back_right_leg = this.body.getChild("back_right_leg");
		this.back_right_shin = this.back_right_leg.getChild("back_right_shin");
		this.back_right_foot = this.back_right_shin.getChild("back_right_foot");
		parent = this.body;
		for (int i = 0; i < this.tail.length; ++i) {
			parent = parent.getChild("tail" + (i + 1));
			this.tail[i] = parent;
		}
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 28.0F, 0.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-12.0F, 0.0F, -16.0F, 24.0F, 24.0F, 64.0F, new CubeDeformation(0.0F))
				.texOffs(220, 53).addBox(-1.0F, -6.0F, -10.0F, 2.0F, 6.0F, 12.0F, new CubeDeformation(0.0F))
				.texOffs(220, 53).addBox(-1.0F, -6.0F, 10.0F, 2.0F, 6.0F, 12.0F, new CubeDeformation(0.0F))
				.texOffs(220, 53).addBox(-1.0F, -6.0F, 30.0F, 2.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -52.0F, -19.0F));

		PartDefinition neck1 = body.addOrReplaceChild("neck1", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0F, -5.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
				.texOffs(48, 0).addBox(-1.0F, -9.0F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 13.0F, -21.0F));

		PartDefinition neck2 = neck1.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0F, -5.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
				.texOffs(48, 0).addBox(-1.0F, -9.0F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -10.0F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0F, -5.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
				.texOffs(48, 0).addBox(-1.0F, -9.0F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -10.0F));

		PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0F, -5.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
				.texOffs(48, 0).addBox(-1.0F, -9.0F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -10.0F));

		PartDefinition neck5 = neck4.addOrReplaceChild("neck5", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0F, -5.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
				.texOffs(48, 0).addBox(-1.0F, -9.0F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -10.0F));

		PartDefinition head = neck5.addOrReplaceChild("head", CubeListBuilder.create().texOffs(176, 44).addBox(-6.0F, -1.0F, -24.0F, 12.0F, 5.0F, 16.0F, new CubeDeformation(0.0F))
				.texOffs(112, 30).addBox(-8.0F, -8.0F, -10.0F, 16.0F, 16.0F, 16.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(3.0F, -12.0F, -4.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F))
				.texOffs(112, 0).addBox(3.0F, -3.0F, -22.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(112, 0).mirror().addBox(-5.0F, -3.0F, -22.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(0, 0).mirror().addBox(-5.0F, -12.0F, -4.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, -1.0F, -10.0F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(176, 65).addBox(-6.0F, 0.0F, -16.0F, 12.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 4.0F, -8.0F));

		PartDefinition left_wing = body.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(112, 88).mirror().addBox(0.0F, -4.0F, -4.0F, 56.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(-56, 88).mirror().addBox(0.0F, 0.0F, 2.0F, 56.0F, 0.0F, 56.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(12.0F, 1.0F, -6.0F));

		PartDefinition left_wing_tip = left_wing.addOrReplaceChild("left_wing_tip", CubeListBuilder.create().texOffs(112, 136).mirror().addBox(0.0F, -2.0F, -2.0F, 56.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(-56, 144).mirror().addBox(0.0F, 0.0F, 2.0F, 56.0F, 0.0F, 56.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(56.0F, 0.0F, 0.0F));

		PartDefinition right_wing = body.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(-56, 88).addBox(-56.0F, 0.0F, 2.0F, 56.0F, 0.0F, 56.0F, new CubeDeformation(0.0F))
				.texOffs(112, 88).addBox(-56.0F, -4.0F, -4.0F, 56.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(-12.0F, 1.0F, -6.0F));

		PartDefinition right_wing_tip = right_wing.addOrReplaceChild("right_wing_tip", CubeListBuilder.create().texOffs(-56, 144).addBox(-56.0F, 0.0F, 2.0F, 56.0F, 0.0F, 56.0F, new CubeDeformation(0.0F))
				.texOffs(112, 136).addBox(-56.0F, -2.0F, -2.0F, 56.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-56.0F, 0.0F, 0.0F));

		PartDefinition front_left_leg = body.addOrReplaceChild("front_left_leg", CubeListBuilder.create().texOffs(112, 104).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 24.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.0F, 12.0F, -6.0F, 1.2999F, 0.0F, 0.0F));

		PartDefinition front_left_shin = front_left_leg.addOrReplaceChild("front_left_shin", CubeListBuilder.create().texOffs(226, 138).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 24.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, -0.5F, 0.0F, 0.0F));

		PartDefinition front_left_foot = front_left_shin.addOrReplaceChild("front_left_foot", CubeListBuilder.create().texOffs(144, 104).addBox(-4.0F, 0.0F, -12.0F, 8.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.75F, 0.0F, 0.0F));

		PartDefinition front_right_leg = body.addOrReplaceChild("front_right_leg", CubeListBuilder.create().texOffs(112, 104).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 24.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0F, 12.0F, -6.0F, 1.2999F, 0.0F, 0.0F));

		PartDefinition front_right_shin = front_right_leg.addOrReplaceChild("front_right_shin", CubeListBuilder.create().texOffs(226, 138).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 24.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, -0.5F, 0.0F, 0.0F));

		PartDefinition front_right_foot = front_right_shin.addOrReplaceChild("front_right_foot", CubeListBuilder.create().texOffs(144, 104).addBox(-4.0F, 0.0F, -12.0F, 8.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.75F, 0.0F, 0.0F));

		PartDefinition back_left_leg = body.addOrReplaceChild("back_left_leg", CubeListBuilder.create().texOffs(0, 0).addBox(-11.0F, -8.0F, -5.0F, 16.0F, 32.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.0F, 12.0F, 34.0F, 1.0001F, 0.0F, 0.0F));

		PartDefinition back_left_shin = back_left_leg.addOrReplaceChild("back_left_shin", CubeListBuilder.create().texOffs(196, 0).addBox(-8.0F, -8.0F, -4.0F, 12.0F, 32.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 24.0F, 0.0F, 0.5F, 0.0F, 0.0F));

		PartDefinition back_left_foot = back_left_shin.addOrReplaceChild("back_left_foot", CubeListBuilder.create().texOffs(112, 0).addBox(-11.0F, -2.0F, -14.0F, 18.0F, 6.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.75F, 0.0F, 0.0F));

		PartDefinition back_right_leg = body.addOrReplaceChild("back_right_leg", CubeListBuilder.create().texOffs(0, 0).addBox(-11.0F, -8.0F, -5.0F, 16.0F, 32.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.0F, 12.0F, 34.0F, 1.0001F, 0.0F, 0.0F));

		PartDefinition back_right_shin = back_right_leg.addOrReplaceChild("back_right_shin", CubeListBuilder.create().texOffs(196, 0).addBox(-8.0F, -8.0F, -4.0F, 12.0F, 32.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 24.0F, 0.0F, 0.5F, 0.0F, 0.0F));

		PartDefinition back_right_foot = back_right_shin.addOrReplaceChild("back_right_foot", CubeListBuilder.create().texOffs(112, 0).addBox(-11.0F, -2.0F, -14.0F, 18.0F, 6.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.75F, 0.0F, 0.0F));

		PartDefinition tail1 = body.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0F, -5.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
				.texOffs(48, 0).addBox(-1.0F, -9.0F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 7.0F, 53.0F));

		PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0F, -5.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
				.texOffs(48, 0).addBox(-1.0F, -9.0F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 10.0F));

		PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0F, -5.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
				.texOffs(48, 0).addBox(-1.0F, -9.0F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 10.0F));

		PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0F, -5.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
				.texOffs(48, 0).addBox(-1.0F, -9.0F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 10.0F));

		PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0F, -5.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
				.texOffs(48, 0).addBox(-1.0F, -9.0F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 10.0F));

		PartDefinition tail6 = tail5.addOrReplaceChild("tail6", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0F, -5.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
				.texOffs(48, 0).addBox(-1.0F, -9.0F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 10.0F));

		PartDefinition tail7 = tail6.addOrReplaceChild("tail7", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0F, -5.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
				.texOffs(48, 0).addBox(-1.0F, -9.0F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 10.0F));

		PartDefinition tail8 = tail7.addOrReplaceChild("tail8", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0F, -5.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
				.texOffs(48, 0).addBox(-1.0F, -9.0F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 10.0F));

		PartDefinition tail9 = tail8.addOrReplaceChild("tail9", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0F, -5.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
				.texOffs(48, 0).addBox(-1.0F, -9.0F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 10.0F));

		PartDefinition tail10 = tail9.addOrReplaceChild("tail10", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0F, -5.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
				.texOffs(48, 0).addBox(-1.0F, -9.0F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 10.0F));

		PartDefinition tail11 = tail10.addOrReplaceChild("tail11", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0F, -5.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
				.texOffs(48, 0).addBox(-1.0F, -9.0F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 10.0F));

		PartDefinition tail12 = tail11.addOrReplaceChild("tail12", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0F, -5.0F, -5.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
				.texOffs(48, 0).addBox(-1.0F, -9.0F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 10.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void prepareMobModel(EnderDragon dragon, float limbSwing, float limbSwingAmount, float partialTick) {
		super.prepareMobModel(dragon, limbSwing, limbSwingAmount, partialTick);
		this.partialTick = partialTick;
	}

	@Override
	public void setupAnim(EnderDragon entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		if (entity instanceof IDragonPatch dragonPatch) {
			// Sample the active clips at death onset; partial ticks still advance the dissolve and rays.
			float poseAge = entity.dragonDeathTime > 0 ? Math.max(0, entity.tickCount - entity.dragonDeathTime + 1) : ageInTicks;
			this.animate(dragonPatch.getIdleAnimationState(), DragonAnimKeyFrames.idle, poseAge);
			this.animate(dragonPatch.getWalkAnimationState(), DragonAnimKeyFrames.walk, poseAge);
			this.animate(dragonPatch.getFlyAnimationState(), DragonAnimKeyFrames.fly, poseAge);
			this.animate(dragonPatch.getAttack1AnimationState(), DragonAnimKeyFrames.attack1, poseAge);
			this.animate(dragonPatch.getAttack2AnimationState(), DragonAnimKeyFrames.attack2, poseAge);
			this.animate(dragonPatch.getLeftTailSweepAnimationState(), DragonAnimKeyFrames.left_tail_sweep, poseAge);
			this.animate(dragonPatch.getRightTailSweepAnimationState(), DragonAnimKeyFrames.right_tail_sweep, poseAge);
			// Add only the firing motion; the fly clock and wingbeat never restart.
			this.animate(dragonPatch.getFlyFireballAnimationState(), DragonAnimKeyFrames.fly_fireball, poseAge);
			this.animate(dragonPatch.getGroundToFlyAnimationState(), DragonAnimKeyFrames.ground_to_fly, poseAge);
			this.animate(dragonPatch.getFireballAnimationState(), DragonAnimKeyFrames.fireball, poseAge);
			this.animate(dragonPatch.getFlyToGroundAnimationState(), DragonAnimKeyFrames.fly_to_ground, poseAge);

			EnderDragonPhase<?> currentPhase = entity.getPhaseManager().getCurrentPhase().getPhase();
			float weight = dragonPatch.getFlightHistoryWeight(this.partialTick);
			if (weight > 0.0F) {
				double[] five = entity.getLatencyPos(5, this.partialTick);
				float turn = Mth.wrapDegrees((float)(five[0] - entity.getLatencyPos(10, this.partialTick)[0]));
				float rollReference = Mth.wrapDegrees((float)(five[0] + turn * 0.5F));
				Quaternion animatedBody = rotationZYX(this.body.xRot, this.body.yRot, this.body.zRot);
				float bank = -turn * 1.5F * Mth.DEG_TO_RAD * weight;
				// Vanilla pivots at Y=16 model pixels; its body origin is Y=4, as measured on the same mesh.
				float shiftX = 12.0F * Mth.sin(bank);
				float shiftY = 12.0F * (1.0F - Mth.cos(bank));
				this.body.x += shiftX;
				this.body.y += shiftY;
				this.body.zRot += bank;
				Quaternion bankedBody = rotationZYX(this.body.xRot, this.body.yRot, this.body.zRot);
				if (bank != 0.0F) {
					// Vanilla renders these chains outside the banked torso group. Undo the inherited pivot too.
					Quaternion inverseBanked = bankedBody.copy();
					inverseBanked.conj();
					keepAttachment(this.neck[0], animatedBody, inverseBanked, shiftX, shiftY);
					keepAttachment(this.tail[0], animatedBody, inverseBanked, shiftX, shiftY);
				}

				double[] base = entity.getLatencyPos(6, this.partialTick);
				Quaternion animatedChain = animatedBody.copy();
				Quaternion parentPose = bankedBody;
				for (int i = 0; i < this.neck.length; ++i) {
					boolean head = i == 5;
					double[] sample = i == 0 ? five : entity.getLatencyPos(5 - i, this.partialTick);
					float gain = head ? 1.0F : 1.5F;
					// Keep the flight offset while fading out; the vanilla sitting offset depends on the segment index.
					float pitch = head ? 0.0F : (float)(sample[1] - base[1]) * 7.5F;
					float yaw = Mth.wrapDegrees((float)(sample[0] - base[0])) * gain;
					float roll = -Mth.wrapDegrees((float)(sample[0] - rollReference)) * gain;
					parentPose = applySegment(this.neck[i], animatedChain, parentPose,
							pitch * Mth.DEG_TO_RAD * weight, yaw * Mth.DEG_TO_RAD * weight, roll * Mth.DEG_TO_RAD * weight, 0.0F);
				}

				base = entity.getLatencyPos(11, this.partialTick);
				animatedChain = animatedBody;
				parentPose = bankedBody;
				double previousYaw = base[0];
				float trailYaw = 0.0F;
				float trailRoll = Mth.wrapDegrees((float)(base[0] - rollReference));
				for (int i = 0; i < this.tail.length; ++i) {
					double[] sample = entity.getLatencyPos(12 + i, this.partialTick);
					// Unwrap adjacent history samples so passing north cannot flip the tip to the other side.
					float delta = Mth.wrapDegrees((float)(sample[0] - previousYaw));
					previousYaw = sample[0];
					trailYaw += delta;
					// Our tail points along +Z. Its authored vertical wave stays underneath the flight pitch.
					float pitch = Mth.clamp((float)(base[1] - sample[1]) * 4.0F, -18.0F, 18.0F);
					float yaw = Mth.clamp(trailYaw, -60.0F, 60.0F);
					float roll = Mth.clamp((trailRoll + trailYaw) * 0.8F, -18.0F, 18.0F);
					parentPose = applySegment(this.tail[i], animatedChain, parentPose,
							pitch * Mth.DEG_TO_RAD * weight, yaw * Mth.DEG_TO_RAD * weight, 0.0F, roll * weight);
				}
			}
			if (currentPhase == PatchedPhases.AIRSTRIKE) {
				this.jaw.xRot += 73.52F * Mth.DEG_TO_RAD;
			}
		}
	}

	private static void keepAttachment(ModelPart joint, Quaternion animatedBody, Quaternion inverseBanked, float shiftX, float shiftY) {
		Vector3f offset = new Vector3f(joint.x, joint.y, joint.z);
		offset.transform(animatedBody);
		offset.add(-shiftX, -shiftY, 0.0F);
		offset.transform(inverseBanked);
		joint.setPos(offset.x(), offset.y(), offset.z());
	}

	// Advance the keyframed chain, pose this joint, and return the absolute orientation for its children.
	private static Quaternion applySegment(ModelPart part, Quaternion animatedChain, Quaternion parentPose,
			float pitch, float yaw, float roll, float twistDegrees) {
		animatedChain.mul(rotationZYX(part.xRot, part.yRot, part.zRot));
		Quaternion segmentPose = rotationZYX(pitch, yaw, roll);
		segmentPose.mul(animatedChain);
		if (twistDegrees != 0.0F) {
			segmentPose.mul(Vector3f.ZP.rotationDegrees(twistDegrees));
		}

		Quaternion local = parentPose.copy();
		local.conj();
		local.mul(segmentPose);
		float x = local.i(), y = local.j(), z = local.k(), w = local.r();
		float sinY = 2.0F * (w * y - z * x);
		float norm = x * x + y * y + z * z + w * w;
		float yRot = (float)Math.asin(Mth.clamp(sinY / norm, -1.0F, 1.0F));
		if (Math.abs(sinY) < 0.999999F * norm) {
			float xRot = (float)Math.atan2(2.0F * (w * x + y * z), norm - 2.0F * (x * x + y * y));
			float zRot = (float)Math.atan2(2.0F * (w * z + x * y), norm - 2.0F * (y * y + z * z));
			part.setRotation(xRot, yRot, zRot);
		} else {
			part.setRotation(2.0F * (float)Math.atan2(x, w), yRot, 0.0F);
		}
		return segmentPose;
	}

	private static Quaternion rotationZYX(float x, float y, float z) {
		// (Rx(-x) Ry(-y) Rz(-z))^-1 is ModelPart's Rz(z) Ry(y) Rx(x).
		Quaternion rotation = Quaternion.fromXYZ(-x, -y, -z);
		rotation.conj();
		return rotation;
	}

	@Override
	public ModelPart root() {
		return this.root;
	}
}