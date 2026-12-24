package net.mcreator.curseores.worldgen;

import net.minecraft.core.Vec3i;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacementType;
import net.minecraft.world.level.levelgen.synth.SimplexNoise;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Olyan random_spread, amit egy nagy meretu, lassan valtozo noise "zonakra" szur:
 * ahol a noise magas, ott minden potencialis chunkban megjelenik a structure (suru zona),
 * ahol alacsony, ott csak base_chance esellyel (ritka zona).
 *
 * JSON mezok: spacing, separation, salt (mint a random_spread), plusz
 *  zone_scale  - a zonak merete blokkban (nagyobb = nagyobb foltok), alap 1400
 *  zone_min    - ez alatt a noise ertek alatt csak base_chance az esely
 *  zone_max    - ez folott biztosan generalodik
 *  base_chance - minimalis esely a ritka teruleteken (0..1)
 */
public class NoiseSpreadPlacement extends RandomSpreadStructurePlacement {
	public static final Codec<NoiseSpreadPlacement> CODEC = RecordCodecBuilder.<NoiseSpreadPlacement>mapCodec(instance -> instance
			.group(Codec.intRange(1, 4096).fieldOf("spacing").forGetter(p -> p.spacingValue), Codec.intRange(0, 4096).fieldOf("separation").forGetter(p -> p.separationValue),
					Codec.INT.fieldOf("salt").forGetter(p -> p.saltValue), Codec.doubleRange(16.0, 1.0E6).optionalFieldOf("zone_scale", 1400.0).forGetter(p -> p.zoneScale),
					Codec.DOUBLE.optionalFieldOf("zone_min", -0.15).forGetter(p -> p.zoneMin), Codec.DOUBLE.optionalFieldOf("zone_max", 0.35).forGetter(p -> p.zoneMax),
					Codec.floatRange(0.0F, 1.0F).optionalFieldOf("base_chance", 0.08F).forGetter(p -> p.baseChance))
			.apply(instance, NoiseSpreadPlacement::new))
			.codec();

	private static final Map<Long, SimplexNoise[]> NOISES = new ConcurrentHashMap<>();

	private final int spacingValue;
	private final int separationValue;
	private final int saltValue;
	private final double zoneScale;
	private final double zoneMin;
	private final double zoneMax;
	private final float baseChance;

	public NoiseSpreadPlacement(int spacing, int separation, int salt, double zoneScale, double zoneMin, double zoneMax, float baseChance) {
		super(Vec3i.ZERO, StructurePlacement.FrequencyReductionMethod.DEFAULT, 1.0F, salt, Optional.empty(), spacing, Math.min(separation, spacing - 1), RandomSpreadType.LINEAR);
		this.spacingValue = spacing;
		this.separationValue = Math.min(separation, spacing - 1);
		this.saltValue = salt;
		this.zoneScale = zoneScale;
		this.zoneMin = zoneMin;
		this.zoneMax = Math.max(zoneMax, zoneMin + 0.001);
		this.baseChance = baseChance;
	}

	@Override
	protected boolean isPlacementChunk(ChunkGeneratorStructureState state, int chunkX, int chunkZ) {
		if (!super.isPlacementChunk(state, chunkX, chunkZ))
			return false;
		long seed = state.getLevelSeed();
		double noise = zoneNoise(seed, chunkX * 16.0 + 8.0, chunkZ * 16.0 + 8.0);
		double ramp = Math.min(1.0, Math.max(0.0, (noise - zoneMin) / (zoneMax - zoneMin)));
		double chance = baseChance + (1.0 - baseChance) * ramp;
		if (chance >= 1.0)
			return true;
		WorldgenRandom random = new WorldgenRandom(new LegacyRandomSource(0L));
		random.setLargeFeatureWithSalt(seed, chunkX, chunkZ, saltValue + 7919);
		return random.nextDouble() < chance;
	}

	private double zoneNoise(long seed, double blockX, double blockZ) {
		long key = seed * 31L + saltValue;
		SimplexNoise[] noises = NOISES.computeIfAbsent(key, k -> new SimplexNoise[]{new SimplexNoise(new LegacyRandomSource(k)), new SimplexNoise(new LegacyRandomSource(k ^ 0x5DEECE66DL))});
		double large = noises[0].getValue(blockX / zoneScale, blockZ / zoneScale);
		double small = noises[1].getValue(blockX / (zoneScale * 0.37), blockZ / (zoneScale * 0.37));
		return 0.7 * large + 0.3 * small;
	}

	@Override
	public StructurePlacementType<?> type() {
		return OceanRocksRegistry.NOISE_SPREAD.get();
	}
}
