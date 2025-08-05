package net.mcreator.curseores.init;

import net.mcreator.curseores.recipe.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = "curseores", bus = Mod.EventBusSubscriber.Bus.MOD)
public class CurseoresModRecipes {

    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, "curseores");
    public static final DeferredRegister<RecipeType<?>> TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, "curseores");

    // Eredeti Engineering
    public static final RegistryObject<RecipeSerializer<EngineeringRecipe>> ENGINEERING_SERIALIZER =
            SERIALIZERS.register("engineering", EngineeringRecipeSerializer::new);
    public static final RegistryObject<RecipeType<EngineeringRecipe>> ENGINEERING_TYPE =
            TYPES.register("engineering", () -> EngineeringRecipeType.INSTANCE);

    // Új Curse Table
    public static final RegistryObject<RecipeSerializer<CurseTableRecipe>> CURSE_TABLE_SERIALIZER =
            SERIALIZERS.register("curse_table", CurseTableRecipeSerializer::new);
    public static final RegistryObject<RecipeType<CurseTableRecipe>> CURSE_TABLE_TYPE =
            TYPES.register("curse_table", () -> CurseTableRecipeType.INSTANCE);

    public static final RegistryObject<RecipeSerializer<FluidMixerRecipe>> FLUID_MIXER_SERIALIZER =
            SERIALIZERS.register("fluid_mixing", FluidMixerRecipeSerializer::new);

    public static final RegistryObject<RecipeType<FluidMixerRecipe>> FLUID_MIXER_TYPE =
            TYPES.register("fluid_mixing", () -> FluidMixerRecipeType.INSTANCE);


    static {
        SERIALIZERS.register(FMLJavaModLoadingContext.get().getModEventBus());
        TYPES.register(FMLJavaModLoadingContext.get().getModEventBus());
    }
}




