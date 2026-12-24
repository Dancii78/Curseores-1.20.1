package net.mcreator.curseores.client.item;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

import net.minecraftforge.client.model.BakedModelWrapper;
import net.minecraftforge.client.model.IQuadTransformer;
import net.minecraftforge.client.model.QuadTransformers;
import net.minecraftforge.client.model.data.ModelData;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class KoroitGlowItemModel extends BakedModelWrapper<BakedModel> {

	private static final Direction[] SIDES = Direction.values();
	private static final IQuadTransformer EMISSIVE = QuadTransformers.settingMaxEmissivity();

	private final BakedModel basePass;
	private final BakedModel glowPass;

	@SuppressWarnings("unchecked")
	public KoroitGlowItemModel(BakedModel original) {
		super(original);
		List<BakedQuad>[] base = new List[SIDES.length + 1];
		List<BakedQuad>[] glow = new List[SIDES.length + 1];
		RandomSource random = RandomSource.create(42L);
		for (int i = 0; i <= SIDES.length; i++) {
			Direction side = i < SIDES.length ? SIDES[i] : null;
			random.setSeed(42L);
			List<BakedQuad> baseList = new ArrayList<>();
			List<BakedQuad> glowList = new ArrayList<>();
			for (BakedQuad quad : original.getQuads(null, side, random)) {
				if (isGlowQuad(quad)) {
					glowList.add(EMISSIVE.process(quad));
				} else {
					baseList.add(quad);
				}
			}
			base[i] = baseList;
			glow[i] = glowList;
		}
		this.basePass = new Pass(original, base);
		this.glowPass = new Pass(original, glow);
	}

	/** A wrapper alapbol az eredeti modellt adna vissza, igy a render passek elvesznének. */
	@Override
	public BakedModel applyTransform(ItemDisplayContext context, PoseStack poseStack, boolean applyLeftHandTransform) {
		super.applyTransform(context, poseStack, applyLeftHandTransform);
		return this;
	}

	@Override
	public List<BakedModel> getRenderPasses(ItemStack stack, boolean fabulous) {
		return List.of(this.basePass, this.glowPass);
	}

	public static boolean isGlowQuad(BakedQuad quad) {
		ResourceLocation name = quad.getSprite().contents().name();
		return name.getPath().endsWith("_glow");
	}

	public static boolean hasGlowQuads(BakedModel model) {
		RandomSource random = RandomSource.create(42L);
		for (int i = 0; i <= SIDES.length; i++) {
			Direction side = i < SIDES.length ? SIDES[i] : null;
			random.setSeed(42L);
			for (BakedQuad quad : model.getQuads(null, side, random)) {
				if (isGlowQuad(quad)) {
					return true;
				}
			}
		}
		return false;
	}

	private static final class Pass extends BakedModelWrapper<BakedModel> {

		private final List<BakedQuad>[] quads;

		Pass(BakedModel original, List<BakedQuad>[] quads) {
			super(original);
			this.quads = quads;
		}

		private static int index(@Nullable Direction side) {
			return side == null ? SIDES.length : side.ordinal();
		}

		@Override
		public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, RandomSource rand) {
			return this.quads[index(side)];
		}

		@Override
		public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, RandomSource rand, ModelData data,
				@Nullable RenderType renderType) {
			return this.quads[index(side)];
		}

		@Override
		public List<BakedModel> getRenderPasses(ItemStack stack, boolean fabulous) {
			return List.of(this);
		}
	}
}
