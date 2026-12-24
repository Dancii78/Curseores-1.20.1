package net.mcreator.curseores.crafting;

import javax.annotation.Nullable;

/**
 * Which crafting block a recipe belongs to.
 * "extraSlots" = how many of the non-grid input slots the block has
 * (Cursed Table: 4 corner slots, Engineering Worktable: 3 right-side slots).
 */
public enum FluidStation {
    ANY("any", 4),
    CURSED_TABLE("cursed_table", 4),
    ENGINEERING_WORKTABLE("engineering_worktable", 3);

    private final String id;
    private final int extraSlots;

    FluidStation(String id, int extraSlots) {
        this.id = id;
        this.extraSlots = extraSlots;
    }

    public String getId() {
        return id;
    }

    public int getExtraSlots() {
        return extraSlots;
    }

    /** True if a recipe made for "this" may be crafted in the "actual" block. */
    public boolean accepts(FluidStation actual) {
        return this == ANY || this == actual;
    }

    @Nullable
    public static FluidStation byId(String id) {
        for (FluidStation s : values())
            if (s.id.equals(id))
                return s;
        return null;
    }
}
