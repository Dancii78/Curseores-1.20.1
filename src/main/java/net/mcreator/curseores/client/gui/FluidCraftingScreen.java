package net.mcreator.curseores.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraftforge.fluids.FluidStack;

import net.mcreator.curseores.init.CurseoresModScreens;
import net.mcreator.curseores.world.inventory.FluidCraftingMenu;

import java.util.ArrayList;
import java.util.List;

/** Common screen part: smooth animated fluid gauge + tooltips. Tank area is (8,21) 16x48 inside the GUI texture. */
public abstract class FluidCraftingScreen<M extends FluidCraftingMenu> extends AbstractContainerScreen<M> implements CurseoresModScreens.ScreenAccessor {
    protected static final int TANK_X = 8;
    protected static final int TANK_Y = 21;
    protected static final int TANK_W = 16;
    protected static final int TANK_H = 48;
    /** Fraction of the remaining distance covered per game tick (20 ticks = 1 second). */
    private static final float EASE_PER_TICK = 0.25f;

    private float displayedAmount = -1f;
    private FluidStack lastFluid = FluidStack.EMPTY;

    protected FluidCraftingScreen(M menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    /** Draw the GUI background texture(s) at leftPos/topPos. */
    protected abstract void drawBackground(GuiGraphics guiGraphics);

    @Override
    public void updateMenuState(int elementType, String name, Object elementState) {
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, partialTicks);

        // Over the tank: fluid tooltip. Everywhere else: the normal item tooltip (item names).
        if (isOverTank(mouseX, mouseY))
            renderFluidTooltip(guiGraphics, mouseX, mouseY);
        else
            this.renderTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        drawBackground(guiGraphics);
        renderFluid(guiGraphics);

        RenderSystem.disableBlend();
    }

    private void renderFluid(GuiGraphics guiGraphics) {
        FluidStack fluid = this.menu.getDisplayFluid();
        float target = fluid.isEmpty() ? 0f : fluid.getAmount();
        if (!fluid.isEmpty())
            this.lastFluid = fluid; // keep the type so the gauge can drain smoothly down to empty
        if (this.displayedAmount < 0f)
            this.displayedAmount = target;

        float ticks = Math.max(0f, this.minecraft.getDeltaFrameTime());
        this.displayedAmount += (target - this.displayedAmount) * (1f - (float) Math.pow(1f - EASE_PER_TICK, ticks));
        if (Math.abs(target - this.displayedAmount) < 1f)
            this.displayedAmount = target;

        if (this.lastFluid.isEmpty() || this.displayedAmount <= 0f)
            return;
        int capacity = Math.max(1, this.menu.getTankCapacity());
        int fillPx = Mth.clamp(Mth.ceil(this.displayedAmount / capacity * TANK_H), 1, TANK_H);
        FluidTankRenderer.draw(guiGraphics, this.lastFluid, this.leftPos + TANK_X, this.topPos + TANK_Y, TANK_W, TANK_H, fillPx,
                new BlockPos(this.menu.x, this.menu.y, this.menu.z));
    }

    /** Screen-space check of the tank rectangle (leftPos/topPos added). */
    private boolean isOverTank(int mouseX, int mouseY) {
        int x = this.leftPos + TANK_X;
        int y = this.topPos + TANK_Y;
        return mouseX >= x && mouseX < x + TANK_W && mouseY >= y && mouseY < y + TANK_H;
    }

    private void renderFluidTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        FluidStack fluid = this.menu.getDisplayFluid();
        List<FormattedCharSequence> lines = new ArrayList<>();
        if (fluid.isEmpty())
            lines.add(Component.literal("Empty").getVisualOrderText());
        else
            lines.add(fluid.getDisplayName().getVisualOrderText());
        lines.add(Component.literal(fluid.getAmount() + " / " + this.menu.getTankCapacity() + " mB")
                .withStyle(ChatFormatting.GRAY).getVisualOrderText());
        guiGraphics.renderTooltip(this.font, lines, mouseX, mouseY);
    }
}
