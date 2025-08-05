package net.mcreator.curseores.world.inventory;

import net.minecraftforge.items.SlotItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;


import net.mcreator.curseores.block.entity.FluidMixerBlockEntity;
import net.mcreator.curseores.init.CurseoresModMenus;

import java.util.*;

public class FluidMixerGUIMenu extends AbstractContainerMenu implements CurseoresModMenus.MenuAccessor {
    public final Map<String, Object> menuState = new HashMap<>();
    public final Level world;
    public final Player entity;
    public int x, y, z;
    private ContainerLevelAccess access = ContainerLevelAccess.NULL;
    private IItemHandler internal;
    private final Map<Integer, Slot> customSlots = new HashMap<>();
    private boolean bound = false;
    private FluidMixerBlockEntity blockEntity;

    private final Map<Integer, Long> lastFilledTime = new HashMap<>();
    private static final long FILL_COOLDOWN = 10; // 0.5s
    private long lastCraftSoundTime = 0; // ✅ új: kraft hang késleltetés

    // ✅ Animált GUI szintekhez
    private float lastFluidA = 0;
    private float lastFluidB = 0;
    private float lastFluidC = 0;

    public FluidMixerGUIMenu(int id, Inventory inv, FriendlyByteBuf extraData) {
        super(CurseoresModMenus.FLUID_MIXER_GUI.get(), id);
        this.entity = inv.player;
        this.world = inv.player.level();
        this.internal = new ItemStackHandler(4);
        BlockPos pos = null;

        if (extraData != null) {
            pos = extraData.readBlockPos();
            this.x = pos.getX();
            this.y = pos.getY();
            this.z = pos.getZ();
            access = ContainerLevelAccess.create(world, pos);
        }

        if (pos != null) {
            BlockEntity be = this.world.getBlockEntity(pos);
            if (be instanceof FluidMixerBlockEntity mixer) {
                blockEntity = mixer;
                mixer.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(cap -> {
                    this.internal = cap;
                    this.bound = true;
                });
            }
        }

        this.customSlots.put(0, this.addSlot(new SlotItemHandler(internal, 0, 24, 16)));
        this.customSlots.put(1, this.addSlot(new SlotItemHandler(internal, 1, 24, 70)));
        this.customSlots.put(2, this.addSlot(new SlotItemHandler(internal, 2, 107, 34)));
        this.customSlots.put(3, this.addSlot(new SlotItemHandler(internal, 3, 154, 83)));

        for (int si = 0; si < 3; ++si)
            for (int sj = 0; sj < 9; ++sj)
                this.addSlot(new Slot(inv, sj + (si + 1) * 9, 8 + sj * 18, 49 + 84 + si * 18));
        for (int si = 0; si < 9; ++si)
            this.addSlot(new Slot(inv, si, 8 + si * 18, 49 + 142));
    }

    @Override
    public void broadcastChanges() {
        super.broadcastChanges();

        if (blockEntity == null) return;
        long currentTime = world.getGameTime();

        // SLOT 0 → Tank A
        if (!lastFilledTime.containsKey(0) || currentTime - lastFilledTime.get(0) > FILL_COOLDOWN) {
            handleBucketToTank(0, blockEntity.getTankA());
        }

        // SLOT 1 → Tank B
        if (!lastFilledTime.containsKey(1) || currentTime - lastFilledTime.get(1) > FILL_COOLDOWN) {
            handleBucketToTank(1, blockEntity.getTankB());
        }

        // SLOT 3 → Tank C (output)
        handleTankToBucket(3, blockEntity.getTankC());

        // ✅ HANG KRAFTOLÁS UTÁN (egyszer 5 mp-enként)
        float newC = blockEntity.getTankC().getFluidAmount();
        if (newC > lastFluidC && currentTime - lastCraftSoundTime > 100) {
            playFluidSound(blockEntity.getTankC().getFluid(), SoundType.FILL); // vagy .CRAFT ha különbözteted
            lastCraftSoundTime = currentTime;
        }

        lastFluidA = blockEntity.getTankA().getFluidAmount();
        lastFluidB = blockEntity.getTankB().getFluidAmount();
        lastFluidC = newC;
    }

    private void handleBucketToTank(int slotIndex, IFluidHandler tank) {
        ItemStack stack = internal.getStackInSlot(slotIndex);
        if (!stack.isEmpty() && stack.getItem() instanceof BucketItem bucketItem) {
            if (stack.getItem() == Items.BUCKET) return;

            var fluid = bucketItem.getFluid();
            if (fluid != null && tank.fill(new FluidStack(fluid, 1000), IFluidHandler.FluidAction.SIMULATE) == 1000) {
                tank.fill(new FluidStack(fluid, 1000), IFluidHandler.FluidAction.EXECUTE);
                ((IItemHandlerModifiable) internal).setStackInSlot(slotIndex, new ItemStack(Items.BUCKET));
                blockEntity.setChanged();
                playFluidSound(new FluidStack(fluid, 1000), SoundType.FILL);
            }
        }
    }

    private void handleTankToBucket(int slotIndex, IFluidHandler tank) {
        ItemStack stack = internal.getStackInSlot(slotIndex);
        if (!stack.isEmpty() && stack.getItem() == Items.BUCKET) {
            FluidStack available = tank.drain(1000, IFluidHandler.FluidAction.SIMULATE);
            if (!available.isEmpty() && available.getAmount() == 1000) {
                tank.drain(1000, IFluidHandler.FluidAction.EXECUTE);
                ItemStack filledBucket = new ItemStack(available.getFluid().getBucket());
                ((IItemHandlerModifiable) internal).setStackInSlot(slotIndex, filledBucket);
                lastFilledTime.put(slotIndex, world.getGameTime());
                blockEntity.setChanged();
                playFluidSound(available, SoundType.EMPTY);
            }
        }
    }

    private enum SoundType { FILL, EMPTY }

    private void playFluidSound(FluidStack fluid, SoundType type) {
    if (fluid == null || fluid.getFluid() == null || world.isClientSide()) return;

    ResourceLocation soundId = switch (type) {
        case FILL -> fluid.getFluid() == net.minecraft.world.level.material.Fluids.LAVA
            ? new ResourceLocation("item.bucket.fill_lava")
            : new ResourceLocation("item.bucket.fill");
        case EMPTY -> fluid.getFluid() == net.minecraft.world.level.material.Fluids.LAVA
            ? new ResourceLocation("item.bucket.empty_lava")
            : new ResourceLocation("item.bucket.empty");
    };

    SoundEvent sound = ForgeRegistries.SOUND_EVENTS.getValue(soundId);
    if (sound != null) {
        world.playSound(null, x, y, z, sound, SoundSource.BLOCKS, 1.0f, 1.0f);
    }
}

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    @Override
    public ItemStack quickMoveStack(Player playerIn, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack stackInSlot = slot.getItem();
            itemstack = stackInSlot.copy();

            if (index < 4) {
                if (!this.moveItemStackTo(stackInSlot, 4, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                if (!this.moveItemStackTo(stackInSlot, 0, 4, false)) {
                    return ItemStack.EMPTY;
                }
            }

            if (stackInSlot.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
            slot.onTake(playerIn, stackInSlot);
        }
        return itemstack;
    }

    @Override
    public Map<Integer, Slot> getSlots() {
        return Collections.unmodifiableMap(customSlots);
    }

    @Override
    public Map<String, Object> getMenuState() {
        return menuState;
    }

    public FluidMixerBlockEntity getBlockEntity() {
        return this.blockEntity;
    }

    public float getLastFluidA() { return lastFluidA; }
    public float getLastFluidB() { return lastFluidB; }
    public float getLastFluidC() { return lastFluidC; }
}
