package net.mcreator.curseores.recipe;

import com.google.gson.JsonObject;
import com.google.gson.JsonArray;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.core.NonNullList;
import net.minecraft.network.FriendlyByteBuf;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fluids.FluidStack;

public class FluidMixerRecipeSerializer implements RecipeSerializer<FluidMixerRecipe> {

    @Override
    public FluidMixerRecipe fromJson(ResourceLocation recipeId, JsonObject json) {
        NonNullList<Ingredient> ingredients = NonNullList.create();
        if (json.has("ingredients")) {
            JsonArray jsonArray = GsonHelper.getAsJsonArray(json, "ingredients");
            for (int i = 0; i < jsonArray.size(); i++) {
                ingredients.add(Ingredient.fromJson(jsonArray.get(i)));
            }
        }

        // --- Fluid Input A (kötelező) ---
        JsonObject fluidAObj = GsonHelper.getAsJsonObject(json, "fluid_input_a");
        FluidStack fluidA = new FluidStack(
                ForgeRegistries.FLUIDS.getValue(new ResourceLocation(GsonHelper.getAsString(fluidAObj, "fluid"))),
                GsonHelper.getAsInt(fluidAObj, "amount", 1000)
        );

        // --- Fluid Input B (opcionális) ---
        FluidStack fluidB = FluidStack.EMPTY;
        if (json.has("fluid_input_b")) {
            JsonObject fluidBObj = GsonHelper.getAsJsonObject(json, "fluid_input_b");
            fluidB = new FluidStack(
                    ForgeRegistries.FLUIDS.getValue(new ResourceLocation(GsonHelper.getAsString(fluidBObj, "fluid"))),
                    GsonHelper.getAsInt(fluidBObj, "amount", 1000)
            );
        }

        // --- Fluid Output (kötelező) ---
        JsonObject fluidOutObj = GsonHelper.getAsJsonObject(json, "fluid_output");
        FluidStack fluidOut = new FluidStack(
                ForgeRegistries.FLUIDS.getValue(new ResourceLocation(GsonHelper.getAsString(fluidOutObj, "fluid"))),
                GsonHelper.getAsInt(fluidOutObj, "amount", 1000)
        );

        // --- Strict order ---
        boolean strictOrder = !json.has("strict_order") || GsonHelper.getAsBoolean(json, "strict_order");

        return new FluidMixerRecipe(recipeId, ingredients, fluidA, fluidB, fluidOut, strictOrder);
    }

    @Override
    public FluidMixerRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buffer) {
        int size = buffer.readVarInt();
        NonNullList<Ingredient> ingredients = NonNullList.withSize(size, Ingredient.EMPTY);
        for (int i = 0; i < size; i++) {
            ingredients.set(i, Ingredient.fromNetwork(buffer));
        }
        FluidStack fluidA = FluidStack.readFromPacket(buffer);
        FluidStack fluidB = FluidStack.readFromPacket(buffer);
        FluidStack fluidOut = FluidStack.readFromPacket(buffer);
        boolean strictOrder = buffer.readBoolean();
        return new FluidMixerRecipe(id, ingredients, fluidA, fluidB, fluidOut, strictOrder);
    }

    @Override
    public void toNetwork(FriendlyByteBuf buffer, FluidMixerRecipe recipe) {
        buffer.writeVarInt(recipe.getIngredients().size());
        for (Ingredient ing : recipe.getIngredients()) {
            ing.toNetwork(buffer);
        }
        recipe.getFluidInputA().writeToPacket(buffer);
        recipe.getFluidInputB().writeToPacket(buffer);
        recipe.getFluidOutput().writeToPacket(buffer);
        buffer.writeBoolean(recipe.isStrictOrder());
    }
}
