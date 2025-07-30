package net.mcreator.curseores.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.ItemTags;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.curseores.init.CurseoresModMenus;

public class RefinedCerborionChestplateCRProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		return (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu0 ? _menu0.getSlots().get(0).getItem() : ItemStack.EMPTY)
				.is(ItemTags.create(ResourceLocation.parse("curseores:chaotic_catalyst")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu2 ? _menu2.getSlots().get(1).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:i_catalyst")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu4 ? _menu4.getSlots().get(2).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:scroll")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu6 ? _menu6.getSlots().get(3).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:chestplate_b1")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu8 ? _menu8.getSlots().get(4).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:refined_c")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu10 ? _menu10.getSlots().get(5).getItem() : ItemStack.EMPTY).getItem() == ItemStack.EMPTY.getItem()
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu13 ? _menu13.getSlots().get(6).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:refined_c")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu15 ? _menu15.getSlots().get(7).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:refined_cerborion_control_unit")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu17 ? _menu17.getSlots().get(8).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:r_cerborion_c")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu19 ? _menu19.getSlots().get(9).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:refined_cerborion_control_unit")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu21 ? _menu21.getSlots().get(10).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:refined_c")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu23 ? _menu23.getSlots().get(11).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:r_cerborion_b")))
				&& (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu25 ? _menu25.getSlots().get(12).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:refined_c")));
	}
}