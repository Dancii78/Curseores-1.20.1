package net.mcreator.curseores.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class EnderDragonWingItem extends Item {
	public EnderDragonWingItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.EPIC));
	}
}