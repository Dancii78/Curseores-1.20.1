package net.mcreator.curseores.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.SoundType;

public class TenoriteWallBlock extends WallBlock {
	public TenoriteWallBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.STONE).strength(7.5f, 1f).requiresCorrectToolForDrops().noOcclusion().isRedstoneConductor((bs, br, bp) -> false).forceSolidOn());
	}
}