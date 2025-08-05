package net.mcreator.curseores.world.inventory;

import net.minecraftforge.items.SlotItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.fluids.FluidStack;

import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.world.SimpleContainer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraftforge.fluids.capability.IFluidHandler;

import net.mcreator.curseores.init.CurseoresModMenus;
import net.mcreator.curseores.init.CurseoresModRecipes;
import net.mcreator.curseores.recipe.EngineeringRecipe;
import net.mcreator.curseores.block.entity.EngineeringWorktableBlockEntity;

import java.util.function.Supplier;
import java.util.Map;
import java.util.HashMap;
import java.util.Collections;
public class EngineerWorktableGUIMenu extends AbstractContainerMenu implements CurseoresModMenus.MenuAccessor {
	public final Map<String, Object> menuState = new HashMap<>();
	public final Level world;
	public final Player entity;
	public int x, y, z;
	public final EngineeringWorktableBlockEntity blockEntity;
	private ContainerLevelAccess access = ContainerLevelAccess.NULL;
	private IItemHandler internal;
	private final Map<Integer, Slot> customSlots = new HashMap<>();
	private boolean bound = false;
	private Supplier<Boolean> boundItemMatcher = null;
	private Entity boundEntity = null;
	private BlockEntity boundBlockEntity = null;

	private ItemStack previewOutput = ItemStack.EMPTY;
	private final DataSlot previewOutputId = DataSlot.standalone();

	public EngineerWorktableGUIMenu(int id, Inventory inv, FriendlyByteBuf extraData) {
		super(CurseoresModMenus.ENGINEER_WORKTABLE_GUI.get(), id);
		this.entity = inv.player;
		this.world = inv.player.level();
		this.internal = new ItemStackHandler(13);
		this.addDataSlot(previewOutputId);

		BlockPos pos = null;
		EngineeringWorktableBlockEntity tmpEntity = null;

		if (extraData != null) {
			pos = extraData.readBlockPos();
			this.x = pos.getX();
			this.y = pos.getY();
			this.z = pos.getZ();
			access = ContainerLevelAccess.create(world, pos);

			if (extraData.readableBytes() == 1) {
				byte hand = extraData.readByte();
				ItemStack itemstack = hand == 0 ? this.entity.getMainHandItem() : this.entity.getOffhandItem();
				this.boundItemMatcher = () -> itemstack == (hand == 0 ? this.entity.getMainHandItem() : this.entity.getOffhandItem());
				itemstack.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
					this.internal = capability;
					this.bound = true;
				});
			} else if (extraData.readableBytes() > 1) {
				extraData.readByte();
				boundEntity = world.getEntity(extraData.readVarInt());
				if (boundEntity != null)
					boundEntity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
						this.internal = capability;
						this.bound = true;
					});
			} else {
				boundBlockEntity = this.world.getBlockEntity(pos);
				if (boundBlockEntity != null)
					boundBlockEntity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
						this.internal = capability;
						this.bound = true;
					});
				if (boundBlockEntity instanceof EngineeringWorktableBlockEntity be)
					tmpEntity = be;
			}
		}this.blockEntity = tmpEntity;

		// Slotok koordinátái: bal felső (34, 18), jobb alsó (87, 71)
int startX = 35;
int startY = 19;
int slotSize = 18;

for (int row = 0; row < 3; row++) {
    for (int col = 0; col < 3; col++) {
        int slotId = row * 3 + col;
        int x = startX + col * slotSize;
        int y = startY + row * slotSize;
        this.customSlots.put(slotId, this.addSlot(new SlotItemHandler(internal, slotId, x, y) {
            @Override
            public void setChanged() {
                super.setChanged();
                updateResult();
            }
        }));
    }
}


// 9, 10, 11 slot egyenként
this.customSlots.put(9, this.addSlot(new SlotItemHandler(internal, 9, 152, 19) {
	@Override
	public void setChanged() {
		super.setChanged();
		updateResult();
	}
}));
this.customSlots.put(10, this.addSlot(new SlotItemHandler(internal, 10, 152, 37) {
	@Override
	public void setChanged() {
		super.setChanged();
		updateResult();
	}
}));
this.customSlots.put(11, this.addSlot(new SlotItemHandler(internal, 11, 152, 55) {
	@Override
	public void setChanged() {
		super.setChanged();
		updateResult();
	}
}));

		SimpleContainer dummyOutputContainer = new SimpleContainer(1);
		this.customSlots.put(12, this.addSlot(new Slot(dummyOutputContainer, 0, 116, 37) {
			@Override
			public boolean mayPlace(ItemStack stack) {
				return false;
			}

			@Override
			public boolean mayPickup(Player player) {
				return !previewOutput.isEmpty();
			}

			@Override
			public ItemStack getItem() {
				ItemStack actual = internal.getStackInSlot(12);
				return actual.isEmpty() ? previewOutput.copy() : actual;
			}

			@Override
			public boolean hasItem() {
				return !getItem().isEmpty();
			}

			@Override
			public ItemStack remove(int amount) {
				if (!mayPickup(entity)) return ItemStack.EMPTY;
				ItemStack result = previewOutput.copy();
				consumeInputs();
				updateResult();

				if (!previewOutput.isEmpty()) {
					((IItemHandlerModifiable) internal).setStackInSlot(12, previewOutput.copy());
				}
				return result;
			}

			@Override
			public void set(ItemStack stack) {}

			@Override
			public void onTake(Player player, ItemStack stack) {
				super.onTake(player, stack);
				updateResult();
			}
		}));

		for (int si = 0; si < 3; ++si)
			for (int sj = 0; sj < 9; ++sj)
				this.addSlot(new Slot(inv, sj + (si + 1) * 9, 8 + sj * 18, 84 + si * 18));
		for (int si = 0; si < 9; ++si)
			this.addSlot(new Slot(inv, si, 8 + si * 18, 142));

		updateResult();
	}

	private void updateResult() {
	if (world == null) return;

	// Tisztítás minden frissítés előtt
	previewOutput = ItemStack.EMPTY;
	previewOutputId.set(0);

	SimpleContainer container = new SimpleContainer(12);
	for (int i = 0; i < 12; i++) {
		container.setItem(i, internal.getStackInSlot(i));
	}

	world.getRecipeManager().getRecipeFor(CurseoresModRecipes.ENGINEERING_TYPE.get(), container, world).ifPresent(recipeRaw -> {
		EngineeringRecipe recipe = (EngineeringRecipe) recipeRaw;
		FluidStack requiredFluid = recipe.getFluid();

		if (blockEntity != null) {
			FluidStack currentFluid = blockEntity.getFluidTank().getFluid();
			if (!requiredFluid.isEmpty() && (!currentFluid.isFluidEqual(requiredFluid) || currentFluid.getAmount() < requiredFluid.getAmount())) {
				return; // nincs elegendő fluid → nincs eredmény
			}
		}

		previewOutput = recipe.assemble(container, world.registryAccess());
		previewOutputId.set(net.minecraft.core.registries.BuiltInRegistries.ITEM.getId(previewOutput.getItem()));
	});
}


	private void consumeInputs() {
	SimpleContainer container = new SimpleContainer(12);
	for (int i = 0; i < 12; i++) {
		container.setItem(i, internal.getStackInSlot(i));
	}

	world.getRecipeManager().getRecipeFor(CurseoresModRecipes.ENGINEERING_TYPE.get(), container, world).ifPresent(recipeRaw -> {
		EngineeringRecipe recipe = (EngineeringRecipe) recipeRaw;

		// Tárgyak fogyasztása
		for (int i = 0; i < 12; i++) {
			ItemStack input = internal.getStackInSlot(i);
			if (!input.isEmpty()) {
				input.shrink(1);
				((IItemHandlerModifiable) internal).setStackInSlot(i, input);
			}
		}

		// Fluid fogyasztása + hang lejátszása
		if (blockEntity != null) {
			FluidStack fluid = recipe.getFluid();
			if (!fluid.isEmpty()) {
				blockEntity.getFluidTank().drain(fluid, IFluidHandler.FluidAction.EXECUTE);

				if (blockEntity.getLevel() instanceof ServerLevel serverLevel) {
					String fluidName = BuiltInRegistries.FLUID.getKey(fluid.getFluid()).getPath();
					var sound = fluidName.contains("lava")
						? SoundEvents.BUCKET_EMPTY_LAVA
						: SoundEvents.BUCKET_EMPTY;

					serverLevel.playSound(
						null,
						blockEntity.getBlockPos(),
						sound,
						SoundSource.BLOCKS,
						0.5f, // hangerő → 8 blokkos sugárban hallható
						1.0f
					);
				}
			}
		}

		updateResult();
	});
}



	@Override
	public void broadcastChanges() {
		super.broadcastChanges();
		updateResult();
	}

	@Override
	public boolean stillValid(Player player) {
		if (this.bound) {
			if (this.boundItemMatcher != null)
				return this.boundItemMatcher.get();
			else if (this.boundBlockEntity != null)
				return AbstractContainerMenu.stillValid(this.access, player, this.boundBlockEntity.getBlockState().getBlock());
			else if (this.boundEntity != null)
				return this.boundEntity.isAlive();
		}
		return true;
	}

	@Override
	public ItemStack quickMoveStack(Player player, int index) {
		ItemStack itemstack = ItemStack.EMPTY;
		Slot slot = this.slots.get(index);
		if (slot != null && slot.hasItem()) {
			ItemStack stackInSlot = slot.getItem();
			itemstack = stackInSlot.copy();

			if (index < 13) {
				if (!this.moveItemStackTo(stackInSlot, 13, this.slots.size(), true)) {
					return ItemStack.EMPTY;
				}
			} else {
				if (!this.moveItemStackTo(stackInSlot, 0, 12, false)) {
					return ItemStack.EMPTY;
				}
			}

			if (stackInSlot.isEmpty()) {
				slot.set(ItemStack.EMPTY);
			} else {
				slot.setChanged();
			}
			slot.onTake(player, stackInSlot);
			updateResult();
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
}

