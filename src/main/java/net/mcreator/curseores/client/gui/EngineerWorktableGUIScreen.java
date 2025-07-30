package net.mcreator.curseores.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.fluids.FluidStack;

import net.mcreator.curseores.world.inventory.EngineerWorktableGUIMenu;
import net.mcreator.curseores.block.entity.EngineeringWorktableBlockEntity;
import net.mcreator.curseores.init.CurseoresModScreens;

import java.util.List;

public class EngineerWorktableGUIScreen extends AbstractContainerScreen<EngineerWorktableGUIMenu> implements CurseoresModScreens.ScreenAccessor {
    private final Level world;
    private final int x, y, z;
    private final Player entity;
    private final EngineeringWorktableBlockEntity blockEntity;
    private boolean menuStateUpdateActive = false;

    private static final ResourceLocation texture = ResourceLocation.parse("curseores:textures/screens/engineer_worktable_gui.png");

    public EngineerWorktableGUIScreen(EngineerWorktableGUIMenu container, Inventory inventory, Component text) {
        super(container, inventory, text);
        this.world       = container.world;
        this.x           = container.x;
        this.y           = container.y;
        this.z           = container.z;
        this.entity      = container.entity;
        this.blockEntity = container.blockEntity;
        this.imageWidth  = 176;
        this.imageHeight = 166;
    }

    @Override
    public void updateMenuState(int elementType, String name, Object elementState) {
        menuStateUpdateActive = true;
        menuStateUpdateActive = false;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, partialTicks);
        // Custom fluid tooltip at the end
        renderFluidTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
        // Blending setup
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        // Background textures
        guiGraphics.blit(texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight);
        guiGraphics.blit(ResourceLocation.parse("curseores:textures/screens/engineering_worktable_gui.png"),
            this.leftPos, this.topPos, 0, 0, 176, 166, 176, 166);

        // --- Fluid render (TANK: (8,21)-(23,68), size: 16x48 px) ---
        FluidStack fluid = blockEntity.getFluidTank().getFluid();
        if (!fluid.isEmpty()) {
            int tankX = leftPos + 8;
            int tankY = topPos + 21;
            int tankWidth = 16;
            int tankHeight = 48;

            int amount = fluid.getAmount();
            int capacity = blockEntity.getFluidTank().getCapacity();
            int scaledHeight = (int) Math.ceil(Math.min(amount, capacity) * (tankHeight / (float) capacity));
            if (scaledHeight > 0) {
                TextureAtlasSprite sprite = this.minecraft.getTextureAtlas(TextureAtlas.LOCATION_BLOCKS)
                    .apply(IClientFluidTypeExtensions.of(fluid.getFluid()).getStillTexture());

                // If rendering water, tint according to biome color
                if (fluid.getFluid() == Fluids.WATER) {
                    BlockPos pos = new BlockPos(x, y, z);
                    Biome biome = world.getBiome(pos).value();
                    BiomeSpecialEffects effects = biome.getSpecialEffects();
                    int waterColor = effects.getWaterColor();
                    float r = ((waterColor >> 16) & 0xFF) / 255f;
                    float g = ((waterColor >> 8) & 0xFF) / 255f;
                    float b = (waterColor & 0xFF) / 255f;
                    RenderSystem.setShaderColor(r, g, b, 1f);
                }

                // Draw fluid by tiling sprite segments
                for (int dy = 0; dy < scaledHeight; dy += 16) {
                    int drawHeight = Math.min(16, scaledHeight - dy);
                    guiGraphics.blit(
                        tankX,
                        tankY + (tankHeight - scaledHeight) + dy,
                        0,
                        tankWidth,
                        drawHeight,
                        sprite
                    );
                }

                // Reset tint to white
                RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
            }
        }

        RenderSystem.disableBlend();
    }

    private void renderFluidTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        int tankX = leftPos + 8;
        int tankY = topPos + 21;
        int tankWidth = 16;
        int tankHeight = 48;

        if (mouseX >= tankX && mouseX <= tankX + tankWidth && mouseY >= tankY && mouseY <= tankY + tankHeight) {
            FluidStack fluid = blockEntity.getFluidTank().getFluid();
            List<FormattedCharSequence> tooltip;
            if (!fluid.isEmpty()) {
                String name = fluid.getDisplayName().getString();
                String amount = fluid.getAmount() + " / " + blockEntity.getFluidTank().getCapacity() + " mB";
                tooltip = List.of(
                    Component.literal(name).getVisualOrderText(),
                    Component.literal(amount).getVisualOrderText()
                );
            } else {
                tooltip = List.of(Component.literal("Empty").getVisualOrderText());
            }
            guiGraphics.renderTooltip(this.font, tooltip, mouseX, mouseY);
        }
    }

    @Override
    public boolean keyPressed(int key, int b, int c) {
        if (key == 256) {
            this.minecraft.player.closeContainer();
            return true;
        }
        return super.keyPressed(key, b, c);
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        guiGraphics.drawString(this.font,
          Component.translatable("gui.curseores.engineer_worktable_gui.label_inventory"),
          8, 74, -12829636, false
        );
        guiGraphics.drawString(this.font,
          Component.translatable("gui.curseores.engineer_worktable_gui.label_engineering_worktable"),
          8, 6, -12829636, false
        );
    }

    @Override
    public void init() {
        super.init();
    }
}