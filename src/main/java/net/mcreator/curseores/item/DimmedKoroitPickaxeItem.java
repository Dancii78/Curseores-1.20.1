package net.mcreator.curseores.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class DimmedKoroitPickaxeItem extends Item {
	public DimmedKoroitPickaxeItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}