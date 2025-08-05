package net.mcreator.curseores.recipe;

import net.minecraft.world.item.crafting.RecipeType;

public class FluidMixerRecipeType implements RecipeType<FluidMixerRecipe> {
    private FluidMixerRecipeType() {}

    public static final FluidMixerRecipeType INSTANCE = new FluidMixerRecipeType();
    public static final String ID = "fluid_mixing";
}
