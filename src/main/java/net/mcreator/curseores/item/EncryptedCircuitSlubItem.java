package net.mcreator.curseores.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class EncryptedCircuitSlubItem extends Item {
	public EncryptedCircuitSlubItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.RARE));
	}
}