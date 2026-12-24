package net.mcreator.curseores.crafting;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.common.SoundActions;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.capability.templates.FluidTank;
import net.minecraftforge.items.ItemHandlerHelper;

/**
 * Right-click handling between the held item and a block's tank.
 * Server side only. Works with every item exposing the FLUID_HANDLER_ITEM
 * capability (vanilla buckets, mod buckets, portable tanks...) and falls back
 * to plain BucketItem subclasses without the capability.
 */
public final class FluidTankInteraction {
    private FluidTankInteraction() {
    }

    /** @return true if fluid was moved (the caller should then NOT open the GUI). */
    public static boolean tryInteract(Level level, BlockPos pos, Player player, InteractionHand hand, FluidTank tank) {
        ItemStack held = player.getItemInHand(hand);
        if (held.isEmpty())
            return false;

        // Work on a single-item copy so stacked containers behave correctly.
        ItemStack single = ItemHandlerHelper.copyStackWithSize(held, 1);
        IFluidHandlerItem handler = single.getCapability(ForgeCapabilities.FLUID_HANDLER_ITEM).resolve().orElse(null);

        if (handler != null) {
            // 1) container -> tank
            int space = tank.getSpace();
            if (space > 0) {
                FluidStack offered = handler.drain(space, IFluidHandler.FluidAction.SIMULATE);
                if (!offered.isEmpty() && tank.fill(offered, IFluidHandler.FluidAction.SIMULATE) == offered.getAmount()) {
                    FluidStack drained = handler.drain(offered, IFluidHandler.FluidAction.EXECUTE);
                    if (!drained.isEmpty()) {
                        tank.fill(drained, IFluidHandler.FluidAction.EXECUTE);
                        giveBack(player, hand, held, handler.getContainer());
                        playSound(level, pos, drained, true);
                        return true;
                    }
                }
            }
            // 2) tank -> container
            FluidStack inTank = tank.getFluid();
            if (!inTank.isEmpty()) {
                int accepted = handler.fill(inTank.copy(), IFluidHandler.FluidAction.SIMULATE);
                if (accepted > 0) {
                    FluidStack taken = tank.drain(accepted, IFluidHandler.FluidAction.SIMULATE);
                    if (taken.getAmount() == accepted) {
                        handler.fill(taken, IFluidHandler.FluidAction.EXECUTE);
                        tank.drain(accepted, IFluidHandler.FluidAction.EXECUTE);
                        giveBack(player, hand, held, handler.getContainer());
                        playSound(level, pos, taken, false);
                        return true;
                    }
                }
            }
            return false;
        }

        // Fallback: a full bucket item that has no fluid capability attached.
        if (held.getItem() instanceof BucketItem bucket && bucket.getFluid() != Fluids.EMPTY) {
            FluidStack content = new FluidStack(bucket.getFluid(), FluidType.BUCKET_VOLUME);
            if (tank.fill(content, IFluidHandler.FluidAction.SIMULATE) == FluidType.BUCKET_VOLUME) {
                tank.fill(content, IFluidHandler.FluidAction.EXECUTE);
                giveBack(player, hand, held, new ItemStack(Items.BUCKET));
                playSound(level, pos, content, true);
                return true;
            }
        }
        return false;
    }

    private static void giveBack(Player player, InteractionHand hand, ItemStack held, ItemStack result) {
        if (player.getAbilities().instabuild)
            return;
        held.shrink(1);
        if (held.isEmpty())
            player.setItemInHand(hand, result);
        else if (!result.isEmpty() && !player.getInventory().add(result))
            player.drop(result, false);
    }

    /** @param intoTank true = container was emptied into the tank, false = tank was drained into a container */
    private static void playSound(Level level, BlockPos pos, FluidStack fluid, boolean intoTank) {
        SoundEvent sound = fluid.getFluid().getFluidType().getSound(fluid, intoTank ? SoundActions.BUCKET_EMPTY : SoundActions.BUCKET_FILL);
        if (sound == null) {
            boolean lava = fluid.getFluid().is(FluidTags.LAVA);
            if (intoTank)
                sound = lava ? SoundEvents.BUCKET_EMPTY_LAVA : SoundEvents.BUCKET_EMPTY;
            else
                sound = lava ? SoundEvents.BUCKET_FILL_LAVA : SoundEvents.BUCKET_FILL;
        }
        level.playSound(null, pos, sound, SoundSource.BLOCKS, 1.0f, 1.0f);
    }
}
