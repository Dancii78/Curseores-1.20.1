package net.mcreator.curseores.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class SynthelionCoreItem extends Item {
	public SynthelionCoreItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.RARE));
	}
}