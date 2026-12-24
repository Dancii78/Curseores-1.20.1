package net.mcreator.curseores.jei;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.forge.ForgeTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.mcreator.curseores.init.CurseoresModBlocks;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.fluids.FluidStack;

import java.util.List;

public class EngineeringWorktableRecipeCategory implements IRecipeCategory<EngineeringWorktableRecipe> {
	public static final ResourceLocation UID = ResourceLocation.parse("curseores:engineering_worktable");
	public static final RecipeType<EngineeringWorktableRecipe> RECIPE_TYPE = new RecipeType<>(UID, EngineeringWorktableRecipe.class);
	public static final ResourceLocation TEXTURE = ResourceLocation.parse("curseores:textures/screens/engineering_worktable_jei.png");

	private static final int WIDTH = 176;
	private static final int HEIGHT = 76;

	// A JEI háttérkép bal oldali tankkeretének belső területe (px): x=8, y=15, 7x52
	private static final int TANK_X = 8;
	private static final int TANK_Y = 15;
	private static final int TANK_W = 7;
	private static final int TANK_H = 52;
	/** Ugyanakkora, mint a játékbeli tank (6000 mB), így a feltöltöttség arányos. */
	private static final int TANK_CAPACITY = 6000;

	private final IDrawable background;
	private final IDrawable icon;

	public EngineeringWorktableRecipeCategory(IGuiHelper guiHelper) {
		this.background = guiHelper.createDrawable(TEXTURE, 0, 0, WIDTH, HEIGHT);
		this.icon = guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(CurseoresModBlocks.ENGINEERING_WORKTABLE.get()));
	}

	@Override
	public RecipeType<EngineeringWorktableRecipe> getRecipeType() {
		return RECIPE_TYPE;
	}

	@Override
	public Component getTitle() {
		return Component.literal("Engineering Worktable");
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
	public void setRecipe(IRecipeLayoutBuilder builder, EngineeringWorktableRecipe recipe, IFocusGroup focuses) {
		List<Ingredient> inputs = recipe.getInputs();

		int[][] slotCoords = {
				{26, 15},  // slot 0
				{44, 15},  // slot 1
				{62, 15},  // slot 2
				{26, 33},  // slot 3
				{44, 33},  // slot 4
				{62, 33},  // slot 5
				{26, 51},  // slot 6
				{44, 51},  // slot 7
				{62, 51},  // slot 8
				{152, 15}, // slot 9
				{152, 33}, // slot 10
				{152, 51}  // slot 11
		};

		for (int i = 0; i < Math.min(inputs.size(), slotCoords.length); i++) {
			builder.addSlot(RecipeIngredientRole.INPUT, slotCoords[i][0], slotCoords[i][1])
					.addIngredients(inputs.get(i));
		}

		builder.addSlot(RecipeIngredientRole.OUTPUT, 107, 33)
				.addItemStack(recipe.getOutput());

		// Folyadék igény: a tankba rajzolja, tooltipben a szükséges mennyiség (mB)
		FluidStack fluid = recipe.getFluid();
		if (!fluid.isEmpty()) {
			builder.addSlot(RecipeIngredientRole.INPUT, TANK_X, TANK_Y)
					.setFluidRenderer(TANK_CAPACITY, false, TANK_W, TANK_H)
					.addIngredient(ForgeTypes.FLUID_STACK, fluid);
		}
	}
}
