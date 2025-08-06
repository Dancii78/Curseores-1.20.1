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

import net.mcreator.curseores.block.entity.FluidMixerBlockEntity;
import net.mcreator.curseores.client.gui.util.FluidAnimationRenderer;
import net.mcreator.curseores.world.inventory.FluidMixerGUIMenu;
import net.mcreator.curseores.init.CurseoresModScreens;

import java.util.List;

public class FluidMixerGUIScreen extends AbstractContainerScreen<FluidMixerGUIMenu> implements CurseoresModScreens.ScreenAccessor {
    private final Level world;
    private final int x, y, z;
    private final Player entity;
    private final FluidMixerBlockEntity blockEntity;
    private boolean menuStateUpdateActive = false;

    private static final ResourceLocation texture = ResourceLocation.parse("curseores:textures/screens/fluid_mixer_gui.png");

    private float displayedFluidA = 0;
    private float displayedFluidB = 0;
    private float displayedFluidC = 0;
    private static final float LERP_SPEED = 0.1f;

    private final FluidAnimationRenderer fluidAnim = new FluidAnimationRenderer();

    public FluidMixerGUIScreen(FluidMixerGUIMenu container, Inventory inventory, Component text) {
        super(container, inventory, text);
        this.world = container.world;
        this.x = container.x;
        this.y = container.y;
        this.z = container.z;
        this.entity = container.entity;
        this.blockEntity = container.getBlockEntity();
        this.imageWidth = 176;
        this.imageHeight = 215;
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

        if (blockEntity != null) {
            drawFluidTooltip(guiGraphics, blockEntity.getTankA().getFluid(), 6000, mouseX, mouseY, 44, 16, 16, 48);
            drawFluidTooltip(guiGraphics, blockEntity.getTankB().getFluid(), 6000, mouseX, mouseY, 44, 70, 16, 48);
            drawFluidTooltip(guiGraphics, blockEntity.getTankC().getFluid(), 8000, mouseX, mouseY, 134, 34, 16, 64);
        }

        // 🔧 EZ HIÁNYZOTT – item tooltipek kirajzolása
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        guiGraphics.blit(texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight);
        guiGraphics.blit(ResourceLocation.parse("curseores:textures/screens/fluid_mixergui.png"),
                this.leftPos, this.topPos, 0, 0, 176, 215, 176, 215);

        if (blockEntity != null) {
            float targetA = blockEntity.getTankA().getFluidAmount();
            float targetB = blockEntity.getTankB().getFluidAmount();
            float targetC = blockEntity.getTankC().getFluidAmount();

            displayedFluidA = smoothStep(displayedFluidA, targetA, 0.08f);
            displayedFluidB = smoothStep(displayedFluidB, targetB, 0.08f);
            displayedFluidC = smoothStep(displayedFluidC, targetC, 0.08f);

            renderFluidTank(guiGraphics, blockEntity.getTankA().getFluid(), displayedFluidA, 6000, this.leftPos + 44, this.topPos + 16, 16, 48);
            renderFluidTank(guiGraphics, blockEntity.getTankB().getFluid(), displayedFluidB, 6000, this.leftPos + 44, this.topPos + 70, 16, 48);
            renderFluidTank(guiGraphics, blockEntity.getTankC().getFluid(), displayedFluidC, 8000, this.leftPos + 134, this.topPos + 34, 16, 64);

            if (menu.menuState.getOrDefault("play_anim", false).equals(true)) {
                fluidAnim.trigger();
                menu.menuState.put("play_anim", false);
            }

            fluidAnim.render(guiGraphics, this.leftPos, this.topPos);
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
                    BlockPos pos = new BlockPos(this.x, this.y, this.z);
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

    private void drawFluidTooltip(GuiGraphics guiGraphics, FluidStack fluid, int capacity, int mouseX, int mouseY, int tankX, int tankY, int width, int height) {
        if (mouseX >= this.leftPos + tankX && mouseX <= this.leftPos + tankX + width &&
            mouseY >= this.topPos + tankY && mouseY <= this.topPos + tankY + height) {

            String name = !fluid.isEmpty() ? fluid.getDisplayName().getString() : "Empty";
            String amount = fluid.getAmount() + " / " + capacity + " mB";
            List<FormattedCharSequence> tooltip = List.of(
                    Component.literal(name).getVisualOrderText(),
                    Component.literal(amount).getVisualOrderText()
            );

            guiGraphics.renderTooltip(this.font, tooltip, mouseX, mouseY);
        }
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        guiGraphics.drawString(this.font, Component.translatable("gui.curseores.fluid_mixer_gui.label_fluid_mixer"), 8, 5, -1509902, false);
        guiGraphics.drawString(this.font, Component.translatable("gui.curseores.fluid_mixer_gui.label_inventory"), 8, 123, -1509902, false);
    }

    @Override
    public boolean keyPressed(int key, int b, int c) {
        if (key == 256) {
            this.minecraft.player.closeContainer();
            return true;
        }
        return super.keyPressed(key, b, c);
    }

    private float lerp(float start, float end, float speed, float deltaTime) {
        return start + (end - start) * speed * deltaTime;
    }

    private float smoothStep(float start, float end, float deltaTime) {
        float t = 1.0f - (float) Math.pow(1.0f - deltaTime, 3.5);
        return start + (end - start) * (t * 0.1f);
    }
}

