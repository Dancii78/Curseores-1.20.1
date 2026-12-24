package net.mcreator.curseores.events;

import net.mcreator.curseores.util.NBTHelpers;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "curseores")
public class BrokenLootHandler {

    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        ItemStack held = player.getMainHandItem();

        if (NBTHelpers.isBroken(held)) {
            // úgy viselkedik mint a kéz → ne adjon dropot
            event.setCanceled(true);
            event.getLevel().destroyBlock(event.getPos(), false, player);
        }
    }
}
