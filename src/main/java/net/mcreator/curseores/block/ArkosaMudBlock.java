package net.mcreator.curseores.block;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.common.util.ForgeSoundType;
import net.minecraftforge.common.IPlantable;

import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.util.RandomSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import net.mcreator.curseores.procedures.ArkosaGrassToStoneProcedure;

public class ArkosaMudBlock extends Block {
	public ArkosaMudBlock() {
		super(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY)
				.sound(new ForgeSoundType(1.0f, 1.0f, () -> ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.stone.break")), () -> ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.mud.step")),
						() -> ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.stone.place")), () -> ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.mud.hit")),
						() -> ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.stone.fall"))))
				.strength(1.7f, 6f).requiresCorrectToolForDrops().randomTicks());
	}

	@Override
	public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
		return 15;
	}

	@Override
	public boolean canSustainPlant(BlockState state, BlockGetter world, BlockPos pos, Direction direction, IPlantable plantable) {
		return true;
	}

	@Override
	public void tick(BlockState blockstate, ServerLevel world, BlockPos pos, RandomSource random) {
		super.tick(blockstate, world, pos, random);
		int x = pos.getX();
		int y = pos.getY();
		int z = pos.getZ();
		ArkosaGrassToStoneProcedure.execute(world, x, y, z);
	}
}