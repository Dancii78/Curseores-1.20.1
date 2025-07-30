package net.mcreator.curseores.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BucketItem;

import net.mcreator.curseores.init.CurseoresModFluids;

public class RefinedBoostingMixtureItem extends BucketItem {
	public RefinedBoostingMixtureItem() {
		super(CurseoresModFluids.REFINED_BOOSTING_MIXTURE, new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1).rarity(Rarity.EPIC));
	}
}