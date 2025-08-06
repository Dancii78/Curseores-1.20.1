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

    private float displayedFluid = 0;

    public EngineerWorktableGUIScreen(EngineerWorktableGUIMenu container, Inventory inventory, Component text) {
        super(container, inventory, text);
        this.world = container.world;
        this.x = container.x;
        this.y = container.y;
        this.z = container.z;
        this.entity = container.entity;
        this.blockEntity = container.blockEntity;
        this.imageWidth = 176;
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
        renderFluidTooltip(guiGraphics, mouseX, mouseY);
        this.renderTooltip(guiGraphics, mouseX, mouseY); // <- EZ a sor biztosítja az item tooltipet
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        guiGraphics.blit(texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight);
        guiGraphics.blit(ResourceLocation.parse("curseores:textures/screens/engineering_worktable_gui.png"),
                this.leftPos, this.topPos, 0, 0, 176, 166, 176, 166);

        FluidStack fluid = blockEntity.getFluidTank().getFluid();
        if (!fluid.isEmpty()) {
            int tankX = leftPos + 8;
            int tankY = topPos + 21;
            int tankWidth = 16;
            int tankHeight = 48;

            float target = fluid.getAmount();
            int capacity = blockEntity.getFluidTank().getCapacity();
            displayedFluid = smoothStep(displayedFluid, target, 0.08f);

            int scaledHeight = (int) Math.ceil(displayedFluid * (tankHeight / (float) capacity));
            if (scaledHeight > 0) {
                TextureAtlasSprite sprite = this.minecraft.getTextureAtlas(TextureAtlas.LOCATION_BLOCKS)
                        .apply(IClientFluidTypeExtensions.of(fluid.getFluid()).getStillTexture());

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

    private float smoothStep(float start, float end, float deltaTime) {
        float t = 1.0f - (float) Math.pow(1.0f - deltaTime, 3.5);
        return start + (end - start) * (t * 0.1f);
    }
}
