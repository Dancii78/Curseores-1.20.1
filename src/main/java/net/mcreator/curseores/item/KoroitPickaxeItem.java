package net.mcreator.curseores.item;

import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

import net.mcreator.curseores.init.CurseoresModItems;

import javax.annotation.Nullable;
import java.util.List;

public class KoroitPickaxeItem extends PickaxeItem {
	public KoroitPickaxeItem() {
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
		}, 1, -2.8f, new Item.Properties());
	}

	@Override
	public void inventoryTick(ItemStack stack, Level world, Entity entity, int slot, boolean selected) {
		if (stack.getDamageValue() > stack.getMaxDamage() - 1) {
			stack.setDamageValue(stack.getMaxDamage() - 1);
		}
		super.inventoryTick(stack, world, entity, slot, selected);
	}

	@Override
	public boolean isCorrectToolForDrops(ItemStack stack, BlockState state) {
		if (stack.getDamageValue() >= stack.getMaxDamage() - 1) {
			return false; // mintha kezzel ütné
		}
		return super.isCorrectToolForDrops(stack, state);
	}

	@Override
	public float getDestroySpeed(ItemStack stack, BlockState state) {
		if (stack.getDamageValue() >= stack.getMaxDamage() - 1) {
			return 1.0F; // lassú, mint a kézi bányászat
		}
		return super.getDestroySpeed(stack, state);
	}

	@Override
	public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
		if (stack.getDamageValue() >= stack.getMaxDamage() - 2) {
			stack.setDamageValue(stack.getMaxDamage() - 1);
			if (attacker instanceof Player player) {
				target.hurt(target.damageSources().playerAttack(player), 1.0F);
			} else {
				target.hurt(target.damageSources().generic(), 1.0F);
			}
			return true;
		}
		return super.hurtEnemy(stack, target, attacker);
	}

	@Override
	public boolean mineBlock(ItemStack stack, Level world, BlockState state, BlockPos pos, LivingEntity entity) {
		if (stack.getDamageValue() >= stack.getMaxDamage() - 1) {
			stack.setDamageValue(stack.getMaxDamage() - 1);
			return true;
		}
		return super.mineBlock(stack, world, state, pos, entity);
	}

	@Override
	public void appendHoverText(ItemStack stack, @Nullable Level world, List<Component> tooltip, TooltipFlag flag) {
		super.appendHoverText(stack, world, tooltip, flag);
		if (stack.getDamageValue() >= stack.getMaxDamage() - 1) {
			tooltip.add(Component.literal("Broken").withStyle(ChatFormatting.DARK_RED));
		}
	}
}