package net.mcreator.curseores.client.gui.util;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public class FluidAnimationRenderer {
  private static final ResourceLocation SPRITE = new ResourceLocation("curseores", "textures/screens/fluid_moving.png");
    private static final int FRAME_WIDTH = 8;
    private static final int FRAME_HEIGHT = 5;
    private static final int TOTAL_FRAMES = 15;

    private static final int GUI_X = 73;
    private static final int GUI_Y = 29; // 10 pixellel feljebb mint a szokásos

    private int tick = -1;

    public void trigger() {
        tick = 0;
    }

    public boolean isRunning() {
        return tick >= 0 && tick < TOTAL_FRAMES;
    }

    public void render(GuiGraphics graphics, int leftPos, int topPos) {
        if (!isRunning()) return;

        int u = tick * FRAME_WIDTH;
        graphics.blit(
            SPRITE,
            leftPos + GUI_X,
            topPos + GUI_Y,
            u, 0,
            FRAME_WIDTH, FRAME_HEIGHT,
            FRAME_WIDTH * TOTAL_FRAMES,
            FRAME_HEIGHT
        );

        tick++;
    }
}
