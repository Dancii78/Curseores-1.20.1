package net.mcreator.curseores.jei;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.fluids.FluidStack;

import java.util.List;

public class EngineeringWorktableRecipe {
	private final List<Ingredient> inputs;
	private final ItemStack output;
	private final FluidStack fluid;

	public EngineeringWorktableRecipe(List<Ingredient> inputs, ItemStack output) {
		this(inputs, output, FluidStack.EMPTY);
	}

	/** Recept, amihez a tankból is kell folyadék (a mennyiség mB-ben a FluidStack-ben van). */
	public EngineeringWorktableRecipe(List<Ingredient> inputs, ItemStack output, FluidStack fluid) {
		this.inputs = inputs;
		this.output = output;
		this.fluid = fluid == null ? FluidStack.EMPTY : fluid;
	}

	public List<Ingredient> getInputs() {
		return inputs;
	}

	public ItemStack getOutput() {
		return output;
	}

	public FluidStack getFluid() {
		return fluid;
	}

	public boolean hasFluid() {
		return !fluid.isEmpty();
	}
}
