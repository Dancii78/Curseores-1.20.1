package net.mcreator.curseores.client;

import net.mcreator.curseores.init.CurseoresModItems;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = "curseores", bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            // === Koroit itemek: törött állapot ===
            ItemProperties.register(
                CurseoresModItems.KOROIT_SWORD.get(),
                new ResourceLocation("broken"),
                (stack, world, entity, seed) -> stack.getDamageValue() >= stack.getMaxDamage() - 1 ? 1.0F : 0.0F
            );
            ItemProperties.register(
                CurseoresModItems.KOROIT_PICKAXE.get(),
                new ResourceLocation("broken"),
                (stack, world, entity, seed) -> stack.getDamageValue() >= stack.getMaxDamage() - 1 ? 1.0F : 0.0F
            );
            ItemProperties.register(
                CurseoresModItems.KOROIT_AXE.get(),
                new ResourceLocation("broken"),
                (stack, world, entity, seed) -> stack.getDamageValue() >= stack.getMaxDamage() - 1 ? 1.0F : 0.0F
            );
            ItemProperties.register(
                CurseoresModItems.KOROIT_SHOVEL.get(),
                new ResourceLocation("broken"),
                (stack, world, entity, seed) -> stack.getDamageValue() >= stack.getMaxDamage() - 1 ? 1.0F : 0.0F
            );

            // === Stellantis Pickaxe: Kinetivox textúraváltás ===
            ItemProperties.register(
                CurseoresModItems.STELLANTIS_PICKAXE.get(),
                new ResourceLocation("kinetivox_active"),
                (stack, world, entity, seed) -> {
                    return stack.getOrCreateTag().getBoolean("KinetivoxActive") ? 1.0F : 0.0F;
                }
            );
            ItemProperties.register(
                CurseoresModItems.STELLANTIS_AXE.get(),
                new ResourceLocation("kinetivox_active"),
                (stack, world, entity, seed) -> stack.getOrCreateTag().getBoolean("KinetivoxActive") ? 1.0F : 0.0F
            );

            ItemProperties.register(
                CurseoresModItems.STELLANTIS_SHOVEL.get(),
                new ResourceLocation("kinetivox_active"),
                (stack, world, entity, seed) -> stack.getOrCreateTag().getBoolean("KinetivoxActive") ? 1.0F : 0.0F
            );
            ItemProperties.register(
                CurseoresModItems.STELLANTIS_SWORD.get(),
                new ResourceLocation("kinetivox_active"),
                (stack, world, entity, seed) -> stack.getOrCreateTag().getBoolean("KinetivoxActive") ? 1.0F : 0.0F
            );


    
        });
    }
}

