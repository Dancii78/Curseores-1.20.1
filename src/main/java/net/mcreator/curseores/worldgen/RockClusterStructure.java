package net.mcreator.curseores.worldgen;

import net.minecraft.core.BlockPos;
import net.minecraft.core.QuartPos;
import net.minecraft.core.Vec3i;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePiecesBuilder;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

import net.mcreator.curseores.CurseoresMod;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * "curseores:rock_cluster" - egy ocean-beli sziklacsoport. Egy chunk kozeppontja korul tobb szikla kerul
 * le az ocean aljara, csoportokban (nagy, kozepes, kicsi, szigetek), meglevo NBT-kbol es/vagy procedurális sziklakbol.
 *
 * Csak akkor generalodik, ha a kozeppont korul (biome_check_radius) minden mintavett pont a structure
 * "biomes" listajaban van, vagyis az ocean belsejeben, parttol es mas biome-tol tavol.
 */
public class RockClusterStructure extends Structure {
	public record Rock(ResourceLocation template, int weight) {
		public static final Codec<Rock> CODEC = RecordCodecBuilder.create(i -> i.group(ResourceLocation.CODEC.fieldOf("template").forGetter(Rock::template),
				Codec.intRange(1, 1000).optionalFieldOf("weight", 1).forGetter(Rock::weight)).apply(i, Rock::new));
	}

	public record Procedural(int weight, Block block, Block accent, float accentChance, int minRadius, int maxRadius, int minHeight, int maxHeight, String shape, int minAboveSea, int maxAboveSea) {
		public static final Codec<Procedural> CODEC = RecordCodecBuilder.create(i -> i.group(Codec.intRange(1, 1000).optionalFieldOf("weight", 1).forGetter(Procedural::weight),
				BuiltInRegistries.BLOCK.byNameCodec().fieldOf("block").forGetter(Procedural::block),
				BuiltInRegistries.BLOCK.byNameCodec().optionalFieldOf("accent", Blocks.AIR).forGetter(Procedural::accent),
				Codec.floatRange(0.0F, 1.0F).optionalFieldOf("accent_chance", 0.3F).forGetter(Procedural::accentChance), Codec.intRange(2, 80).fieldOf("min_radius").forGetter(Procedural::minRadius),
				Codec.intRange(2, 80).fieldOf("max_radius").forGetter(Procedural::maxRadius), Codec.intRange(4, 260).optionalFieldOf("min_height", 40).forGetter(Procedural::minHeight),
				Codec.intRange(4, 260).optionalFieldOf("max_height", 60).forGetter(Procedural::maxHeight), Codec.STRING.optionalFieldOf("shape", "mesa").forGetter(Procedural::shape),
				Codec.INT.optionalFieldOf("min_above_sea", -1).forGetter(Procedural::minAboveSea), Codec.INT.optionalFieldOf("max_above_sea", -1).forGetter(Procedural::maxAboveSea)).apply(i, Procedural::new));
	}

	public record Group(float chance, int min, int max, float minDist, float maxDist, float spacing, List<Rock> rocks, List<Procedural> procedural) {
		public static final Codec<Group> CODEC = RecordCodecBuilder.create(i -> i.group(Codec.floatRange(0.0F, 1.0F).optionalFieldOf("chance", 1.0F).forGetter(Group::chance),
				Codec.intRange(0, 64).fieldOf("min").forGetter(Group::min), Codec.intRange(0, 64).fieldOf("max").forGetter(Group::max),
				Codec.floatRange(0.0F, 1.0F).optionalFieldOf("min_dist", 0.0F).forGetter(Group::minDist), Codec.floatRange(0.0F, 1.0F).optionalFieldOf("max_dist", 1.0F).forGetter(Group::maxDist),
				Codec.floatRange(0.0F, 3.0F).optionalFieldOf("spacing", 0.8F).forGetter(Group::spacing), Rock.CODEC.listOf().optionalFieldOf("rocks", List.of()).forGetter(Group::rocks),
				Procedural.CODEC.listOf().optionalFieldOf("procedural", List.of()).forGetter(Group::procedural)).apply(i, Group::new));
	}

	public static final Codec<RockClusterStructure> CODEC = RecordCodecBuilder.<RockClusterStructure>mapCodec(i -> i
			.group(settingsCodec(i), Codec.intRange(16, 110).optionalFieldOf("cluster_radius", 70).forGetter(s -> s.clusterRadius),
					Codec.intRange(0, 128).optionalFieldOf("biome_check_radius", 90).forGetter(s -> s.biomeCheckRadius), Codec.intRange(0, 100).optionalFieldOf("min_water_depth", 6).forGetter(s -> s.minWaterDepth),
					Codec.intRange(0, 16).optionalFieldOf("sink", 2).forGetter(s -> s.sink), Codec.intRange(0, 64).optionalFieldOf("min_emerge", 4).forGetter(s -> s.minEmerge), Group.CODEC.listOf().fieldOf("groups").forGetter(s -> s.groups),
					Codec.intRange(0, 600).listOf().optionalFieldOf("far_radii", List.of(150, 230, 320)).forGetter(s -> s.farRadii),
					Codec.floatRange(0.0F, 1.0F).optionalFieldOf("near_chance", 0.25F).forGetter(s -> s.nearChance))
			.apply(i, RockClusterStructure::new)).codec();

	private final int clusterRadius;
	private final int biomeCheckRadius;
	private final int minWaterDepth;
	private final int sink;
	private final int minEmerge;
	private final List<Group> groups;
	private final List<Integer> farRadii;
	private final float nearChance;

	public RockClusterStructure(Structure.StructureSettings settings, int clusterRadius, int biomeCheckRadius, int minWaterDepth, int sink, int minEmerge, List<Group> groups, List<Integer> farRadii, float nearChance) {
		super(settings);
		this.clusterRadius = clusterRadius;
		this.biomeCheckRadius = biomeCheckRadius;
		this.minWaterDepth = minWaterDepth;
		this.sink = sink;
		this.minEmerge = minEmerge;
		this.groups = groups;
		this.farRadii = farRadii;
		this.nearChance = nearChance;
	}

	@Override
	public StructureType<?> type() {
		return OceanRocksRegistry.ROCK_CLUSTER.get();
	}

	@Override
	protected Optional<Structure.GenerationStub> findGenerationPoint(Structure.GenerationContext context) {
		ChunkPos chunkPos = context.chunkPos();
		int cx = chunkPos.getMiddleBlockX();
		int cz = chunkPos.getMiddleBlockZ();
		int seaLevel = context.chunkGenerator().getSeaLevel();
		if (!isOpenWater(context, cx, cz, seaLevel))
			return Optional.empty();
		// minel messzebb van a szarazfoldtol / mas biome-tol, annal nagyobb az esely
		if (!farRadii.isEmpty()) {
			int passed = 0;
			for (int radius : farRadii) {
				if (!ringValid(context, cx, cz, seaLevel, radius))
					break;
				passed++;
			}
			double chance = nearChance + (1.0 - nearChance) * passed / farRadii.size();
			if (context.random().nextDouble() > chance)
				return Optional.empty();
		}
		return Optional.of(new Structure.GenerationStub(new BlockPos(cx, seaLevel, cz), builder -> generatePieces(builder, context, cx, cz, seaLevel)));
	}

	/** A kozeppont korul gyuruben mintat vesz a biome-bol, mind a megengedett ocean-e. */
	private boolean isOpenWater(Structure.GenerationContext context, int cx, int cz, int y) {
		int r = biomeCheckRadius;
		int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
		if (!validBiomeAt(context, cx, y, cz))
			return false;
		if (r <= 0)
			return true;
		for (int[] d : dirs) {
			if (!validBiomeAt(context, cx + d[0] * r, y, cz + d[1] * r))
				return false;
			if (!validBiomeAt(context, cx + d[0] * (r / 2), y, cz + d[1] * (r / 2)))
				return false;
		}
		return true;
	}

	private boolean ringValid(Structure.GenerationContext context, int cx, int cz, int y, int r) {
		int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
		for (int[] d : dirs)
			if (!validBiomeAt(context, cx + d[0] * r, y, cz + d[1] * r))
				return false;
		return true;
	}

	private boolean validBiomeAt(Structure.GenerationContext context, int x, int y, int z) {
		Holder<Biome> biome = context.biomeSource().getNoiseBiome(QuartPos.fromBlock(x), QuartPos.fromBlock(y), QuartPos.fromBlock(z), context.randomState().sampler());
		return context.validBiome().test(biome);
	}

	private void generatePieces(StructurePiecesBuilder builder, Structure.GenerationContext context, int cx, int cz, int seaLevel) {
		RandomSource random = context.random();
		StructureTemplateManager manager = context.structureTemplateManager();
		List<int[]> placed = new ArrayList<>();

		for (Group group : groups) {
			if (random.nextFloat() > group.chance())
				continue;
			int count = group.min() + random.nextInt(Math.max(0, group.max() - group.min()) + 1);
			for (int n = 0; n < count; n++) {
				for (int attempt = 0; attempt < 14; attempt++) {
					double angle = random.nextDouble() * Math.PI * 2.0;
					double frac = group.minDist() + (group.maxDist() - group.minDist()) * random.nextDouble();
					double dist = frac * clusterRadius;
					int x = cx + (int) Math.round(Math.cos(angle) * dist);
					int z = cz + (int) Math.round(Math.sin(angle) * dist);

					int totalWeight = 0;
					for (Procedural p : group.procedural())
						totalWeight += p.weight();
					for (Rock rock : group.rocks())
						totalWeight += rock.weight();
					if (totalWeight <= 0)
						break;
					int roll = random.nextInt(totalWeight);
					Rock chosen = null;
					Procedural procedural = null;
					for (Rock rock : group.rocks()) {
						roll -= rock.weight();
						if (roll < 0) {
							chosen = rock;
							break;
						}
					}
					if (chosen == null) {
						for (Procedural p : group.procedural()) {
							roll -= p.weight();
							if (roll < 0) {
								procedural = p;
								break;
							}
						}
					}
					if (chosen == null && procedural == null)
						continue;

					if (chosen != null) {
						Optional<StructureTemplate> template = manager.get(chosen.template());
						if (template.isEmpty()) {
							CurseoresMod.LOGGER.warn("rock_cluster: hianyzo sablon: {}", chosen.template());
							continue;
						}
						Vec3i size = template.get().getSize();
						int footprint = Math.max(size.getX(), size.getZ()) / 2;
						if (!fits(placed, x, z, footprint, group.spacing(), cx, cz))
							continue;
						int floor = floorHeight(context, x, z, footprint);
						if (floor > seaLevel - minWaterDepth)
							continue;
						// legalabb min_emerge blokkal ki kell nyulnia a vizbol
						if (floor - sink + size.getY() < seaLevel + minEmerge)
							continue;
						BlockPos pivot = pivotOf(template.get());
						Rotation rotation = Rotation.getRandom(random);
						Mirror mirror = random.nextBoolean() ? Mirror.LEFT_RIGHT : Mirror.NONE;
						BlockPos origin = new BlockPos(x - pivot.getX(), floor - sink, z - pivot.getZ());
						builder.addPiece(new RockTemplatePiece(manager, chosen.template(), origin, rotation, mirror, pivot));
						placed.add(new int[]{x, z, footprint});
					} else {
						String name = procedural.shape();
						boolean ridge = "ridge".equals(name);
						int shape = switch (name) {
							case "pillar" -> ProceduralRockPiece.PILLAR;
							case "tiered" -> ProceduralRockPiece.TIERED;
							case "atoll" -> ProceduralRockPiece.ATOLL;
							case "spire" -> ProceduralRockPiece.SPIRE;
							case "crescent" -> ProceduralRockPiece.CRESCENT;
							case "holed" -> ProceduralRockPiece.HOLED;
							case "arch" -> ProceduralRockPiece.ARCH;
							case "lean" -> ProceduralRockPiece.LEAN;
							case "legged" -> ProceduralRockPiece.LEGGED;
							default -> ProceduralRockPiece.MESA;
						};
						int radiusX = procedural.minRadius() + random.nextInt(Math.max(0, procedural.maxRadius() - procedural.minRadius()) + 1);
						double stretch;
						if (ridge)
							stretch = 0.22 + random.nextDouble() * 0.16;
						else if (shape == ProceduralRockPiece.ARCH)
							stretch = 0.30 + random.nextDouble() * 0.12;
						else if (shape == ProceduralRockPiece.CRESCENT)
							stretch = 0.8 + random.nextDouble() * 0.2;
						else if (shape == ProceduralRockPiece.MESA || shape == ProceduralRockPiece.TIERED)
							stretch = 0.75 + random.nextDouble() * 0.5;
						else
							stretch = 0.88 + random.nextDouble() * 0.24;
						int radiusZ = Math.max(2, (int) Math.round(radiusX * stretch));
						double rockAngle = random.nextDouble() * Math.PI;
						int footprint = (int) Math.ceil(Math.max(radiusX, radiusZ) * (shape == ProceduralRockPiece.LEAN ? 1.8 : 1.15));
						if (!fits(placed, x, z, footprint, group.spacing(), cx, cz))
							continue;
						int floor = floorHeight(context, x, z, footprint);
						if (floor > seaLevel - minWaterDepth)
							continue;
						int height;
						if (procedural.minAboveSea() >= 0) {
							// a szikla teteje a vizszint folott min_above_sea..max_above_sea blokkal legyen
							int above = procedural.minAboveSea() + random.nextInt(Math.max(0, procedural.maxAboveSea() - procedural.minAboveSea()) + 1);
							height = seaLevel + above - (floor - sink);
							if (height < 6)
								continue;
						} else {
							height = procedural.minHeight() + random.nextInt(Math.max(0, procedural.maxHeight() - procedural.minHeight()) + 1);
						}
						if (floor - sink + height < seaLevel + minEmerge)
							continue;
						float sharp = 0.5F + random.nextFloat() * 1.1F;
						float neck = shape == ProceduralRockPiece.PILLAR ? 0.55F + random.nextFloat() * 0.25F : 0.42F + random.nextFloat() * 0.18F;
						int terrace = shape == ProceduralRockPiece.SPIRE && random.nextInt(3) == 0 ? 2 + random.nextInt(2) : 0;
						builder.addPiece(new ProceduralRockPiece(random.nextLong(), x, z, floor - sink, radiusX, radiusZ, height, sharp, terrace, procedural.accentChance(), procedural.block(),
								procedural.accent(), shape, neck, rockAngle));
						placed.add(new int[]{x, z, footprint});
					}
					break;
				}
			}
		}
	}

	/** Nem lóghat ki a structure-ok kozti megengedett tavolsagbol (128 blokk), es ne lapolodjon tul sokat. */
	private boolean fits(List<int[]> placed, int x, int z, int footprint, float spacing, int cx, int cz) {
		double fromCenter = Math.sqrt((double) (x - cx) * (x - cx) + (double) (z - cz) * (z - cz));
		if (fromCenter + footprint > 118)
			return false;
		for (int[] p : placed) {
			double d = Math.sqrt((double) (x - p[0]) * (x - p[0]) + (double) (z - p[1]) * (z - p[1]));
			if (d < (footprint + p[2]) * spacing)
				return false;
		}
		return true;
	}

	/** A lab alatti legalacsonyabb ocean-fenek magassag (a kozeppont es 4 pont a labnyom felen). */
	private int floorHeight(Structure.GenerationContext context, int x, int z, int footprint) {
		int h = footprint / 2;
		int[][] points = {{0, 0}, {h, 0}, {-h, 0}, {0, h}, {0, -h}};
		int min = Integer.MAX_VALUE;
		for (int[] p : points) {
			int y = context.chunkGenerator().getBaseHeight(x + p[0], z + p[1], Heightmap.Types.OCEAN_FLOOR_WG, context.heightAccessor(), context.randomState());
			min = Math.min(min, y);
		}
		return min;
	}

	private static BlockPos pivotOf(StructureTemplate template) {
		List<StructureTemplate.StructureBlockInfo> jigsaws = template.filterBlocks(BlockPos.ZERO, new StructurePlaceSettings(), Blocks.JIGSAW);
		if (!jigsaws.isEmpty())
			return jigsaws.get(0).pos();
		Vec3i size = template.getSize();
		return new BlockPos(size.getX() / 2, 0, size.getZ() / 2);
	}
}
