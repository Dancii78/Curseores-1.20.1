package net.mcreator.curseores.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class WardenTendrilItem extends Item {
	public WardenTendrilItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.EPIC));
	}
}