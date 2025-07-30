/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.curseores.init;

import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.client.gui.screens.MenuScreens;

import net.mcreator.curseores.client.gui.FluidMixerGUIScreen;
import net.mcreator.curseores.client.gui.EngineerWorktableGUIScreen;
import net.mcreator.curseores.client.gui.CursedTableGuiScreen;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class CurseoresModScreens {
	@SubscribeEvent
	public static void clientLoad(FMLClientSetupEvent event) {
		event.enqueueWork(() -> {
			MenuScreens.register(CurseoresModMenus.CURSED_TABLE_GUI.get(), CursedTableGuiScreen::new);
			MenuScreens.register(CurseoresModMenus.ENGINEER_WORKTABLE_GUI.get(), EngineerWorktableGUIScreen::new);
			MenuScreens.register(CurseoresModMenus.FLUID_MIXER_GUI.get(), FluidMixerGUIScreen::new);
		});
	}

	public interface ScreenAccessor {
		void updateMenuState(int elementType, String name, Object elementState);
	}
}