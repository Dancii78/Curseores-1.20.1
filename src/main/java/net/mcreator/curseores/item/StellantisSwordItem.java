package net.mcreator.curseores.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

import net.mcreator.curseores.init.CurseoresModItems;

import java.util.List;

public class StellantisSwordItem extends SwordItem {
    public StellantisSwordItem() {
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
        }, 3, -2.4f, new Item.Properties());
    }

   @Override
public void appendHoverText(ItemStack stack, Level world, List<Component> tooltip, TooltipFlag flag) {
    boolean active = isKinetivoxActive(stack);
    int charge = getCharge(stack);

    // ➤ KinetiVox állapot
    tooltip.add(Component.literal("KinetiVox ")
            .append(Component.literal(active ? "On" : "Off")
            .withStyle(style -> style.withColor(active ? 0x00FF00 : 0xFF5555)))
            .withStyle(style -> style.withColor(0xAAAAAA)));

    // ➤ Töltés
    tooltip.add(Component.literal("KinetiVox charge: ")
            .withStyle(style -> style.withColor(0xAAAAAA))
            .append(Component.literal(String.valueOf(charge)).withStyle(style -> style.withColor(0xFFFF55))));

    tooltip.add(Component.literal("")
        .append(Component.literal(" +2").withStyle(style -> style.withColor(0x00AA00)))
        .append(Component.literal(" Attack Damage").withStyle(style -> style.withColor(0xAAAAAA))));


}


    @Override
    public float getDestroySpeed(ItemStack stack, BlockState state) {
        return isKinetivoxActive(stack) ? super.getDestroySpeed(stack, state) * 2.0f : super.getDestroySpeed(stack, state);
    }

    @Override
public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
    if (!attacker.level().isClientSide && attacker instanceof Player player) {
        if (isKinetivoxActive(stack) && hasCharge(stack)) {
            setCharge(stack, getCharge(stack) - 3);
            if (getCharge(stack) <= 0) {
                setKinetivoxActive(stack, false);
                player.displayClientMessage(Component.literal("KinetiVox is out of charge, refill for use."), true);
            }
            stack.hurtAndBreak(2, attacker, (e) -> e.broadcastBreakEvent(InteractionHand.MAIN_HAND));
        } else {
            stack.hurtAndBreak(1, attacker, (e) -> e.broadcastBreakEvent(InteractionHand.MAIN_HAND));
        }
    }
    return true;
}



    @Override
    public boolean mineBlock(ItemStack stack, Level world, BlockState state, BlockPos pos, LivingEntity entity) {
        if (!world.isClientSide && state.getDestroySpeed(world, pos) != 0.0F) {
            if (isKinetivoxActive(stack)) {
                int charge = getCharge(stack);
                if (charge > 0) {
                    setCharge(stack, charge - 1);
                }
                if (getCharge(stack) <= 0) {
                    setKinetivoxActive(stack, false);
                    if (entity instanceof Player p)
                        p.displayClientMessage(Component.literal("KinetiVox is out of charge, refill for use."), true);
                }
                stack.hurtAndBreak(2, entity, (e) -> e.broadcastBreakEvent(InteractionHand.MAIN_HAND));
            } else {
                stack.hurtAndBreak(1, entity, (e) -> e.broadcastBreakEvent(InteractionHand.MAIN_HAND));
            }
        }
        return true;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (hand == InteractionHand.MAIN_HAND) {
            if (!hasCharge(stack)) {
                if (!world.isClientSide)
                    player.displayClientMessage(Component.literal("KinetiVox is out of charge"), true);
                return InteractionResultHolder.fail(stack);
            }

            boolean active = isKinetivoxActive(stack);
            setKinetivoxActive(stack, !active);

            if (!world.isClientSide) {
                player.displayClientMessage(Component.literal(!active ? "KinetiVox §aOn" : "KinetiVox §cOff"), true);
            }
            return InteractionResultHolder.success(stack);
        }
        return InteractionResultHolder.pass(stack);
    }

    public static boolean isKinetivoxActive(ItemStack stack) {
        return stack.getOrCreateTag().getBoolean("KinetivoxActive");
    }

    public static void setKinetivoxActive(ItemStack stack, boolean active) {
        stack.getOrCreateTag().putBoolean("KinetivoxActive", active);
    }

    public static int getCharge(ItemStack stack) {
        return stack.getOrCreateTag().getInt("KinetivoxCharge");
    }

    public static void setCharge(ItemStack stack, int amount) {
        stack.getOrCreateTag().putInt("KinetivoxCharge", amount);
    }

    public static boolean hasCharge(ItemStack stack) {
        return getCharge(stack) > 0;
    }

   public static boolean tryCharge(ItemStack tool, ItemStack battery) {
    if (battery.is(CurseoresModItems.VOXCELL_FOCAL.get())) {
        setCharge(tool, getCharge(tool) + 250); // Voxcell: +250
        return true;
    }
    if (battery.is(CurseoresModItems.VOXCELL_FOCAL_PRIME.get())) {
        setCharge(tool, getCharge(tool) + 950); // Voxcell Prime: +950
        return true;
    }
    return false;
}


}

