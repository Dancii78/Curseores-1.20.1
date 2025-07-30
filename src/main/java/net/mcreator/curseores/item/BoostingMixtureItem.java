package net.mcreator.curseores.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BucketItem;

import net.mcreator.curseores.init.CurseoresModFluids;

public class BoostingMixtureItem extends BucketItem {
	public BoostingMixtureItem() {
		super(CurseoresModFluids.BOOSTING_MIXTURE, new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1).rarity(Rarity.UNCOMMON));
	}
}