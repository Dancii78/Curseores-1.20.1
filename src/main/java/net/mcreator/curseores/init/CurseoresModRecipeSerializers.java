package net.mcreator.curseores.init;

import net.mcreator.curseores.recipe.upgrades.AddSlotRecipe;
import net.mcreator.curseores.recipe.upgrades.ApplyUpgradeRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLConstructModEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod.EventBusSubscriber(modid = "curseores", bus = Mod.EventBusSubscriber.Bus.MOD)
public final class CurseoresModRecipeSerializers {

    public static final DeferredRegister<RecipeSerializer<?>> REGISTER =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, "curseores");

    // Kétparaméteres factory: (ResourceLocation id, CraftingBookCategory cat)
    public static final RegistryObject<RecipeSerializer<AddSlotRecipe>> ADD_SLOT =
            REGISTER.register("add_slot",
                    () -> new SimpleCraftingRecipeSerializer<>((id, cat) -> new AddSlotRecipe(id, cat)));

    public static final RegistryObject<RecipeSerializer<ApplyUpgradeRecipe>> APPLY_UPGRADE =
            REGISTER.register("apply_upgrade",
                    () -> new SimpleCraftingRecipeSerializer<>((id, cat) -> new ApplyUpgradeRecipe(id, cat)));

    // EZZEL garantáljuk, hogy a DeferredRegister BIZTOSAN feliratkozik a MOD buszra
    @SubscribeEvent
    public static void onConstruct(FMLConstructModEvent e) {
        REGISTER.register(FMLJavaModLoadingContext.get().getModEventBus());
    }

    private CurseoresModRecipeSerializers() {}
}
