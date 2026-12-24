package net.mcreator.curseores.network;

import net.mcreator.curseores.world.inventory.EngineerWorktableGUIMenu;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.network.NetworkEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class EngineeringWorktableTransferPacket {
	private final List<Ingredient> inputs;

	public EngineeringWorktableTransferPacket(List<Ingredient> inputs) {
		this.inputs = inputs;
	}

	public static void encode(EngineeringWorktableTransferPacket msg, FriendlyByteBuf buf) {
		buf.writeInt(msg.inputs.size());
		for (Ingredient ing : msg.inputs) {
			ing.toNetwork(buf);
		}
	}

	public static EngineeringWorktableTransferPacket decode(FriendlyByteBuf buf) {
		int size = buf.readInt();
		List<Ingredient> list = new ArrayList<>(size);
		for (int i = 0; i < size; i++) {
			list.add(Ingredient.fromNetwork(buf));
		}
		return new EngineeringWorktableTransferPacket(list);
	}

	public static void handle(EngineeringWorktableTransferPacket msg, Supplier<NetworkEvent.Context> ctxSupplier) {
		NetworkEvent.Context ctx = ctxSupplier.get();
		ctx.enqueueWork(() -> {
			ServerPlayer player = ctx.getSender();
			if (player == null || !(player.containerMenu instanceof EngineerWorktableGUIMenu menu)) {
				return;
			}

			for (int targetSlotIdx = 0; targetSlotIdx < Math.min(12, msg.inputs.size()); targetSlotIdx++) {
				Ingredient req = msg.inputs.get(targetSlotIdx);
				if (req.isEmpty()) {
					continue;
				}

				Slot targetSlot = menu.slots.get(targetSlotIdx);
				if (targetSlot == null) {
					continue;
				}

				if (targetSlot.hasItem() && req.test(targetSlot.getItem())) {
					continue;
				}

				if (targetSlot.hasItem()) {
					ItemStack existing = targetSlot.getItem().copy();
					targetSlot.set(ItemStack.EMPTY);
					if (!player.getInventory().add(existing)) {
						player.drop(existing, false);
					}
				}

				for (int i = 13; i < menu.slots.size(); i++) {
					Slot src = menu.slots.get(i);
					if (src != null && src.hasItem() && req.test(src.getItem())) {
						ItemStack taken = src.remove(1);
						targetSlot.set(taken);
						targetSlot.setChanged();
						break;
					}
				}
			}

			menu.broadcastChanges();
		});
		ctx.setPacketHandled(true);
	}
}