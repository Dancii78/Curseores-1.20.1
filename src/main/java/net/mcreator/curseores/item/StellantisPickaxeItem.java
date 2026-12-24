package net.mcreator.curseores.item;

import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

import net.mcreator.curseores.init.CurseoresModItems;

public class StellantisPickaxeItem extends PickaxeItem {
	public StellantisPickaxeItem() {
		super(new Tier() {
			public int getUses() {
				return 2860;
			}

			public float getSpeed() {
				return 18f;
			}

			public float getAttackDamageBonus() {
				return 10f;
			}

			public int getLevel() {
				return 4;
			}

			public int getEnchantmentValue() {
				return 20;
			}

			public Ingredient getRepairIngredient() {
				return Ingredient.of(new ItemStack(CurseoresModItems.STELLANTIS_ALLOY.get()));
			}
		}, 1, -2.8f, new Item.Properties());
	}
}