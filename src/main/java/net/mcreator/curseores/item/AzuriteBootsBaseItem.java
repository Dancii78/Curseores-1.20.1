package net.mcreator.curseores.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class AzuriteBootsBaseItem extends Item {
	public AzuriteBootsBaseItem() {
		super(new Item.Properties().stacksTo(1).rarity(Rarity.COMMON));
	}
}