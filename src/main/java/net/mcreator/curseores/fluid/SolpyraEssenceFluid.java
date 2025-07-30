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

public abstract class SolpyraEssenceFluid extends ForgeFlowingFluid {
	public static final ForgeFlowingFluid.Properties PROPERTIES = new ForgeFlowingFluid.Properties(() -> CurseoresModFluidTypes.SOLPYRA_ESSENCE_TYPE.get(), () -> CurseoresModFluids.SOLPYRA_ESSENCE.get(),
			() -> CurseoresModFluids.FLOWING_SOLPYRA_ESSENCE.get()).explosionResistance(100f).bucket(() -> CurseoresModItems.SOLPYRA_ESSENCE_BUCKET.get()).block(() -> (LiquidBlock) CurseoresModBlocks.SOLPYRA_ESSENCE.get());

	private SolpyraEssenceFluid() {
		super(PROPERTIES);
	}

	public static class Source extends SolpyraEssenceFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends SolpyraEssenceFluid {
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