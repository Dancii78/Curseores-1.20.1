package net.mcreator.curseores.item;

import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

import net.mcreator.curseores.init.CurseoresModItems;

public class KoroitSwordItem extends SwordItem {
	public KoroitSwordItem() {
		super(new Tier() {
			public int getUses() {
				return 2340;
			}

			public float getSpeed() {
				return 12f;
			}

			public float getAttackDamageBonus() {
				return 8f;
			}

			public int getLevel() {
				return 4;
			}

			public int getEnchantmentValue() {
				return 2;
			}

			public Ingredient getRepairIngredient() {
				return Ingredient.of(new ItemStack(CurseoresModItems.KOROIT_METAL.get()));
			}
		}, 3, -2.4f, new Item.Properties());
	}
}