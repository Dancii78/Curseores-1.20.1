package net.mcreator.curseores.item;

import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

import net.mcreator.curseores.init.CurseoresModItems;

public class EclipsiumSwordItem extends SwordItem {
	public EclipsiumSwordItem() {
		super(new Tier() {
			public int getUses() {
				return 1320;
			}

			public float getSpeed() {
				return 9f;
			}

			public float getAttackDamageBonus() {
				return 4f;
			}

			public int getLevel() {
				return 3;
			}

			public int getEnchantmentValue() {
				return 10;
			}

			public Ingredient getRepairIngredient() {
				return Ingredient.of(new ItemStack(CurseoresModItems.STABLE_ECLIPSIUM.get()));
			}
		}, 3, -2.4f, new Item.Properties());
	}
}