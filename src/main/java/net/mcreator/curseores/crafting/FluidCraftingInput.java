package net.mcreator.curseores.crafting;

import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

/**
 * Snapshot of everything a recipe can look at:
 * items 0..8 = 3x3 grid, items 9..12 = extra slots, plus the tank content.
 */
public class FluidCraftingInput extends SimpleContainer {
    public static final int GRID_SIZE = 9;
    public static final int MAX_EXTRAS = 4;

    private final FluidStation station;
    private final FluidStack fluid;

    public FluidCraftingInput(FluidStation station, FluidStack fluid) {
        super(GRID_SIZE + MAX_EXTRAS);
        this.station = station;
        this.fluid = fluid;
    }

    public FluidStation getStation() {
        return station;
    }

    public FluidStack getFluid() {
        return fluid;
    }

    public ItemStack getGridItem(int index) {
        return getItem(index);
    }

    public ItemStack getExtraItem(int index) {
        return getItem(GRID_SIZE + index);
    }
}
