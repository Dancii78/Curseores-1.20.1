package net.mcreator.curseores.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class AzuriteHelmetBaseItem extends Item {
	public AzuriteHelmetBaseItem() {
		super(new Item.Properties().stacksTo(1).rarity(Rarity.COMMON));
	}
}