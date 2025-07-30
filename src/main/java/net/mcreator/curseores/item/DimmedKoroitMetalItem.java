package net.mcreator.curseores.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class DimmedKoroitMetalItem extends Item {
	public DimmedKoroitMetalItem() {
		super(new Item.Properties().stacksTo(1).rarity(Rarity.COMMON));
	}
}