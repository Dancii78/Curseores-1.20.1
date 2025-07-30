package net.mcreator.curseores.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class StellantisAlloyItem extends Item {
	public StellantisAlloyItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.EPIC));
	}
}