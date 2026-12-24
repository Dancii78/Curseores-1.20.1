package net.mcreator.curseores.block;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.templates.FluidTank;
import net.minecraftforge.fml.common.Mod;

import net.mcreator.curseores.CurseoresMod;
import net.mcreator.curseores.block.entity.FluidMixerBlockEntity;
import net.mcreator.curseores.init.CurseoresModBlockEntities;

/**
 * Draws the fluids of the Fluid Mixer inside the three glass tanks of the block model.
 * The coordinates below are for the model's default orientation (middle tank on the WEST side);
 * the whole drawing is rotated with the block's FACING.
 *   tank A = left tank  (north in the default orientation) - input
 *   tank B = right tank (south in the default orientation) - input
 *   tank C = middle tank (west in the default orientation) - output
 */
@Mod.EventBusSubscriber(modid = CurseoresMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class FluidMixerBlockRenderer implements BlockEntityRenderer<FluidMixerBlockEntity> {

    // Tank footprints {minX, minZ, maxX, maxZ} in model pixels (1 block = 16). The tanks are y 4..12.
    private static final float[] TANK_A = {5f, 2f, 11f, 4f};
    private static final float[] TANK_B = {5f, 12f, 11f, 14f};
    private static final float[] TANK_C = {2f, 5f, 4f, 11f};

    private static final float INSET = 0.1f;        // gap between the glass wall and the fluid
    private static final float Y_BOTTOM = 4.1f;     // fluid floor
    private static final float MAX_HEIGHT = 7.8f;   // full tank = 4.1 .. 11.9

    public FluidMixerBlockRenderer(BlockEntityRendererProvider.Context context) {
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(CurseoresModBlockEntities.FLUID_MIXER.get(), FluidMixerBlockRenderer::new);
    }

    @Override
    public void render(FluidMixerBlockEntity be, float partialTick, PoseStack poseStack, MultiBufferSource buffers, int light, int overlay) {
        FluidTank a = be.getTankA();
        FluidTank b = be.getTankB();
        FluidTank c = be.getTankC();
        if (a.isEmpty() && b.isEmpty() && c.isEmpty())
            return;

        BlockState state = be.getBlockState();
        Direction facing = state.hasProperty(FluidMixerBlock.FACING) ? state.getValue(FluidMixerBlock.FACING) : Direction.WEST;
        // clockwise rotation (seen from above) from the default orientation (WEST)
        float yRot = (facing.toYRot() - 90f + 360f) % 360f;

        poseStack.pushPose();
        poseStack.translate(0.5, 0, 0.5);
        poseStack.mulPose(Axis.YP.rotationDegrees(-yRot));
        poseStack.translate(-0.5, 0, -0.5);

        renderTank(be, a, TANK_A, poseStack, buffers, light);
        renderTank(be, b, TANK_B, poseStack, buffers, light);
        renderTank(be, c, TANK_C, poseStack, buffers, light);

        poseStack.popPose();
    }

    private void renderTank(FluidMixerBlockEntity be, FluidTank tank, float[] box, PoseStack poseStack, MultiBufferSource buffers, int light) {
        FluidStack fluid = tank.getFluid();
        if (fluid.isEmpty() || tank.getCapacity() <= 0)
            return;

        IClientFluidTypeExtensions ext = IClientFluidTypeExtensions.of(fluid.getFluid());
        ResourceLocation texture = ext.getStillTexture(fluid);
        if (texture == null)
            return;
        TextureAtlasSprite sprite = Minecraft.getInstance().getTextureAtlas(TextureAtlas.LOCATION_BLOCKS).apply(texture);

        int tint = ext.getTintColor(fluid);
        ClientLevel level = Minecraft.getInstance().level;
        if (level != null && fluid.getFluid().isSame(Fluids.WATER))
            tint = 0xFF000000 | BiomeColors.getAverageWaterColor(level, be.getBlockPos());
        float a = ((tint >> 24) & 0xFF) / 255f;
        if (a <= 0f)
            a = 1f;
        float r = ((tint >> 16) & 0xFF) / 255f;
        float g = ((tint >> 8) & 0xFF) / 255f;
        float b = (tint & 0xFF) / 255f;

        // Glowing fluids (lava-like) are drawn at least at their own light level.
        int lum = fluid.getFluid().getFluidType().getLightLevel(fluid);
        int packedLight = lum > 0 ? LightTexture.pack(Math.max(lum, LightTexture.block(light)), LightTexture.sky(light)) : light;

        float fraction = Math.min(1f, (float) fluid.getAmount() / tank.getCapacity());
        float height = Math.max(0.3f, fraction * MAX_HEIGHT);

        float x0 = (box[0] + INSET) / 16f;
        float z0 = (box[1] + INSET) / 16f;
        float x1 = (box[2] - INSET) / 16f;
        float z1 = (box[3] - INSET) / 16f;
        float y0 = Y_BOTTOM / 16f;
        float y1 = (Y_BOTTOM + height) / 16f;

        float wx = x1 - x0;   // size in blocks
        float wz = z1 - z0;
        float hBlocks = y1 - y0;

        float uA = sprite.getU0();
        float uSpan = sprite.getU1() - uA;
        float vA = sprite.getV0();
        float vSpan = sprite.getV1() - vA;
        float vBottom = sprite.getV1();
        float vTop = vBottom - vSpan * hBlocks;

        VertexConsumer vc = buffers.getBuffer(RenderType.translucent());
        PoseStack.Pose pose = poseStack.last();

        // Top (+Y)
        quad(vc, pose, r, g, b, a, packedLight, 0, 1, 0,
                x0, y1, z0, uA, vA,
                x0, y1, z1, uA, vA + vSpan * wz,
                x1, y1, z1, uA + uSpan * wx, vA + vSpan * wz,
                x1, y1, z0, uA + uSpan * wx, vA);
        // North (-Z)
        quad(vc, pose, r, g, b, a, packedLight, 0, 0, -1,
                x1, y1, z0, uA, vTop,
                x1, y0, z0, uA, vBottom,
                x0, y0, z0, uA + uSpan * wx, vBottom,
                x0, y1, z0, uA + uSpan * wx, vTop);
        // South (+Z)
        quad(vc, pose, r, g, b, a, packedLight, 0, 0, 1,
                x0, y1, z1, uA, vTop,
                x0, y0, z1, uA, vBottom,
                x1, y0, z1, uA + uSpan * wx, vBottom,
                x1, y1, z1, uA + uSpan * wx, vTop);
        // West (-X)
        quad(vc, pose, r, g, b, a, packedLight, -1, 0, 0,
                x0, y1, z0, uA, vTop,
                x0, y0, z0, uA, vBottom,
                x0, y0, z1, uA + uSpan * wz, vBottom,
                x0, y1, z1, uA + uSpan * wz, vTop);
        // East (+X)
        quad(vc, pose, r, g, b, a, packedLight, 1, 0, 0,
                x1, y1, z1, uA, vTop,
                x1, y0, z1, uA, vBottom,
                x1, y0, z0, uA + uSpan * wz, vBottom,
                x1, y1, z0, uA + uSpan * wz, vTop);
    }

    private static void quad(VertexConsumer vc, PoseStack.Pose pose, float r, float g, float b, float a, int light, float nx, float ny, float nz,
                             float ax, float ay, float az, float au, float av,
                             float bx, float by, float bz, float bu, float bv,
                             float cx, float cy, float cz, float cu, float cv,
                             float dx, float dy, float dz, float du, float dv) {
        vertex(vc, pose, ax, ay, az, au, av, r, g, b, a, light, nx, ny, nz);
        vertex(vc, pose, bx, by, bz, bu, bv, r, g, b, a, light, nx, ny, nz);
        vertex(vc, pose, cx, cy, cz, cu, cv, r, g, b, a, light, nx, ny, nz);
        vertex(vc, pose, dx, dy, dz, du, dv, r, g, b, a, light, nx, ny, nz);
    }

    private static void vertex(VertexConsumer vc, PoseStack.Pose pose, float x, float y, float z, float u, float v,
                               float r, float g, float b, float a, int light, float nx, float ny, float nz) {
        vc.vertex(pose.pose(), x, y, z).color(r, g, b, a).uv(u, v).uv2(light).normal(pose.normal(), nx, ny, nz).endVertex();
    }
}
