package net.mcreator.curseores.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class UpgradeSlotItem extends Item {
	public UpgradeSlotItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}