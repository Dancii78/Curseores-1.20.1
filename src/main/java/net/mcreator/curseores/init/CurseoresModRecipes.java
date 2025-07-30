package net.mcreator.curseores.init;

import net.mcreator.curseores.recipe.EngineeringRecipe;
import net.mcreator.curseores.recipe.EngineeringRecipeSerializer;
import net.mcreator.curseores.recipe.EngineeringRecipeType;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

// Így lesz ez az osztály automatikusan betöltve a mod init során
@Mod.EventBusSubscriber(modid = "curseores", bus = Mod.EventBusSubscriber.Bus.MOD)
public class CurseoresModRecipes {

    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, "curseores");
    public static final DeferredRegister<RecipeType<?>> TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, "curseores");

    public static final RegistryObject<RecipeSerializer<EngineeringRecipe>> ENGINEERING_SERIALIZER =
            SERIALIZERS.register("engineering", EngineeringRecipeSerializer::new);

    public static final RegistryObject<RecipeType<EngineeringRecipe>> ENGINEERING_TYPE =
            TYPES.register("engineering", () -> EngineeringRecipeType.INSTANCE);

    // Amint ez az osztály betöltődik, fenn fut ez a blokk, és regisztrál
    static {
        SERIALIZERS.register(FMLJavaModLoadingContext.get().getModEventBus());
        TYPES.register(FMLJavaModLoadingContext.get().getModEventBus());
    }
}



