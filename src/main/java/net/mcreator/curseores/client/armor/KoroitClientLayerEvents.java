package net.mcreator.curseores.client.armor;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ArmorStandArmorModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.ArmorStandRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.ArmorStand;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

public class KoroitClientLayerEvents {

	/** MOD busz: modellrétegek regisztrálása + az animációs réteg hozzáadása a renderelőkhöz. */
	@Mod.EventBusSubscriber(modid = KoroitArmorAnimState.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
	public static class ModBusEvents {

		@SubscribeEvent
		public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
			event.registerLayerDefinition(KoroitBootsModel.LAYER_LOCATION, KoroitBootsModel::createLayerDefinition);
			event.registerLayerDefinition(KoroitLeggingsModel.LAYER_LOCATION, KoroitLeggingsModel::createLayerDefinition);
		}

		@SubscribeEvent
		public static void onAddLayers(EntityRenderersEvent.AddLayers event) {
			EntityModelSet models = event.getEntityModels();

			// Játékosok ("default" és "slim" skin)
			for (String skin : event.getSkins()) {
				Object renderer = event.getSkin(skin);
				if (renderer instanceof PlayerRenderer playerRenderer) {
					playerRenderer.addLayer(new KoroitSequenceArmorLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>, HumanoidModel<AbstractClientPlayer>>(
							playerRenderer,
							new HumanoidModel<AbstractClientPlayer>(models.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR)),
							new KoroitLeggingsModel<AbstractClientPlayer>(models.bakeLayer(KoroitLeggingsModel.LAYER_LOCATION)),
							new KoroitBootsModel<AbstractClientPlayer>(models.bakeLayer(KoroitBootsModel.LAYER_LOCATION))));
				}
			}

			// Armor stand
			Object standRenderer = event.getRenderer(EntityType.ARMOR_STAND);
			if (standRenderer instanceof ArmorStandRenderer armorStandRenderer) {
				armorStandRenderer.addLayer(new KoroitSequenceArmorLayer<ArmorStand, ArmorStandArmorModel, HumanoidModel<ArmorStand>>(
						armorStandRenderer,
						new ArmorStandArmorModel(models.bakeLayer(ModelLayers.ARMOR_STAND_OUTER_ARMOR)),
						new KoroitLeggingsModel<ArmorStand>(models.bakeLayer(KoroitLeggingsModel.LAYER_LOCATION)),
						new KoroitBootsModel<ArmorStand>(models.bakeLayer(KoroitBootsModel.LAYER_LOCATION))));
			}
		}
	}

	/** FORGE busz: az egyetlen globális animációs számláló léptetése. */
	@Mod.EventBusSubscriber(modid = KoroitArmorAnimState.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
	public static class ForgeBusEvents {

		@SubscribeEvent
		public static void onClientTick(TickEvent.ClientTickEvent event) {
			if (event.phase != TickEvent.Phase.END) {
				return;
			}
			if (Minecraft.getInstance().isPaused()) {
				return;
			}
			KoroitArmorAnimState.tick();
		}
	}
}
