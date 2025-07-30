package net.mcreator.curseores.procedures;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

import net.mcreator.curseores.init.CurseoresModMenus;

public class WhenItemTakenOutEngineeringTableProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double slot = 0;
		double item1Count = 0;
		double slotCount = 0;
		double item2Count = 0;
		double airCount = 0;
		slot = 0;
		if ((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu0 ? _menu0.getSlots().get(9).getItem() : ItemStack.EMPTY).is(ItemTags.create(ResourceLocation.parse("minecraft:axes")))
				|| (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu2 ? _menu2.getSlots().get(10).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("minecraft:brush")))
				|| (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu4 ? _menu4.getSlots().get(10).getItem() : ItemStack.EMPTY)
						.is(ItemTags.create(ResourceLocation.parse("minecraft:brush")))) {
			if (entity instanceof Player _player && _player.level() instanceof ServerLevel _serverLevel && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack stack = _menu.getSlots().get(9).getItem();
				if (stack != null) {
					if (stack.hurt(10, RandomSource.create(), null)) {
						stack.shrink(1);
						stack.setDamageValue(0);
					}
					_player.containerMenu.broadcastChanges();
				}
			}
			if (entity instanceof Player _player && _player.level() instanceof ServerLevel _serverLevel && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack stack = _menu.getSlots().get(10).getItem();
				if (stack != null) {
					if (stack.hurt(10, RandomSource.create(), null)) {
						stack.shrink(1);
						stack.setDamageValue(0);
					}
					_player.containerMenu.broadcastChanges();
				}
			}
			if (entity instanceof Player _player && _player.level() instanceof ServerLevel _serverLevel && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack stack = _menu.getSlots().get(11).getItem();
				if (stack != null) {
					if (stack.hurt(10, RandomSource.create(), null)) {
						stack.shrink(1);
						stack.setDamageValue(0);
					}
					_player.containerMenu.broadcastChanges();
				}
			}
		}
		if ((entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu9 ? _menu9.getSlots().get(11).getItem() : ItemStack.EMPTY)
				.is(ItemTags.create(ResourceLocation.parse("curseores:boosting_mixture")))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				_menu.getSlots().get(11).remove(1);
				_player.containerMenu.broadcastChanges();
			}
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("item.bucket.empty")), SoundSource.NEUTRAL, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("item.bucket.empty")), SoundSource.NEUTRAL, 1, 1, false);
				}
			}
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(Items.BUCKET).copy();
				_setstack.setCount(1);
				_menu.getSlots().get(11).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		}
		for (int index0 = 0; index0 < 9; index0++) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				_menu.getSlots().get((int) slot).remove(1);
				_player.containerMenu.broadcastChanges();
			}
			slot = slot + 1;
		}
	}
}