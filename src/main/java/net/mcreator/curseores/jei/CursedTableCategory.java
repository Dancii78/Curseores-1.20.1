package net.mcreator.curseores.jei;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.mcreator.curseores.CurseoresMod;
import net.mcreator.curseores.init.CurseoresModBlocks;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class CursedTableCategory implements IRecipeCategory<CursedTableRecipe> {
	public static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath(CurseoresMod.MODID, "cursed_table");
	public static final RecipeType<CursedTableRecipe> RECIPE_TYPE = new RecipeType<>(UID, CursedTableRecipe.class);

	private final IDrawable background;
	private final IDrawable icon;

	public CursedTableCategory(IGuiHelper guiHelper) {
		// Állítsd be a saját GUI-háttérképed méretére és elérési útjára, ha van:
		// ResourceLocation bgLoc = ResourceLocation.fromNamespaceAndPath(CurseoresMod.MODID, "textures/screens/cursed_table_jei.png");
		// this.background = guiHelper.createDrawable(bgLoc, 0, 0, 150, 72);
		this.background = guiHelper.createBlankDrawable(150, 72);
		this.icon = guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(CurseoresModBlocks.CURSED_TABLE.get()));
	}

	@Override
	public RecipeType<CursedTableRecipe> getRecipeType() {
		return RECIPE_TYPE;
	}

	@Override
	public Component getTitle() {
		return Component.literal("Cursed Table");
	}

	@Override
	@SuppressWarnings("removal")
	public IDrawable getBackground() {
		return background;
	}

	@Override
	public IDrawable getIcon() {
		return icon;
	}

	@Override
	public void setRecipe(IRecipeLayoutBuilder builder, CursedTableRecipe recipe, IFocusGroup focuses) {
		List<net.minecraft.world.item.crafting.Ingredient> inputs = recipe.getInputs();

		// 0..3: bal oldali katalizátor / speciális slotok (0..2 függőlegesen, 3 alatta/mellett)
		int[][] slotCoords = {
				{6, 6},   // slot 0
				{6, 26},  // slot 1
				{6, 46},  // slot 2
				{26, 26}, // slot 3 (fő/alap slot)
				// 4..12: 3x3-as rács (4=bal felső, 6=jobb felső, 8=közép, 10=bal alsó, 12=jobb alsó)
				{50, 8},  // slot 4
				{68, 8},  // slot 5
				{86, 8},  // slot 6
				{50, 26}, // slot 7
				{68, 26}, // slot 8
				{86, 26}, // slot 9
				{50, 44}, // slot 10
				{68, 44}, // slot 11
				{86, 44}  // slot 12
		};

		for (int i = 0; i < Math.min(inputs.size(), slotCoords.length); i++) {
			builder.addSlot(RecipeIngredientRole.INPUT, slotCoords[i][0], slotCoords[i][1])
					.addIngredients(inputs.get(i));
		}

		// Kimeneti slot a jobb oldalon
		builder.addSlot(RecipeIngredientRole.OUTPUT, 122, 26)
				.addItemStack(recipe.getOutput());
	}
}