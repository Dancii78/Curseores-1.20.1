package net.mcreator.curseores.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.SlabBlock;

public class PolishedThermoclineSlabBlock extends SlabBlock {
	public PolishedThermoclineSlabBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.STONE).strength(9f, 1200f).requiresCorrectToolForDrops());
	}
}