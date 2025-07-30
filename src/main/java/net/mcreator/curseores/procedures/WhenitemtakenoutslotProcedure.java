package net.mcreator.curseores.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.curseores.init.CurseoresModMenus;

public class WhenitemtakenoutslotProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		double slot = 0;
		double item1Count = 0;
		double slotCount = 0;
		double item2Count = 0;
		double airCount = 0;
		slot = 3;
		if ((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu0 ? _menu0.getSlots().get(0).getItem() : ItemStack.EMPTY)
				.is(ItemTags.create(ResourceLocation.parse("curseores:e_catalyst")))
				|| (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu2 ? _menu2.getSlots().get(0).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:awakened_catalyst")))
				|| (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu4 ? _menu4.getSlots().get(0).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:i_catalyst")))
				|| (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu6 ? _menu6.getSlots().get(0).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:chaotic_catalyst")))
				|| (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu8 ? _menu8.getSlots().get(0).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:celestial_catalyst")))) {
			if (entity instanceof Player _player && _player.level() instanceof ServerLevel _serverLevel && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack stack = _menu.getSlots().get(0).getItem();
				if (stack != null) {
					if (stack.hurt(1, RandomSource.create(), null)) {
						stack.shrink(1);
						stack.setDamageValue(0);
					}
					_player.containerMenu.broadcastChanges();
				}
			}
		}
		if ((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu11 ? _menu11.getSlots().get(1).getItem() : ItemStack.EMPTY)
				.is(ItemTags.create(ResourceLocation.parse("curseores:e_catalyst")))
				|| (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu13 ? _menu13.getSlots().get(1).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:awakened_catalyst")))
				|| (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu15 ? _menu15.getSlots().get(1).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:i_catalyst")))
				|| (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu17 ? _menu17.getSlots().get(1).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:chaotic_catalyst")))
				|| (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu19 ? _menu19.getSlots().get(1).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("curseores:celestial_catalyst")))) {
			if (entity instanceof Player _player && _player.level() instanceof ServerLevel _serverLevel && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack stack = _menu.getSlots().get(1).getItem();
				if (stack != null) {
					if (stack.hurt(1, RandomSource.create(), null)) {
						stack.shrink(1);
						stack.setDamageValue(0);
					}
					_player.containerMenu.broadcastChanges();
				}
			}
		}
		for (int index0 = 0; index0 < 10; index0++) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				_menu.getSlots().get((int) slot).remove(1);
				_player.containerMenu.broadcastChanges();
			}
			slot = slot + 1;
		}
	}
}