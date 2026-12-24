package net.mcreator.curseores.jei;

import mezz.jei.api.gui.ingredient.IRecipeSlotView;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import net.mcreator.curseores.network.CurseoresModPackets;
import net.mcreator.curseores.network.EngineeringWorktableTransferPacket;
import net.mcreator.curseores.world.inventory.EngineerWorktableGUIMenu;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EngineeringWorktableTransferHandler implements IRecipeTransferHandler<EngineerWorktableGUIMenu, EngineeringWorktableRecipe> {
	private final IRecipeTransferHandlerHelper transferHelper;

	public EngineeringWorktableTransferHandler(IRecipeTransferHandlerHelper transferHelper) {
		this.transferHelper = transferHelper;
	}

	@Override
	public Class<? extends EngineerWorktableGUIMenu> getContainerClass() {
		return EngineerWorktableGUIMenu.class;
	}

	@Override
	public Optional<MenuType<EngineerWorktableGUIMenu>> getMenuType() {
		return Optional.empty();
	}

	@Override
	public RecipeType<EngineeringWorktableRecipe> getRecipeType() {
		return EngineeringWorktableRecipeCategory.RECIPE_TYPE;
	}

	@Override
	public IRecipeTransferError transferRecipe(
			EngineerWorktableGUIMenu container,
			EngineeringWorktableRecipe recipe,
			IRecipeSlotsView recipeSlots,
			Player player,
			boolean maxTransfer,
			boolean doTransfer
	) {
		List<Ingredient> requiredInputs = recipe.getInputs();
		List<IRecipeSlotView> inputSlotViews = recipeSlots.getSlotViews(RecipeIngredientRole.INPUT);

		// Másolat a játékos elérhető itemeiről (asztal input slotok 0..11 + játékos inventory 13..)
		List<ItemStack> availableItems = new ArrayList<>();
		for (int i = 0; i < Math.min(12, container.slots.size()); i++) {
			Slot s = container.slots.get(i);
			if (s != null && s.hasItem()) {
				availableItems.add(s.getItem().copy());
			}
		}
		for (int i = 13; i < container.slots.size(); i++) {
			Slot s = container.slots.get(i);
			if (s != null && s.hasItem()) {
				availableItems.add(s.getItem().copy());
			}
		}

		List<IRecipeSlotView> missingSlots = new ArrayList<>();

		for (int i = 0; i < requiredInputs.size(); i++) {
			Ingredient req = requiredInputs.get(i);
			if (req == null || req.isEmpty()) {
				continue;
			}

			boolean found = false;
			for (int j = 0; j < availableItems.size(); j++) {
				ItemStack stack = availableItems.get(j);
				if (!stack.isEmpty() && req.test(stack)) {
					stack.shrink(1);
					found = true;
					break;
				}
			}

			if (!found && i < inputSlotViews.size()) {
				missingSlots.add(inputSlotViews.get(i));
			}
		}

		if (!missingSlots.isEmpty()) {
			return transferHelper.createUserErrorForMissingSlots(
					net.minecraft.network.chat.Component.translatable("jei.tooltip.error.recipe.transfer.missing"),
					missingSlots
			);
		}

		if (!doTransfer) {
			return null;
		}

		CurseoresModPackets.CHANNEL.sendToServer(new EngineeringWorktableTransferPacket(requiredInputs));
		return null;
	}
}