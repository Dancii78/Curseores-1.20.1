package net.mcreator.curseores.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.Screen;

import net.mcreator.curseores.init.CurseoresModItems;

import javax.annotation.Nullable;

import java.util.List;

@Mod.EventBusSubscriber
public class CelestialCatalystTooltipProcedure {
	@OnlyIn(Dist.CLIENT)
	@SubscribeEvent
	public static void onItemTooltip(ItemTooltipEvent event) {
		execute(event, event.getItemStack(), event.getToolTip());
	}

	public static void execute(ItemStack itemstack, List<Component> tooltip) {
		execute(null, itemstack, tooltip);
	}

	private static void execute(@Nullable Event event, ItemStack itemstack, List<Component> tooltip) {
		if (tooltip == null)
			return;
		if (itemstack.getItem() == CurseoresModItems.CELESTIAL_CATALYST.get()) {
			tooltip.add(1, Component.literal("\u00A78Hold [\u00A77Shift\u00A78] for Summary"));
			if (Screen.hasShiftDown()) {
				tooltip.remove(1);
				tooltip.add(1, Component.literal("\u00A78Hold [\u00A7fShift\u00A78] for Summary"));
				tooltip.add(2, Component.literal("\u00A77Obtain"));
				tooltip.add(3, Component.literal("\u00A75A \u00A7drare \u00A75component \u00A7dused in crafting\u00A75, found by \u00A7ddefeating bosses."));
				tooltip.add(4, Component.literal(""));
				tooltip.add(5, Component.literal("\u00A77When craft with"));
				tooltip.add(6, Component.literal("\u00A7dFits \u00A75level 5 \u00A7drequirements."));
			}
		}
	}
}