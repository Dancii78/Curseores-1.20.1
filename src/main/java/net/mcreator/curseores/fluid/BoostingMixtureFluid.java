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

public abstract class BoostingMixtureFluid extends ForgeFlowingFluid {
	public static final ForgeFlowingFluid.Properties PROPERTIES = new ForgeFlowingFluid.Properties(() -> CurseoresModFluidTypes.BOOSTING_MIXTURE_TYPE.get(), () -> CurseoresModFluids.BOOSTING_MIXTURE.get(),
			() -> CurseoresModFluids.FLOWING_BOOSTING_MIXTURE.get()).explosionResistance(100f).levelDecreasePerBlock(3).slopeFindDistance(1).bucket(() -> CurseoresModItems.BOOSTING_MIXTURE_BUCKET.get())
			.block(() -> (LiquidBlock) CurseoresModBlocks.BOOSTING_MIXTURE.get());

	private BoostingMixtureFluid() {
		super(PROPERTIES);
	}

	public static class Source extends BoostingMixtureFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends BoostingMixtureFluid {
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