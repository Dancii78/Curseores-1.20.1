package net.mcreator.curseores.block;

import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.registries.RegistryObject;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.Containers;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.common.capabilities.ForgeCapabilities;


import java.util.List;

import net.mcreator.curseores.block.entity.CursedTableBlockEntity;
import net.mcreator.curseores.init.CurseoresModItems;
import net.mcreator.curseores.world.inventory.CursedTableGuiMenu;

import io.netty.buffer.Unpooled;

public class CursedTableBlock extends Block implements EntityBlock {
    public CursedTableBlock() {
        super(BlockBehaviour.Properties.of().sound(SoundType.STONE).strength(1.5f, 6f).lightLevel(s -> 15).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
    }

    @Override
    public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
        return true;
    }

    @Override
    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 0;
    }

    @Override
    public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return Shapes.or(
            box(0, 0, 0, 16, 3, 16),
            box(1, 3, 1, 15, 4, 15),
            box(3, 4, 3, 13, 12, 13),
            box(0, 12, 0, 16, 16, 16),
            box(12, 15, 0, 16, 16, 4),
            box(0, 15, 0, 4, 16, 4)
        );
    }
@Override
public InteractionResult use(BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
    if (!world.isClientSide()) {
        BlockEntity blockEntity = world.getBlockEntity(pos);
        if (blockEntity instanceof CursedTableBlockEntity be) {
            ItemStack itemstack = player.getItemInHand(hand);
            // 1️⃣ Kézben lévő tárgy kezelése fluid handlerként
            LazyOptional<IFluidHandlerItem> fluidCap = itemstack.getCapability(ForgeCapabilities.FLUID_HANDLER_ITEM);

            if (fluidCap.isPresent()) {
                IFluidHandlerItem handler = fluidCap.orElse(null);
                FluidStack simulateDrain = handler.drain(1000, IFluidHandler.FluidAction.SIMULATE);
                if (!simulateDrain.isEmpty()) {
                    int filled = be.getFluidTank().fill(simulateDrain, IFluidHandler.FluidAction.EXECUTE);
                    if (filled > 0) {
                        handler.drain(filled, IFluidHandler.FluidAction.EXECUTE);
                        player.setItemInHand(hand, handler.getContainer());
                        world.playSound(null, pos,
                            simulateDrain.getFluid().getFluidType().getDescriptionId().toLowerCase().contains("lava") ? SoundEvents.BUCKET_EMPTY_LAVA : SoundEvents.BUCKET_EMPTY,
                            SoundSource.BLOCKS, 1.0f, 1.0f);
                        return InteractionResult.SUCCESS;
                    }
                } else {
                    FluidStack toDrain = be.getFluidTank().drain(1000, IFluidHandler.FluidAction.SIMULATE);
                    int accepted = handler.fill(toDrain, IFluidHandler.FluidAction.EXECUTE);
                    if (accepted > 0) {
                        be.getFluidTank().drain(accepted, IFluidHandler.FluidAction.EXECUTE);
                        player.setItemInHand(hand, handler.getContainer());
                        world.playSound(null, pos,
                            toDrain.getFluid().getFluidType().getDescriptionId().toLowerCase().contains("lava") ? SoundEvents.BUCKET_FILL_LAVA : SoundEvents.BUCKET_FILL,
                            SoundSource.BLOCKS, 1.0f, 1.0f);
                        return InteractionResult.SUCCESS;
                    }
                }
            }

            // 2️⃣ Manuális támogatás egyedi bucketekhez
            List<RegistryObject<Item>> customBuckets = List.of(
                CurseoresModItems.BOOSTING_MIXTURE_BUCKET,
                CurseoresModItems.MYSTICAL_WATER_BUCKET,
                CurseoresModItems.CAUSTISOLV_BUCKET,
                CurseoresModItems.KOROIDEUM_BUCKET,
                CurseoresModItems.PYRELLA_EXTRACT_BUCKET,
                CurseoresModItems.REFINED_BOOSTING_MIXTURE_BUCKET,
                CurseoresModItems.SOLARIS_EXTRACT_BUCKET,
                CurseoresModItems.SOLPYRA_ESSENCE_BUCKET,
                CurseoresModItems.SULFURIC_ACID_BUCKET,
                CurseoresModItems.VINTERSHADE_EXTRACT_BUCKET
            );

            for (RegistryObject<Item> bucketReg : customBuckets) {
                Item bucketItem = bucketReg.get();
                if (itemstack.getItem() == bucketItem && bucketItem instanceof BucketItem bucket) {
                    FluidStack fill = new FluidStack(bucket.getFluid(), 1000);
                    if (be.getFluidTank().fill(fill, IFluidHandler.FluidAction.EXECUTE) > 0) {
                        player.setItemInHand(hand, new ItemStack(Items.BUCKET));
                        world.playSound(null, pos,
                            fill.getFluid().getFluidType().getDescriptionId().toLowerCase().contains("lava") ? SoundEvents.BUCKET_EMPTY_LAVA : SoundEvents.BUCKET_EMPTY,
                            SoundSource.BLOCKS, 1.0f, 1.0f);
                        return InteractionResult.SUCCESS;
                    }
                }
            }

            // 3️⃣ GUI megnyitása
            if (player instanceof ServerPlayer serverPlayer) {
                NetworkHooks.openScreen(serverPlayer, new MenuProvider() {
                    @Override
                    public Component getDisplayName() {
                        return Component.literal("Cursed Table");
                    }

                    @Override
                    public AbstractContainerMenu createMenu(int id, Inventory inv, Player p) {
                        return new CursedTableGuiMenu(id, inv, new FriendlyByteBuf(Unpooled.buffer()).writeBlockPos(pos));
                    }
                }, pos);
            }
        }
    }

    return InteractionResult.SUCCESS;
}



    @Override
    public MenuProvider getMenuProvider(BlockState state, Level worldIn, BlockPos pos) {
        BlockEntity tileEntity = worldIn.getBlockEntity(pos);
        return tileEntity instanceof MenuProvider menuProvider ? menuProvider : null;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CursedTableBlockEntity(pos, state);
    }

    @Override
    public boolean triggerEvent(BlockState state, Level world, BlockPos pos, int eventID, int eventParam) {
        super.triggerEvent(state, world, pos, eventID, eventParam);
        BlockEntity blockEntity = world.getBlockEntity(pos);
        return blockEntity != null && blockEntity.triggerEvent(eventID, eventParam);
    }

    @Override
    public void onRemove(BlockState state, Level world, BlockPos pos, BlockState newState, boolean isMoving) {
        if (state.getBlock() != newState.getBlock()) {
            BlockEntity blockEntity = world.getBlockEntity(pos);
            if (blockEntity instanceof CursedTableBlockEntity be) {
                Containers.dropContents(world, pos, be);
                world.updateNeighbourForOutputSignal(pos, this);
            }
            super.onRemove(state, world, pos, newState, isMoving);
        }
    }
}
