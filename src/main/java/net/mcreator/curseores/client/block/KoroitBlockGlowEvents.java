package net.mcreator.curseores.client.block;

import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.Map;

/**
 * Vilagito (fullbright) blokkmodellek.
 *
 * A MCreator minden mentesnel/forditasnal ujragenerálja a models/block/<nev>.json es a blockstates fajlokat,
 * ezert a glow modelleket kulon fajlokba tettuk (models/block/<nev>_glowmodel.json), amiket a MCreator nem ismer,
 * es itt, kodbol csereljuk le veluk a blokk (es a blokk-item) baked modelljet.
 *
 * Minden blokk: alap kocka + egy vekony, kicsit nagyobb "_glow" reteg, ami csak az ervilagito pixeleket tartalmazza
 * (forge_data fenyero 15, render_type cutout), igy a ko resze normal marad, csak az er vilagit.
 *  - koroit_ore, koroit_metal_block: animalt csik
 *  - a tobbi erc: allo er (eclipsium_ore: animalt)
 */
@Mod.EventBusSubscriber(modid = KoroitBlockGlowEvents.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class KoroitBlockGlowEvents {

	public static final String MODID = "curseores";
	private static final String SUFFIX = "_glowmodel";
	private static final Logger LOGGER = LogManager.getLogger("curseores-glow");

	/** A blokk registry neve (ugyanaz, mint a models/block/<nev>.json fajlneve). */
	private static final String[] BLOCKS = {
			"koroit_ore",
			"koroit_metal_block",
			"kyanite_ore",
			"cerborion_ore",
			"scorchite_ore",
			"permafrost_azurite_ore",
			"thermocline_azurit_ore",
			"eclipsium_ore"
	};

	private static ResourceLocation glowModelLocation(String name) {
		return new ResourceLocation(MODID, "block/" + name + SUFFIX);
	}

	/** Betoltteti a glow modelleket (kulonben csak akkor sutne be oket, ha valami hivatkozik rajuk). */
	@SubscribeEvent
	public static void onRegisterAdditional(ModelEvent.RegisterAdditional event) {
		for (String name : BLOCKS) {
			event.register(glowModelLocation(name));
		}
	}

	/** A blokk minden allapotat (es az item "inventory" modelljet) a glow modellre cseréli. */
	@SubscribeEvent
	public static void onModifyBakingResult(ModelEvent.ModifyBakingResult event) {
		Map<ResourceLocation, BakedModel> models = event.getModels();
		int swapped = 0;
		for (String name : BLOCKS) {
			BakedModel glow = models.get(glowModelLocation(name));
			if (glow == null) {
				LOGGER.warn("Glow block model missing for {} (models/block/{}{}.json)", name, name, SUFFIX);
				continue;
			}
			for (ResourceLocation key : new ArrayList<>(models.keySet())) {
				if (key instanceof ModelResourceLocation modelLocation && MODID.equals(modelLocation.getNamespace()) && name.equals(modelLocation.getPath())) {
					models.put(key, glow);
					swapped++;
					LOGGER.info("Glow block model enabled for {}", modelLocation);
				}
			}
		}
		LOGGER.info("Glow block models swapped: {}", swapped);
	}
}
