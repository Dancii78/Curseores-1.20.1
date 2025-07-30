package net.mcreator.curseores.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class DragonHeartItem extends Item {
	public DragonHeartItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.EPIC));
	}
}