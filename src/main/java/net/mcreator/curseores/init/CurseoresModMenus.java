/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.curseores.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.common.extensions.IForgeMenuType;

import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.client.Minecraft;

import net.mcreator.curseores.world.inventory.FluidMixerGUIMenu;
import net.mcreator.curseores.world.inventory.EngineerWorktableGUIMenu;
import net.mcreator.curseores.world.inventory.CursedTableGuiMenu;
import net.mcreator.curseores.network.MenuStateUpdateMessage;
import net.mcreator.curseores.CurseoresMod;

import java.util.Map;

public class CurseoresModMenus {
	public static final DeferredRegister<MenuType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.MENU_TYPES, CurseoresMod.MODID);
	public static final RegistryObject<MenuType<CursedTableGuiMenu>> CURSED_TABLE_GUI = REGISTRY.register("cursed_table_gui", () -> IForgeMenuType.create(CursedTableGuiMenu::new));
	public static final RegistryObject<MenuType<EngineerWorktableGUIMenu>> ENGINEER_WORKTABLE_GUI = REGISTRY.register("engineer_worktable_gui", () -> IForgeMenuType.create(EngineerWorktableGUIMenu::new));
	public static final RegistryObject<MenuType<FluidMixerGUIMenu>> FLUID_MIXER_GUI = REGISTRY.register("fluid_mixer_gui", () -> IForgeMenuType.create(FluidMixerGUIMenu::new));

	public interface MenuAccessor {
		Map<String, Object> getMenuState();

		Map<Integer, Slot> getSlots();

		default void sendMenuStateUpdate(Player player, int elementType, String name, Object elementState, boolean needClientUpdate) {
			getMenuState().put(elementType + ":" + name, elementState);
			if (player instanceof ServerPlayer serverPlayer) {
				CurseoresMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> serverPlayer), new MenuStateUpdateMessage(elementType, name, elementState));
			} else if (player.level().isClientSide) {
				if (Minecraft.getInstance().screen instanceof CurseoresModScreens.ScreenAccessor accessor && needClientUpdate)
					accessor.updateMenuState(elementType, name, elementState);
				CurseoresMod.PACKET_HANDLER.sendToServer(new MenuStateUpdateMessage(elementType, name, elementState));
			}
		}

		default <T> T getMenuState(int elementType, String name, T defaultValue) {
			try {
				return (T) getMenuState().getOrDefault(elementType + ":" + name, defaultValue);
			} catch (ClassCastException e) {
				return defaultValue;
			}
		}
	}
}