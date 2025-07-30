package net.mcreator.curseores.event;

import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import net.mcreator.curseores.item.StellantisSwordItem;

@Mod.EventBusSubscriber
public class KinetivoxAttackHandler {

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        if (!(event.getSource().getEntity() instanceof Player player)) return;

        ItemStack held = player.getMainHandItem();
        if (!(held.getItem() instanceof StellantisSwordItem)) return;

        if (StellantisSwordItem.isKinetivoxActive(held) &&
            StellantisSwordItem.hasCharge(held)) {

            event.setAmount(event.getAmount() + 2.0f); 
        }
    }
}
