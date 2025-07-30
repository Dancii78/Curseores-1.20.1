package net.mcreator.curseores.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.ItemTags;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.curseores.init.CurseoresModMenus;

public class SynthelionBlockCRProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		return (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu0 ? _menu0.getSlots().get(0).getItem() : ItemStack.EMPTY)
				.is(ItemTags.create(ResourceLocation.parse("curseores:i_catalyst")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu2 ? _menu2.getSlots().get(1).getItem() : ItemStack.EMPTY).getItem() == ItemStack.EMPTY.getItem()
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu5 ? _menu5.getSlots().get(2).getItem() : ItemStack.EMPTY).getItem() == ItemStack.EMPTY.getItem()
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu8 ? _menu8.getSlots().get(3).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:scorchite_b")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu10 ? _menu10.getSlots().get(4).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:koroit_metal")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu12 ? _menu12.getSlots().get(5).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:r_cerborion_b")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu14 ? _menu14.getSlots().get(6).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:koroit_metal")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu16 ? _menu16.getSlots().get(7).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:r_cerborion_b")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu18 ? _menu18.getSlots().get(8).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:ancient_dust")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu20 ? _menu20.getSlots().get(9).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:r_cerborion_b")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu22 ? _menu22.getSlots().get(10).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:koroit_metal")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu24 ? _menu24.getSlots().get(11).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:r_cerborion_b")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu26 ? _menu26.getSlots().get(12).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:koroit_metal")));
	}
}