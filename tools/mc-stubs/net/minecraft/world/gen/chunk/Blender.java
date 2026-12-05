package net.minecraft.world.gen.chunk;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.SharedConstants;
import net.minecraft.block.BlockState;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.*;
import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
import net.minecraft.util.math.random.Xoroshiro128PlusPlusRandom;
import net.minecraft.world.ChunkRegion;
import net.minecraft.world.Heightmap;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.BiomeCoords;
import net.minecraft.world.biome.source.BiomeSupplier;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ProtoChunk;
import net.minecraft.world.gen.carver.CarvingMask;
import net.minecraft.world.gen.densityfunction.DensityFunction;
import net.minecraft.world.gen.noise.BuiltinNoiseParameters;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableObject;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Map;

public class Blender {
	private static Blender NO_BLENDING;
	private static DoublePerlinNoiseSampler OFFSET_NOISE;
	private static int BLENDING_BIOME_DISTANCE_THRESHOLD;
	private static int BLENDING_CHUNK_DISTANCE_THRESHOLD;
	private static int BLEND_RADIUS;
	private static int CLOSE_BLENDING_DISTANCE_THRESHOLD;
	private static double BLEND_SCALE;
	private Long2ObjectOpenHashMap<BlendingData> blendingData;
	private Long2ObjectOpenHashMap<BlendingData> closeBlendingData;
	public static Blender getNoBlending() { throw new UnsupportedOperationException(); }
	public static Blender getBlender(ChunkRegion chunkRegion) { throw new UnsupportedOperationException(); }
	public Blender(Long2ObjectOpenHashMap<BlendingData> blendingData, Long2ObjectOpenHashMap<BlendingData> closeBlendingData) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public Blender.BlendResult calculate(int blockX, int blockZ) { throw new UnsupportedOperationException(); }
	private static double getBlendOffset(double height) { throw new UnsupportedOperationException(); }
	public double applyBlendDensity(DensityFunction.NoisePos pos, double density) { throw new UnsupportedOperationException(); }
	private double sampleClosest(int biomeX, int biomeY, int biomeZ, Blender.BlendingSampler sampler) { throw new UnsupportedOperationException(); }
	private double sample(Blender.BlendingSampler sampler, int chunkX, int chunkZ, int biomeX, int biomeY, int biomeZ) { throw new UnsupportedOperationException(); }
	public BiomeSupplier getBiomeSupplier(BiomeSupplier biomeSupplier) { throw new UnsupportedOperationException(); }
	private RegistryEntry<Biome> blendBiome(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public static void tickLeavesAndFluids(ChunkRegion chunkRegion, Chunk chunk) { throw new UnsupportedOperationException(); }
	private static void tickLeavesAndFluids(Chunk chunk, BlockPos pos) { throw new UnsupportedOperationException(); }
	public static void createCarvingMasks(StructureWorldAccess world, ProtoChunk chunk) { throw new UnsupportedOperationException(); }
	public static Blender.DistanceFunction createClosestDistanceFunction(BlendingData data, Map<EightWayDirection, BlendingData> neighborData) { throw new UnsupportedOperationException(); }
	private static Blender.DistanceFunction createDistanceFunction(EightWayDirection direction, BlendingData data) { throw new UnsupportedOperationException(); }
	private static double getDistance(double x1, double y1, double z1, double x2, double y2, double z2) { throw new UnsupportedOperationException(); }
	public record BlendResult(double alpha, double blendingOffset) {
	}
	interface BlendingSampler {
		double get(BlendingData data, int biomeX, int biomeY, int biomeZ);
	}
	public interface DistanceFunction {
		double getDistance(double offsetX, double y, double offsetZ);
	}
	public Blender() {}
}
