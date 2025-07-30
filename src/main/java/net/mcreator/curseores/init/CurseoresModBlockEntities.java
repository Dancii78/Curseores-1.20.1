/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.curseores.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Block;

import net.mcreator.curseores.block.entity.FluidMixerBlockEntity;
import net.mcreator.curseores.block.entity.EngineeringWorktableBlockEntity;
import net.mcreator.curseores.block.entity.CursedTableBlockEntity;
import net.mcreator.curseores.CurseoresMod;

public class CurseoresModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, CurseoresMod.MODID);
	public static final RegistryObject<BlockEntityType<CursedTableBlockEntity>> CURSED_TABLE = register("cursed_table", CurseoresModBlocks.CURSED_TABLE, CursedTableBlockEntity::new);
	public static final RegistryObject<BlockEntityType<EngineeringWorktableBlockEntity>> ENGINEERING_WORKTABLE = register("engineering_worktable", CurseoresModBlocks.ENGINEERING_WORKTABLE, EngineeringWorktableBlockEntity::new);
	public static final RegistryObject<BlockEntityType<FluidMixerBlockEntity>> FLUID_MIXER = register("fluid_mixer", CurseoresModBlocks.FLUID_MIXER, FluidMixerBlockEntity::new);

	// Start of user code block custom block entities
	// End of user code block custom block entities
	private static <T extends BlockEntity> RegistryObject<BlockEntityType<T>> register(String registryname, RegistryObject<Block> block, BlockEntityType.BlockEntitySupplier<T> supplier) {
		return REGISTRY.register(registryname, () -> BlockEntityType.Builder.of(supplier, block.get()).build(null));
	}
}