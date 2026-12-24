package net.mcreator.curseores.client.item;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.Map;

@Mod.EventBusSubscriber(modid = KoroitItemGlowEvents.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class KoroitItemGlowEvents {

	public static final String MODID = "curseores";
	/** A MCreator ezeket a fajlokat nem generalja ujra: models/item/<itemnev>_glowmodel.json */
	private static final String SUFFIX = "_glowmodel";
	private static final Logger LOGGER = LogManager.getLogger("curseores-glow");

	/** Betolti az osszes models/item/*_glowmodel.json fajlt kulon modellkent. */
	@SubscribeEvent
	public static void onRegisterAdditional(ModelEvent.RegisterAdditional event) {
		Map<ResourceLocation, Resource> found = Minecraft.getInstance().getResourceManager().listResources("models/item",
				rl -> MODID.equals(rl.getNamespace()) && rl.getPath().endsWith(SUFFIX + ".json"));
		for (ResourceLocation rl : found.keySet()) {
			String path = rl.getPath(); // models/item/koroit_pickaxe_glowmodel.json
			String model = path.substring("models/".length(), path.length() - ".json".length());
			event.register(new ResourceLocation(MODID, model));
		}
	}

	/** Az item "inventory" modelljet lecsereli a glow-os modell becsomagolt valtozatara. */
	@SubscribeEvent
	public static void onModifyBakingResult(ModelEvent.ModifyBakingResult event) {
		Map<ResourceLocation, BakedModel> models = event.getModels();
		int wrapped = 0;
		for (ResourceLocation key : new ArrayList<>(models.keySet())) {
			if (!(key instanceof ModelResourceLocation modelLocation)) {
				continue;
			}
			if (!MODID.equals(modelLocation.getNamespace()) || !"inventory".equals(modelLocation.getVariant())) {
				continue;
			}
			BakedModel original = models.get(key);
			if (original == null || original instanceof KoroitGlowItemModel) {
				continue;
			}
			BakedModel glowSource = models.get(new ResourceLocation(MODID, "item/" + modelLocation.getPath() + SUFFIX));
			BakedModel source = glowSource != null ? glowSource : original;
			if (KoroitGlowItemModel.hasGlowQuads(source)) {
				models.put(key, new KoroitGlowItemModel(source));
				wrapped++;
				LOGGER.info("Glow layer enabled for item model {} (source: {})", key, glowSource != null ? "glowmodel" : "original");
			}
		}
		LOGGER.info("Glow item models wrapped: {}", wrapped);
	}
}
