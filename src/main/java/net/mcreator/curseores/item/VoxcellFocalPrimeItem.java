package net.mcreator.curseores.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.TooltipFlag;
import javax.annotation.Nullable;

import net.mcreator.curseores.item.StellantisPickaxeItem;
import net.mcreator.curseores.item.StellantisAxeItem;
import net.mcreator.curseores.item.StellantisShovelItem;
import net.mcreator.curseores.item.StellantisSwordItem;

import java.util.List;

public class VoxcellFocalPrimeItem extends Item {
    public VoxcellFocalPrimeItem() {
        super(new Item.Properties().stacksTo(16));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player player, InteractionHand hand) {
        ItemStack battery = player.getItemInHand(hand);
        ItemStack otherHand = player.getItemInHand(hand == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND);

        // Csak SHIFT lenyomása esetén működjön
        if (!player.isShiftKeyDown()) {
            if (!world.isClientSide)
                player.displayClientMessage(Component.literal("Hold SHIFT to charge KinetiVox on tools."), true);
            return InteractionResultHolder.pass(battery);
        }

        // Ha Stellantis kard van a másik kézben
        if (otherHand.getItem() instanceof StellantisSwordItem) {
            int added = 250;
            int current = StellantisSwordItem.getCharge(otherHand);
            StellantisSwordItem.setCharge(otherHand, current + added);

            if (!player.isCreative()) {
                battery.shrink(1);
            }

            if (!world.isClientSide)
                player.displayClientMessage(Component.literal("§aKinetiVox charged by " + added + "!"), true);

            return InteractionResultHolder.success(battery);
        }

        // Ha más Stellantis eszközt próbál vele tölteni
        if (otherHand.getItem() instanceof StellantisPickaxeItem ||
            otherHand.getItem() instanceof StellantisAxeItem ||
            otherHand.getItem() instanceof StellantisShovelItem) {
            if (!world.isClientSide)
                player.displayClientMessage(Component.literal("§cThis battery cannot charge tools."), true);
            return InteractionResultHolder.fail(battery);
        }

        if (!world.isClientSide)
            player.displayClientMessage(Component.literal("§cHold a Stellantis sword in your other hand."), true);

        return InteractionResultHolder.pass(battery);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level world, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.literal("§7Used to charge KinetiVox."));
        tooltip.add(Component.literal("§bHold SHIFT §7and §bright-click §7while holding"));
        tooltip.add(Component.literal("§7a Stellantis sword in the other hand."));
        tooltip.add(Component.literal("§cCannot be used on tools."));
    }
}

