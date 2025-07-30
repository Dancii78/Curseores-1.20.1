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

public abstract class PyrellaExtractFluid extends ForgeFlowingFluid {
	public static final ForgeFlowingFluid.Properties PROPERTIES = new ForgeFlowingFluid.Properties(() -> CurseoresModFluidTypes.PYRELLA_EXTRACT_TYPE.get(), () -> CurseoresModFluids.PYRELLA_EXTRACT.get(),
			() -> CurseoresModFluids.FLOWING_PYRELLA_EXTRACT.get()).explosionResistance(100f).levelDecreasePerBlock(3).slopeFindDistance(1).bucket(() -> CurseoresModItems.PYRELLA_EXTRACT_BUCKET.get())
			.block(() -> (LiquidBlock) CurseoresModBlocks.PYRELLA_EXTRACT.get());

	private PyrellaExtractFluid() {
		super(PROPERTIES);
	}

	public static class Source extends PyrellaExtractFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends PyrellaExtractFluid {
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