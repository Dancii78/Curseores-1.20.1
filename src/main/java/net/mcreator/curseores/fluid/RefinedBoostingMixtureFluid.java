package net.mcreator.curseores.fluid;

import net.minecraftforge.fluids.ForgeFlowingFluid;

import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.LiquidBlock;

import net.mcreator.curseores.init.CurseoresModItems;
import net.mcreator.curseores.init.CurseoresModFluids;
import net.mcreator.curseores.init.CurseoresModFluidTypes;
import net.mcreator.curseores.init.CurseoresModBlocks;

public abstract class RefinedBoostingMixtureFluid extends ForgeFlowingFluid {
	public static final ForgeFlowingFluid.Properties PROPERTIES = new ForgeFlowingFluid.Properties(() -> CurseoresModFluidTypes.REFINED_BOOSTING_MIXTURE_TYPE.get(), () -> CurseoresModFluids.REFINED_BOOSTING_MIXTURE.get(),
			() -> CurseoresModFluids.FLOWING_REFINED_BOOSTING_MIXTURE.get()).explosionResistance(100f).levelDecreasePerBlock(3).slopeFindDistance(1).bucket(() -> CurseoresModItems.REFINED_BOOSTING_MIXTURE_BUCKET.get())
			.block(() -> (LiquidBlock) CurseoresModBlocks.REFINED_BOOSTING_MIXTURE.get());

	private RefinedBoostingMixtureFluid() {
		super(PROPERTIES);
	}

	public static class Source extends RefinedBoostingMixtureFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends RefinedBoostingMixtureFluid {
		protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
			super.createFluidStateDefinition(builder);
			builder.add(LEVEL);
		}

		public int getAmount(FluidState state) {
			return state.getValue(LEVEL);
		}

		public boolean isSource(FluidState state) {
			return false;
		}
	}
}