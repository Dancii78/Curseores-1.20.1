package net.mcreator.curseores.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class IntegrityUnitItem extends Item {
	public IntegrityUnitItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}