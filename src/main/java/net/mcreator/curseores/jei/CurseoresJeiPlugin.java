package net.mcreator.curseores.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.registration.IRecipeTransferRegistration;
import net.mcreator.curseores.CurseoresMod;
import net.mcreator.curseores.init.CurseoresModBlocks;
import net.mcreator.curseores.init.CurseoresModRecipes;
import net.mcreator.curseores.network.CurseoresModPackets;
import net.mcreator.curseores.recipe.FluidMixerRecipe;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@JeiPlugin
public class CurseoresJeiPlugin implements IModPlugin {
	public static final ResourceLocation PLUGIN_ID = ResourceLocation.fromNamespaceAndPath(CurseoresMod.MODID, "jei_plugin");

	public CurseoresJeiPlugin() {
		CurseoresModPackets.register();
	}

	@Override
	public ResourceLocation getPluginUid() {
		return PLUGIN_ID;
	}

	@Override
	public void registerCategories(IRecipeCategoryRegistration registration) {
		registration.addRecipeCategories(
				new CursedTableRecipeCategory(registration.getJeiHelpers().getGuiHelper()),
				new EngineeringWorktableRecipeCategory(registration.getJeiHelpers().getGuiHelper()),
				new FluidMixerRecipeCategory(registration.getJeiHelpers().getGuiHelper())
		);
	}

	@Override
	public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
		registration.addRecipeCatalyst(
				new ItemStack(CurseoresModBlocks.CURSED_TABLE.get()),
				CursedTableRecipeCategory.RECIPE_TYPE
		);
		registration.addRecipeCatalyst(
				new ItemStack(CurseoresModBlocks.ENGINEERING_WORKTABLE.get()),
				EngineeringWorktableRecipeCategory.RECIPE_TYPE
		);
		registration.addRecipeCatalyst(
				new ItemStack(CurseoresModBlocks.FLUID_MIXER.get()),
				FluidMixerRecipeCategory.RECIPE_TYPE
		);
	}

	@Override
	public void registerRecipes(IRecipeRegistration registration) {
		registration.addRecipes(
				CursedTableRecipeCategory.RECIPE_TYPE,
				CursedTableRecipes.getAllRecipes()
		);
		registration.addRecipes(
				EngineeringWorktableRecipeCategory.RECIPE_TYPE,
				EngineeringWorktableRecipes.getAllRecipes()
		);

		// Fluid Mixer: a receptek a data/curseores/recipes/fluidmixer/*.json fájlokból (curseores:fluid_mixing) jönnek
		ClientLevel level = Minecraft.getInstance().level;
		if (level != null) {
			List<FluidMixerRecipe> mixerRecipes = new ArrayList<>(level.getRecipeManager().getAllRecipesFor(CurseoresModRecipes.FLUID_MIXER_TYPE.get()));
			mixerRecipes.sort(Comparator.comparing(r -> r.getId().toString()));
			registration.addRecipes(FluidMixerRecipeCategory.RECIPE_TYPE, mixerRecipes);
		}
	}

	@Override
	public void registerRecipeTransferHandlers(IRecipeTransferRegistration registration) {
		registration.addRecipeTransferHandler(
				new CursedTableTransferHandler(registration.getTransferHelper()),
				CursedTableRecipeCategory.RECIPE_TYPE
		);
		registration.addRecipeTransferHandler(
				new EngineeringWorktableTransferHandler(registration.getTransferHelper()),
				EngineeringWorktableRecipeCategory.RECIPE_TYPE
		);
	}
}