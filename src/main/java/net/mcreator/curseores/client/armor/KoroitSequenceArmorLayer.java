
package net.mcreator.curseores.client.armor;
 
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
 
import net.mcreator.curseores.item.KoroitArmorItem;
 
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
 
/**
 * Az alap páncél FÖLÉ rajzolja az animált, átlátszó hátterű csíkokat.
 *
 * Nincs saját geometria: pontosan ugyanazokat a modelleket használja, mint az alap páncél
 * (külső páncélmodell a sisaknak/mellvértnek, KoroitLeggingsModel, KoroitBootsModel),
 * ezért nem feszül a bőrre és nem csúszik el. A z-fightingot a RenderType.armorCutoutNoCull
 * beépített view-offset rétegzése oldja meg (ugyanígy működik a vanilla armor trim is).
 */
public class KoroitSequenceArmorLayer<T extends LivingEntity, M extends HumanoidModel<T>, A extends HumanoidModel<T>> extends RenderLayer<T, M> {
 
	/** false-ra állítva a csíkok a normál világítást kapják (nincs glow). */
	private static final boolean GLOW = true;
 
	private final A outerModel;     // sisak + mellvért (layer_1)
	private final A leggingsModel;  // leggings (layer_2)
	private final A bootsModel;     // boots (layer_2)
 
	public KoroitSequenceArmorLayer(RenderLayerParent<T, M> parent, A outerModel, A leggingsModel, A bootsModel) {
		super(parent);
		this.outerModel = outerModel;
		this.leggingsModel = leggingsModel;
		this.bootsModel = bootsModel;
	}
 
	@Override
	public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount,
			float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
		ResourceLocation layer1 = KoroitArmorAnimState.currentLayer1Texture();
		ResourceLocation layer2 = KoroitArmorAnimState.currentLayer2Texture();
 
		if (layer1 != null) {
			renderPiece(poseStack, buffer, packedLight, entity, EquipmentSlot.HEAD, this.outerModel, layer1);
			renderPiece(poseStack, buffer, packedLight, entity, EquipmentSlot.CHEST, this.outerModel, layer1);
		}
		if (layer2 != null) {
			renderPiece(poseStack, buffer, packedLight, entity, EquipmentSlot.LEGS, this.leggingsModel, layer2);
			renderPiece(poseStack, buffer, packedLight, entity, EquipmentSlot.FEET, this.bootsModel, layer2);
		}
	}
 
	private void renderPiece(PoseStack poseStack, MultiBufferSource buffer, int packedLight, T entity, EquipmentSlot slot, A model,
			ResourceLocation texture) {
		ItemStack stack = entity.getItemBySlot(slot);
		if (!(stack.getItem() instanceof KoroitArmorItem armor) || armor.getEquipmentSlot() != slot) {
			return;
		}
 
		// A parent (játékos / armor stand) aktuális pózát és pozícióit másolja át, mint a vanilla páncélréteg.
		this.getParentModel().copyPropertiesTo(model);
		setPartVisibility(model, slot);
 
		// GLOW: a csíkok mindig teljes fényerővel rajzolódnak (a világítás nem érinti őket),
		// az alap páncél viszont a normál fénnyel marad, így sötétben csak a csíkok világítanak.
		VertexConsumer consumer = buffer.getBuffer(RenderType.armorCutoutNoCull(texture));
		// Láb/csizma: a világban (nem a GUI-ban) a mélységpuffer pontossága miatt az alap páncéllal
		// egy síkban lévő glow elveszhet (z-fighting), ezért a glow picit nagyobb.
		boolean offset = slot == EquipmentSlot.LEGS || slot == EquipmentSlot.FEET;
		poseStack.pushPose();
		if (offset) {
			poseStack.scale(1.006F, 1.003F, 1.006F);
		}
		model.renderToBuffer(poseStack, consumer, GLOW ? LightTexture.FULL_BRIGHT : packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
		poseStack.popPose();
	}
 
	private static void setPartVisibility(HumanoidModel<?> model, EquipmentSlot slot) {
		model.setAllVisible(false);
		switch (slot) {
			case HEAD -> {
				model.head.visible = true;
				model.hat.visible = true;
			}
			case CHEST -> {
				model.body.visible = true;
				model.rightArm.visible = true;
				model.leftArm.visible = true;
			}
			case LEGS -> {
				model.body.visible = true;
				model.rightLeg.visible = true;
				model.leftLeg.visible = true;
			}
			case FEET -> {
				model.rightLeg.visible = true;
				model.leftLeg.visible = true;
			}
			default -> {
			}
		}
	}
}
 