package net.mcreator.curseores.world.inventory;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.templates.FluidTank;

import net.mcreator.curseores.crafting.FluidCraftingInput;
import net.mcreator.curseores.crafting.FluidCraftingRecipe;
import net.mcreator.curseores.crafting.FluidCraftingRegistry;
import net.mcreator.curseores.crafting.FluidStation;
import net.mcreator.curseores.crafting.FluidTankHolder;
import net.mcreator.curseores.init.CurseoresModMenus;

import javax.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Shared logic of the Cursed Table and Engineering Worktable menus.
 *
 * - Input slots are bound directly to the block entity's container (items persist).
 * - The result is computed on the SERVER from the JSON recipes (type curseores:fluid_crafting)
 *   every time an input slot or the tank content changes.
 * - When several recipes match, a recipe that uses a fluid wins over one that does not,
 *   so adding the fluid always gives the fluid recipe's result.
 * - Taking the result consumes one item from every grid slot, lowers the durability by 1 of the
 *   side (extra) slot items that have durability, and drains the exact fluid amount from the recipe.
 * - The tank content is synced to the client with data slots, so the GUI is always correct.
 *
 * Slot index == container index for inputs. The output slot comes right after the last input.
 */
public abstract class FluidCraftingMenu extends AbstractContainerMenu implements CurseoresModMenus.MenuAccessor {
    public static final int DEFAULT_TANK_CAPACITY = 6000;

    public final Map<String, Object> menuState = new HashMap<>();
    public final Level world;
    public final Player entity;
    public int x, y, z;

    protected final Container inputs;
    protected final FluidTank tank;
    @Nullable
    protected final BlockEntity boundBlockEntity;

    private final ContainerLevelAccess access;
    @Nullable
    private final Block boundBlock;
    private final FluidStation station;
    private final int inputCount;
    private final int gridStart;
    private final int extraStart;
    private final int extraCount;

    private final Map<Integer, Slot> customSlots = new HashMap<>();
    private final SimpleContainer resultContainer = new SimpleContainer(1);
    private final ItemStack[] lastInputs;
    private FluidStack lastFluid = FluidStack.EMPTY;
    private boolean dirty = true;
    private int outputIndex = -1;
    @Nullable
    private FluidCraftingRecipe activeRecipe;

    // client-side copies of the synced tank state
    private int clientAmountLo = 0;
    private int clientAmountHi = 0;
    private int clientFluidId = -1;

    protected FluidCraftingMenu(MenuType<?> type, int id, Inventory inv, @Nullable FriendlyByteBuf extraData, FluidStation station, int inputCount, int gridStart,
            int extraStart, int extraCount) {
        super(type, id);
        this.entity = inv.player;
        this.world = inv.player.level();
        this.station = station;
        this.inputCount = inputCount;
        this.gridStart = gridStart;
        this.extraStart = extraStart;
        this.extraCount = extraCount;

        BlockEntity be = null;
        ContainerLevelAccess acc = ContainerLevelAccess.NULL;
        Block block = null;
        if (extraData != null) {
            BlockPos pos = extraData.readBlockPos();
            this.x = pos.getX();
            this.y = pos.getY();
            this.z = pos.getZ();
            be = this.world.getBlockEntity(pos);
            acc = ContainerLevelAccess.create(this.world, pos);
            block = this.world.getBlockState(pos).getBlock();
        }
        this.access = acc;
        this.boundBlock = block;

        if (be instanceof Container container && be instanceof FluidTankHolder holder && container.getContainerSize() >= inputCount) {
            this.inputs = container;
            this.tank = holder.getFluidTank();
            this.boundBlockEntity = be;
        } else {
            // Fallback so the GUI never crashes (e.g. block entity not loaded yet)
            this.inputs = new SimpleContainer(inputCount);
            this.tank = new FluidTank(DEFAULT_TANK_CAPACITY);
            this.boundBlockEntity = null;
        }

        this.lastInputs = new ItemStack[inputCount];
        for (int i = 0; i < inputCount; i++)
            this.lastInputs[i] = ItemStack.EMPTY;

        // --- tank sync (server -> client). Values travel as 16 bit, so the amount is split in two.
        this.addDataSlot(new DataSlot() {
            @Override
            public int get() {
                return tank.getFluidAmount() & 0xFFFF;
            }

            @Override
            public void set(int value) {
                clientAmountLo = value & 0xFFFF;
            }
        });
        this.addDataSlot(new DataSlot() {
            @Override
            public int get() {
                return (tank.getFluidAmount() >>> 16) & 0xFFFF;
            }

            @Override
            public void set(int value) {
                clientAmountHi = value & 0xFFFF;
            }
        });
        this.addDataSlot(new DataSlot() {
            @Override
            public int get() {
                FluidStack f = tank.getFluid();
                return f.isEmpty() ? -1 : BuiltInRegistries.FLUID.getId(f.getFluid());
            }

            @Override
            public void set(int value) {
                clientFluidId = value;
            }
        });
    }

    // ------------------------------------------------------------------ slot building helpers

    /** Input slots must be added in index order (0, 1, 2 ...). */
    protected Slot addInputSlot(int index, int sx, int sy) {
        if (this.slots.size() != index)
            throw new IllegalStateException("Input slots must be added in index order, expected " + this.slots.size() + " but got " + index);
        Slot slot = this.addSlot(new Slot(this.inputs, index, sx, sy));
        this.customSlots.put(index, slot);
        return slot;
    }

    protected Slot addOutputSlot(int sx, int sy) {
        this.outputIndex = this.slots.size();
        Slot slot = this.addSlot(new ResultSlot(sx, sy));
        this.customSlots.put(this.outputIndex, slot);
        return slot;
    }

    protected void addPlayerInventory(Inventory inv, int left, int top, int hotbarTop) {
        for (int row = 0; row < 3; ++row)
            for (int col = 0; col < 9; ++col)
                this.addSlot(new Slot(inv, col + (row + 1) * 9, left + col * 18, top + row * 18));
        for (int col = 0; col < 9; ++col)
            this.addSlot(new Slot(inv, col, left + col * 18, hotbarTop));
    }

    /** Call as the last line of the subclass constructor. */
    protected void finishInit() {
        if (this.outputIndex != this.inputCount)
            throw new IllegalStateException("Output slot index must follow the last input slot");
        refreshResult();
    }

    // ------------------------------------------------------------------ client display helpers

    public FluidStack getDisplayFluid() {
        if (!this.world.isClientSide)
            return this.tank.getFluid();
        if (this.clientFluidId < 0)
            return FluidStack.EMPTY;
        Fluid fluid = BuiltInRegistries.FLUID.byId(this.clientFluidId);
        int amount = (this.clientAmountHi << 16) | this.clientAmountLo;
        if (fluid == null || fluid == Fluids.EMPTY || amount <= 0)
            return FluidStack.EMPTY;
        return new FluidStack(fluid, amount);
    }

    public int getTankCapacity() {
        return this.tank.getCapacity();
    }

    // ------------------------------------------------------------------ recipe matching (server only)

    private FluidCraftingInput buildInput() {
        FluidCraftingInput input = new FluidCraftingInput(this.station, this.tank.getFluid().copy());
        for (int i = 0; i < FluidCraftingInput.GRID_SIZE; i++)
            input.setItem(i, this.inputs.getItem(this.gridStart + i).copy());
        for (int i = 0; i < this.extraCount; i++)
            input.setItem(FluidCraftingInput.GRID_SIZE + i, this.inputs.getItem(this.extraStart + i).copy());
        return input;
    }

    /**
     * Picks the best matching recipe. getRecipeFor() returns an arbitrary match, which is why a
     * no-fluid recipe could win over the fluid recipe. Here recipes that use a fluid always win,
     * then the one with more ingredients, then the id (so the choice is stable).
     */
    @Nullable
    private FluidCraftingRecipe findRecipe(FluidCraftingInput input) {
        FluidCraftingRecipe best = null;
        int bestScore = -1;
        for (FluidCraftingRecipe recipe : this.world.getRecipeManager().getAllRecipesFor(FluidCraftingRegistry.RECIPE_TYPE)) {
            if (!recipe.matches(input, this.world))
                continue;
            int score = (recipe.getFluid() != null ? 10000 : 0) + recipe.getIngredients().size();
            if (score > bestScore || (score == bestScore && recipe.getId().compareTo(best.getId()) < 0)) {
                best = recipe;
                bestScore = score;
            }
        }
        return best;
    }

    /** Re-checks the recipes when an input item or the fluid changed since the last call. */
    protected void refreshResult() {
        if (this.world.isClientSide)
            return;
        boolean changed = this.dirty;
        for (int i = 0; i < this.inputCount; i++) {
            ItemStack current = this.inputs.getItem(i);
            if (!ItemStack.matches(current, this.lastInputs[i])) {
                this.lastInputs[i] = current.copy();
                changed = true;
            }
        }
        FluidStack fluid = this.tank.getFluid();
        if (!fluid.isFluidStackIdentical(this.lastFluid)) {
            this.lastFluid = fluid.copy();
            changed = true;
        }
        if (!changed)
            return;
        this.dirty = false;

        FluidCraftingInput input = buildInput();
        this.activeRecipe = findRecipe(input);
        ItemStack result = this.activeRecipe == null ? ItemStack.EMPTY : this.activeRecipe.assemble(input, this.world.registryAccess());
        this.resultContainer.setItem(0, result);
    }

    private boolean isRecipeStillValid() {
        if (this.world.isClientSide)
            return true;
        FluidCraftingRecipe current = findRecipe(buildInput());
        if (current == null || current != this.activeRecipe) {
            this.dirty = true;
            refreshResult();
            return false;
        }
        return true;
    }

    // ------------------------------------------------------------------ crafting (server only)

    private void craft(Player player, ItemStack crafted) {
        if (this.world.isClientSide || this.activeRecipe == null)
            return;
        FluidCraftingRecipe recipe = this.activeRecipe;

        crafted.onCraftedBy(this.world, player, crafted.getCount());
        ForgeEventFactory.firePlayerCraftingEvent(player, crafted, this.inputs);

        // placement must be computed BEFORE the fluid is drained (the fluid check depends on it)
        int[] placement = recipe.placement(buildInput());
        if (placement == null)
            return;

        if (recipe.getFluid() != null)
            this.tank.drain(recipe.getFluid().amount(), IFluidHandler.FluidAction.EXECUTE);

        for (int i = 0; i < FluidCraftingInput.GRID_SIZE; i++) {
            int local = placement[i];
            applyRule(this.gridStart + i, local >= 0 ? recipe.gridRule(local) : FluidCraftingRecipe.SlotRule.CONSUME, player);
        }
        for (int i = 0; i < this.extraCount; i++)
            applyRule(this.extraStart + i, recipe.extraRule(i), player);

        this.dirty = true;
        refreshResult();
    }

    /** Grid slots: one item is used up. */
    private void consumeOne(int index, Player player) {
        ItemStack stack = this.inputs.getItem(index);
        if (stack.isEmpty())
            return;
        ItemStack remainder = stack.hasCraftingRemainingItem() ? stack.getCraftingRemainingItem() : ItemStack.EMPTY;
        this.inputs.removeItem(index, 1);
        if (!remainder.isEmpty()) {
            if (this.inputs.getItem(index).isEmpty())
                this.inputs.setItem(index, remainder);
            else if (!player.getInventory().add(remainder))
                player.drop(remainder, false);
        }
    }

    /**
     * Applies the JSON rule of one ingredient slot after crafting:
     * - damage > 0 : the item loses that much durability and stays (if it has durability,
     *                otherwise it is used up like a normal ingredient)
     * - consume false: the item stays untouched
     * - default    : one item is used up
     */
    private void applyRule(int index, FluidCraftingRecipe.SlotRule rule, Player player) {
        ItemStack stack = this.inputs.getItem(index);
        if (stack.isEmpty())
            return;
        if (rule.isDurability()) {
            if (stack.isDamageableItem()) {
                stack.hurtAndBreak(rule.damage(), player, p -> {
                });
                this.inputs.setChanged();
                return;
            }
        } else if (!rule.consume()) {
            return;
        }
        consumeOne(index, player);
    }

    // ------------------------------------------------------------------ AbstractContainerMenu

    @Override
    public void clicked(int slotId, int button, ClickType clickType, Player player) {
        super.clicked(slotId, button, clickType, player);
        refreshResult();
    }

    @Override
    public void broadcastChanges() {
        refreshResult();
        super.broadcastChanges();
    }

    @Override
    public boolean canTakeItemForPickAll(ItemStack stack, Slot slot) {
        return slot.container != this.resultContainer && super.canTakeItemForPickAll(stack, slot);
    }

    @Override
    public boolean stillValid(Player player) {
        if (this.boundBlockEntity == null || this.boundBlock == null)
            return true;
        return AbstractContainerMenu.stillValid(this.access, player, this.boundBlock);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (slot == null || !slot.hasItem())
            return ItemStack.EMPTY;

        ItemStack stack = slot.getItem();
        ItemStack original = stack.copy();
        int invStart = this.outputIndex + 1;
        int invEnd = this.slots.size();

        if (index == this.outputIndex) {
            // shift-click on the result: craft once (the click handler repeats while the result stays the same)
            if (!slot.mayPickup(player) || !hasRoomFor(stack, invStart, invEnd))
                return ItemStack.EMPTY;
            if (!this.moveItemStackTo(stack, invStart, invEnd, true))
                return ItemStack.EMPTY;
            slot.set(ItemStack.EMPTY);
            slot.onTake(player, original);
            return original;
        }

        if (index < this.outputIndex) {
            if (!this.moveItemStackTo(stack, invStart, invEnd, true))
                return ItemStack.EMPTY;
        } else {
            boolean moved = this.moveItemStackTo(stack, this.gridStart, this.gridStart + FluidCraftingInput.GRID_SIZE, false);
            if (!stack.isEmpty() && this.extraCount > 0)
                moved |= this.moveItemStackTo(stack, this.extraStart, this.extraStart + this.extraCount, false);
            if (!moved)
                return ItemStack.EMPTY;
        }

        if (stack.isEmpty())
            slot.set(ItemStack.EMPTY);
        else
            slot.setChanged();
        if (stack.getCount() == original.getCount())
            return ItemStack.EMPTY;
        slot.onTake(player, stack);
        return original;
    }

    private boolean hasRoomFor(ItemStack stack, int start, int end) {
        int remaining = stack.getCount();
        for (int i = start; i < end && remaining > 0; i++) {
            Slot s = this.slots.get(i);
            ItemStack current = s.getItem();
            int max = Math.min(s.getMaxStackSize(stack), stack.getMaxStackSize());
            if (current.isEmpty())
                remaining -= max;
            else if (ItemStack.isSameItemSameTags(current, stack))
                remaining -= Math.max(0, max - current.getCount());
        }
        return remaining <= 0;
    }

    @Override
    public Map<Integer, Slot> getSlots() {
        return Collections.unmodifiableMap(this.customSlots);
    }

    @Override
    public Map<String, Object> getMenuState() {
        return this.menuState;
    }

    // ------------------------------------------------------------------ output slot

    private class ResultSlot extends Slot {
        ResultSlot(int sx, int sy) {
            super(FluidCraftingMenu.this.resultContainer, 0, sx, sy);
        }

        @Override
        public boolean mayPlace(ItemStack stack) {
            return false;
        }

        @Override
        public boolean mayPickup(Player player) {
            return this.hasItem() && isRecipeStillValid();
        }

        /** Like the vanilla result slot: always hands out the whole stack. */
        @Override
        public ItemStack remove(int amount) {
            return FluidCraftingMenu.this.resultContainer.removeItemNoUpdate(0);
        }

        @Override
        public void onTake(Player player, ItemStack stack) {
            craft(player, stack);
            this.setChanged();
        }
    }
}
