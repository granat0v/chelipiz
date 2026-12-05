package net.minecraft.world.gen.chunk.placement;

import com.google.common.base.Stopwatch;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.structure.StructureSet;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.BiomeSource;
import net.minecraft.world.gen.noise.NoiseConfig;
import net.minecraft.world.gen.structure.Structure;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StructurePlacementCalculator {
	private static Logger LOGGER;
	private NoiseConfig noiseConfig;
	private BiomeSource biomeSource;
	private long structureSeed;
	private long concentricRingSeed;
	private List<RegistryEntry<StructureSet>> structureSets;
	private Map<Structure, List<StructurePlacement>> structuresToPlacements;
	private Map<ConcentricRingsStructurePlacement, CompletableFuture<List<ChunkPos>>> concentricPlacementsToPositions;
	private boolean calculated;
	public static StructurePlacementCalculator create(NoiseConfig noiseConfig, long seed, BiomeSource biomeSource, Stream<RegistryEntry<StructureSet>> structureSets) { throw new UnsupportedOperationException(); }
	public static StructurePlacementCalculator create(NoiseConfig noiseConfig, long seed, BiomeSource biomeSource, RegistryWrapper<StructureSet> structureSetRegistry) { throw new UnsupportedOperationException(); }
	private static boolean hasValidBiome(StructureSet structureSet, BiomeSource biomeSource) { throw new UnsupportedOperationException(); }
	public StructurePlacementCalculator(NoiseConfig noiseConfig, BiomeSource biomeSource, long structureSeed, long concentricRingSeed, List<RegistryEntry<StructureSet>> structureSets) { throw new UnsupportedOperationException(); }
	public List<RegistryEntry<StructureSet>> getStructureSets() { throw new UnsupportedOperationException(); }
	private void calculate() { throw new UnsupportedOperationException(); }
	private CompletableFuture<List<ChunkPos>> calculateConcentricRingPositions(RegistryEntry<StructureSet> structureSetEntry, ConcentricRingsStructurePlacement placement) { throw new UnsupportedOperationException(); }
	public void tryCalculate() { throw new UnsupportedOperationException(); }
	public List<ChunkPos> getPlacementPositions(ConcentricRingsStructurePlacement placement) { throw new UnsupportedOperationException(); }
	public List<StructurePlacement> getPlacements(RegistryEntry<Structure> structureEntry) { throw new UnsupportedOperationException(); }
	public NoiseConfig getNoiseConfig() { throw new UnsupportedOperationException(); }
	public boolean canGenerate(RegistryEntry<StructureSet> structureSetEntry, int centerChunkX, int centerChunkZ, int chunkCount) { throw new UnsupportedOperationException(); }
	public long getStructureSeed() { throw new UnsupportedOperationException(); }
	public StructurePlacementCalculator() {}
}
