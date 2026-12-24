package net.mcreator.curseores.worldgen;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.eventbus.api.IEventBus;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacementType;

import net.mcreator.curseores.CurseoresMod;

/**
 * Az ocean sziklaklaszterekhez tartozo egyedi registry-k:
 * structure tipus, structure placement tipus es ket structure piece tipus.
 * A register(bus) hivasa a CurseoresMod "mod init" user code blokkjaban van.
 */
public final class OceanRocksRegistry {
	public static final DeferredRegister<StructureType<?>> STRUCTURE_TYPES = DeferredRegister.create(Registries.STRUCTURE_TYPE, CurseoresMod.MODID);
	public static final DeferredRegister<StructurePlacementType<?>> PLACEMENT_TYPES = DeferredRegister.create(Registries.STRUCTURE_PLACEMENT, CurseoresMod.MODID);
	public static final DeferredRegister<StructurePieceType> PIECE_TYPES = DeferredRegister.create(Registries.STRUCTURE_PIECE, CurseoresMod.MODID);

	/** "curseores:rock_cluster" */
	public static final RegistryObject<StructureType<RockClusterStructure>> ROCK_CLUSTER = STRUCTURE_TYPES.register("rock_cluster", () -> () -> RockClusterStructure.CODEC);
	/** "curseores:noise_spread" */
	public static final RegistryObject<StructurePlacementType<NoiseSpreadPlacement>> NOISE_SPREAD = PLACEMENT_TYPES.register("noise_spread", () -> () -> NoiseSpreadPlacement.CODEC);
	public static final RegistryObject<StructurePieceType> ROCK_TEMPLATE_PIECE = PIECE_TYPES.register("rock_template", () -> (StructurePieceType.StructureTemplateType) RockTemplatePiece::new);
	public static final RegistryObject<StructurePieceType> ROCK_PROCEDURAL_PIECE = PIECE_TYPES.register("rock_procedural", () -> (StructurePieceType.ContextlessType) ProceduralRockPiece::new);

	private OceanRocksRegistry() {
	}

	public static void register(IEventBus bus) {
		STRUCTURE_TYPES.register(bus);
		PLACEMENT_TYPES.register(bus);
		PIECE_TYPES.register(bus);
	}
}
