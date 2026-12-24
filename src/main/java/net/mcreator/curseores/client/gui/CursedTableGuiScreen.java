package net.mcreator.curseores.client.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

import net.mcreator.curseores.world.inventory.CursedTableGuiMenu;

public class CursedTableGuiScreen extends FluidCraftingScreen<CursedTableGuiMenu> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("curseores", "textures/screens/cursed_table_gui.png");
    private static final ResourceLocation TEXTURE_2 = new ResourceLocation("curseores", "textures/screens/cursedtablegui.png");

    public CursedTableGuiScreen(CursedTableGuiMenu container, Inventory inventory, Component text) {
        super(container, inventory, text);
    }

    @Override
    protected void drawBackground(GuiGraphics guiGraphics) {
        // same two blits as before, untouched
        guiGraphics.blit(TEXTURE, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight);
        guiGraphics.blit(TEXTURE_2, this.leftPos, this.topPos, 0, 0, 176, 166, 176, 166);
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        guiGraphics.drawString(this.font, Component.translatable("gui.curseores.cursed_table_gui.label_inventory"), 8, 74, -1509902, false);
        guiGraphics.drawString(this.font, Component.translatable("gui.curseores.cursed_table_gui.label_cursed_table"), 8, 6, -1509902, false);
    }
}
