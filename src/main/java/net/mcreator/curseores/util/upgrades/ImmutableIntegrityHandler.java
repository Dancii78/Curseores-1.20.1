package net.mcreator.curseores.util.upgrades;

import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Unbreakable esetén nem kell runtime beavatkozás.
 * Ezt a fájlt csak a struktúra konzisztenciája miatt tartjuk itt.
 */
@Mod.EventBusSubscriber(modid = "curseores")
public final class ImmutableIntegrityHandler {
    private ImmutableIntegrityHandler() {}
    // Ide tehetsz védelmi ellenőrzést, ha később más mod rongálná az Unbreakable itemeket.
}
