package net.mcreator.curseores.block;

import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.LiquidBlock;

import net.mcreator.curseores.init.CurseoresModFluids;

public class SolshadeEssenceBlock extends LiquidBlock {
	public SolshadeEssenceBlock() {
		super(() -> CurseoresModFluids.SOLSHADE_ESSENCE.get(), BlockBehaviour.Properties.of().mapColor(MapColor.WATER).strength(100f).noCollission().noLootTable().liquid().pushReaction(PushReaction.DESTROY).sound(SoundType.EMPTY).replaceable());
	}
}