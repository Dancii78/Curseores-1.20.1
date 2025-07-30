package net.mcreator.curseores.recipe;

import net.minecraft.world.item.crafting.RecipeType;

public class EngineeringRecipeType implements RecipeType<EngineeringRecipe> {
    private EngineeringRecipeType() {}

    public static final EngineeringRecipeType INSTANCE = new EngineeringRecipeType();
    public static final String ID = "engineering";
}

