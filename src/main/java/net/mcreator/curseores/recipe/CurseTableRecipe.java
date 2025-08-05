package net.mcreator.curseores.recipe;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.level.Level;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.mcreator.curseores.init.CurseoresModRecipes;

import net.minecraft.core.NonNullList;

public class CurseTableRecipe implements Recipe<SimpleContainer> {
    private final ResourceLocation id;
    private final NonNullList<Ingredient> ingredients;
    private final ItemStack result;
    private final FluidStack fluid;

    public CurseTableRecipe(ResourceLocation id, NonNullList<Ingredient> ingredients, ItemStack result, FluidStack fluid) {
        this.id = id;
        this.ingredients = ingredients;
        this.result = result;
        this.fluid = fluid;
    }

    @Override
    public boolean matches(SimpleContainer container, Level level) {
        // Ellenőrizzük, hogy a container legalább 13 slotos
        if (container.getContainerSize() < 13) {
            return false;
        }

        // 13 slotig ellenőrizzük a hozzávalókat
        for (int i = 0; i < ingredients.size() && i < 13; i++) {
            if (!ingredients.get(i).test(container.getItem(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public ItemStack assemble(SimpleContainer container, RegistryAccess registryAccess) {
        return result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResultItem(RegistryAccess registryAccess) {
        return result;
    }

    @Override
    public ResourceLocation getId() {
        return id;
    }

    @Override
    public RecipeType<?> getType() {
        return CurseoresModRecipes.CURSE_TABLE_TYPE.get();
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return CurseoresModRecipes.CURSE_TABLE_SERIALIZER.get();
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return ingredients;
    }

    public FluidStack getFluid() {
        return fluid;
    }
}
