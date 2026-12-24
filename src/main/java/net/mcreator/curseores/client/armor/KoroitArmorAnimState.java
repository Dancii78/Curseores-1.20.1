
package net.mcreator.curseores.client.armor;
 
import net.minecraft.resources.ResourceLocation;
 
import javax.annotation.Nullable;
 
/**
 * Globális (kliens oldali) animációs állapot. Minden entitás és minden páncéldarab
 * ugyanabból az egy számlálóból olvassa a lépést, ezért az animáció mindenhol szinkronban van.
 *
 * 26 lépés egy körben:
 *   0..6   : layer_2 -> koroit_layer_2.1 .. 2.7
 *   7..11  : layer_2 -> koroit_layer_2.8__layer_1.1 .. 2.12__layer_1.5  ÉS  layer_1 -> koroit_layer_1.1 .. 1.5
 *   12..25 : layer_1 -> koroit_layer_1.6 .. 1.19
 */
public final class KoroitArmorAnimState {
 
	public static final String MODID = "curseores";
 
	/** Ugyanannyi legyen, mint az .mcmeta "frametime" értéke (tickben). */
	public static final int TICKS_PER_STEP = 2;
 
	/**
	 * Sebesség-szorzó törtként: 3/4 = a csíkok negyeddel lassabbak (egy lépés 2 helyett ~2,67 tick).
	 * Pl. 1/1 = eredeti sebesség, 1/2 = fele sebesség.
	 */
	public static final int SPEED_NUM = 3;
	public static final int SPEED_DEN = 4;
 
	/** Egy lépés hossza "egységben" (tickenként SPEED_NUM egység telik el). */
	private static final int UNITS_PER_STEP = TICKS_PER_STEP * SPEED_DEN;
 
	public static final int TOTAL_STEPS = 26;
 
	private static final ResourceLocation[] LAYER_1 = new ResourceLocation[TOTAL_STEPS];
	private static final ResourceLocation[] LAYER_2 = new ResourceLocation[TOTAL_STEPS];
 
	static {
		for (int step = 0; step < TOTAL_STEPS; step++) {
			if (step < 7) {
				// 1. szakasz: csak layer_2 (2.1 .. 2.7)
				LAYER_2[step] = tex("koroit_layer_2." + (step + 1));
			} else if (step < 12) {
				// 2. szakasz: párhuzamos átmenet (2.8__layer_1.1 .. 2.12__layer_1.5)
				LAYER_2[step] = tex("koroit_layer_2." + (step + 1) + "__layer_1." + (step - 6));
				LAYER_1[step] = tex("koroit_layer_1." + (step - 6));
			} else {
				// 3. szakasz: csak layer_1 (1.6 .. 1.19)
				LAYER_1[step] = tex("koroit_layer_1." + (step - 6));
			}
		}
	}
 
	private static int ticks = 0;
 
	private KoroitArmorAnimState() {
	}
 
	private static ResourceLocation tex(String name) {
		return new ResourceLocation(MODID, "textures/models/armor/koroit/" + name + ".png");
	}
 
	/** Kliens tickenként egyszer hívandó. */
	public static void tick() {
		ticks += SPEED_NUM;
		if (ticks >= TOTAL_STEPS * UNITS_PER_STEP) {
			ticks -= TOTAL_STEPS * UNITS_PER_STEP;
		}
	}
 
	public static void reset() {
		ticks = 0;
	}
 
	public static int currentStep() {
		return ticks / UNITS_PER_STEP;
	}
 
	/** A jelenlegi lépés layer_1 csíkja (sisak, mellvért), vagy null, ha most nincs. */
	@Nullable
	public static ResourceLocation currentLayer1Texture() {
		return LAYER_1[currentStep()];
	}
 
	/** A jelenlegi lépés layer_2 csíkja (leggings, boots), vagy null, ha most nincs. */
	@Nullable
	public static ResourceLocation currentLayer2Texture() {
		return LAYER_2[currentStep()];
	}
}
