package net.mcreator.curseores.item;

import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;

import net.mcreator.curseores.init.CurseoresModItems;

import javax.annotation.Nullable;
import java.util.List;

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
				return 16;
			}

			public Ingredient getRepairIngredient() {
				return Ingredient.of(new ItemStack(CurseoresModItems.KOROIT_METAL.get()));
			}
		}, 3, -2.4f, new Item.Properties());
	}

	@Override
	public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
		if (stack.getDamageValue() >= stack.getMaxDamage() - 1) {
			target.hurt(target.damageSources().generic(), 1.0F); // Csak 1 sebzést okoz
			return true;
		}
		return super.hurtEnemy(stack, target, attacker);
	}

	@Override
	public void inventoryTick(ItemStack stack, Level world, Entity entity, int slot, boolean selected) {
		if (stack.isDamaged() && stack.getDamageValue() >= stack.getMaxDamage() - 1) {
			stack.setDamageValue(stack.getMaxDamage() - 1); // Rögzíti 1 durability-n
		}
		super.inventoryTick(stack, world, entity, slot, selected);
	}

	@Override
	public void appendHoverText(ItemStack stack, @Nullable Level world, List<Component> tooltip, TooltipFlag flag) {
		super.appendHoverText(stack, world, tooltip, flag);
		if (stack.getDamageValue() >= stack.getMaxDamage() - 1) {
			tooltip.add(Component.literal("Broken").withStyle(ChatFormatting.DARK_RED));
		}
	}
}

