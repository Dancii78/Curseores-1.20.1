package net.mcreator.curseores.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import net.mcreator.curseores.item.StellantisPickaxeItem;
import net.mcreator.curseores.item.StellantisAxeItem;
import net.mcreator.curseores.item.StellantisShovelItem;
import net.mcreator.curseores.item.StellantisSwordItem;

@Mod.EventBusSubscriber(modid = "curseores", value = Dist.CLIENT)
public class KinetivoxHudOverlay {

    @SubscribeEvent
    public static void renderOverlay(RenderGuiOverlayEvent.Post event) {
        if (!event.getOverlay().id().equals(VanillaGuiOverlay.HOTBAR.id())) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui || mc.screen != null) return;

        ItemStack stack = mc.player.getMainHandItem();
        if (stack.isEmpty()) return;

        // 🔍 Csak Stellantis eszköz esetén
        var item = stack.getItem();
        if (!(item instanceof StellantisPickaxeItem || item instanceof StellantisAxeItem ||
              item instanceof StellantisShovelItem || item instanceof StellantisSwordItem)) {
            return;
        }

        int charge = stack.getOrCreateTag().getInt("KinetivoxCharge");
        boolean active = stack.getOrCreateTag().getBoolean("KinetivoxActive");

        GuiGraphics guiGraphics = event.getGuiGraphics();
        Font font = mc.font;
        PoseStack poseStack = guiGraphics.pose();

        float scale = 0.5f;

        String chargeText = "KinetiVox Charge: ";
        String chargeValue = String.valueOf(charge);
        String statusText = active ? "On" : "Off";

        int padding = 3;
        int textHeight = font.lineHeight;
        int boxHeight = textHeight * 2 + padding * 3;

        int textWidth = Math.max(font.width(chargeText + chargeValue), font.width(statusText));
        int boxWidth = textWidth + padding * 2;

        int screenWidth = mc.getWindow().getGuiScaledWidth();
        int screenHeight = mc.getWindow().getGuiScaledHeight();

        int x = (int) ((screenWidth - 10 - boxWidth * scale) / scale);
        int y = (int) ((screenHeight - 50) / scale);

        poseStack.pushPose();
        poseStack.scale(scale, scale, 1);

        // Háttér doboz
        int boxX = x - padding;
        int boxY = y - padding;
        guiGraphics.fill(boxX, boxY, boxX + boxWidth, boxY + boxHeight, 0x80000000);

        // Töltés
        guiGraphics.drawString(font, Component.literal(chargeText), x, y, 0xAAAAAA, false);
        guiGraphics.drawString(font, Component.literal(chargeValue), x + font.width(chargeText), y, 0xFFFF55, false);

        // Státusz
        int statusColor = active ? 0x00FF00 : 0xFF5555;
        guiGraphics.drawString(font, Component.literal("Status: " + statusText), x, y + textHeight + padding, statusColor, false);

        poseStack.popPose();
    }
}



