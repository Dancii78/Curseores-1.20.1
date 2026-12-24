package net.mcreator.curseores.ability;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.client.model.BakedModelWrapper;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;


import java.util.Map;

/** Animated model while the ability is active, and a cooldown ring on the hotbar. */
@Mod.EventBusSubscriber(modid = "curseores", bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class StellantisAbilityClient {
	private static final int RING = 22;

	@SubscribeEvent
	public static void swapModels(ModelEvent.ModifyBakingResult event) {
		Map<ResourceLocation, BakedModel> models = event.getModels();
		for (String type : new String[]{"sword", "pickaxe", "axe", "shovel"}) {
			ModelResourceLocation normal = new ModelResourceLocation("curseores", "stellantis_" + type, "inventory");
			BakedModel base = models.get(normal);
			BakedModel animated = models.get(new ModelResourceLocation("curseores", "stellantis_" + type + "_animated", "inventory"));
			if (base != null && animated != null)
				models.put(normal, new SwitchingModel(base, animated));
		}
	}

	private static class SwitchingModel extends BakedModelWrapper<BakedModel> {
		private final ItemOverrides overrides;

		SwitchingModel(BakedModel base, BakedModel animated) {
			super(base);
			this.overrides = new ItemOverrides() {
				@Override
				public BakedModel resolve(BakedModel model, ItemStack stack, ClientLevel level, LivingEntity entity, int seed) {
					boolean active = stack.hasTag() && stack.getTag().getBoolean(StellantisAbility.TAG_ACTIVE);
					return active ? animated : base;
				}
			};
		}

		@Override
		public ItemOverrides getOverrides() {
			return overrides;
		}
	}

	/** Ring colour at a point of the circle (0-1): the greens of the sword texture, dark to light. */
	private static int shade(double at) {
		int from = at < 0.5 ? 0x387F7B : 0x67BBB6;
		int to = at < 0.5 ? 0x67BBB6 : 0xA5DBA8;
		double t = at < 0.5 ? at * 2 : at * 2 - 1;
		int color = 0xFF000000;
		for (int bit = 0; bit <= 16; bit += 8) {
			int a = from >> bit & 0xFF, b = to >> bit & 0xFF;
			color |= (int) Math.round(a + (b - a) * t) << bit;
		}
		return color;
	}

	/** A ring around the selected hotbar slot that fills up clockwise during the held tool's cooldown. */
	@SubscribeEvent
	public static void overlays(RegisterGuiOverlaysEvent event) {
		event.registerAbove(VanillaGuiOverlay.HOTBAR.id(), "stellantis_cooldown", (gui, graphics, partialTick, screenWidth, screenHeight) -> {
			Minecraft mc = Minecraft.getInstance();
			if (mc.options.hideGui || mc.level == null || mc.player == null || mc.player.isSpectator())
				return;
			ItemStack stack = mc.player.getMainHandItem();
			if (StellantisAbility.toolType(stack) == null || !stack.hasTag())
				return;
			float left = stack.getTag().getLong(StellantisAbility.TAG_CD_UNTIL) - mc.level.getGameTime() - partialTick;
			// hidden while the ability itself is still running
			if (left <= 0 || stack.getTag().getBoolean(StellantisAbility.TAG_ACTIVE))
				return;
			float progress = 1 - Math.min(left / StellantisAbility.COOLDOWN, 1);
			// the 16x16 item of the selected slot; the ring is 2 px wide with a 1 px gap around it
			int x = screenWidth / 2 - 90 + mc.player.getInventory().selected * 20 + 2;
			int y = screenHeight - 19;
			for (int px = 0; px < RING; px++) {
				for (int py = 0; py < RING; py++) {
					if (px >= 2 && px < RING - 2 && py >= 2 && py < RING - 2)
						continue;
					double angle = Math.atan2(px + 0.5 - RING / 2.0, RING / 2.0 - py - 0.5) / (2 * Math.PI);
					if (angle < 0)
						angle += 1;
					graphics.fill(x - 3 + px, y - 3 + py, x - 2 + px, y - 2 + py, angle < progress ? shade(angle) : 0xFF303030);
				}
			}
		});
	}
}
