package net.mcreator.curseores.worldgen;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.TemplateStructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockIgnoreProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.JigsawReplacementProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

import com.google.common.collect.ImmutableList;

/**
 * Egy meglevo NBT sziklat tesz le. A sablon jigsaw blokkja (alul kozepen) a forgatasi pivot es egyben
 * a lehelyezesi pont, a jigsaw blokk a final_state-jere cserelodik (ahogy a regi jigsaw pool-ban is).
 */
public class RockTemplatePiece extends TemplateStructurePiece {
	private final Rotation rotation;
	private final Mirror mirror;
	private final BlockPos pivot;

	public RockTemplatePiece(StructureTemplateManager manager, ResourceLocation template, BlockPos pos, Rotation rotation, Mirror mirror, BlockPos pivot) {
		super(OceanRocksRegistry.ROCK_TEMPLATE_PIECE.get(), 0, manager, template, template.toString(), settings(rotation, mirror, pivot), pos);
		this.rotation = rotation;
		this.mirror = mirror;
		this.pivot = pivot;
	}

	public RockTemplatePiece(StructureTemplateManager manager, CompoundTag tag) {
		super(OceanRocksRegistry.ROCK_TEMPLATE_PIECE.get(), tag, manager, id -> settings(Rotation.valueOf(tag.getString("Rot")), Mirror.valueOf(tag.getString("Mirror")),
				new BlockPos(tag.getInt("PivX"), tag.getInt("PivY"), tag.getInt("PivZ"))));
		this.rotation = Rotation.valueOf(tag.getString("Rot"));
		this.mirror = Mirror.valueOf(tag.getString("Mirror"));
		this.pivot = new BlockPos(tag.getInt("PivX"), tag.getInt("PivY"), tag.getInt("PivZ"));
	}

	private static StructurePlaceSettings settings(Rotation rotation, Mirror mirror, BlockPos pivot) {
		return new StructurePlaceSettings().setRotation(rotation).setMirror(mirror).setRotationPivot(pivot).setIgnoreEntities(true)
				.addProcessor(new BlockIgnoreProcessor(ImmutableList.of(Blocks.STRUCTURE_BLOCK))).addProcessor(JigsawReplacementProcessor.INSTANCE);
	}

	@Override
	protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
		super.addAdditionalSaveData(context, tag);
		tag.putString("Rot", rotation.name());
		tag.putString("Mirror", mirror.name());
		tag.putInt("PivX", pivot.getX());
		tag.putInt("PivY", pivot.getY());
		tag.putInt("PivZ", pivot.getZ());
	}

	@Override
	protected void handleDataMarker(String marker, BlockPos pos, ServerLevelAccessor level, RandomSource random, BoundingBox box) {
	}
}
