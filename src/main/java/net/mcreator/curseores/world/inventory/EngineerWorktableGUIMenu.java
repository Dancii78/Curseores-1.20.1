package net.mcreator.curseores.world.inventory;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;

import net.mcreator.curseores.block.entity.EngineeringWorktableBlockEntity;
import net.mcreator.curseores.crafting.FluidStation;
import net.mcreator.curseores.init.CurseoresModMenus;

/**
 * Slots: 0..8 = 3x3 grid, 9..11 = right side slots ("extras" 0..2 in the recipe JSON, top to bottom),
 *        12 = output.
 */
public class EngineerWorktableGUIMenu extends FluidCraftingMenu {
	public final EngineeringWorktableBlockEntity blockEntity;

	public EngineerWorktableGUIMenu(int id, Inventory inv, FriendlyByteBuf extraData) {
		super(CurseoresModMenus.ENGINEER_WORKTABLE_GUI.get(), id, inv, extraData, FluidStation.ENGINEERING_WORKTABLE, 12, 0, 9, 3);
		this.blockEntity = this.boundBlockEntity instanceof EngineeringWorktableBlockEntity be ? be : null;

		// 3x3 grid (slots 0..8)
		for (int row = 0; row < 3; row++)
			for (int col = 0; col < 3; col++)
				addInputSlot(row * 3 + col, 35 + col * 18, 19 + row * 18);

		// right side slots (extras 0..2)
		addInputSlot(9, 152, 19);
		addInputSlot(10, 152, 37);
		addInputSlot(11, 152, 55);

		// output (slot 12)
		addOutputSlot(116, 37);

		addPlayerInventory(inv, 8, 84, 142);
		finishInit();
	}
}
