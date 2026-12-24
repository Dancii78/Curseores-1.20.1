package net.mcreator.curseores.crafting;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegisterEvent;

/**
 * Self-registering: no change to your main mod class is needed.
 * JSON "type" value: "curseores:fluid_crafting".
 */
@Mod.EventBusSubscriber(modid = FluidCraftingRegistry.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class FluidCraftingRegistry {
    public static final String MOD_ID = "curseores";
    public static final ResourceLocation ID = new ResourceLocation(MOD_ID, "fluid_crafting");

    public static final RecipeType<FluidCraftingRecipe> RECIPE_TYPE = RecipeType.simple(ID);
    public static final RecipeSerializer<FluidCraftingRecipe> SERIALIZER = new FluidCraftingRecipe.Serializer();

    private FluidCraftingRegistry() {
    }

    @SubscribeEvent
    public static void onRegister(RegisterEvent event) {
        event.register(Registries.RECIPE_TYPE, helper -> helper.register(ID, RECIPE_TYPE));
        event.register(Registries.RECIPE_SERIALIZER, helper -> helper.register(ID, SERIALIZER));
    }
}
