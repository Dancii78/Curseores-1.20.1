package net.mcreator.curseores.recipe;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.level.Level;

import net.minecraftforge.fluids.FluidStack;

import net.mcreator.curseores.init.CurseoresModRecipes;

public class FluidMixerRecipe implements Recipe<SimpleContainer> {
    private final ResourceLocation id;
    private final NonNullList<Ingredient> ingredients;
    private final FluidStack fluidInputA;
    private final FluidStack fluidInputB;
    private final FluidStack fluidOutput;
    private final boolean strictOrder;

    public FluidMixerRecipe(ResourceLocation id,
                            NonNullList<Ingredient> ingredients,
                            FluidStack fluidInputA,
                            FluidStack fluidInputB,
                            FluidStack fluidOutput,
                            boolean strictOrder) {
        this.id = id;
        this.ingredients = ingredients != null ? ingredients : NonNullList.create();
        this.fluidInputA = fluidInputA;
        this.fluidInputB = fluidInputB;
        this.fluidOutput = fluidOutput;
        this.strictOrder = strictOrder;
    }

    @Override
public boolean matches(SimpleContainer container, Level level) {
    // Ha nincs item-ingredient, akkor automatikusan elfogadjuk
    if (ingredients.isEmpty()) {
        return true;
    }

    // Csak a 3. slotot (index 2) vizsgáljuk
    ItemStack slotStack = container.getItem(2);
    Ingredient expected = ingredients.get(0);

    return expected.test(slotStack);
}


    @Override
    public ItemStack assemble(SimpleContainer container, RegistryAccess registryAccess) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResultItem(RegistryAccess registryAccess) {
        return ItemStack.EMPTY;
    }

    @Override
    public ResourceLocation getId() {
        return id;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return CurseoresModRecipes.FLUID_MIXER_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return CurseoresModRecipes.FLUID_MIXER_TYPE.get();
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return ingredients;
    }

    public FluidStack getFluidInputA() {
        return fluidInputA;
    }

    public FluidStack getFluidInputB() {
        return fluidInputB;
    }

    public FluidStack getFluidOutput() {
        return fluidOutput;
    }

    public boolean isStrictOrder() {
        return strictOrder;
    }
}

