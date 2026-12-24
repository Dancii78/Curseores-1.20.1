package net.mcreator.curseores.block.entity;

import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.fluids.capability.templates.FluidTank;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidStack;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.ContainerHelper;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.network.chat.Component;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.NonNullList;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.SimpleContainer;

import net.mcreator.curseores.block.FluidMixerBlock;
import net.mcreator.curseores.world.inventory.FluidMixerGUIMenu;
import net.mcreator.curseores.init.CurseoresModBlockEntities;
import net.mcreator.curseores.init.CurseoresModRecipes;
import net.mcreator.curseores.recipe.FluidMixerRecipe;

import javax.annotation.Nullable;
import java.util.stream.IntStream;
import java.util.Optional;

import io.netty.buffer.Unpooled;

public class FluidMixerBlockEntity extends RandomizableContainerBlockEntity implements WorldlyContainer {

    private NonNullList<ItemStack> stacks = NonNullList.withSize(5, ItemStack.EMPTY);
    private final LazyOptional<? extends IItemHandler>[] handlers = SidedInvWrapper.create(this, Direction.values());

    // --- Három külön fluid tank ---
    public final FluidTank tankA = new FluidTank(6000) {
        @Override
        protected void onContentsChanged() {
            setChanged();
            if (level != null)
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 2);
        }
    };

    public final FluidTank tankB = new FluidTank(6000) {
        @Override
        protected void onContentsChanged() {
            setChanged();
            if (level != null)
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 2);
        }
    };

    public final FluidTank tankC = new FluidTank(8000) {
        @Override
        protected void onContentsChanged() {
            setChanged();
            if (level != null)
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 2);
        }
    };

    public FluidMixerBlockEntity(BlockPos position, BlockState state) {
        super(CurseoresModBlockEntities.FLUID_MIXER.get(), position, state);
    }

    // --- Getterek ---
    public FluidTank getTankA() { return tankA; }
    public FluidTank getTankB() { return tankB; }
    public FluidTank getTankC() { return tankC; }

    @Override
    public void load(CompoundTag compound) {
        super.load(compound);
        if (!this.tryLoadLootTable(compound))
            this.stacks = NonNullList.withSize(this.getContainerSize(), ItemStack.EMPTY);
        ContainerHelper.loadAllItems(compound, this.stacks);

        if (compound.contains("tankA")) tankA.readFromNBT(compound.getCompound("tankA"));
        if (compound.contains("tankB")) tankB.readFromNBT(compound.getCompound("tankB"));
        if (compound.contains("tankC")) tankC.readFromNBT(compound.getCompound("tankC"));
    }

    @Override
    public void saveAdditional(CompoundTag compound) {
        super.saveAdditional(compound);
        if (!this.trySaveLootTable(compound)) {
            ContainerHelper.saveAllItems(compound, this.stacks);
        }
        compound.put("tankA", tankA.writeToNBT(new CompoundTag()));
        compound.put("tankB", tankB.writeToNBT(new CompoundTag()));
        compound.put("tankC", tankC.writeToNBT(new CompoundTag()));
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag() {
        return this.saveWithFullMetadata();
    }

    @Override
    public int getContainerSize() {
        return stacks.size();
    }

    @Override
    public boolean isEmpty() {
        for (ItemStack itemstack : this.stacks)
            if (!itemstack.isEmpty())
                return false;
        return true;
    }

    @Override
    public Component getDefaultName() {
        return Component.literal("fluid_mixer");
    }

    @Override
    public int getMaxStackSize() {
        return 64;
    }

    @Override
    public AbstractContainerMenu createMenu(int id, Inventory inventory) {
        return new FluidMixerGUIMenu(id, inventory, new FriendlyByteBuf(Unpooled.buffer()).writeBlockPos(this.worldPosition));
    }

    @Override
    public Component getDisplayName() {
        return Component.literal("Fluid Mixer");
    }

    @Override
    protected NonNullList<ItemStack> getItems() {
        return this.stacks;
    }

    @Override
    protected void setItems(NonNullList<ItemStack> stacks) {
        this.stacks = stacks;
    }

    @Override
    public boolean canPlaceItem(int index, ItemStack stack) {
        return true;
    }

    @Override
    public int[] getSlotsForFace(Direction side) {
        return IntStream.range(0, this.getContainerSize()).toArray();
    }

    @Override
    public boolean canPlaceItemThroughFace(int index, ItemStack itemstack, @Nullable Direction direction) {
        return this.canPlaceItem(index, itemstack);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, FluidMixerBlockEntity blockEntity) {
    if (level.isClientSide) return;

    FluidStack fluidA = blockEntity.getTankA().getFluid();
    FluidStack fluidB = blockEntity.getTankB().getFluid();

    if (fluidA.isEmpty() && fluidB.isEmpty()) return;

    Optional<FluidMixerRecipe> recipeOpt = level.getRecipeManager()
            .getAllRecipesFor(CurseoresModRecipes.FLUID_MIXER_TYPE.get())
            .stream()
            .filter(recipe -> {
                FluidStack recipeA = recipe.getFluidInputA();
                FluidStack recipeB = recipe.getFluidInputB();
                boolean strict = recipe.isStrictOrder();

                boolean fluidMatch;
                if (strict) {
                    fluidMatch = fluidA.isFluidEqual(recipeA) && fluidB.isFluidEqual(recipeB)
                            && fluidA.getAmount() >= recipeA.getAmount()
                            && fluidB.getAmount() >= recipeB.getAmount();
                } else {
                    boolean matchNormal = fluidA.isFluidEqual(recipeA) && fluidB.isFluidEqual(recipeB)
                            && fluidA.getAmount() >= recipeA.getAmount()
                            && fluidB.getAmount() >= recipeB.getAmount();
                    boolean matchSwapped = fluidA.isFluidEqual(recipeB) && fluidB.isFluidEqual(recipeA)
                            && fluidA.getAmount() >= recipeB.getAmount()
                            && fluidB.getAmount() >= recipeA.getAmount();
                    fluidMatch = matchNormal || matchSwapped;
                }

                if (!fluidMatch)
                    return false;

                // Item slot check
                SimpleContainer inv = new SimpleContainer(blockEntity.getContainerSize());
                for (int i = 0; i < blockEntity.getContainerSize(); i++) {
                    inv.setItem(i, blockEntity.getItem(i));
                }

                return recipe.matches(inv, level);
            })
            .findFirst();

    if (recipeOpt.isPresent()) {
        FluidMixerRecipe recipe = recipeOpt.get();

        FluidStack output = recipe.getFluidOutput();
        if (blockEntity.getTankC().fill(output, IFluidHandler.FluidAction.SIMULATE) == output.getAmount()) {

            FluidStack recipeA = recipe.getFluidInputA();
            FluidStack recipeB = recipe.getFluidInputB();

            if (recipe.isStrictOrder()) {
                blockEntity.getTankA().drain(recipeA, IFluidHandler.FluidAction.EXECUTE);
                blockEntity.getTankB().drain(recipeB, IFluidHandler.FluidAction.EXECUTE);
            } else {
                if (fluidA.isFluidEqual(recipeA)) {
                    blockEntity.getTankA().drain(recipeA, IFluidHandler.FluidAction.EXECUTE);
                    blockEntity.getTankB().drain(recipeB, IFluidHandler.FluidAction.EXECUTE);
                } else {
                    blockEntity.getTankA().drain(recipeB, IFluidHandler.FluidAction.EXECUTE);
                    blockEntity.getTankB().drain(recipeA, IFluidHandler.FluidAction.EXECUTE);
                }
            }

            blockEntity.getTankC().fill(output, IFluidHandler.FluidAction.EXECUTE);

            // 🔻 Item elfogyasztása (pl. 3. slot: index 2)
            ItemStack inputStack = blockEntity.getItem(2);
            inputStack.shrink(1);
            blockEntity.setItem(2, inputStack);
        }
    }
}



    // --- Capability kezelés ---
    // Null side (GUI / generic access): all tanks.  Pipes of other mods:
    //   left side  (seen from the front, where the middle tank is) -> tank A, input only
    //   right side                                                 -> tank B, input only
    //   bottom                                                     -> tank C (output), drain only
    private final LazyOptional<IFluidHandler> allHandler = LazyOptional.of(() -> new AllTanksHandler());
    private final LazyOptional<IFluidHandler> leftInputHandler = LazyOptional.of(() -> new InputOnlyHandler(tankA));
    private final LazyOptional<IFluidHandler> rightInputHandler = LazyOptional.of(() -> new InputOnlyHandler(tankB));
    private final LazyOptional<IFluidHandler> outputHandler = LazyOptional.of(() -> new OutputOnlyHandler(tankC));

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> capability, @Nullable Direction facing) {
        if (!this.remove && capability == ForgeCapabilities.FLUID_HANDLER) {
            if (facing == null)
                return allHandler.cast();
            if (facing == Direction.DOWN)
                return outputHandler.cast();
            BlockState state = this.getBlockState();
            if (state.hasProperty(FluidMixerBlock.FACING)) {
                Direction front = state.getValue(FluidMixerBlock.FACING);
                if (facing == front.getClockWise())
                    return leftInputHandler.cast();
                if (facing == front.getCounterClockWise())
                    return rightInputHandler.cast();
            }
            return LazyOptional.empty();
        }
        if (!this.remove && facing != null && capability == ForgeCapabilities.ITEM_HANDLER)
            return handlers[facing.ordinal()].cast();
        return super.getCapability(capability, facing);
    }

    /** All three tanks, used when no side is given. */
    private class AllTanksHandler implements IFluidHandler {
        @Override
        public int getTanks() {
            return 3;
        }

        @Override
        public FluidStack getFluidInTank(int tank) {
            return switch (tank) {
                case 0 -> tankA.getFluid();
                case 1 -> tankB.getFluid();
                case 2 -> tankC.getFluid();
                default -> FluidStack.EMPTY;
            };
        }

        @Override
        public int getTankCapacity(int tank) {
            return switch (tank) {
                case 0 -> tankA.getCapacity();
                case 1 -> tankB.getCapacity();
                case 2 -> tankC.getCapacity();
                default -> 0;
            };
        }

        @Override
        public boolean isFluidValid(int tank, FluidStack stack) {
            return true;
        }

        @Override
        public int fill(FluidStack resource, FluidAction action) {
            if (resource.isEmpty()) return 0;
            if (tankA.isEmpty() || tankA.getFluid().isFluidEqual(resource)) return tankA.fill(resource, action);
            if (tankB.isEmpty() || tankB.getFluid().isFluidEqual(resource)) return tankB.fill(resource, action);
            // The output tank can only be filled by a recipe.
            return 0;
        }

        @Override
        public FluidStack drain(FluidStack resource, FluidAction action) {
            if (tankA.getFluid().isFluidEqual(resource)) return tankA.drain(resource, action);
            if (tankB.getFluid().isFluidEqual(resource)) return tankB.drain(resource, action);
            if (tankC.getFluid().isFluidEqual(resource)) return tankC.drain(resource, action);
            return FluidStack.EMPTY;
        }

        @Override
        public FluidStack drain(int maxDrain, FluidAction action) {
            if (!tankA.isEmpty()) return tankA.drain(maxDrain, action);
            if (!tankB.isEmpty()) return tankB.drain(maxDrain, action);
            if (!tankC.isEmpty()) return tankC.drain(maxDrain, action);
            return FluidStack.EMPTY;
        }
    }

    /** One input tank that pipes can fill but not drain. */
    private static class InputOnlyHandler implements IFluidHandler {
        private final FluidTank tank;

        InputOnlyHandler(FluidTank tank) {
            this.tank = tank;
        }

        @Override
        public int getTanks() {
            return 1;
        }

        @Override
        public FluidStack getFluidInTank(int index) {
            return tank.getFluid();
        }

        @Override
        public int getTankCapacity(int index) {
            return tank.getCapacity();
        }

        @Override
        public boolean isFluidValid(int index, FluidStack stack) {
            return tank.isFluidValid(stack);
        }

        @Override
        public int fill(FluidStack resource, FluidAction action) {
            return tank.fill(resource, action);
        }

        @Override
        public FluidStack drain(FluidStack resource, FluidAction action) {
            return FluidStack.EMPTY;
        }

        @Override
        public FluidStack drain(int maxDrain, FluidAction action) {
            return FluidStack.EMPTY;
        }
    }

    /** The output tank: can only be emptied (from the bottom), never filled from outside. */
    private static class OutputOnlyHandler implements IFluidHandler {
        private final FluidTank tank;

        OutputOnlyHandler(FluidTank tank) {
            this.tank = tank;
        }

        @Override
        public int getTanks() {
            return 1;
        }

        @Override
        public FluidStack getFluidInTank(int index) {
            return tank.getFluid();
        }

        @Override
        public int getTankCapacity(int index) {
            return tank.getCapacity();
        }

        @Override
        public boolean isFluidValid(int index, FluidStack stack) {
            return false;
        }

        @Override
        public int fill(FluidStack resource, FluidAction action) {
            return 0;
        }

        @Override
        public FluidStack drain(FluidStack resource, FluidAction action) {
            return tank.drain(resource, action);
        }

        @Override
        public FluidStack drain(int maxDrain, FluidAction action) {
            return tank.drain(maxDrain, action);
        }
    }

    @Override
    public void setRemoved() {
        super.setRemoved();
        for (LazyOptional<? extends IItemHandler> handler : handlers)
            handler.invalidate();
        allHandler.invalidate();
        leftInputHandler.invalidate();
        rightInputHandler.invalidate();
        outputHandler.invalidate();
    }

@Override
public boolean canTakeItemThroughFace(int index, ItemStack stack, Direction direction) {
    return true; // vagy testreszabható logika
}
    
}
