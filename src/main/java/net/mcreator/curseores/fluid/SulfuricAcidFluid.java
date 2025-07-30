package net.mcreator.curseores.fluid;

import net.minecraftforge.fluids.ForgeFlowingFluid;

import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.ParticleOptions;

import net.mcreator.curseores.init.CurseoresModItems;
import net.mcreator.curseores.init.CurseoresModFluids;
import net.mcreator.curseores.init.CurseoresModFluidTypes;
import net.mcreator.curseores.init.CurseoresModBlocks;

public abstract class SulfuricAcidFluid extends ForgeFlowingFluid {
	public static final ForgeFlowingFluid.Properties PROPERTIES = new ForgeFlowingFluid.Properties(() -> CurseoresModFluidTypes.SULFURIC_ACID_TYPE.get(), () -> CurseoresModFluids.SULFURIC_ACID.get(),
			() -> CurseoresModFluids.FLOWING_SULFURIC_ACID.get()).explosionResistance(100f).tickRate(3).slopeFindDistance(10).bucket(() -> CurseoresModItems.SULFURIC_ACID_BUCKET.get())
			.block(() -> (LiquidBlock) CurseoresModBlocks.SULFURIC_ACID.get());

	private SulfuricAcidFluid() {
		super(PROPERTIES);
	}

	@Override
	public ParticleOptions getDripParticle() {
		return ParticleTypes.EXPLOSION;
	}

	public static class Source extends SulfuricAcidFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends SulfuricAcidFluid {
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