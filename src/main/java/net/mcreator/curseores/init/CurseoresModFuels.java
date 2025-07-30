/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.curseores.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.furnace.FurnaceFuelBurnTimeEvent;

import net.minecraft.world.item.ItemStack;

@Mod.EventBusSubscriber
public class CurseoresModFuels {
	@SubscribeEvent
	public static void furnaceFuelBurnTimeEvent(FurnaceFuelBurnTimeEvent event) {
		ItemStack itemstack = event.getItemStack();
		if (itemstack.getItem() == CurseoresModBlocks.ALERCE_PLANKS.get().asItem())
			event.setBurnTime(300);
		else if (itemstack.getItem() == CurseoresModBlocks.ALERCE_WOOD.get().asItem())
			event.setBurnTime(300);
		else if (itemstack.getItem() == CurseoresModBlocks.ALERCE_LOG.get().asItem())
			event.setBurnTime(300);
		else if (itemstack.getItem() == CurseoresModBlocks.ALERCE_FENCE.get().asItem())
			event.setBurnTime(300);
		else if (itemstack.getItem() == CurseoresModBlocks.ALERCE_FENCE_GATE.get().asItem())
			event.setBurnTime(300);
		else if (itemstack.getItem() == CurseoresModBlocks.ALERCE_PRESSURE_PLATE.get().asItem())
			event.setBurnTime(300);
		else if (itemstack.getItem() == CurseoresModBlocks.ALERCE_BUTTON.get().asItem())
			event.setBurnTime(100);
		else if (itemstack.getItem() == CurseoresModBlocks.ALERCE_SLAB.get().asItem())
			event.setBurnTime(150);
		else if (itemstack.getItem() == CurseoresModBlocks.ALERCE_STAIRS.get().asItem())
			event.setBurnTime(150);
		else if (itemstack.getItem() == CurseoresModBlocks.ZALYNTH_WOOD.get().asItem())
			event.setBurnTime(300);
		else if (itemstack.getItem() == CurseoresModBlocks.ZALYNTH_BUTTON.get().asItem())
			event.setBurnTime(100);
		else if (itemstack.getItem() == CurseoresModBlocks.ZALYNTH_FENCE_GATE.get().asItem())
			event.setBurnTime(300);
		else if (itemstack.getItem() == CurseoresModBlocks.ZALYNTH_FENCE.get().asItem())
			event.setBurnTime(300);
		else if (itemstack.getItem() == CurseoresModBlocks.ZALYNTH_LOG.get().asItem())
			event.setBurnTime(300);
		else if (itemstack.getItem() == CurseoresModBlocks.ZALYNTH_PLANKS.get().asItem())
			event.setBurnTime(300);
		else if (itemstack.getItem() == CurseoresModBlocks.ZALYNTH_PRESSURE_PLATE.get().asItem())
			event.setBurnTime(300);
		else if (itemstack.getItem() == CurseoresModBlocks.ZALYNTH_SLAB.get().asItem())
			event.setBurnTime(150);
		else if (itemstack.getItem() == CurseoresModBlocks.ZALYNTH_STAIRS.get().asItem())
			event.setBurnTime(150);
		else if (itemstack.getItem() == CurseoresModBlocks.LIRION_BUTTON.get().asItem())
			event.setBurnTime(100);
		else if (itemstack.getItem() == CurseoresModBlocks.LIRION_FENCE_GATE.get().asItem())
			event.setBurnTime(300);
		else if (itemstack.getItem() == CurseoresModBlocks.LIRION_FENCE.get().asItem())
			event.setBurnTime(300);
		else if (itemstack.getItem() == CurseoresModBlocks.LIRION_LOG.get().asItem())
			event.setBurnTime(300);
		else if (itemstack.getItem() == CurseoresModBlocks.LIRION_PLANKS.get().asItem())
			event.setBurnTime(300);
		else if (itemstack.getItem() == CurseoresModBlocks.LIRION_PRESSURE_PLATE.get().asItem())
			event.setBurnTime(300);
		else if (itemstack.getItem() == CurseoresModBlocks.LIRION_SLAB.get().asItem())
			event.setBurnTime(150);
		else if (itemstack.getItem() == CurseoresModBlocks.LIRION_STAIRS.get().asItem())
			event.setBurnTime(150);
		else if (itemstack.getItem() == CurseoresModBlocks.LIRION_WOOD.get().asItem())
			event.setBurnTime(300);
		else if (itemstack.getItem() == CurseoresModBlocks.STRIPPED_ZALYNTH_WOOD.get().asItem())
			event.setBurnTime(300);
		else if (itemstack.getItem() == CurseoresModBlocks.STRIPPED_ZALYNTH_LOG.get().asItem())
			event.setBurnTime(300);
	}
}