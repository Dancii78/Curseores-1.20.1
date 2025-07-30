package net.mcreator.curseores.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class ScorchiteLeggingsBaseItem extends Item {
	public ScorchiteLeggingsBaseItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}