package net.mcreator.curseores.recipe;

import net.minecraft.world.item.crafting.RecipeType;

public class CurseTableRecipeType implements RecipeType<CurseTableRecipe> {
    private CurseTableRecipeType() {}

    public static final CurseTableRecipeType INSTANCE = new CurseTableRecipeType();
    public static final String ID = "curse_table";
}
