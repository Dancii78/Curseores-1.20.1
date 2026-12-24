package net.mcreator.curseores.jei;

import mezz.jei.api.gui.ingredient.IRecipeSlotView;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import net.mcreator.curseores.network.CurseoresModPackets;
import net.mcreator.curseores.network.CursedTableAutoCraftPacket;
import net.mcreator.curseores.world.inventory.CursedTableGuiMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CursedTableTransferHandler implements IRecipeTransferHandler<CursedTableGuiMenu, CursedTableRecipe> {
	private final IRecipeTransferHandlerHelper helper;

	public CursedTableTransferHandler(IRecipeTransferHandlerHelper helper) {
		this.helper = helper;
	}

	@Override
	public Class<? extends CursedTableGuiMenu> getContainerClass() {
		return CursedTableGuiMenu.class;
	}

	@Override
	public Optional<MenuType<CursedTableGuiMenu>> getMenuType() {
		return Optional.empty();
	}

	@Override
	public RecipeType<CursedTableRecipe> getRecipeType() {
		return CursedTableRecipeCategory.RECIPE_TYPE;
	}

	@Override
	@Nullable
	public IRecipeTransferError transferRecipe(
			CursedTableGuiMenu menu,
			CursedTableRecipe recipe,
			IRecipeSlotsView recipeSlots,
			Player player,
			boolean maxTransfer,
			boolean doTransfer
	) {
		List<Ingredient> inputs = recipe.getInputs();
		List<IRecipeSlotView> inputViews = recipeSlots.getSlotViews(RecipeIngredientRole.INPUT);

		List<ItemStack> available = new ArrayList<>();
		for (int i = 0; i < menu.slots.size(); i++) {
			if (i == 13) continue; // OUTPUT slot kihagyva
			Slot slot = menu.slots.get(i);
			if (slot != null && slot.hasItem()) {
				available.add(slot.getItem().copy());
			}
		}

		List<IRecipeSlotView> missingSlots = new ArrayList<>();

		for (int i = 0; i < Math.min(12, inputs.size()); i++) {
			Ingredient required = inputs.get(i);
			if (required.isEmpty()) continue;

			boolean found = false;
			for (ItemStack stack : available) {
				if (!stack.isEmpty() && stack.getCount() > 0 && required.test(stack)) {
					stack.shrink(1);
					found = true;
					break;
				}
			}

			if (!found && i < inputViews.size()) {
				missingSlots.add(inputViews.get(i));
			}
		}

		if (!missingSlots.isEmpty()) {
			return helper.createUserErrorForMissingSlots(
					Component.translatable("jei.tooltip.error.recipe.transfer.missing"),
					missingSlots
			);
		}

		if (doTransfer) {
			CurseoresModPackets.CHANNEL.sendToServer(
					new CursedTableAutoCraftPacket(inputs)
			);
		}

		return null;
	}
}
