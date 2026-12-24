package net.mcreator.curseores.client.armor;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;

public class KoroitLeggingsModel<T extends LivingEntity> extends HumanoidModel<T> {

	public static final ModelLayerLocation LAYER_LOCATION =
			new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("curseores", "koroit_leggings_base"), "main");
	
	private static final CubeDeformation LEGGINGS_DEFORMATION = new CubeDeformation(0.7F);

	public KoroitLeggingsModel(ModelPart root) {
		super(root);
	}

	public static LayerDefinition createLayerDefinition() {
		MeshDefinition mesh = HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F);
		PartDefinition root = mesh.getRoot();

		// 9 pixel magas doboz (y = 20..28 oldalsávhoz -> texOffs y = 16, mivel +4 depth = 20)
		// Ha a jobb láb a 16..31 tartományban van, u = 16; ha 0..15-ben, u = 0
		root.addOrReplaceChild("right_leg",
				CubeListBuilder.create()
						.texOffs(16, 16)
						.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F, LEGGINGS_DEFORMATION),
				PartPose.offset(-1.9F, 12.0F, 0.0F));

		root.addOrReplaceChild("left_leg",
				CubeListBuilder.create()
						.texOffs(0, 16)
						.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F, LEGGINGS_DEFORMATION),
				PartPose.offset(1.9F, 12.0F, 0.0F));

		return LayerDefinition.create(mesh, 64, 32);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack,
			VertexConsumer buffer,
			int packedLight,
			int packedOverlay,
			float red,
			float green,
			float blue,
			float alpha) {
		this.head.visible = false;
		this.hat.visible = false;
		this.body.visible = false;
		this.rightArm.visible = false;
		this.leftArm.visible = false;
		this.rightLeg.visible = true;
		this.leftLeg.visible = true;

		super.renderToBuffer(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}