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
import net.mcreator.curseores.recipe.FluidMixerRecipe;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.fluids.FluidStack;

import java.util.List;

/**
 * Fluid Mixer JEI kategória. A receptek a data/curseores/recipes/fluidmixer/*.json fájlokból jönnek
 * (curseores:fluid_mixing típus), így nem kell kézzel listázni őket.
 *
 * Elrendezés = a játékbeli GUI felső része (ugyanazok a koordináták):
 *   Tank A (44,16)  16x49, 6000 mB     bucket slot A (24,16)
 *   Tank B (44,70)  16x49, 6000 mB     bucket slot B (24,70)
 *   Item slot (107,34)
 *   Tank C (134,34) 16x65, 8000 mB     output bucket slot (154,83)
 */
public class FluidMixerRecipeCategory implements IRecipeCategory<FluidMixerRecipe> {
	public static final ResourceLocation UID = ResourceLocation.parse("curseores:fluid_mixer");
	public static final RecipeType<FluidMixerRecipe> RECIPE_TYPE = new RecipeType<>(UID, FluidMixerRecipe.class);
	public static final ResourceLocation TEXTURE = ResourceLocation.parse("curseores:textures/screens/fluid_mixer_jei.png");

	private static final int WIDTH = 176;
	private static final int HEIGHT = 125;

	// Tankok belső területe a háttérképen (x, y, szélesség, magasság) + kapacitás (mB), ugyanaz mint a BlockEntity-ben
	private static final int TANK_A_X = 44, TANK_A_Y = 16, TANK_AB_W = 16, TANK_AB_H = 49, TANK_AB_CAPACITY = 6000;
	private static final int TANK_B_X = 44, TANK_B_Y = 70;
	private static final int TANK_C_X = 134, TANK_C_Y = 34, TANK_C_W = 16, TANK_C_H = 65, TANK_C_CAPACITY = 8000;

	private final IDrawable background;
	private final IDrawable icon;

	public FluidMixerRecipeCategory(IGuiHelper guiHelper) {
		this.background = guiHelper.createDrawable(TEXTURE, 0, 0, WIDTH, HEIGHT);
		this.icon = guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(CurseoresModBlocks.FLUID_MIXER.get()));
	}

	@Override
	public RecipeType<FluidMixerRecipe> getRecipeType() {
		return RECIPE_TYPE;
	}

	@Override
	public Component getTitle() {
		return Component.literal("Fluid Mixer");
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
	public void setRecipe(IRecipeLayoutBuilder builder, FluidMixerRecipe recipe, IFocusGroup focuses) {
		FluidStack fluidA = recipe.getFluidInputA();
		FluidStack fluidB = recipe.getFluidInputB();
		FluidStack fluidOut = recipe.getFluidOutput();

		// Item hozzávaló (a gép a 2-es slotját vizsgálja) – nem minden recepthez kell
		List<Ingredient> ingredients = recipe.getIngredients();
		if (!ingredients.isEmpty() && !ingredients.get(0).isEmpty()) {
			builder.addSlot(RecipeIngredientRole.INPUT, 107, 34)
					.addIngredients(ingredients.get(0));
		}

		// Bemeneti tankok
		if (!fluidA.isEmpty()) {
			builder.addSlot(RecipeIngredientRole.INPUT, TANK_A_X, TANK_A_Y)
					.setFluidRenderer(TANK_AB_CAPACITY, false, TANK_AB_W, TANK_AB_H)
					.addIngredient(ForgeTypes.FLUID_STACK, fluidA);
		}
		if (!fluidB.isEmpty()) {
			builder.addSlot(RecipeIngredientRole.INPUT, TANK_B_X, TANK_B_Y)
					.setFluidRenderer(TANK_AB_CAPACITY, false, TANK_AB_W, TANK_AB_H)
					.addIngredient(ForgeTypes.FLUID_STACK, fluidB);
		}

		// Kimeneti tank
		if (!fluidOut.isEmpty()) {
			builder.addSlot(RecipeIngredientRole.OUTPUT, TANK_C_X, TANK_C_Y)
					.setFluidRenderer(TANK_C_CAPACITY, false, TANK_C_W, TANK_C_H)
					.addIngredient(ForgeTypes.FLUID_STACK, fluidOut);
		}

		// Díszítő vödör slotok (ahogy a GUI-ban a folyadékot be/ki lehet tölteni) – nem keresési hozzávalók
		addBucket(builder, 24, 16, fluidA);
		addBucket(builder, 24, 70, fluidB);
		addBucket(builder, 154, 83, fluidOut);
	}

	private static void addBucket(IRecipeLayoutBuilder builder, int x, int y, FluidStack fluid) {
		if (fluid.isEmpty()) {
			return;
		}
		Item bucket = fluid.getFluid().getBucket();
		if (bucket == Items.AIR) {
			return;
		}
		builder.addSlot(RecipeIngredientRole.RENDER_ONLY, x, y)
				.addItemStack(new ItemStack(bucket));
	}
}
