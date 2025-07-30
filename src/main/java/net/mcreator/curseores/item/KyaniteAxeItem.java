package net.mcreator.curseores.item;

import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.AxeItem;

import net.mcreator.curseores.init.CurseoresModItems;

public class KyaniteAxeItem extends AxeItem {
	public KyaniteAxeItem() {
		super(new Tier() {
			public int getUses() {
				return 970;
			}

			public float getSpeed() {
				return 6f;
			}

			public float getAttackDamageBonus() {
				return 6f;
			}

			public int getLevel() {
				return 3;
			}

			public int getEnchantmentValue() {
				return 10;
			}

			public Ingredient getRepairIngredient() {
				return Ingredient.of(new ItemStack(CurseoresModItems.KYANITE.get()));
			}
		}, 1, -3f, new Item.Properties());
	}
}