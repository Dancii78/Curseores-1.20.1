package net.mcreator.curseores.world.inventory;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;

import net.mcreator.curseores.block.entity.CursedTableBlockEntity;
import net.mcreator.curseores.crafting.FluidStation;
import net.mcreator.curseores.init.CurseoresModMenus;

/**
 * Slots: 0..3 = four side slots ("extras" 0..3 in the recipe JSON),
 *        4..12 = 3x3 grid, 13 = output.
 */
public class CursedTableGuiMenu extends FluidCraftingMenu {
	public final CursedTableBlockEntity blockEntity;

	public CursedTableGuiMenu(int id, Inventory inv, FriendlyByteBuf extraData) {
		super(CurseoresModMenus.CURSED_TABLE_GUI.get(), id, inv, extraData, FluidStation.CURSED_TABLE, 13, 4, 0, 4);
		this.blockEntity = this.boundBlockEntity instanceof CursedTableBlockEntity be ? be : null;

		// four side slots (extras 0..3)
		addInputSlot(0, 32, 27);
		addInputSlot(1, 32, 47);
		addInputSlot(2, 110, 27);
		addInputSlot(3, 110, 47);

		// 3x3 grid (slots 4..12)
		for (int row = 0; row < 3; row++)
			for (int col = 0; col < 3; col++)
				addInputSlot(4 + row * 3 + col, 53 + col * 18, 19 + row * 18);

		// output (slot 13)
		addOutputSlot(143, 37);

		addPlayerInventory(inv, 8, 84, 142);
		finishInit();
	}
}
