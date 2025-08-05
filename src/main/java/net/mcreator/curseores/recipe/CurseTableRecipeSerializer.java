package net.mcreator.curseores.recipe;

import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.core.NonNullList;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fluids.FluidStack;

public class CurseTableRecipeSerializer implements RecipeSerializer<CurseTableRecipe> {

    @Override
    public CurseTableRecipe fromJson(ResourceLocation recipeId, JsonObject json) {
        NonNullList<Ingredient> ingredients = NonNullList.create();
        for (var element : GsonHelper.getAsJsonArray(json, "ingredients")) {
            ingredients.add(Ingredient.fromJson(element));
        }

        JsonObject resultObj = GsonHelper.getAsJsonObject(json, "result");
        ItemStack result = new ItemStack(ForgeRegistries.ITEMS.getValue(new ResourceLocation(resultObj.get("item").getAsString())),
                resultObj.has("count") ? resultObj.get("count").getAsInt() : 1);

        JsonObject fluidObj = GsonHelper.getAsJsonObject(json, "fluid", null);
        FluidStack fluid = FluidStack.EMPTY;
        if (fluidObj != null) {
            String fluidName = GsonHelper.getAsString(fluidObj, "fluid");
            int amount = GsonHelper.getAsInt(fluidObj, "amount");
            fluid = new FluidStack(ForgeRegistries.FLUIDS.getValue(new ResourceLocation(fluidName)), amount);
        }

        return new CurseTableRecipe(recipeId, ingredients, result, fluid);
    }

    @Override
    public CurseTableRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buffer) {
        int size = buffer.readVarInt();
        NonNullList<Ingredient> ingredients = NonNullList.withSize(size, Ingredient.EMPTY);
        for (int i = 0; i < size; i++) {
            ingredients.set(i, Ingredient.fromNetwork(buffer));
        }
        ItemStack result = buffer.readItem();
        FluidStack fluid = FluidStack.readFromPacket(buffer);
        return new CurseTableRecipe(id, ingredients, result, fluid);
    }

    @Override
    public void toNetwork(FriendlyByteBuf buffer, CurseTableRecipe recipe) {
        buffer.writeVarInt(recipe.getIngredients().size());
        for (Ingredient ingredient : recipe.getIngredients()) {
            ingredient.toNetwork(buffer);
        }
        buffer.writeItem(recipe.getResultItem(null));
        recipe.getFluid().writeToPacket(buffer);
    }
}
