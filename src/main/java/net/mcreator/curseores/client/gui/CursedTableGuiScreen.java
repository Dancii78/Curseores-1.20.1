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
import net.mcreator.curseores.world.inventory.CursedTableGuiMenu;
import net.mcreator.curseores.block.entity.CursedTableBlockEntity;
import net.mcreator.curseores.init.CurseoresModScreens;

import java.util.List;

public class CursedTableGuiScreen extends AbstractContainerScreen<CursedTableGuiMenu> implements CurseoresModScreens.ScreenAccessor {
    private final Level world;
    private final int x, y, z;
    private final Player entity;
    private final CursedTableBlockEntity blockEntity;
    private boolean menuStateUpdateActive = false;

    private static final ResourceLocation texture = ResourceLocation.parse("curseores:textures/screens/cursed_table_gui.png");

    private float displayedFluid = 0;
    private static final float LERP_SPEED = 0.08f;

    public CursedTableGuiScreen(CursedTableGuiMenu container, Inventory inventory, Component text) {
        super(container, inventory, text);
        this.world = container.world;
        this.x = container.x;
        this.y = container.y;
        this.z = container.z;
        this.entity = container.entity;
        this.blockEntity = (container.blockEntity != null) ? container.blockEntity : null;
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
        this.renderTooltip(guiGraphics, mouseX, mouseY); // <- Ez hiányzott korábban
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        guiGraphics.blit(texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight);
        guiGraphics.blit(ResourceLocation.parse("curseores:textures/screens/cursedtablegui.png"),
                this.leftPos, this.topPos, 0, 0, 176, 166, 176, 166);

        if (blockEntity != null) {
            FluidStack fluid = blockEntity.getFluidTank().getFluid();
            float target = fluid.getAmount();
            displayedFluid = smoothStep(displayedFluid, target, LERP_SPEED);

            renderFluidTank(guiGraphics, fluid, displayedFluid, blockEntity.getFluidTank().getCapacity(),
                    this.leftPos + 8, this.topPos + 20, 16, 48);
        }

        RenderSystem.disableBlend();
    }

    private void renderFluidTank(GuiGraphics guiGraphics, FluidStack fluid, float displayedAmount, int capacity, int x, int y, int width, int height) {
        if (!fluid.isEmpty()) {
            int scaledHeight = (int) Math.ceil(displayedAmount * (height / (float) capacity));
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
                    guiGraphics.blit(x, y + (height - scaledHeight) + dy + 1, 0, width, drawHeight, sprite);
                }

                RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
            }
        }
    }

    private void renderFluidTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        int tankX = leftPos + 8;
        int tankY = topPos + 21;
        int tankWidth = 16;
        int tankHeight = 48;

        if (mouseX >= tankX && mouseX <= tankX + tankWidth && mouseY >= tankY && mouseY <= tankY + tankHeight) {
            if (blockEntity != null) {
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
    }

    private float smoothStep(float start, float end, float deltaTime) {
        float t = 1.0f - (float) Math.pow(1.0f - deltaTime, 3.5);
        return start + (end - start) * (t * 0.1f);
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
                Component.translatable("gui.curseores.cursed_table_gui.label_inventory"),
                8, 74, -1509902, false);
        guiGraphics.drawString(this.font,
                Component.translatable("gui.curseores.cursed_table_gui.label_cursed_table"),
                8, 6, -1509902, false);
    }

    @Override
    public void init() {
        super.init();
    }
}

