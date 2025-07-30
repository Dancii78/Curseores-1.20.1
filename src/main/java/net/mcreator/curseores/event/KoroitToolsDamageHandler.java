package net.mcreator.curseores.events;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import net.mcreator.curseores.init.CurseoresModItems;

@Mod.EventBusSubscriber(modid = "curseores")
public class KoroitToolsDamageHandler {

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        if (event.getSource().getEntity() instanceof Player player) {
            ItemStack held = player.getMainHandItem();

            if ((held.is(CurseoresModItems.KOROIT_SWORD.get()) ||
                 held.is(CurseoresModItems.KOROIT_PICKAXE.get()) ||
                 held.is(CurseoresModItems.KOROIT_AXE.get()) ||
                 held.is(CurseoresModItems.KOROIT_SHOVEL.get())) &&
                held.getDamageValue() >= held.getMaxDamage() - 1) {

                held.setDamageValue(held.getMaxDamage() - 1);
                event.setAmount(1.0F);
            }
        }
    }
}