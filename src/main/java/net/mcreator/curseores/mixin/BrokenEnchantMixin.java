package net.mcreator.curseores.mixins;

import net.mcreator.curseores.util.NBTHelpers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Collections;
import java.util.Map;

/**
 * MINDEN enchant hatásának lenullázása TÖRÖTT itemen.
 * "Törött" = (damage >= max-1) VAGY NBTHelpers.isBroken(stack) == true
 */
@Mixin(EnchantmentHelper.class)
public abstract class BrokenEnchantMixin {

    private static boolean curseores$isBroken(ItemStack stack) {
        if (stack == null || stack.isEmpty() || !stack.isDamageableItem()) return false;
        if (stack.getDamageValue() >= stack.getMaxDamage() - 1) return true;
        return NBTHelpers.isBroken(stack);
    }

    @Inject(
        method = "getItemEnchantmentLevel(Lnet/minecraft/world/item/enchantment/Enchantment;Lnet/minecraft/world/item/ItemStack;)I",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void curseores$zeroLevel(Enchantment enchantment, ItemStack stack, CallbackInfoReturnable<Integer> cir) {
        if (curseores$isBroken(stack)) {
            cir.setReturnValue(0);
        }
    }

    @Inject(
        method = "getEnchantments(Lnet/minecraft/world/item/ItemStack;)Ljava/util/Map;",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void curseores$emptyMap(ItemStack stack, CallbackInfoReturnable<Map<Enchantment, Integer>> cir) {
        if (curseores$isBroken(stack)) {
            cir.setReturnValue(Collections.emptyMap());
        }
    }

    @Inject(
        method = "hasAnyEnchantments(Lnet/minecraft/world/item/ItemStack;)Z",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void curseores$hasNone(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (curseores$isBroken(stack)) {
            cir.setReturnValue(false);
        }
    }
}

