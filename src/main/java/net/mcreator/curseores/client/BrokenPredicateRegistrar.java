package net.mcreator.curseores.client;

import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber(modid = "curseores", bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class BrokenPredicateRegistrar {
    private BrokenPredicateRegistrar() {}

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent e) {
        e.enqueueWork(() -> {
            ResourceLocation key = new ResourceLocation("broken"); // ugyanaz a predicate-név mint a régi
            for (Item item : ForgeRegistries.ITEMS) {
                var rl = ForgeRegistries.ITEMS.getKey(item);
                if (rl != null && "curseores".equals(rl.getNamespace())) {
                    ItemProperties.register(item, key, (stack, level, entity, seed) ->
                            (stack.isDamageableItem() && stack.getDamageValue() >= stack.getMaxDamage() - 1) ? 1.0F : 0.0F
                    );
                }
            }
        });
    }
}

