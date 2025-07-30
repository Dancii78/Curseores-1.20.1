package net.mcreator.curseores.client.gui;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;

import net.mcreator.curseores.world.inventory.FluidMixerGUIMenu;
import net.mcreator.curseores.init.CurseoresModScreens;

import com.mojang.blaze3d.systems.RenderSystem;

public class FluidMixerGUIScreen extends AbstractContainerScreen<FluidMixerGUIMenu> implements CurseoresModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	Button button_pump;
	Button button_pump1;

	public FluidMixerGUIScreen(FluidMixerGUIMenu container, Inventory inventory, Component text) {
		super(container, inventory, text);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
		this.imageWidth = 176;
		this.imageHeight = 186;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		menuStateUpdateActive = false;
	}

	private static final ResourceLocation texture = ResourceLocation.parse("curseores:textures/screens/fluid_mixer_gui.png");

	@Override
	public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
		this.renderBackground(guiGraphics);
		super.render(guiGraphics, mouseX, mouseY, partialTicks);
		this.renderTooltip(guiGraphics, mouseX, mouseY);
	}

	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		guiGraphics.blit(texture, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
		guiGraphics.blit(ResourceLocation.parse("curseores:textures/screens/fluid_mixergui.png"), this.leftPos + 0, this.topPos + 0, 0, 0, 176, 186, 176, 186);
		RenderSystem.disableBlend();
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
		guiGraphics.drawString(this.font, Component.translatable("gui.curseores.fluid_mixer_gui.label_fluid_mixer"), 8, 6, -1509902, false);
		guiGraphics.drawString(this.font, Component.translatable("gui.curseores.fluid_mixer_gui.label_inventory"), 8, 94, -1509902, false);
	}

	@Override
	public void init() {
		super.init();
		button_pump = Button.builder(Component.translatable("gui.curseores.fluid_mixer_gui.button_pump"), e -> {
		}).bounds(this.leftPos + 65, this.topPos + 71, 28, 20).build();
		this.addRenderableWidget(button_pump);
		button_pump1 = Button.builder(Component.translatable("gui.curseores.fluid_mixer_gui.button_pump1"), e -> {
		}).bounds(this.leftPos + 11, this.topPos + 71, 28, 20).build();
		this.addRenderableWidget(button_pump1);
	}
}