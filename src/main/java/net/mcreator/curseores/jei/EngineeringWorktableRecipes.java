package net.mcreator.curseores.jei;

import net.mcreator.curseores.init.CurseoresModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;

public class EngineeringWorktableRecipes {
	public static List<EngineeringWorktableRecipe> getAllRecipes() {
		List<EngineeringWorktableRecipe> recipes = new ArrayList<>();

		// 1. BehavioralSystemComponentCRProcedure -> BEHAVIORAL_SYSTEM_COMPONENT (x1)
		recipes.add(new EngineeringWorktableRecipe(
				List.of(
						Ingredient.EMPTY,
						item("curseores:ancient_dust"),
						Ingredient.EMPTY,
						item("curseores:nether_star_dust"),
						tag("curseores:vanilla_boss_drops"),
						item("curseores:nether_star_dust"),
						item("curseores:scorchite_ingot"),
						item("curseores:reinforcement"),
						item("curseores:scorchite_ingot"),
						Ingredient.EMPTY,
						item("minecraft:shears"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.BEHAVIORAL_SYSTEM_COMPONENT.get(), 1)
		));

		// 2. CerborionCoreCRProcedure -> CERBORION_CORE (x1)
		recipes.add(new EngineeringWorktableRecipe(
				List.of(
						item("minecraft:diamond"),
						item("curseores:cerborion_ingot"),
						item("minecraft:diamond"),
						item("curseores:cerborion_ingot"),
						item("minecraft:nether_star"),
						item("curseores:cerborion_ingot"),
						item("minecraft:diamond"),
						item("curseores:cerborion_ingot"),
						item("minecraft:diamond"),
						tag("minecraft:axes"),
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.CERBORION_CORE.get(), 1)
		));

		// 3. BasicCircuitStubCRProcedure -> BASIC_CIRCUIT_SLUB (x1)
		recipes.add(new EngineeringWorktableRecipe(
				List.of(
						item("minecraft:redstone_block"),
						item("curseores:circuit_stub"),
						item("minecraft:redstone_block"),
						item("curseores:circuit_stub"),
						item("minecraft:gold_ingot"),
						item("curseores:circuit_stub"),
						item("minecraft:redstone_block"),
						item("curseores:circuit_stub"),
						item("minecraft:redstone_block"),
						tag("minecraft:axes"),
						item("minecraft:shears"),
						item("minecraft:brush")
				),
				new ItemStack(CurseoresModItems.BASIC_CIRCUIT_SLUB.get(), 1)
		));

		// 4. AdvancedCircuitStubCRProcedure -> ENCRYPTED_CIRCUIT_SLUB (x1)
		recipes.add(new EngineeringWorktableRecipe(
				List.of(
						item("curseores:cerborion_ingot"),
						item("curseores:basic_circuit_slub"),
						item("curseores:cerborion_ingot"),
						item("curseores:basic_circuit_slub"),
						item("minecraft:gold_block"),
						item("curseores:basic_circuit_slub"),
						item("curseores:cerborion_ingot"),
						item("curseores:basic_circuit_slub"),
						item("curseores:cerborion_ingot"),
						tag("minecraft:axes"),
						item("minecraft:shears"),
						item("minecraft:brush")
				),
				new ItemStack(CurseoresModItems.ENCRYPTED_CIRCUIT_SLUB.get(), 1)
		));

		// 5. QuantumCircuitStubCRProcedure -> QUANTUM_CIRCUIT_SLUB (x1)
		recipes.add(new EngineeringWorktableRecipe(
				List.of(
						item("curseores:refined_cerborion"),
						item("curseores:encrypted_circuit_slub"),
						item("curseores:refined_cerborion"),
						item("curseores:encrypted_circuit_slub"),
						item("curseores:nether_star_dust"),
						item("curseores:encrypted_circuit_slub"),
						item("curseores:refined_cerborion"),
						item("curseores:encrypted_circuit_slub"),
						item("curseores:refined_cerborion"),
						tag("minecraft:axes"),
						item("minecraft:shears"),
						item("minecraft:brush")
				),
				new ItemStack(CurseoresModItems.QUANTUM_CIRCUIT_SLUB.get(), 1)
		));

		// 6. CerborionControlUnitCRProcedure -> CERBORION_CONTROL_UNIT (x1)
		recipes.add(new EngineeringWorktableRecipe(
				List.of(
						item("minecraft:redstone_block"),
						item("curseores:cerborion_ingot"),
						item("minecraft:redstone_block"),
						item("curseores:basic_circuit_slub"),
						item("curseores:behavioral_system_component"),
						item("curseores:basic_circuit_slub"),
						item("minecraft:copper_block"),
						item("curseores:cerborion_block"),
						item("minecraft:copper_block"),
						Ingredient.EMPTY,
						item("minecraft:shears"),
						item("minecraft:brush")
				),
				new ItemStack(CurseoresModItems.CERBORION_CONTROL_UNIT.get(), 1)
		));

		// 7. RefinedCerborionControlUnitCRProcedure -> REFINED_CERBORION_CONTROL_UNIT (x1)
		recipes.add(new EngineeringWorktableRecipe(
				List.of(
						item("minecraft:gold_block"),
						item("curseores:refined_cerborion"),
						item("minecraft:gold_block"),
						item("curseores:encrypted_circuit_slub"),
						item("curseores:behavioral_system_component"),
						item("curseores:encrypted_circuit_slub"),
						item("minecraft:redstone_block"),
						item("curseores:refined_cerborion_block"),
						item("minecraft:redstone_block"),
						Ingredient.EMPTY,
						item("minecraft:shears"),
						item("minecraft:brush")
				),
				new ItemStack(CurseoresModItems.REFINED_CERBORION_CONTROL_UNIT.get(), 1)
		));

		// 8. SynthelionControlUnitCRProcedure -> SYNTHELION_CONTROL_UNIT (x1)
		recipes.add(new EngineeringWorktableRecipe(
				List.of(
						item("minecraft:gold_block"),
						item("curseores:synthelion_ingot"),
						item("minecraft:gold_block"),
						item("curseores:quantum_circuit_slub"),
						item("curseores:behavioral_system_component"),
						item("curseores:quantum_circuit_slub"),
						item("minecraft:redstone_block"),
						item("curseores:synthelion_block"),
						item("minecraft:redstone_block"),
						Ingredient.EMPTY,
						item("minecraft:shears"),
						item("minecraft:brush")
				),
				new ItemStack(CurseoresModItems.SYNTHELION_CONTROL_UNIT.get(), 1)
		));

		// 9. RefinedCerborionCoreCRProcedure -> REFINED_CERBORION_CORE (x1)
		recipes.add(new EngineeringWorktableRecipe(
				List.of(
						item("curseores:refined_cerborion"),
						item("curseores:cerborion_core"),
						item("curseores:refined_cerborion"),
						item("curseores:cerborion_core"),
						item("curseores:ancient_dust"),
						item("curseores:cerborion_core"),
						item("curseores:refined_cerborion"),
						item("curseores:cerborion_core"),
						item("curseores:refined_cerborion"),
						tag("minecraft:axes"),
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.REFINED_CERBORION_CORE.get(), 1)
		));

		// 10. SynthelionCoreCRProcedure -> SYNTHELION_CORE (x1)
		recipes.add(new EngineeringWorktableRecipe(
				List.of(
						item("curseores:synthelion_ingot"),
						item("curseores:refined_cerborion_core"),
						item("curseores:synthelion_ingot"),
						item("curseores:refined_cerborion_core"),
						item("curseores:ancient_block"),
						item("curseores:refined_cerborion_core"),
						item("curseores:synthelion_ingot"),
						item("curseores:refined_cerborion_core"),
						item("curseores:synthelion_ingot"),
						tag("minecraft:axes"),
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.SYNTHELION_CORE.get(), 1)
		));

		// 11. AdvancedCircuitStubBMCRProcedure -> ENCRYPTED_CIRCUIT_SLUB (x3)
		recipes.add(new EngineeringWorktableRecipe(
				List.of(
						item("curseores:cerborion_ingot"),
						item("curseores:basic_circuit_slub"),
						item("curseores:cerborion_ingot"),
						item("curseores:basic_circuit_slub"),
						item("minecraft:gold_block"),
						item("curseores:basic_circuit_slub"),
						item("curseores:cerborion_ingot"),
						item("curseores:basic_circuit_slub"),
						item("curseores:cerborion_ingot"),
						tag("minecraft:axes"),
						item("minecraft:shears"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.ENCRYPTED_CIRCUIT_SLUB.get(), 3),
				fluid("curseores:boosting_mixture", 1000)
		));

		// 12. BasicCircuitStubBMCRProcedure -> BASIC_CIRCUIT_SLUB (x4)
		recipes.add(new EngineeringWorktableRecipe(
				List.of(
						item("minecraft:redstone_block"),
						item("curseores:circuit_stub"),
						item("minecraft:redstone_block"),
						item("curseores:circuit_stub"),
						item("minecraft:gold_ingot"),
						item("curseores:circuit_stub"),
						item("minecraft:redstone_block"),
						item("curseores:circuit_stub"),
						item("minecraft:redstone_block"),
						tag("minecraft:axes"),
						item("minecraft:shears"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.BASIC_CIRCUIT_SLUB.get(), 4),
				fluid("curseores:boosting_mixture", 1000)
		));

		// 13. BehavioralSystemComponentBMCRProcedure -> BEHAVIORAL_SYSTEM_COMPONENT (x2)
		recipes.add(new EngineeringWorktableRecipe(
				List.of(
						Ingredient.EMPTY,
						item("curseores:ancient_dust"),
						Ingredient.EMPTY,
						item("curseores:nether_star_dust"),
						tag("curseores:vanilla_boss_drops"),
						item("curseores:nether_star_dust"),
						item("curseores:scorchite_ingot"),
						item("curseores:reinforcement"),
						item("curseores:scorchite_ingot"),
						Ingredient.EMPTY,
						item("minecraft:shears"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.BEHAVIORAL_SYSTEM_COMPONENT.get(), 2),
				fluid("curseores:boosting_mixture", 1000)
		));

		// 14. QuantumCircuitStubBMCRProcedure -> QUANTUM_CIRCUIT_SLUB (x2)
		recipes.add(new EngineeringWorktableRecipe(
				List.of(
						item("curseores:refined_cerborion"),
						item("curseores:encrypted_circuit_slub"),
						item("curseores:refined_cerborion"),
						item("curseores:encrypted_circuit_slub"),
						item("curseores:nether_star_dust"),
						item("curseores:encrypted_circuit_slub"),
						item("curseores:refined_cerborion"),
						item("curseores:encrypted_circuit_slub"),
						item("curseores:refined_cerborion"),
						tag("minecraft:axes"),
						item("minecraft:shears"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.QUANTUM_CIRCUIT_SLUB.get(), 2),
				fluid("curseores:boosting_mixture", 1000)
		));

		// 15. CerborionCoreBMCRProcedure -> CERBORION_CORE (x4)
		recipes.add(new EngineeringWorktableRecipe(
				List.of(
						item("minecraft:diamond"),
						item("curseores:cerborion_ingot"),
						item("minecraft:diamond"),
						item("curseores:cerborion_ingot"),
						item("minecraft:nether_star"),
						item("curseores:cerborion_ingot"),
						item("minecraft:diamond"),
						item("curseores:cerborion_ingot"),
						item("minecraft:diamond"),
						tag("minecraft:axes"),
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.CERBORION_CORE.get(), 4),
				fluid("curseores:boosting_mixture", 1000)
		));

		// 16. RefinedCerborionCoreBMCRProcedure -> REFINED_CERBORION_CORE (x3)
		recipes.add(new EngineeringWorktableRecipe(
				List.of(
						item("curseores:refined_cerborion"),
						item("curseores:cerborion_core"),
						item("curseores:refined_cerborion"),
						item("curseores:cerborion_core"),
						item("curseores:ancient_dust"),
						item("curseores:cerborion_core"),
						item("curseores:refined_cerborion"),
						item("curseores:cerborion_core"),
						item("curseores:refined_cerborion"),
						tag("minecraft:axes"),
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.REFINED_CERBORION_CORE.get(), 3),
				fluid("curseores:boosting_mixture", 1000)
		));

		// 17. SynthelionCoreBMCRProcedure -> SYNTHELION_CORE (x2)
		recipes.add(new EngineeringWorktableRecipe(
				List.of(
						item("curseores:synthelion_ingot"),
						item("curseores:refined_cerborion_core"),
						item("curseores:synthelion_ingot"),
						item("curseores:refined_cerborion_core"),
						item("curseores:ancient_block"),
						item("curseores:refined_cerborion_core"),
						item("curseores:synthelion_ingot"),
						item("curseores:refined_cerborion_core"),
						item("curseores:synthelion_ingot"),
						tag("minecraft:axes"),
						Ingredient.EMPTY,
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.SYNTHELION_CORE.get(), 2),
				fluid("curseores:boosting_mixture", 1000)
		));

		// 18. RefinedCerborionControlUnitBMCRProcedure -> REFINED_CERBORION_CONTROL_UNIT (x2)
		recipes.add(new EngineeringWorktableRecipe(
				List.of(
						item("minecraft:gold_block"),
						item("curseores:refined_cerborion"),
						item("minecraft:gold_block"),
						item("curseores:encrypted_circuit_slub"),
						item("curseores:behavioral_system_component"),
						item("curseores:encrypted_circuit_slub"),
						item("minecraft:redstone_block"),
						item("curseores:refined_cerborion_block"),
						item("minecraft:redstone_block"),
						Ingredient.EMPTY,
						item("minecraft:shears"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.REFINED_CERBORION_CONTROL_UNIT.get(), 2),
				fluid("curseores:boosting_mixture", 1000)
		));

		// 19. SynthelionControlUnitBMCRProcedure -> SYNTHELION_CONTROL_UNIT (x2)
		recipes.add(new EngineeringWorktableRecipe(
				List.of(
						item("minecraft:gold_block"),
						item("curseores:synthelion_ingot"),
						item("minecraft:gold_block"),
						item("curseores:quantum_circuit_slub"),
						item("curseores:behavioral_system_component"),
						item("curseores:quantum_circuit_slub"),
						item("minecraft:redstone_block"),
						item("curseores:synthelion_block"),
						item("minecraft:redstone_block"),
						Ingredient.EMPTY,
						item("minecraft:shears"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.SYNTHELION_CONTROL_UNIT.get(), 2),
				fluid("curseores:boosting_mixture", 1000)
		));

		// 20. CerborionControlUnitBMCRProcedure -> CERBORION_CONTROL_UNIT (x3)
		recipes.add(new EngineeringWorktableRecipe(
				List.of(
						item("minecraft:redstone_block"),
						item("curseores:cerborion_ingot"),
						item("minecraft:redstone_block"),
						item("curseores:basic_circuit_slub"),
						item("curseores:behavioral_system_component"),
						item("curseores:basic_circuit_slub"),
						item("minecraft:copper_block"),
						item("curseores:cerborion_block"),
						item("minecraft:copper_block"),
						Ingredient.EMPTY,
						item("minecraft:shears"),
						Ingredient.EMPTY
				),
				new ItemStack(CurseoresModItems.CERBORION_CONTROL_UNIT.get(), 3),
				fluid("curseores:boosting_mixture", 1000)
		));

		return recipes;
	}

	private static FluidStack fluid(String id, int amountMb) {
		Fluid fluid = ForgeRegistries.FLUIDS.getValue(ResourceLocation.parse(id));
		return fluid == null ? FluidStack.EMPTY : new FluidStack(fluid, amountMb);
	}

	private static Ingredient item(String id) {
		return Ingredient.of(BuiltInRegistries.ITEM.get(ResourceLocation.parse(id)));
	}

	private static Ingredient tag(String id) {
		return Ingredient.of(ItemTags.create(ResourceLocation.parse(id)));
	}
}
