package net.mcreator.curseores.mixins;

import net.mcreator.curseores.util.NBTHelpers;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * XP-orb Mending kiválasztásának felülírása:
 * - általános: ugyanúgy keres jelöltet, mint a vanilla (slotok bejárása, predicate, enchant-szint > 0)
 * - MENDING esetén: a TÖRÖTT (broken) itemeket KIZÁRJUK.
 *
 * "Törött" = (damage >= max-1) VAGY NBTHelpers.isBroken(stack) == true
 */
@Mixin(ExperienceOrb.class)
public abstract class ExperienceOrbMendingBlockMixin {

    private static boolean curseores$isBroken(ItemStack stack) {
        if (stack == null || stack.isEmpty() || !stack.isDamageableItem()) return false;
        if (stack.getDamageValue() >= stack.getMaxDamage() - 1) return true;
        return NBTHelpers.isBroken(stack);
    }

    /**
     * Mojmap 1.20.1:
     * ExperienceOrb#repairPlayerItems(Player, int)I
     * ezen belül hívódik: EnchantmentHelper.getRandomItemWith(enchantment, entity, predicate)
     * Visszatérési típus: Optional<Map.Entry<EquipmentSlot, ItemStack>>
     */
    @Redirect(
        method = "repairPlayerItems(Lnet/minecraft/world/entity/player/Player;I)I",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;getRandomItemWith(Lnet/minecraft/world/item/enchantment/Enchantment;Lnet/minecraft/world/entity/LivingEntity;Ljava/util/function/Predicate;)Ljava/util/Optional;"
        )
    )
    private Optional<Map.Entry<EquipmentSlot, ItemStack>> curseores$selectCandidate(Enchantment enchantment,
                                                                                   LivingEntity entity,
                                                                                   Predicate<ItemStack> predicate) {
        List<Map.Entry<EquipmentSlot, ItemStack>> candidates = new ArrayList<>();

        for (EquipmentSlot slot : EquipmentSlot.values()) {
            ItemStack st = entity.getItemBySlot(slot);
            if (st == null || st.isEmpty()) continue;
            if (!predicate.test(st)) continue; // pl. isDamaged()
            // legyen ténylegesen az adott enchant szintje > 0
            int level = st.getEnchantmentLevel(enchantment);
            if (level <= 0) continue;

            // CSAK Mendingnél szűrünk brokenre
            if (enchantment == Enchantments.MENDING && curseores$isBroken(st)) continue;

            candidates.add(new AbstractMap.SimpleEntry<>(slot, st));
        }

        if (candidates.isEmpty()) return Optional.empty();
        Map.Entry<EquipmentSlot, ItemStack> pick = candidates.get(entity.getRandom().nextInt(candidates.size()));
        return Optional.of(pick);
    }
}
