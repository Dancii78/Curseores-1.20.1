package net.mcreator.curseores.jei;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.mcreator.curseores.init.CurseoresModBlocks;
import net.mcreator.curseores.init.CurseoresModItems;

import java.util.ArrayList;
import java.util.List;

public class CursedTableRecipes {
	public static List<CursedTableRecipe> getAllRecipes() {
		List<CursedTableRecipe> recipes = new ArrayList<>();

		// 1. AncientBlockCRProcedure -> ANCIENT_BLOCK (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:mystflare_dust"),
						item("curseores:ancient_dust"),
						item("curseores:ancient_dust"),
						item("curseores:ancient_dust"),
						item("curseores:ancient_dust"),
						item("curseores:ancient_dust"),
						item("curseores:ancient_dust"),
						item("curseores:ancient_dust"),
						item("curseores:ancient_dust"),
						item("curseores:ancient_dust")
				),
				new ItemStack(CurseoresModBlocks.ANCIENT_BLOCK.get(), 1)
		));

		// 2. AwakenedCatalystCRProcedure -> AWAKENED_CATALYST (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:kyanite_block"),
						item("curseores:ethernium_catalyst"),
						item("curseores:kyanite_block"),
						item("curseores:ethernium_catalyst"),
						item("curseores:ancient_dust"),
						item("curseores:ethernium_catalyst"),
						item("curseores:kyanite_block"),
						item("curseores:ethernium_catalyst"),
						item("curseores:kyanite_block")
				),
				new ItemStack(CurseoresModItems.AWAKENED_CATALYST.get(), 1)
		));

		// 3. AzuriteBCR2Procedure -> AZURITE_BOOTS_BASE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:azurite_ingot"),
						Ingredient.EMPTY,
						item("curseores:azurite_ingot"),
						item("curseores:azurite_ingot"),
						Ingredient.EMPTY,
						item("curseores:azurite_ingot")
				),
				new ItemStack(CurseoresModItems.AZURITE_BOOTS_BASE.get(), 1)
		));

		// 4. AzuriteBCRProcedure -> AZURITE_BOOTS_BASE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:azurite_ingot"),
						Ingredient.EMPTY,
						item("curseores:azurite_ingot"),
						item("curseores:azurite_ingot"),
						Ingredient.EMPTY,
						item("curseores:azurite_ingot"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.AZURITE_BOOTS_BASE.get(), 1)
		));

		// 5. AzuriteChestplateCRProcedure -> AZURITE_CHESTPLATE_BASE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:azurite_ingot"),
						Ingredient.EMPTY,
						item("curseores:azurite_ingot"),
						item("curseores:azurite_ingot"),
						item("curseores:azurite_ingot"),
						item("curseores:azurite_ingot"),
						item("curseores:azurite_ingot"),
						item("curseores:azurite_ingot"),
						item("curseores:azurite_ingot")
				),
				new ItemStack(CurseoresModItems.AZURITE_CHESTPLATE_BASE.get(), 1)
		));

		// 6. AzuriteHCR2Procedure -> AZURITE_HELMET_BASE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:azurite_ingot"),
						item("curseores:azurite_ingot"),
						item("curseores:azurite_ingot"),
						item("curseores:azurite_ingot"),
						Ingredient.EMPTY,
						item("curseores:azurite_ingot")
				),
				new ItemStack(CurseoresModItems.AZURITE_HELMET_BASE.get(), 1)
		));

		// 7. AzuriteHelmetBaseCRProcedure -> AZURITE_HELMET_BASE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:azurite_ingot"),
						item("curseores:azurite_ingot"),
						item("curseores:azurite_ingot"),
						item("curseores:azurite_ingot"),
						Ingredient.EMPTY,
						item("curseores:azurite_ingot"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.AZURITE_HELMET_BASE.get(), 1)
		));

		// 8. AzuriteLCRProcedure -> AZURITE_LEGGINGS_BASE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:azurite_ingot"),
						item("curseores:azurite_ingot"),
						item("curseores:azurite_ingot"),
						item("curseores:azurite_ingot"),
						Ingredient.EMPTY,
						item("curseores:azurite_ingot"),
						item("curseores:azurite_ingot"),
						Ingredient.EMPTY,
						item("curseores:azurite_ingot")
				),
				new ItemStack(CurseoresModItems.AZURITE_LEGGINGS_BASE.get(), 1)
		));

		// 9. AzuriteShaftCRProcedure -> AZURITE_SHAFT (x3)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:azurite_ingot"),
						item("minecraft:stick"),
						item("curseores:azurite_ingot"),
						item("curseores:azurite_ingot"),
						item("minecraft:stick"),
						item("curseores:azurite_ingot"),
						item("curseores:azurite_ingot"),
						item("minecraft:stick"),
						item("curseores:azurite_ingot")
				),
				new ItemStack(CurseoresModItems.AZURITE_SHAFT.get(), 3)
		));

		// 10. CelestialCatalystCRProcedure -> CELESTIAL_CATALYST (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:koroit_metal_block"),
						item("curseores:chaotic_catalyst"),
						item("curseores:koroit_metal_block"),
						item("curseores:synthelion_ingot"),
						item("curseores:ancient_block"),
						item("curseores:synthelion_ingot"),
						item("curseores:koroit_metal_block"),
						item("curseores:chaotic_catalyst"),
						item("curseores:koroit_metal_block")
				),
				new ItemStack(CurseoresModItems.CELESTIAL_CATALYST.get(), 1)
		));

		// 11. CerborionCRProcedure -> CERBORION_INGOT (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:raw_cerborion"),
						item("curseores:unstable_eclipsium"),
						item("curseores:kyanite"),
						item("curseores:azurite_ingot"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.CERBORION_INGOT.get(), 1)
		));

		// 12. ChaoticCatalystCRProcedure -> CHAOTIC_CATALYST (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_block"),
						item("curseores:immortal_catalyst"),
						item("curseores:scorchite_block"),
						item("curseores:refined_cerborion"),
						item("curseores:ancient_block"),
						item("curseores:refined_cerborion"),
						item("curseores:scorchite_block"),
						item("curseores:immortal_catalyst"),
						item("curseores:scorchite_block")
				),
				new ItemStack(CurseoresModItems.CHAOTIC_CATALYST.get(), 1)
		));

		// 13. EAxeCRProcedure -> ECLIPSIUM_AXE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:immortal_catalyst"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:stable_eclipsium"),
						item("curseores:stable_eclipsium"),
						Ingredient.EMPTY,
						item("curseores:stable_eclipsium"),
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.ECLIPSIUM_AXE.get(), 1)
		));

		// 14. EclipsiumBootsCRProcedure -> ECLIPSIUM_BOOTS (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:immortal_catalyst"),
						Ingredient.EMPTY,
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:scorchite_boots_base"),
						item("curseores:stable_eclipsium"),
						Ingredient.EMPTY,
						item("curseores:stable_eclipsium"),
						item("curseores:stable_eclipsium"),
						Ingredient.EMPTY,
						item("curseores:stable_eclipsium"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.ECLIPSIUM_BOOTS.get(), 1)
		));

		// 15. EclipsiumChestplateCRProcedure -> ECLIPSIUM_CHESTPLATE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:immortal_catalyst"),
						Ingredient.EMPTY,
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:scorchite_chestplate_base"),
						item("curseores:stable_eclipsium"),
						Ingredient.EMPTY,
						item("curseores:stable_eclipsium"),
						item("curseores:stable_eclipsium"),
						item("curseores:stable_eclipsium"),
						item("curseores:stable_eclipsium"),
						item("curseores:stable_eclipsium"),
						item("curseores:stable_eclipsium"),
						item("curseores:stable_eclipsium")
				),
				new ItemStack(CurseoresModItems.ECLIPSIUM_CHESTPLATE.get(), 1)
		));

		// 16. EclipsiumHelmetCRProcedure -> ECLIPSIUM_HELMET (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:immortal_catalyst"),
						Ingredient.EMPTY,
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:scorchite_helmet_base"),
						item("curseores:stable_eclipsium"),
						item("curseores:stable_eclipsium"),
						item("curseores:stable_eclipsium"),
						item("curseores:stable_eclipsium"),
						Ingredient.EMPTY,
						item("curseores:stable_eclipsium"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.ECLIPSIUM_HELMET.get(), 1)
		));

		// 17. EclipsiumLeggingsCRProcedure -> ECLIPSIUM_LEGGINGS (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:immortal_catalyst"),
						Ingredient.EMPTY,
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:scorchite_leggings_base"),
						item("curseores:stable_eclipsium"),
						item("curseores:stable_eclipsium"),
						item("curseores:stable_eclipsium"),
						item("curseores:stable_eclipsium"),
						Ingredient.EMPTY,
						item("curseores:stable_eclipsium"),
						item("curseores:stable_eclipsium"),
						Ingredient.EMPTY,
						item("curseores:stable_eclipsium")
				),
				new ItemStack(CurseoresModItems.ECLIPSIUM_LEGGINGS.get(), 1)
		));

		// 18. EPickaxeCRProcedure -> ECLIPSIUM_PICKAXE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:immortal_catalyst"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:stable_eclipsium"),
						item("curseores:stable_eclipsium"),
						item("curseores:stable_eclipsium"),
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.ECLIPSIUM_PICKAXE.get(), 1)
		));

		// EShovelCRProcedure -> ECLIPSIUM_SHOVEL (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:immortal_catalyst"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:stable_eclipsium"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.ECLIPSIUM_SHOVEL.get(), 1)
		));

		// ESwordCRProcedure -> ECLIPSIUM_SWORD (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:immortal_catalyst"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:stable_eclipsium"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:stable_eclipsium"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.ECLIPSIUM_SWORD.get(), 1)
		));

		// 19. EtherniumCatalystCRProcedure -> ETHERNIUM_CATALYST (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:azurite_block"),
						item("curseores:lithoheart"),
						item("curseores:azurite_block"),
						item("curseores:sulfur_cube"),
						item("curseores:ancient_dust"),
						item("curseores:sulfur_cube"),
						item("curseores:azurite_block"),
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:azurite_block")
				),
				new ItemStack(CurseoresModItems.ETHERNIUM_CATALYST.get(), 1)
		));

		// 20. ImmortalCatalystCRProcedure -> IMMORTAL_CATALYST (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:eclipsium_block"),
						item("curseores:awakened_catalyst"),
						item("curseores:eclipsium_block"),
						item("curseores:awakened_catalyst"),
						item("curseores:ancient_dust"),
						item("curseores:awakened_catalyst"),
						item("curseores:eclipsium_block"),
						item("curseores:awakened_catalyst"),
						item("curseores:eclipsium_block")
				),
				new ItemStack(CurseoresModItems.IMMORTAL_CATALYST.get(), 1)
		));

		// 21. KoroitAxeCRProcedure -> KOROIT_AXE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:immortal_catalyst"),
						item("curseores:ethernium_catalyst"),
						item("curseores:lithoheart"),
						item("curseores:mystflare_dust"),
						item("curseores:koroit_metal"),
						item("curseores:koroit_metal"),
						Ingredient.EMPTY,
						item("curseores:koroit_metal"),
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.KOROIT_AXE.get(), 1)
		));

		// 22. KoroitBootsCRProcedure -> KOROIT_ARMOR_BOOTS (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:immortal_catalyst"),
						item("curseores:ethernium_catalyst"),
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:scorchite_boots_base"),
						item("curseores:koroit_metal"),
						Ingredient.EMPTY,
						item("curseores:koroit_metal"),
						item("curseores:koroit_metal"),
						Ingredient.EMPTY,
						item("curseores:koroit_metal"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.KOROIT_BOOTS.get(), 1)
		));

		// 23. KoroitChestplateCRProcedure -> KOROIT_ARMOR_CHESTPLATE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:immortal_catalyst"),
						item("curseores:ethernium_catalyst"),
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:scorchite_chestplate_base"),
						item("curseores:koroit_metal"),
						Ingredient.EMPTY,
						item("curseores:koroit_metal"),
						item("curseores:koroit_metal"),
						item("curseores:koroit_metal"),
						item("curseores:koroit_metal"),
						item("curseores:koroit_metal"),
						item("curseores:koroit_metal"),
						item("curseores:koroit_metal")
				),
				new ItemStack(CurseoresModItems.KOROIT_CHESTPLATE.get(), 1)
		));

		// 24. KoroitHelmetCRProcedure -> KOROIT_ARMOR_HELMET (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:immortal_catalyst"),
						item("curseores:ethernium_catalyst"),
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:scorchite_helmet_base"),
						item("curseores:koroit_metal"),
						item("curseores:koroit_metal"),
						item("curseores:koroit_metal"),
						item("curseores:koroit_metal"),
						Ingredient.EMPTY,
						item("curseores:koroit_metal"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.KOROIT_HELMET.get(), 1)
		));

		// 25. KoroitLeggingsProcedure -> KOROIT_ARMOR_LEGGINGS (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:immortal_catalyst"),
						item("curseores:ethernium_catalyst"),
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:scorchite_leggings_base"),
						item("curseores:koroit_metal"),
						item("curseores:koroit_metal"),
						item("curseores:koroit_metal"),
						item("curseores:koroit_metal"),
						Ingredient.EMPTY,
						item("curseores:koroit_metal"),
						item("curseores:koroit_metal"),
						Ingredient.EMPTY,
						item("curseores:koroit_metal")
				),
				new ItemStack(CurseoresModItems.KOROIT_LEGGINGS.get(), 1)
		));

		// 26. KoroitMetalCRProcedure -> KOROIT_METAL (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:raw_koroit"),
						Ingredient.EMPTY,
						item("curseores:reinforcement"),
						item("curseores:raw_koroit"),
						item("curseores:reinforcement"),
						Ingredient.EMPTY,
						item("curseores:sulfur"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.KOROIT_METAL.get(), 1)
		));

		// 27. KoroitPickaxeCRProcedure -> KOROIT_PICKAXE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:immortal_catalyst"),
						item("curseores:ethernium_catalyst"),
						item("curseores:lithoheart"),
						item("curseores:mystflare_dust"),
						item("curseores:koroit_metal"),
						item("curseores:koroit_metal"),
						item("curseores:koroit_metal"),
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.KOROIT_PICKAXE.get(), 1)
		));

		// 28. KoroitShovelCRProcedure -> KOROIT_SHOVEL (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:immortal_catalyst"),
						item("curseores:ethernium_catalyst"),
						item("curseores:lithoheart"),
						item("curseores:mystflare_dust"),
						Ingredient.EMPTY,
						item("curseores:koroit_metal"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.KOROIT_SHOVEL.get(), 1)
		));

		// 29. KoroitSwordCRProcedure -> KOROIT_SWORD (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:immortal_catalyst"),
						item("curseores:ethernium_catalyst"),
						item("curseores:lithoheart"),
						item("curseores:mystflare_dust"),
						Ingredient.EMPTY,
						item("curseores:koroit_metal"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:koroit_metal"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.KOROIT_SWORD.get(), 1)
		));

		// 30. KyaniteAxeCRProcedure -> KYANITE_AXE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:ethernium_catalyst"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:kyanite"),
						item("curseores:kyanite"),
						Ingredient.EMPTY,
						item("curseores:kyanite"),
						item("curseores:azurite_shaft"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:azurite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.KYANITE_AXE.get(), 1)
		));

		// 31. KyaniteBootsCRProcedure -> KYANITE_ARMOR_BOOTS (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:ethernium_catalyst"),
						Ingredient.EMPTY,
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:azurite_boots_base"),
						item("curseores:kyanite"),
						Ingredient.EMPTY,
						item("curseores:kyanite"),
						item("curseores:kyanite"),
						Ingredient.EMPTY,
						item("curseores:kyanite"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.KYANITE_ARMOR_BOOTS.get(), 1)
		));

		// 32. KyaniteChestplateCRProcedure -> KYANITE_ARMOR_CHESTPLATE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:ethernium_catalyst"),
						Ingredient.EMPTY,
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:azurite_chestplate_base"),
						item("curseores:kyanite"),
						Ingredient.EMPTY,
						item("curseores:kyanite"),
						item("curseores:kyanite"),
						item("curseores:kyanite"),
						item("curseores:kyanite"),
						item("curseores:kyanite"),
						item("curseores:kyanite"),
						item("curseores:kyanite")
				),
				new ItemStack(CurseoresModItems.KYANITE_ARMOR_CHESTPLATE.get(), 1)
		));

		// 33. KyaniteHelmetCRProcedure -> KYANITE_ARMOR_HELMET (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:ethernium_catalyst"),
						Ingredient.EMPTY,
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:azurite_helmet_base"),
						item("curseores:kyanite"),
						item("curseores:kyanite"),
						item("curseores:kyanite"),
						item("curseores:kyanite"),
						Ingredient.EMPTY,
						item("curseores:kyanite"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.KYANITE_ARMOR_HELMET.get(), 1)
		));

		// 34. KyaniteLeggingsCRProcedure -> KYANITE_ARMOR_LEGGINGS (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:ethernium_catalyst"),
						Ingredient.EMPTY,
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:azurite_leggings_base"),
						item("curseores:kyanite"),
						item("curseores:kyanite"),
						item("curseores:kyanite"),
						item("curseores:kyanite"),
						Ingredient.EMPTY,
						item("curseores:kyanite"),
						item("curseores:kyanite"),
						Ingredient.EMPTY,
						item("curseores:kyanite")
				),
				new ItemStack(CurseoresModItems.KYANITE_ARMOR_LEGGINGS.get(), 1)
		));

		// 35. KyanitePickaxeCRProcedure -> KYANITE_PICKAXE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:ethernium_catalyst"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:kyanite"),
						item("curseores:kyanite"),
						item("curseores:kyanite"),
						Ingredient.EMPTY,
						item("curseores:azurite_shaft"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:azurite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.KYANITE_PICKAXE.get(), 1)
		));

		// 36. KyaniteShovelCRProcedure -> KYANITE_SHOVEL (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:ethernium_catalyst"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:kyanite"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:azurite_shaft"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:azurite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.KYANITE_SHOVEL.get(), 1)
		));

		// 37. KyaniteSwordCRProcedure -> KYANITE_SWORD (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:ethernium_catalyst"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:kyanite"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:kyanite"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:azurite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.KYANITE_SWORD.get(), 1)
		));

		// 38. RefinedCerborionAxeCRProcedure -> REFINED_CERBORION_AXE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:chaotic_catalyst"),
						item("curseores:immortal_catalyst"),
						item("curseores:lithoheart"),
						item("curseores:mystflare_dust"),
						item("curseores:refined_cerborion"),
						item("curseores:refined_cerborion"),
						item("curseores:refined_cerborion"),
						Ingredient.EMPTY,
						item("curseores:azurite_shaft"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:azurite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.REFINED_CERBORION_AXE.get(), 1)
		));

		// 39. RefinedCerborionBlockCRProcedure -> REFINED_CERBORION_BLOCK (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:awakened_catalyst"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_block"),
						item("curseores:stable_eclipsium"),
						item("curseores:cerborion_block"),
						item("curseores:stable_eclipsium"),
						item("curseores:cerborion_block"),
						item("curseores:mystflare_dust"),
						item("curseores:cerborion_block"),
						item("curseores:stable_eclipsium"),
						item("curseores:cerborion_block"),
						item("curseores:stable_eclipsium")
				),
				new ItemStack(CurseoresModBlocks.REFINED_CERBORION_BLOCK.get(), 1)
		));

		// 40. RefinedCerborionBootsCRProcedure -> REFINED_CERBORION_ARMOR_BOOTS (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:chaotic_catalyst"),
						item("curseores:immortal_catalyst"),
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:azurite_boots_base"),
						item("curseores:refined_cerborion_core"),
						Ingredient.EMPTY,
						item("curseores:refined_cerborion_control_unit"),
						item("curseores:refined_cerborion"),
						Ingredient.EMPTY,
						item("curseores:refined_cerborion"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.REFINED_CERBORION_ARMOR_BOOTS.get(), 1)
		));

		// 41. RefinedCerborionChestplateCRProcedure -> REFINED_CERBORION_ARMOR_CHESTPLATE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:chaotic_catalyst"),
						item("curseores:immortal_catalyst"),
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:azurite_chestplate_base"),
						item("curseores:refined_cerborion"),
						Ingredient.EMPTY,
						item("curseores:refined_cerborion"),
						item("curseores:refined_cerborion_control_unit"),
						item("curseores:refined_cerborion_core"),
						item("curseores:refined_cerborion_control_unit"),
						item("curseores:refined_cerborion"),
						item("curseores:refined_cerborion_block"),
						item("curseores:refined_cerborion")
				),
				new ItemStack(CurseoresModItems.REFINED_CERBORION_ARMOR_CHESTPLATE.get(), 1)
		));

		// 42. RefinedCerborionHelmetProcedure -> REFINED_CERBORION_ARMOR_HELMET (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:chaotic_catalyst"),
						item("curseores:immortal_catalyst"),
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:azurite_helmet_base"),
						item("curseores:refined_cerborion_core"),
						item("curseores:refined_cerborion"),
						item("curseores:refined_cerborion_control_unit"),
						item("curseores:refined_cerborion"),
						Ingredient.EMPTY,
						item("curseores:refined_cerborion"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.REFINED_CERBORION_ARMOR_HELMET.get(), 1)
		));

		// 43. RefinedCerborionLeggingsCRProcedure -> REFINED_CERBORION_ARMOR_LEGGINGS (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:chaotic_catalyst"),
						item("curseores:immortal_catalyst"),
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:azurite_leggings_base"),
						item("curseores:refined_cerborion"),
						item("curseores:refined_cerborion_core"),
						item("curseores:refined_cerborion"),
						item("curseores:refined_cerborion_control_unit"),
						Ingredient.EMPTY,
						item("curseores:refined_cerborion_control_unit"),
						item("curseores:refined_cerborion"),
						Ingredient.EMPTY,
						item("curseores:refined_cerborion")
				),
				new ItemStack(CurseoresModItems.REFINED_CERBORION_ARMOR_LEGGINGS.get(), 1)
		));

		// 44. RefinedCerborionPickaxeCRProcedure -> REFINED_CERBORION_PICKAXE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:chaotic_catalyst"),
						item("curseores:immortal_catalyst"),
						item("curseores:lithoheart"),
						item("curseores:mystflare_dust"),
						item("curseores:refined_cerborion"),
						item("curseores:refined_cerborion"),
						Ingredient.EMPTY,
						item("curseores:refined_cerborion"),
						item("curseores:azurite_shaft"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:azurite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.REFINED_CERBORION_PICKAXE.get(), 1)
		));

		// 45. RefinedCerborionShovelCRProcedure -> REFINED_CERBORION_SHOVEL (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:chaotic_catalyst"),
						item("curseores:immortal_catalyst"),
						item("curseores:lithoheart"),
						item("curseores:mystflare_dust"),
						Ingredient.EMPTY,
						item("curseores:refined_cerborion"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:azurite_shaft"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:azurite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.REFINED_CERBORION_SHOVEL.get(), 1)
		));

		// 46. RefinedCerborionSwordCRProcedure -> REFINED_CERBORION_SWORD (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:chaotic_catalyst"),
						item("curseores:immortal_catalyst"),
						item("curseores:lithoheart"),
						item("curseores:mystflare_dust"),
						Ingredient.EMPTY,
						item("curseores:refined_cerborion"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:refined_cerborion"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:azurite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.REFINED_CERBORION_SWORD.get(), 1)
		));

		// 47. ScorchiceCRProcedure -> ellenőrizd a kimeneti itemet (SCORCHICE_INGOT nincs a CurseoresModItems-ban)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:sulfur_cube"),
						item("curseores:scorchite_shard"),
						item("curseores:sulfur_cube"),
						item("curseores:reinforcement"),
						item("curseores:scorchite_shard"),
						item("curseores:reinforcement"),
						item("curseores:sulfur_cube"),
						item("curseores:scorchite_shard"),
						item("curseores:sulfur_cube")
				),
				new ItemStack(CurseoresModItems.SCORCHITE_INGOT.get(), 1)
		));

		// 48. ScorchiteBCR2Procedure -> SCORCHITE_BLOCK (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scroll_of_the_veiled_vaults"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_ingot"),
						Ingredient.EMPTY,
						item("curseores:scorchite_ingot")
				),
				new ItemStack(CurseoresModBlocks.SCORCHITE_BLOCK.get(), 1)
		));

		// 49. ScorchiteBCRProcedure -> SCORCHITE_BOOTS_BASE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scroll_of_the_veiled_vaults"),
						Ingredient.EMPTY,
						item("curseores:scorchite_ingot"),
						Ingredient.EMPTY,
						item("curseores:scorchite_ingot"),
						item("curseores:scorchite_ingot"),
						Ingredient.EMPTY,
						item("curseores:scorchite_ingot"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.SCORCHITE_BOOTS_BASE.get(), 1)
		));

		// 50. ScorchiteCCRProcedure -> SCORCHITE_CHESTPLATE_BASE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scroll_of_the_veiled_vaults"),
						Ingredient.EMPTY,
						item("curseores:scorchite_ingot"),
						Ingredient.EMPTY,
						item("curseores:scorchite_ingot"),
						item("curseores:scorchite_ingot"),
						item("curseores:scorchite_ingot"),
						item("curseores:scorchite_ingot"),
						item("curseores:scorchite_ingot"),
						item("curseores:scorchite_ingot"),
						item("curseores:scorchite_ingot")
				),
				new ItemStack(CurseoresModItems.SCORCHITE_CHESTPLATE_BASE.get(), 1)
		));

		// 51. ScorchiteHCR2Procedure -> SCORCHITE_HELMET_BASE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scroll_of_the_veiled_vaults"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_ingot"),
						item("curseores:scorchite_ingot"),
						item("curseores:scorchite_ingot"),
						item("curseores:scorchite_ingot"),
						Ingredient.EMPTY,
						item("curseores:scorchite_ingot")
				),
				new ItemStack(CurseoresModItems.SCORCHITE_HELMET_BASE.get(), 1)
		));

		// 52. ScorchiteHCRProcedure -> SCORCHITE_HELMET_BASE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scroll_of_the_veiled_vaults"),
						Ingredient.EMPTY,
						item("curseores:scorchite_ingot"),
						item("curseores:scorchite_ingot"),
						item("curseores:scorchite_ingot"),
						item("curseores:scorchite_ingot"),
						Ingredient.EMPTY,
						item("curseores:scorchite_ingot"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.SCORCHITE_HELMET_BASE.get(), 1)
		));

		// 53. ScorchiteLCRProcedure -> SCORCHITE_LEGGINGS_BASE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scroll_of_the_veiled_vaults"),
						Ingredient.EMPTY,
						item("curseores:scorchite_ingot"),
						item("curseores:scorchite_ingot"),
						item("curseores:scorchite_ingot"),
						item("curseores:scorchite_ingot"),
						Ingredient.EMPTY,
						item("curseores:scorchite_ingot"),
						item("curseores:scorchite_ingot"),
						Ingredient.EMPTY,
						item("curseores:scorchite_ingot")
				),
				new ItemStack(CurseoresModItems.SCORCHITE_LEGGINGS_BASE.get(), 1)
		));

		// 54. ScorchiteShaftCRProcedure -> SCORCHITE_SHAFT (x3)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_ingot"),
						item("minecraft:stick"),
						item("curseores:scorchite_ingot"),
						item("curseores:scorchite_ingot"),
						item("minecraft:stick"),
						item("curseores:scorchite_ingot"),
						item("curseores:scorchite_ingot"),
						item("minecraft:stick"),
						item("curseores:scorchite_ingot")
				),
				new ItemStack(CurseoresModItems.SCORCHITE_SHAFT.get(), 3)
		));

		// 55. StableEcCRProcedure -> STABLE_ECLIPSIUM (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:reinforcement"),
						item("curseores:unstable_eclipsium"),
						item("curseores:reinforcement"),
						item("curseores:reinforcement"),
						item("curseores:unstable_eclipsium"),
						item("curseores:reinforcement"),
						item("curseores:reinforcement"),
						item("curseores:unstable_eclipsium"),
						item("curseores:reinforcement")
				),
				new ItemStack(CurseoresModItems.STABLE_ECLIPSIUM.get(), 1)
		));

		// 56. StellantisAxeCRProcedure -> STELLANTIS_AXE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:chaotic_catalyst"),
						item("curseores:immortal_catalyst"),
						item("curseores:lithoheart"),
						item("curseores:ancient_dust"),
						item("curseores:stellantis_alloy"),
						item("curseores:stellantis_alloy"),
						Ingredient.EMPTY,
						item("curseores:stellantis_alloy"),
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.STELLANTIS_AXE.get(), 1)
		));

		// 57. StellantisBootsCRProcedure -> STELLANTIS_BOOTS (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:chaotic_catalyst"),
						item("curseores:immortal_catalyst"),
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:scorchite_boots_base"),
						item("curseores:stellantis_alloy"),
						Ingredient.EMPTY,
						item("curseores:stellantis_alloy"),
						item("curseores:stellantis_alloy"),
						Ingredient.EMPTY,
						item("curseores:stellantis_alloy"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.STELLANTIS_BOOTS.get(), 1)
		));

		// 58. StellantisChestplateCRProcedure -> STELLANTIS_CHESTPLATE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:chaotic_catalyst"),
						item("curseores:immortal_catalyst"),
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:scorchite_chestplate_base"),
						item("curseores:stellantis_alloy"),
						Ingredient.EMPTY,
						item("curseores:stellantis_alloy"),
						item("curseores:stellantis_alloy"),
						item("curseores:stellantis_alloy"),
						item("curseores:stellantis_alloy"),
						item("curseores:stellantis_alloy"),
						item("curseores:stellantis_alloy"),
						item("curseores:stellantis_alloy")
				),
				new ItemStack(CurseoresModItems.STELLANTIS_CHESTPLATE.get(), 1)
		));

		// 59. StellantisCRProcedure -> STELLANTIS_ALLOY (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:refined_cerborion_core"),
						Ingredient.EMPTY,
						item("curseores:ancient_dust"),
						item("curseores:ancient_dust"),
						item("curseores:ancient_dust"),
						item("curseores:refined_cerborion"),
						item("curseores:nether_star_dust"),
						item("curseores:ancient_dust"),
						item("curseores:refined_cerborion"),
						item("curseores:refined_cerborion"),
						item("curseores:refined_cerborion")
				),
				new ItemStack(CurseoresModItems.STELLANTIS_ALLOY.get(), 1)
		));

		// 60. StellantisHelmetCRProcedure -> STELLANTIS_HELMET (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:chaotic_catalyst"),
						item("curseores:immortal_catalyst"),
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:scorchite_helmet_base"),
						item("curseores:stellantis_alloy"),
						item("curseores:stellantis_alloy"),
						item("curseores:stellantis_alloy"),
						item("curseores:stellantis_alloy"),
						Ingredient.EMPTY,
						item("curseores:stellantis_alloy"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.STELLANTIS_HELMET.get(), 1)
		));

		// 61. StellantisLeggingsCRProcedure -> STELLANTIS_LEGGINGS (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:chaotic_catalyst"),
						item("curseores:immortal_catalyst"),
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:scorchite_leggings_base"),
						item("curseores:stellantis_alloy"),
						item("curseores:stellantis_alloy"),
						item("curseores:stellantis_alloy"),
						item("curseores:stellantis_alloy"),
						Ingredient.EMPTY,
						item("curseores:stellantis_alloy"),
						item("curseores:stellantis_alloy"),
						Ingredient.EMPTY,
						item("curseores:stellantis_alloy")
				),
				new ItemStack(CurseoresModItems.STELLANTIS_LEGGINGS.get(), 1)
		));

		// 62. StellantisPickaxeCRProcedure -> STELLANTIS_PICKAXE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:chaotic_catalyst"),
						item("curseores:immortal_catalyst"),
						item("curseores:lithoheart"),
						item("curseores:ancient_dust"),
						item("curseores:stellantis_alloy"),
						item("curseores:stellantis_alloy"),
						item("curseores:stellantis_alloy"),
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.STELLANTIS_PICKAXE.get(), 1)
		));

		// 63. StellantisShovelCRProcedure -> STELLANTIS_SHOVEL (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:chaotic_catalyst"),
						item("curseores:immortal_catalyst"),
						item("curseores:lithoheart"),
						item("curseores:ancient_dust"),
						Ingredient.EMPTY,
						item("curseores:stellantis_alloy"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.STELLANTIS_SHOVEL.get(), 1)
		));

		// 64. StellantisSwordCRProcedure -> STELLANTIS_SWORD (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:chaotic_catalyst"),
						item("curseores:immortal_catalyst"),
						item("curseores:lithoheart"),
						item("curseores:ancient_dust"),
						Ingredient.EMPTY,
						item("curseores:stellantis_alloy"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:stellantis_alloy"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.STELLANTIS_SWORD.get(), 1)
		));

		// 65. SynthelionAxeCRProcedure -> SYNTHELION_AXE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:celestial_catalyst"),
						item("curseores:chaotic_catalyst"),
						item("curseores:lithoheart"),
						item("curseores:ancient_dust"),
						item("curseores:synthelion_ingot"),
						item("curseores:synthelion_ingot"),
						Ingredient.EMPTY,
						item("curseores:synthelion_ingot"),
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.SYNTHELION_AXE.get(), 1)
		));

		// 66. SynthelionBlockCRProcedure -> SYNTHELION_BLOCK (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:immortal_catalyst"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_block"),
						item("curseores:koroit_metal"),
						item("curseores:refined_cerborion_block"),
						item("curseores:koroit_metal"),
						item("curseores:refined_cerborion_block"),
						item("curseores:ancient_dust"),
						item("curseores:refined_cerborion_block"),
						item("curseores:koroit_metal"),
						item("curseores:refined_cerborion_block"),
						item("curseores:koroit_metal")
				),
				new ItemStack(CurseoresModBlocks.SYNTHELION_BLOCK.get(), 1)
		));

		// 67. SynthelionBootsCRProcedure -> SYNTHELION_BOOTS (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:celestial_catalyst"),
						item("curseores:chaotic_catalyst"),
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:scorchite_boots_base"),
						item("curseores:synthelion_core"),
						Ingredient.EMPTY,
						item("curseores:synthelion_control_unit"),
						item("curseores:synthelion_ingot"),
						Ingredient.EMPTY,
						item("curseores:synthelion_ingot"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.SYNTHELION_BOOTS.get(), 1)
		));

		// 68. SynthelionChestplateCRProcedure -> SYNTHELION_CHESTPLATE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:celestial_catalyst"),
						item("curseores:chaotic_catalyst"),
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:scorchite_chestplate_base"),
						item("curseores:synthelion_ingot"),
						Ingredient.EMPTY,
						item("curseores:synthelion_ingot"),
						item("curseores:synthelion_control_unit"),
						item("curseores:synthelion_core"),
						item("curseores:synthelion_control_unit"),
						item("curseores:synthelion_ingot"),
						item("curseores:synthelion_block"),
						item("curseores:synthelion_ingot")
				),
				new ItemStack(CurseoresModItems.SYNTHELION_CHESTPLATE.get(), 1)
		));

		// 69. SynthelionHelmetCRProcedure -> SYNTHELION_HELMET (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:celestial_catalyst"),
						item("curseores:chaotic_catalyst"),
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:scorchite_helmet_base"),
						item("curseores:synthelion_core"),
						item("curseores:synthelion_ingot"),
						item("curseores:synthelion_control_unit"),
						item("curseores:synthelion_ingot"),
						Ingredient.EMPTY,
						item("curseores:synthelion_ingot"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.SYNTHELION_HELMET.get(), 1)
		));

		// 70. SynthelionLeggingsCRProcedure -> SYNTHELION_LEGGINGS (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:celestial_catalyst"),
						item("curseores:chaotic_catalyst"),
						item("curseores:scroll_of_the_veiled_vaults"),
						item("curseores:scorchite_leggings_base"),
						item("curseores:synthelion_ingot"),
						item("curseores:synthelion_core"),
						item("curseores:synthelion_ingot"),
						item("curseores:synthelion_control_unit"),
						Ingredient.EMPTY,
						item("curseores:synthelion_control_unit"),
						item("curseores:synthelion_ingot"),
						Ingredient.EMPTY,
						item("curseores:synthelion_ingot")
				),
				new ItemStack(CurseoresModItems.SYNTHELION_LEGGINGS.get(), 1)
		));

		// 71. SynthelionPickaxeCRProcedure -> SYNTHELION_PICKAXE (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:celestial_catalyst"),
						item("curseores:chaotic_catalyst"),
						item("curseores:lithoheart"),
						item("curseores:ancient_dust"),
						item("curseores:synthelion_ingot"),
						item("curseores:synthelion_ingot"),
						item("curseores:synthelion_ingot"),
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.SYNTHELION_PICKAXE.get(), 1)
		));

		// 72. SynthelionShovelCRProcedure -> SYNTHELION_SHOVEL (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:celestial_catalyst"),
						item("curseores:chaotic_catalyst"),
						item("curseores:lithoheart"),
						item("curseores:ancient_dust"),
						Ingredient.EMPTY,
						item("curseores:synthelion_ingot"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.SYNTHELION_SHOVEL.get(), 1)
		));

		// 73. SynthelionSwordCRProcedure -> SYNTHELION_SWORD (x1)
		recipes.add(new CursedTableRecipe(
				List.of(
						item("curseores:celestial_catalyst"),
						item("curseores:chaotic_catalyst"),
						item("curseores:lithoheart"),
						item("curseores:ancient_dust"),
						Ingredient.EMPTY,
						item("curseores:synthelion_ingot"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:synthelion_ingot"),
						Ingredient.EMPTY,
						Ingredient.EMPTY,
						item("curseores:scorchite_shaft"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.SYNTHELION_SWORD.get(), 1)
		));

		return recipes;
	}

	private static Ingredient item(String id) {
		return Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.parse(id)));
	}

	private static Ingredient tag(String id) {
		return Ingredient.of(ItemTags.create(ResourceLocation.parse(id)));
	}
}
