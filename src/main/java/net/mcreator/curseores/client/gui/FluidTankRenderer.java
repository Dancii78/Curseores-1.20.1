package net.mcreator.curseores.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.fluids.FluidStack;
import org.joml.Matrix4f;

/** Draws a fluid column: still texture, tinted, tiled and cropped from the bottom up. */
public final class FluidTankRenderer {
    private FluidTankRenderer() {
    }

    /**
     * @param x        left edge of the tank area
     * @param y        top edge of the tank area
     * @param width    tank area width in px
     * @param height   tank area height in px
     * @param fillPx   how many px (from the bottom) are filled
     * @param tintPos  block position used for the biome water colour (the crafting block)
     */
    public static void draw(GuiGraphics g, FluidStack fluid, int x, int y, int width, int height, int fillPx, BlockPos tintPos) {
        if (fluid.isEmpty() || fillPx <= 0)
            return;
        fillPx = Math.min(fillPx, height);

        IClientFluidTypeExtensions ext = IClientFluidTypeExtensions.of(fluid.getFluid());
        ResourceLocation texture = ext.getStillTexture(fluid);
        if (texture == null)
            return;
        TextureAtlasSprite sprite = Minecraft.getInstance().getTextureAtlas(TextureAtlas.LOCATION_BLOCKS).apply(texture);

        int tint = ext.getTintColor(fluid);
        ClientLevel level = Minecraft.getInstance().level;
        if (level != null && tintPos != null && fluid.getFluid().isSame(Fluids.WATER))
            tint = 0xFF000000 | BiomeColors.getAverageWaterColor(level, tintPos);
        float a = ((tint >> 24) & 0xFF) / 255f;
        if (a <= 0f)
            a = 1f;
        float r = ((tint >> 16) & 0xFF) / 255f;
        float gr = ((tint >> 8) & 0xFF) / 255f;
        float b = (tint & 0xFF) / 255f;

        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
        RenderSystem.setShaderTexture(0, TextureAtlas.LOCATION_BLOCKS);
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);

        Matrix4f matrix = g.pose().last().pose();
        BufferBuilder buffer = Tesselator.getInstance().getBuilder();
        buffer.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);

        int bottom = y + height;
        for (int drawn = 0; drawn < fillPx; drawn += 16) {
            int tileH = Math.min(16, fillPx - drawn);
            int tileBottom = bottom - drawn;
            for (int dx = 0; dx < width; dx += 16) {
                int tileW = Math.min(16, width - dx);
                float u0 = sprite.getU0();
                float u1 = u0 + (sprite.getU1() - u0) * tileW / 16f;
                float v1 = sprite.getV1();
                float v0 = v1 - (sprite.getV1() - sprite.getV0()) * tileH / 16f;
                float left = x + dx;
                float right = left + tileW;
                float top = tileBottom - tileH;

                buffer.vertex(matrix, left, tileBottom, 0f).uv(u0, v1).color(r, gr, b, a).endVertex();
                buffer.vertex(matrix, right, tileBottom, 0f).uv(u1, v1).color(r, gr, b, a).endVertex();
                buffer.vertex(matrix, right, top, 0f).uv(u1, v0).color(r, gr, b, a).endVertex();
                buffer.vertex(matrix, left, top, 0f).uv(u0, v0).color(r, gr, b, a).endVertex();
            }
        }
        BufferUploader.drawWithShader(buffer.end());
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
    }
}
