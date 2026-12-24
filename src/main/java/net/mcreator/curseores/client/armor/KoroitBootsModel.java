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

public class KoroitBootsModel<T extends LivingEntity> extends HumanoidModel<T> {

	public static final ModelLayerLocation LAYER_LOCATION =
			new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("curseores", "koroit_boots_base"), "main");

	// Egy réteggel kifelé a nadrág (0.0F) fölött
	private static final CubeDeformation BOOTS_DEFORMATION = new CubeDeformation(1.0F);

	public KoroitBootsModel(ModelPart root) {
		super(root);
	}

	public static LayerDefinition createLayerDefinition() {
		MeshDefinition mesh = HumanoidModel.createMesh(BOOTS_DEFORMATION, 0.0F);
		PartDefinition root = mesh.getRoot();

		// Jobb cipő: teteje/alja = v 5..8 (üres sáv), oldalai = v 9..15
		root.addOrReplaceChild("right_leg",
				CubeListBuilder.create()
						.texOffs(16, 5)
						.addBox(-2.0F, 5.0F, -2.0F, 4.0F, 7.0F, 4.0F, BOOTS_DEFORMATION),
				PartPose.offset(-1.9F, 12.0F, 0.0F));

		// Bal cipő: teteje/alja = v 5..8 (üres sáv), oldalai = v 9..15
		root.addOrReplaceChild("left_leg",
				CubeListBuilder.create()
						.texOffs(0, 5)
						.addBox(-2.0F, 5.0F, -2.0F, 4.0F, 7.0F, 4.0F, BOOTS_DEFORMATION),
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