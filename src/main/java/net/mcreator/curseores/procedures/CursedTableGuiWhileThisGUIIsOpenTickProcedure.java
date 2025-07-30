package net.mcreator.curseores.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.curseores.init.CurseoresModMenus;
import net.mcreator.curseores.init.CurseoresModItems;

public class CursedTableGuiWhileThisGUIIsOpenTickProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		double outputSlot = 0;
		outputSlot = 13;
		if (CerborionCRProcedure.execute(entity)) {
			if (entity instanceof Player _player && _player.containerMenu instanceof CurseoresModMenus.MenuAccessor _menu) {
				ItemStack _setstack = new ItemStack(CurseoresModItems.CERBORION_INGOT.get()).copy();
				_setstack.setCount(1);
				_menu.getSlots().get((int) outputSlot).set(_setstack);
				_player.containerMenu.broadcastChanges();
			}
		}
	}
}