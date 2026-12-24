package net.mcreator.curseores.item;

import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.AxeItem;

import net.mcreator.curseores.init.CurseoresModItems;

public class KoroitAxeItem extends AxeItem {
	public KoroitAxeItem() {
		super(new Tier() {
			public int getUses() {
				return 2340;
			}

			public float getSpeed() {
				return 12f;
			}

			public float getAttackDamageBonus() {
				return 12f;
			}

			public int getLevel() {
				return 4;
			}

			public int getEnchantmentValue() {
				return 16;
			}

			public Ingredient getRepairIngredient() {
				return Ingredient.of(new ItemStack(CurseoresModItems.KOROIT_METAL.get()));
			}
		}, 1, -3f, new Item.Properties());
	}
}