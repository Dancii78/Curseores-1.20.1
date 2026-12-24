package net.mcreator.curseores.block;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluids;

import net.minecraftforge.common.SoundActions;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fluids.FluidActionResult;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.capability.templates.FluidTank;
import net.minecraftforge.fml.common.Mod;

import net.mcreator.curseores.CurseoresMod;
import net.mcreator.curseores.block.entity.FluidMixerBlockEntity;

/**
 * Bucket handling of the Fluid Mixer.
 * Right click with a filled bucket (or any filled fluid container) empties it into the first tank (A),
 * shift + right click empties it into the second tank (B).
 * A normal right click with anything else still opens the GUI.
 *
 * This is done in an event, because a sneaking player never reaches Block#use with an item in hand
 * (and the bucket would place its fluid into the world instead).
 *
 * The mod's own MCreator buckets have no fluid handler capability, so plain BucketItems
 * (bucket.getFluid()) are handled manually, the same way as in the Cursed Table.
 */
@Mod.EventBusSubscriber(modid = CurseoresMod.MODID)
public class FluidMixerInteractionHandler {

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        if (!(level.getBlockState(pos).getBlock() instanceof FluidMixerBlock))
            return;

        ItemStack stack = event.getItemStack();
        if (stack.isEmpty())
            return;

        // 1) containers with a fluid handler capability
        boolean viaCapability = false;
        ItemStack probe = stack.copy();
        probe.setCount(1);
        IFluidHandlerItem itemHandler = FluidUtil.getFluidHandler(probe).resolve().orElse(null);
        if (itemHandler != null && !itemHandler.drain(Integer.MAX_VALUE, IFluidHandler.FluidAction.SIMULATE).isEmpty())
            viaCapability = true;

        // 2) plain buckets without capability (custom mod buckets)
        BucketItem plainBucket = null;
        if (!viaCapability && stack.getItem() instanceof BucketItem bucket && bucket.getFluid() != Fluids.EMPTY)
            plainBucket = bucket;

        if (!viaCapability && plainBucket == null)
            return; // empty container / other item: the GUI opens as usual

        // Don't open the GUI, don't place the fluid into the world.
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide));
        if (level.isClientSide)
            return;

        if (!(level.getBlockEntity(pos) instanceof FluidMixerBlockEntity mixer))
            return;

        Player player = event.getEntity();
        FluidTank tank = player.isShiftKeyDown() ? mixer.getTankB() : mixer.getTankA();

        ItemStack emptied;
        if (viaCapability) {
            FluidActionResult result = FluidUtil.tryEmptyContainer(stack, tank, Integer.MAX_VALUE, player, true);
            if (!result.isSuccess())
                return;
            emptied = result.getResult();
        } else {
            FluidStack fluid = new FluidStack(plainBucket.getFluid(), FluidType.BUCKET_VOLUME);
            // the whole bucket has to fit
            if (tank.fill(fluid, IFluidHandler.FluidAction.SIMULATE) < FluidType.BUCKET_VOLUME)
                return;
            tank.fill(fluid, IFluidHandler.FluidAction.EXECUTE);
            emptied = new ItemStack(Items.BUCKET);
            SoundEvent sound = fluid.getFluid().getFluidType().getSound(fluid, SoundActions.BUCKET_EMPTY);
            if (sound == null)
                sound = SoundEvents.BUCKET_EMPTY;
            level.playSound(null, pos, sound, SoundSource.BLOCKS, 1.0f, 1.0f);
        }

        if (!player.getAbilities().instabuild) {
            if (stack.getCount() == 1) {
                player.setItemInHand(event.getHand(), emptied);
            } else {
                stack.shrink(1);
                if (!player.getInventory().add(emptied))
                    player.drop(emptied, false);
            }
        }
    }
}
