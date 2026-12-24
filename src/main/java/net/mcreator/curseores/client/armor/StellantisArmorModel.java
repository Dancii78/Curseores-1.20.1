package net.mcreator.curseores.client.armor;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

/** Generated model: one baked layer per armor slot, one shared texture. */
public class StellantisArmorModel extends HumanoidModel<LivingEntity> {
	public static final ModelLayerLocation HELMET = new ModelLayerLocation(new ResourceLocation("curseores", "stellantis_armor"), "helmet");
	public static final ModelLayerLocation CHESTPLATE = new ModelLayerLocation(new ResourceLocation("curseores", "stellantis_armor"), "chestplate");
	public static final ModelLayerLocation LEGGINGS = new ModelLayerLocation(new ResourceLocation("curseores", "stellantis_armor"), "leggings");
	public static final ModelLayerLocation BOOTS = new ModelLayerLocation(new ResourceLocation("curseores", "stellantis_armor"), "boots");

	public StellantisArmorModel(ModelPart root) {
		super(root);
	}

	private static PartDefinition child(PartDefinition root, String name, CubeListBuilder cubes, PartPose pose) {
		return root.addOrReplaceChild(name, cubes, pose);
	}

	public static LayerDefinition helmetLayer() {
		MeshDefinition mesh = HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F);
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);
		PartDefinition head = child(root, "head", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.75F))
				.texOffs(12, 59).addBox(-5.0F, -7.0F, -5.6F, 10.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(28, 53).addBox(-1.0F, -5.0F, -5.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(34, 59).addBox(-4.0F, -1.6F, -5.4F, 8.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(0, 16).addBox(-1.0F, -9.9F, -5.0F, 2.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
				.texOffs(24, 16).addBox(-5.7F, -7.0F, -2.5F, 1.0F, 6.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(36, 16).addBox(4.7F, -7.0F, -2.5F, 1.0F, 6.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(8, 59).addBox(-0.5F, -12.0F, -2.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(22, 62).addBox(-3.0F, -8.0F, -5.6F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		child(head, "helmet_spike_b_r1", CubeListBuilder.create()
				.texOffs(34, 53).addBox(-0.5F, -3.5F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -9.5F, 3.0F, -0.3491F, 0.0F, 0.0F));
		child(head, "helmet_spike_a_r1", CubeListBuilder.create()
				.texOffs(24, 53).addBox(-0.5F, -5.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -9.5F, 0.5F, -0.1396F, 0.0F, 0.0F));
		child(head, "helmet_fin_l_r1", CubeListBuilder.create()
				.texOffs(22, 38).addBox(-0.5F, -5.0F, -1.0F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.7F, -5.0F, 1.0F, -0.3142F, 0.0F, 0.1396F));
		child(head, "helmet_fin_r_r1", CubeListBuilder.create()
				.texOffs(16, 38).addBox(-0.5F, -5.0F, -1.0F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7F, -5.0F, 1.0F, -0.3142F, 0.0F, -0.1396F));
		child(root, "body", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		child(root, "right_arm", CubeListBuilder.create(),
				PartPose.offset(-5.0F, 2.0F, 0.0F));
		child(root, "left_arm", CubeListBuilder.create(),
				PartPose.offset(5.0F, 2.0F, 0.0F));
		child(root, "right_leg", CubeListBuilder.create(),
				PartPose.offset(-1.9F, 12.0F, 0.0F));
		child(root, "left_leg", CubeListBuilder.create(),
				PartPose.offset(1.9F, 12.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}

	public static LayerDefinition chestplateLayer() {
		MeshDefinition mesh = HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F);
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);
		child(root, "head", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition body = child(root, "body", CubeListBuilder.create()
				.texOffs(32, 0).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.5F))
				.texOffs(104, 46).addBox(-4.5F, 0.6F, -3.5F, 9.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(38, 53).addBox(-3.5F, 5.7F, -3.2F, 7.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(52, 59).addBox(-1.0F, 2.0F, -4.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(80, 28).addBox(-4.5F, 0.6F, 2.5F, 9.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(54, 53).addBox(-3.0F, -1.1F, 2.2F, 6.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(64, 59).addBox(-3.6F, 0.7F, -4.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(68, 59).addBox(2.6F, 0.7F, -4.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		child(body, "chestplate_spine2_r1", CubeListBuilder.create()
				.texOffs(58, 59).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 6.5F, 3.0F, 0.3142F, 0.0F, 0.0F));
		child(body, "chestplate_spine1_r1", CubeListBuilder.create()
				.texOffs(102, 53).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 4.0F, 3.0F, 0.3142F, 0.0F, 0.0F));
		child(body, "chestplate_spine0_r1", CubeListBuilder.create()
				.texOffs(94, 53).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 1.5F, 3.0F, 0.3142F, 0.0F, 0.0F));
		child(body, "chestplate_collar_l_r1", CubeListBuilder.create()
				.texOffs(60, 28).addBox(0.0F, -0.9F, -3.4F, 3.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.1396F));
		child(body, "chestplate_collar_r_r1", CubeListBuilder.create()
				.texOffs(40, 28).addBox(-3.0F, -0.9F, -3.4F, 3.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.1396F));
		PartDefinition right_arm = child(root, "right_arm", CubeListBuilder.create()
				.texOffs(56, 0).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.4F))
				.texOffs(0, 46).addBox(-3.5F, 3.0F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(0, 28).addBox(-3.5F, 5.2F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.15F))
				.texOffs(28, 38).addBox(-4.0F, 5.0F, -3.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(-0.1F)),
				PartPose.offset(-5.0F, 2.0F, 0.0F));
		child(right_arm, "chestplate_shoulder_spike2_r1", CubeListBuilder.create()
				.texOffs(96, 59).addBox(-2.1F, -0.3F, 1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.5F, -0.5F, 0.0F, 0.0F, 0.0F, 0.1745F));
		child(right_arm, "chestplate_shoulder_spike_r1", CubeListBuilder.create()
				.texOffs(80, 59).addBox(-2.9F, -0.6F, -1.6F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.5F, -2.0F, 0.0F, 0.0F, 0.0F, 0.384F));
		child(right_arm, "chestplate_pauldron_lip_r1", CubeListBuilder.create()
				.texOffs(76, 38).addBox(-4.9F, 1.4F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(72, 16).addBox(-4.6F, -2.4F, -3.0F, 6.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.1745F));
		PartDefinition left_arm = child(root, "left_arm", CubeListBuilder.create()
				.texOffs(72, 0).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.4F))
				.texOffs(20, 46).addBox(-1.5F, 3.0F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(20, 28).addBox(-1.5F, 5.2F, -2.5F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.15F))
				.texOffs(52, 38).addBox(-2.0F, 5.0F, -3.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(-0.1F)),
				PartPose.offset(5.0F, 2.0F, 0.0F));
		child(left_arm, "chestplate_shoulder_spike2_r2", CubeListBuilder.create()
				.texOffs(102, 59).addBox(0.1F, -0.3F, 1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.5F, -0.5F, 0.0F, 0.0F, 0.0F, -0.1745F));
		child(left_arm, "chestplate_shoulder_spike_r2", CubeListBuilder.create()
				.texOffs(88, 59).addBox(-0.1F, -0.6F, -1.6F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.5F, -2.0F, 0.0F, 0.0F, 0.0F, -0.384F));
		child(left_arm, "chestplate_pauldron_lip_r2", CubeListBuilder.create()
				.texOffs(96, 38).addBox(-0.1F, 1.4F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(96, 16).addBox(-1.4F, -2.4F, -3.0F, 6.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.0F, -0.1745F));
		child(root, "right_leg", CubeListBuilder.create(),
				PartPose.offset(-1.9F, 12.0F, 0.0F));
		child(root, "left_leg", CubeListBuilder.create(),
				PartPose.offset(1.9F, 12.0F, 0.0F));
		return LayerDefinition.create(mesh, 128, 64);
	}

	public static LayerDefinition leggingsLayer() {
		MeshDefinition mesh = HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F);
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);
		child(root, "head", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition body = child(root, "body", CubeListBuilder.create()
				.texOffs(80, 46).addBox(-4.0F, 9.2F, -2.0F, 8.0F, 2.0F, 4.0F, new CubeDeformation(0.7F))
				.texOffs(110, 53).addBox(-1.5F, 9.0F, -3.7F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		child(body, "leggings_flap_back_r1", CubeListBuilder.create()
				.texOffs(0, 53).addBox(-3.0F, 0.0F, -0.5F, 6.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 11.6F, 2.7F, 0.1047F, 0.0F, 0.0F));
		child(body, "leggings_flap_front_r1", CubeListBuilder.create()
				.texOffs(14, 53).addBox(-2.0F, 0.0F, -0.5F, 4.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 11.6F, -2.7F, -0.0873F, 0.0F, 0.0F));
		child(root, "right_arm", CubeListBuilder.create(),
				PartPose.offset(-5.0F, 2.0F, 0.0F));
		child(root, "left_arm", CubeListBuilder.create(),
				PartPose.offset(5.0F, 2.0F, 0.0F));
		PartDefinition right_leg = child(root, "right_leg", CubeListBuilder.create()
				.texOffs(88, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.3F))
				.texOffs(118, 53).addBox(-1.5F, 3.2F, -3.1F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-1.9F, 12.0F, 0.0F));
		child(right_leg, "leggings_tasset_r1", CubeListBuilder.create()
				.texOffs(48, 16).addBox(-1.0F, -0.4F, -2.5F, 1.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.2F, 0.0F, 0.0F, 0.0F, 0.0F, 0.1571F));
		PartDefinition left_leg = child(root, "left_leg", CubeListBuilder.create()
				.texOffs(104, 0).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.3F))
				.texOffs(0, 59).addBox(-1.5F, 3.2F, -3.1F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(1.9F, 12.0F, 0.0F));
		child(left_leg, "leggings_tasset_r2", CubeListBuilder.create()
				.texOffs(60, 16).addBox(0.0F, -0.4F, -2.5F, 1.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.2F, 0.0F, 0.0F, 0.0F, 0.0F, -0.1571F));
		return LayerDefinition.create(mesh, 128, 64);
	}

	public static LayerDefinition bootsLayer() {
		MeshDefinition mesh = HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F);
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);
		child(root, "head", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		child(root, "body", CubeListBuilder.create(),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		child(root, "right_arm", CubeListBuilder.create(),
				PartPose.offset(-5.0F, 2.0F, 0.0F));
		child(root, "left_arm", CubeListBuilder.create(),
				PartPose.offset(5.0F, 2.0F, 0.0F));
		PartDefinition right_leg = child(root, "right_leg", CubeListBuilder.create()
				.texOffs(100, 28).addBox(-2.0F, 8.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.65F))
				.texOffs(40, 46).addBox(-2.5F, 7.0F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.35F))
				.texOffs(70, 53).addBox(-2.0F, 10.0F, -4.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.3F))
				.texOffs(72, 59).addBox(-0.5F, 6.0F, -3.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-1.9F, 12.0F, 0.0F));
		child(right_leg, "boots_claw_s_r1", CubeListBuilder.create()
				.texOffs(108, 59).addBox(-1.4F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.8F, 7.7F, 0.0F, 0.0F, 0.0F, 0.3491F));
		PartDefinition left_leg = child(root, "left_leg", CubeListBuilder.create()
				.texOffs(0, 38).addBox(-2.0F, 8.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.65F))
				.texOffs(60, 46).addBox(-2.5F, 7.0F, -2.5F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.35F))
				.texOffs(82, 53).addBox(-2.0F, 10.0F, -4.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.3F))
				.texOffs(76, 59).addBox(-0.5F, 6.0F, -3.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offset(1.9F, 12.0F, 0.0F));
		child(left_leg, "boots_claw_s_r2", CubeListBuilder.create()
				.texOffs(114, 59).addBox(-0.6F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.8F, 7.7F, 0.0F, 0.0F, 0.0F, -0.3491F));
		return LayerDefinition.create(mesh, 128, 64);
	}
}
