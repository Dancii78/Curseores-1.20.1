package net.mcreator.curseores.worldgen;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.synth.SimplexNoise;

/**
 * Teljesen procedurális szikla, tobb alakkal:
 *  SPIRE  - hegyes torony / kup (nem hasznaljuk alapbol)
 *  PILLAR - tengeri oszlop (sea stack): torzs, alul kiszelesedő talp, felul gombaszeru, lapos tetejű sapka
 *  MESA   - nagy, szigetszeru, meredek falu fennsik, nagy osszefuggo lapos tetovel (elnyujtva es elforgatva: gerinc / "ridge")
 *  TIERED - lepcsos sziget: szeles alsó fennsik, rajta kisebb felso fennsik
 *  ATOLL  - gyuruszeru sziget kozepen lagunaval es egy alacsony csatornaval
 * A felfele nezo felszin (vizszint folott) az "accent" blokk (pl. overgrown stone), hogy a fu/fa/bokor feature-ok ra tudjanak nőni.
 * Structure piece, igy nincs meretkorlat, es chunkhatarokon is hibatlanul folytatodik.
 */
public class ProceduralRockPiece extends StructurePiece {
	public static final int SPIRE = 0;
	public static final int PILLAR = 1;
	public static final int MESA = 2;
	public static final int TIERED = 3;
	public static final int ATOLL = 4;
	public static final int CRESCENT = 5;
	public static final int HOLED = 6;
	public static final int ARCH = 7;
	public static final int LEAN = 8;
	public static final int LEGGED = 9;

	/** A bounding box ennyiszer a radius (a radius a legszelesebb resz: sapka / fennsik pereme). */
	private static final double MAX_EXTENT = 1.75;
	private static final float TOP_ACCENT_CHANCE = 0.9F;

	private final long seed;
	private final int cx;
	private final int cz;
	private final int baseY;
	private final int radiusX;
	private final int radiusZ;
	private final int height;
	private final float sharp;
	private final int terrace;
	private final float accentChance;
	private final Block block;
	private final Block accent;
	private final int shape;
	private final float neck;
	private final double leanX;
	private final double leanZ;
	private final double capStart;
	private final double angle;
	private final double cosA;
	private final double sinA;
	private final double gapAngle;
	private SimplexNoise noise;
	private int seaY;

	public ProceduralRockPiece(long seed, int cx, int cz, int baseY, int radiusX, int radiusZ, int height, float sharp, int terrace, float accentChance, Block block, Block accent, int shape,
			float neck, double angle) {
		super(OceanRocksRegistry.ROCK_PROCEDURAL_PIECE.get(), 0, boxOf(cx, cz, baseY, radiusX, radiusZ, height));
		this.seed = seed;
		this.cx = cx;
		this.cz = cz;
		this.baseY = baseY;
		this.radiusX = radiusX;
		this.radiusZ = radiusZ;
		this.height = height;
		this.sharp = sharp;
		this.terrace = terrace;
		this.accentChance = accentChance;
		this.block = block;
		this.accent = accent;
		this.shape = shape;
		this.neck = neck;
		this.angle = angle;
		this.cosA = Math.cos(angle);
		this.sinA = Math.sin(angle);
		this.gapAngle = leanFrom(seed, 40) * Math.PI;
		double leanAmount = shape == SPIRE ? 0.4 : shape == PILLAR ? 0.2 : shape == LEAN ? 0.8 : 0.0;
		double leanDir = leanFrom(seed, 8) * Math.PI;
		this.leanX = shape == LEAN ? Math.cos(leanDir) * leanAmount : leanFrom(seed, 8) * leanAmount;
		this.leanZ = shape == LEAN ? Math.sin(leanDir) * leanAmount : leanFrom(seed, 24) * leanAmount;
		this.capStart = 1.0 - Math.min(14.0, Math.max(5.0, height * 0.08)) / height;
	}

	public ProceduralRockPiece(CompoundTag tag) {
		super(OceanRocksRegistry.ROCK_PROCEDURAL_PIECE.get(), tag);
		this.seed = tag.getLong("Seed");
		this.cx = tag.getInt("CX");
		this.cz = tag.getInt("CZ");
		this.baseY = tag.getInt("BaseY");
		this.radiusX = tag.getInt("RX");
		this.radiusZ = tag.getInt("RZ");
		this.height = tag.getInt("H");
		this.sharp = tag.getFloat("Sharp");
		this.terrace = tag.getInt("Terrace");
		this.accentChance = tag.getFloat("AccentChance");
		this.block = BuiltInRegistries.BLOCK.get(new ResourceLocation(tag.getString("Block")));
		this.accent = BuiltInRegistries.BLOCK.get(new ResourceLocation(tag.getString("Accent")));
		this.shape = tag.getInt("Shape");
		this.neck = tag.getFloat("Neck");
		this.angle = tag.getDouble("Angle");
		this.cosA = Math.cos(angle);
		this.sinA = Math.sin(angle);
		this.gapAngle = leanFrom(seed, 40) * Math.PI;
		double leanAmount = shape == SPIRE ? 0.4 : shape == PILLAR ? 0.2 : shape == LEAN ? 0.8 : 0.0;
		double leanDir = leanFrom(seed, 8) * Math.PI;
		this.leanX = shape == LEAN ? Math.cos(leanDir) * leanAmount : leanFrom(seed, 8) * leanAmount;
		this.leanZ = shape == LEAN ? Math.sin(leanDir) * leanAmount : leanFrom(seed, 24) * leanAmount;
		this.capStart = 1.0 - Math.min(14.0, Math.max(5.0, height * 0.08)) / height;
	}

	/** -1..1 kozotti, a seedbol szarmazo ertek. */
	private static double leanFrom(long seed, int shift) {
		return ((seed >> shift) & 255L) / 127.5 - 1.0;
	}

	public static BoundingBox boxOf(int cx, int cz, int baseY, int rx, int rz, int height) {
		// a forgatas miatt mindket irany a nagyobbik radiusz
		int ex = (int) Math.ceil(Math.max(rx, rz) * MAX_EXTENT) + 1;
		return new BoundingBox(cx - ex, baseY - 28, cz - ex, cx + ex, baseY + height + 2, cz + ex);
	}

	@Override
	protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
		tag.putLong("Seed", seed);
		tag.putInt("CX", cx);
		tag.putInt("CZ", cz);
		tag.putInt("BaseY", baseY);
		tag.putInt("RX", radiusX);
		tag.putInt("RZ", radiusZ);
		tag.putInt("H", height);
		tag.putFloat("Sharp", sharp);
		tag.putInt("Terrace", terrace);
		tag.putFloat("AccentChance", accentChance);
		tag.putString("Block", BuiltInRegistries.BLOCK.getKey(block).toString());
		tag.putString("Accent", BuiltInRegistries.BLOCK.getKey(accent).toString());
		tag.putInt("Shape", shape);
		tag.putFloat("Neck", neck);
		tag.putDouble("Angle", angle);
	}

	private static double smoothstep(double edge0, double edge1, double x) {
		double t = Math.min(1.0, Math.max(0.0, (x - edge0) / (edge1 - edge0)));
		return t * t * (3.0 - 2.0 * t);
	}

	/** A szikla sugara (a radius tortresze) a magassag (t = 0..1) fuggvenyeben. */
	private double profile(double t) {
		if (t <= 0.0) {
			// a talp alatti beagyazott resz: a talp szelessege
			return shape == PILLAR ? Math.min(1.0, neck * 1.4) : 1.0;
		}
		switch (shape) {
			case PILLAR : {
				double neckR = neck * (1.0 - 0.18 * t);
				double flare = (Math.min(1.0, neck * 1.4) - neck) * Math.pow(Math.max(0.0, 1.0 - t / 0.22), 2.0);
				double r = neckR + flare;
				if (t > capStart) {
					double u = (t - capStart) / (1.0 - capStart);
					r = neckR + (1.0 - neckR) * smoothstep(0.0, 0.35, u);
					if (u > 0.8) {
						double e = (u - 0.8) / 0.2;
						r *= 1.0 - 0.18 * e * e;
					}
				}
				return r;
			}
			case TIERED : {
				double tierR = 0.5 + (neck - 0.42) * 1.5;
				double step = 0.4 + (neck - 0.42) * 2.0;
				double r;
				if (t < step)
					r = 1.0 - 0.15 * (t / step) + 0.15 * Math.pow(Math.max(0.0, 1.0 - t / 0.1), 2.0);
				else
					r = tierR - 0.08 * ((t - step) / (1.0 - step));
				if (t > 0.93) {
					double e = (t - 0.93) / 0.07;
					r *= 1.0 - 0.10 * e * e;
				}
				return Math.min(r, 1.15);
			}
			case ATOLL :
			case CRESCENT :
			case HOLED :
			case ARCH :
			case LEAN :
			case LEGGED :
			case MESA : {
				double r = 1.0 - 0.22 * t + 0.18 * Math.pow(Math.max(0.0, 1.0 - t / 0.12), 2.0);
				if (t > 0.92) {
					double e = (t - 0.92) / 0.08;
					r *= 1.0 - 0.10 * e * e;
				}
				return Math.min(r, 1.15);
			}
			default : {
				double tq = t;
				if (terrace > 1) {
					double steps = Math.max(2.0, height / (terrace * 2.0));
					tq = Math.floor(t * steps) / steps;
				}
				return Math.pow(1.0 - tq, sharp);
			}
		}
	}

	/** Pozitiv, ha a (x,y,z) pont a szikla belsejeben van. */
	private double density(int x, int y, int z) {
		double t = (y - baseY) / (double) height;
		if (t >= 1.0)
			return -1.0;
		if (shape != SPIRE && shape != PILLAR && t > 0.85) {
			// a fennsik teteje nem teljesen sima, enyhen hullamos
			double topCut = 1.0 - 0.07 * (0.5 + 0.5 * noise.getValue(x * 0.035 + 91.3, z * 0.035 - 47.1));
			if (t >= topCut)
				return -1.0;
		}
		double r = profile(t);
		double bulgeAmp = shape == SPIRE ? 0.15 : 0.12;
		double bulge = 1.0 + bulgeAmp * noise.getValue(x * 0.05, y * 0.045, z * 0.05) + 0.05 * noise.getValue(x * 0.17 + 7.1, y * 0.17, z * 0.17 - 3.3);
		double tl = Math.max(0.0, t);
		double ox = x - (cx + leanX * tl * radiusX);
		double oz = z - (cz + leanZ * tl * radiusZ);
		double dx = (ox * cosA + oz * sinA) / radiusX;
		double dz = (-ox * sinA + oz * cosA) / radiusZ;
		double warpAmp = shape == SPIRE ? 0.18 : 0.14;
		double warp = 1.0 + warpAmp * noise.getValue(x * 0.06, y * 0.03, z * 0.06);
		double dist = Math.sqrt(dx * dx + dz * dz) * warp;
		if (shape == LEGGED) {
			// tobb labon allo szikla: szeles sapka (asztal) 3-4 lab tetejen
			double capThick = Math.max(9.0 / height, 0.24);
			double capT = 1.0 - capThick;
			double tc = Math.max(0.0, t);
			double best = -1.0;
			if (t <= capT + 0.05) {
				int n = 3 + (int) ((seed >>> 5) & 1L);
				double legR = 0.25 + 0.06 * (((seed >>> 9) & 3L) / 3.0);
				double flare = 1.0 + 0.7 * Math.pow(Math.max(0.0, 1.0 - tc / 0.15), 2.0);
				for (int i = 0; i < n; i++) {
					double a = gapAngle + i * 2.0 * Math.PI / n;
					double lx = 0.58 * Math.cos(a);
					double lz = 0.58 * Math.sin(a);
					double d = Math.sqrt((dx - lx) * (dx - lx) + (dz - lz) * (dz - lz)) * warp;
					best = Math.max(best, legR * flare * bulge - d);
				}
			}
			if (t >= capT) {
				double u = (t - capT) / capThick;
				double rc = 0.78 + 0.22 * smoothstep(0.0, 0.5, u);
				if (t > 0.92) {
					double e = (t - 0.92) / 0.08;
					rc *= 1.0 - 0.10 * e * e;
				}
				best = Math.max(best, rc * bulge - dist);
			}
			return best;
		}
		if (shape == CRESCENT) {
			// C / sarlo alak: a gyuru a nyilas felé elvekonyodik es hegyben vegzodik
			double diff = Math.abs(Math.atan2(dz, dx) - gapAngle);
			if (diff > Math.PI)
				diff = 2.0 * Math.PI - diff;
			double f = smoothstep(0.7, 2.1, diff);
			return 0.40 * r * bulge * f - Math.abs(dist - 0.66);
		}
		if (shape == HOLED) {
			// tomor szikla, kozepen kerek akna (a vizig / a talpig lemegy)
			double holeR = 0.14 + (neck - 0.42) * 1.4;
			if (t > 0.05 && dist < holeR)
				return -1.0;
			return r * bulge - dist;
		}
		if (shape == ARCH) {
			// hosszu gerinc, a rovid iranyban atmeno boltiv a vizszintnel
			double along = dx * radiusX;
			double off = leanFrom(seed, 16) * radiusX * 0.25;
			double ex = (along - off) / 8.0;
			double ey = (y - (seaY + 2)) / 8.0;
			if (ex * ex + ey * ey < 1.0)
				return -1.0;
			return r * bulge - dist;
		}
		if (shape == ATOLL) {
			// alacsony csatorna a gyuruben
			double diff = Math.abs(Math.atan2(dz, dx) - gapAngle);
			if (diff > Math.PI)
				diff = 2.0 * Math.PI - diff;
			if (diff < 0.4 && t > 0.22)
				return -1.0;
			return 0.30 * r * bulge - Math.abs(dist - 0.70);
		}
		return r * bulge - dist;
	}

	@Override
	public void postProcess(WorldGenLevel level, StructureManager structureManager, ChunkGenerator generator, RandomSource random, BoundingBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
		if (noise == null)
			noise = new SimplexNoise(new LegacyRandomSource(seed));
		int seaLevel = generator.getSeaLevel();
		this.seaY = seaLevel;
		int maxBuild = level.getMaxBuildHeight() - 1;
		int minBuild = level.getMinBuildHeight();
		BlockState mainState = block == Blocks.AIR ? Blocks.STONE.defaultBlockState() : block.defaultBlockState();
		BlockState accentState = accent == Blocks.AIR ? mainState : accent.defaultBlockState();
		BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

		int minX = Math.max(chunkBox.minX(), boundingBox.minX());
		int maxX = Math.min(chunkBox.maxX(), boundingBox.maxX());
		int minZ = Math.max(chunkBox.minZ(), boundingBox.minZ());
		int maxZ = Math.min(chunkBox.maxZ(), boundingBox.maxZ());
		int bottomY = baseY - 2;
		int topY = Math.min(baseY + height, maxBuild);
		double[] column = new double[topY - bottomY + 2];

		for (int x = minX; x <= maxX; x++) {
			for (int z = minZ; z <= maxZ; z++) {
				double dx0 = (x - cx) / (double) Math.max(radiusX, radiusZ);
				double dz0 = (z - cz) / (double) Math.max(radiusX, radiusZ);
				if (dx0 * dx0 + dz0 * dz0 > MAX_EXTENT * MAX_EXTENT)
					continue;
				boolean any = false;
				for (int i = 0; i < column.length; i++) {
					column[i] = density(x, bottomY + i, z);
					if (column[i] > 0.0)
						any = true;
				}
				if (!any)
					continue;
				// a legfelso szilard blokk az oszlopban: csak erre kerul accent (fuves) blokk, semmi mas ala / bele
				int highest = -1;
				for (int i = column.length - 1; i >= 0; i--) {
					if (column[i] > 0.0) {
						highest = i;
						break;
					}
				}
				for (int y = bottomY; y <= topY; y++) {
					int i = y - bottomY;
					if (column[i] <= 0.0)
						continue;
					BlockState state = mainState;
					if (i == highest && y > seaLevel - 2)
						state = accentState;
					level.setBlock(pos.set(x, y, z), state, 2);
				}
				// ahol az alja lejjebb van, mint a lab, toltsd le a talajig (max 24 blokk)
				if (column[0] > 0.0) {
					for (int y = bottomY - 1; y > bottomY - 25 && y >= minBuild; y--) {
						pos.set(x, y, z);
						BlockState existing = level.getBlockState(pos);
						if (existing.isAir() || !existing.getFluidState().isEmpty())
							level.setBlock(pos, mainState, 2);
						else
							break;
					}
				}
			}
		}
	}

	private float hash(int x, int y, int z) {
		long h = seed ^ (x * 73856093L) ^ (y * 19349663L) ^ (z * 83492791L);
		h ^= (h >>> 33);
		h *= 0xff51afd7ed558ccdL;
		h ^= (h >>> 33);
		return (h & 0xFFFFFL) / (float) 0x100000;
	}
}
