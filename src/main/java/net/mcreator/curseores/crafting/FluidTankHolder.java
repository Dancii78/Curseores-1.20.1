package net.mcreator.curseores.crafting;

import net.minecraftforge.fluids.capability.templates.FluidTank;

/** Implemented by the block entities that own a fluid tank used for crafting. */
public interface FluidTankHolder {
    FluidTank getFluidTank();
}
