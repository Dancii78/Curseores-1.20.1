package net.mcreator.curseores.client.armor;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "curseores", bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class StellantisArmorClient {

	@SubscribeEvent
	public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(StellantisArmorModel.HELMET, StellantisArmorModel::helmetLayer);
		event.registerLayerDefinition(StellantisArmorModel.CHESTPLATE, StellantisArmorModel::chestplateLayer);
		event.registerLayerDefinition(StellantisArmorModel.LEGGINGS, StellantisArmorModel::leggingsLayer);
		event.registerLayerDefinition(StellantisArmorModel.BOOTS, StellantisArmorModel::bootsLayer);
	}
}
