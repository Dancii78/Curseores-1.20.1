package net.mcreator.curseores.recipe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.core.NonNullList;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.registries.ForgeRegistries;

import javax.annotation.Nullable;

public class CurseTableRecipeSerializer implements RecipeSerializer<CurseTableRecipe> {

    @Override
    public CurseTableRecipe fromJson(ResourceLocation recipeId, JsonObject json) {
        JsonArray ingArr = GsonHelper.getAsJsonArray(json, "ingredients");
        NonNullList<Ingredient> ingredients = NonNullList.create();

        int baseIndex = -1, upgradeIndex = -1;
        for (int i = 0; i < ingArr.size(); i++) {
            JsonElement el = ingArr.get(i);
            if (!el.isJsonObject()) {
                ingredients.add(Ingredient.fromJson(el));
                continue;
            }

            JsonObject obj = el.getAsJsonObject();
            String role = obj.has("role") ? GsonHelper.getAsString(obj, "role") : null;

            JsonObject clean = obj.deepCopy();
            clean.remove("role");
            Ingredient ing = Ingredient.fromJson(clean);
            ingredients.add(ing);

            if ("base".equals(role) && baseIndex < 0) baseIndex = i;
            if ("upgrade".equals(role) && upgradeIndex < 0) upgradeIndex = i;
        }

        @Nullable String mode = json.has("mode") ? GsonHelper.getAsString(json, "mode") : null;

        boolean dynamicBaseResult = false;
        ItemStack result = ItemStack.EMPTY;
        if (json.has("result")) {
            JsonObject resultObj = GsonHelper.getAsJsonObject(json, "result");
            if (resultObj.has("dynamic") && "base".equals(GsonHelper.getAsString(resultObj, "dynamic"))) {
                dynamicBaseResult = true;
            } else if (resultObj.has("item")) {
                ResourceLocation rl = new ResourceLocation(resultObj.get("item").getAsString());
                int count = resultObj.has("count") ? resultObj.get("count").getAsInt() : 1;
                result = new ItemStack(ForgeRegistries.ITEMS.getValue(rl), count);
            }
        }

        // opcionális fluid
        JsonObject fluidObj = GsonHelper.getAsJsonObject(json, "fluid", null);
        FluidStack fluid = FluidStack.EMPTY;
        if (fluidObj != null) {
            String fluidName = GsonHelper.getAsString(fluidObj, "fluid");
            int amount = GsonHelper.getAsInt(fluidObj, "amount");
            fluid = new FluidStack(ForgeRegistries.FLUIDS.getValue(new ResourceLocation(fluidName)), amount);
        }

        // ÚJ: shapeless flag (default: false → pozícióalapú)
        boolean shapeless = json.has("shapeless") && GsonHelper.getAsBoolean(json, "shapeless");

        if (mode == null) {
            return new CurseTableRecipe(recipeId, ingredients, result, fluid);
        }
        return new CurseTableRecipe(recipeId, ingredients, result, fluid, mode, dynamicBaseResult, baseIndex, upgradeIndex, shapeless);
    }

    @Override
    public CurseTableRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buf) {
        int size = buf.readVarInt();
        NonNullList<Ingredient> ingredients = NonNullList.withSize(size, Ingredient.EMPTY);
        for (int i = 0; i < size; i++) ingredients.set(i, Ingredient.fromNetwork(buf));

        ItemStack result = buf.readItem();
        FluidStack fluid = FluidStack.readFromPacket(buf);

        boolean hasMode = buf.readBoolean();
        if (!hasMode) {
            return new CurseTableRecipe(id, ingredients, result, fluid);
        } else {
            String mode = buf.readUtf();
            boolean dynamicBaseResult = buf.readBoolean();
            int baseIndex = buf.readVarInt();
            int upgradeIndex = buf.readVarInt();
            boolean shapeless = buf.readBoolean(); // ÚJ név
            return new CurseTableRecipe(id, ingredients, result, fluid, mode, dynamicBaseResult, baseIndex, upgradeIndex, shapeless);
        }
    }

    @Override
    public void toNetwork(FriendlyByteBuf buf, CurseTableRecipe recipe) {
        buf.writeVarInt(recipe.getIngredients().size());
        for (Ingredient ingredient : recipe.getIngredients()) ingredient.toNetwork(buf);

        buf.writeItem(recipe.getResultItem(null));
        recipe.getFluid().writeToPacket(buf);

        boolean hasMode = recipe.getMode() != null;
        buf.writeBoolean(hasMode);
        if (hasMode) {
            buf.writeUtf(recipe.getMode());
            buf.writeBoolean(recipe.isDynamicBaseResult());
            buf.writeVarInt(recipe.getBaseIndex());
            buf.writeVarInt(recipe.getUpgradeIndex());
            buf.writeBoolean(recipe.isShapeless()); // ÚJ név
        }
    }
}
