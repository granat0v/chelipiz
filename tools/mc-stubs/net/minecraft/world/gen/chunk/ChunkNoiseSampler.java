package net.minecraft.world.gen.chunk;

import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.longs.Long2IntMap;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import net.minecraft.block.BlockState;
import net.minecraft.util.dynamic.CodecHolder;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.ColumnPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.biome.source.BiomeCoords;
import net.minecraft.world.biome.source.util.MultiNoiseUtil;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.ChainedBlockSource;
import net.minecraft.world.gen.OreVeinSampler;
import net.minecraft.world.gen.densityfunction.DensityFunction;
import net.minecraft.world.gen.densityfunction.DensityFunctionTypes;
import net.minecraft.world.gen.noise.NoiseConfig;
import net.minecraft.world.gen.noise.NoiseRouter;
import org.jspecify.annotations.Nullable;
import java.util.*;

public class ChunkNoiseSampler implements DensityFunction.EachApplier, DensityFunction.NoisePos {
	public int horizontalCellCount;
	public int verticalCellCount;
	public int minimumCellY;
	private int startCellX;
	private int startCellZ;
	public int startBiomeX;
	public int startBiomeZ;
	public List<ChunkNoiseSampler.DensityInterpolator> interpolators;
	public List<ChunkNoiseSampler.CellCache> caches;
	private Map<DensityFunction, DensityFunction> actualDensityFunctionCache;
	private Long2IntMap surfaceHeightEstimateCache;
	private AquiferSampler aquiferSampler;
	private DensityFunction preliminarySurfaceLevel;
	private ChunkNoiseSampler.BlockStateSampler blockStateSampler;
	private Blender blender;
	private ChunkNoiseSampler.FlatCache cachedBlendAlphaDensityFunction;
	private ChunkNoiseSampler.FlatCache cachedBlendOffsetDensityFunction;
	private DensityFunctionTypes.Beardifying beardifying;
	private long lastBlendingColumnPos;
	private Blender.BlendResult lastBlendingResult;
	public int horizontalBiomeEnd;
	public int horizontalCellBlockCount;
	public int verticalCellBlockCount;
	public boolean isInInterpolationLoop;
	public boolean isSamplingForCaches;
	private int startBlockX;
	public int startBlockY;
	private int startBlockZ;
	public int cellBlockX;
	public int cellBlockY;
	public int cellBlockZ;
	public long sampleUniqueIndex;
	public long cacheOnceUniqueIndex;
	public int index;
	private DensityFunction.EachApplier interpolationEachApplier;
	public static ChunkNoiseSampler create(Chunk chunk, NoiseConfig noiseConfig, DensityFunctionTypes.Beardifying beardifying, ChunkGeneratorSettings chunkGeneratorSettings, AquiferSampler.FluidLevelSampler fluidLevelSampler, Blender blender) { throw new UnsupportedOperationException(); }
	public ChunkNoiseSampler(int horizontalCellCount, NoiseConfig noiseConfig, int startBlockX, int startBlockZ, GenerationShapeConfig generationShapeConfig, DensityFunctionTypes.Beardifying beardifying, ChunkGeneratorSettings chunkGeneratorSettings, AquiferSampler.FluidLevelSampler fluidLevelSampler, Blender blender) { throw new UnsupportedOperationException(); }
	protected MultiNoiseUtil.MultiNoiseSampler createMultiNoiseSampler(NoiseRouter noiseRouter, List<MultiNoiseUtil.NoiseHypercube> spawnTarget) { throw new UnsupportedOperationException(); }
	protected BlockState sampleBlockState() { throw new UnsupportedOperationException(); }
	public int blockX() { throw new UnsupportedOperationException(); }
	public int blockY() { throw new UnsupportedOperationException(); }
	public int blockZ() { throw new UnsupportedOperationException(); }
	public int estimateHighestSurfaceLevel(int minX, int minZ, int maxX, int maxZ) { throw new UnsupportedOperationException(); }
	public int estimateSurfaceHeight(int blockX, int blockZ) { throw new UnsupportedOperationException(); }
	private int calculateSurfaceHeightEstimate(long columnPos) { throw new UnsupportedOperationException(); }
	public Blender getBlender() { throw new UnsupportedOperationException(); }
	private void sampleDensity(boolean start, int cellX) { throw new UnsupportedOperationException(); }
	public void sampleStartDensity() { throw new UnsupportedOperationException(); }
	public void sampleEndDensity(int cellX) { throw new UnsupportedOperationException(); }
	public ChunkNoiseSampler at(int flatIndex) { throw new UnsupportedOperationException(); }
	public void fill(double[] densities, DensityFunction densityFunction) { throw new UnsupportedOperationException(); }
	public void onSampledCellCorners(int cellY, int cellZ) { throw new UnsupportedOperationException(); }
	public void interpolateY(int blockY, double deltaY) { throw new UnsupportedOperationException(); }
	public void interpolateX(int blockX, double deltaX) { throw new UnsupportedOperationException(); }
	public void interpolateZ(int blockZ, double deltaZ) { throw new UnsupportedOperationException(); }
	public void stopInterpolation() { throw new UnsupportedOperationException(); }
	public void swapBuffers() { throw new UnsupportedOperationException(); }
	public AquiferSampler getAquiferSampler() { throw new UnsupportedOperationException(); }
	protected int getHorizontalCellBlockCount() { throw new UnsupportedOperationException(); }
	protected int getVerticalCellBlockCount() { throw new UnsupportedOperationException(); }
	Blender.BlendResult calculateBlendResult(int blockX, int blockZ) { throw new UnsupportedOperationException(); }
	protected DensityFunction getActualDensityFunction(DensityFunction function) { throw new UnsupportedOperationException(); }
	private DensityFunction getActualDensityFunctionImpl(DensityFunction function) { throw new UnsupportedOperationException(); }
	class BlendAlphaDensityFunction implements ChunkNoiseSampler.ParentedNoiseType {
		public DensityFunction wrapped() { throw new UnsupportedOperationException(); }
		public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) { throw new UnsupportedOperationException(); }
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		public double minValue() { throw new UnsupportedOperationException(); }
		public double maxValue() { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
	}
	class BlendOffsetDensityFunction implements ChunkNoiseSampler.ParentedNoiseType {
		public DensityFunction wrapped() { throw new UnsupportedOperationException(); }
		public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) { throw new UnsupportedOperationException(); }
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		public double minValue() { throw new UnsupportedOperationException(); }
		public double maxValue() { throw new UnsupportedOperationException(); }
		public CodecHolder<? extends DensityFunction> getCodecHolder() { throw new UnsupportedOperationException(); }
	}
	public interface BlockStateSampler {
		BlockState sample(DensityFunction.NoisePos pos);
	}
	static class Cache2D implements DensityFunctionTypes.Wrapper, ChunkNoiseSampler.ParentedNoiseType {
		private DensityFunction delegate;
		private long lastSamplingColumnPos;
		private double lastSamplingResult;
		public Cache2D(DensityFunction delegate) { throw new UnsupportedOperationException(); }
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		public DensityFunction wrapped() { throw new UnsupportedOperationException(); }
		public DensityFunctionTypes.Wrapping.Type type() { throw new UnsupportedOperationException(); }
		public Cache2D() {}
	}
	class CacheOnce implements DensityFunctionTypes.Wrapper, ChunkNoiseSampler.ParentedNoiseType {
		private DensityFunction delegate;
		private long sampleUniqueIndex;
		private long cacheOnceUniqueIndex;
		private double lastSamplingResult;
		private double [] cache;
		public CacheOnce(DensityFunction delegate) { throw new UnsupportedOperationException(); }
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		public DensityFunction wrapped() { throw new UnsupportedOperationException(); }
		public DensityFunctionTypes.Wrapping.Type type() { throw new UnsupportedOperationException(); }
		public CacheOnce() {}
	}
	class CellCache implements DensityFunctionTypes.Wrapper, ChunkNoiseSampler.ParentedNoiseType {
		public DensityFunction delegate;
		public double[] cache;
		public CellCache(DensityFunction delegate) { throw new UnsupportedOperationException(); }
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		public DensityFunction wrapped() { throw new UnsupportedOperationException(); }
		public DensityFunctionTypes.Wrapping.Type type() { throw new UnsupportedOperationException(); }
		public CellCache() {}
	}
	public class DensityInterpolator implements DensityFunctionTypes.Wrapper, ChunkNoiseSampler.ParentedNoiseType {
		public double[][] startDensityBuffer;
		public double[][] endDensityBuffer;
		private DensityFunction delegate;
		private double x0y0z0;
		private double x0y0z1;
		private double x1y0z0;
		private double x1y0z1;
		private double x0y1z0;
		private double x0y1z1;
		private double x1y1z0;
		private double x1y1z1;
		private double x0z0;
		private double x1z0;
		private double x0z1;
		private double x1z1;
		private double z0;
		private double z1;
		private double result;
		public DensityInterpolator(DensityFunction delegate) { throw new UnsupportedOperationException(); }
		private double[][] createBuffer(int sizeZ, int sizeX) { throw new UnsupportedOperationException(); }
		void onSampledCellCorners(int cellY, int cellZ) { throw new UnsupportedOperationException(); }
		void interpolateY(double deltaY) { throw new UnsupportedOperationException(); }
		void interpolateX(double deltaX) { throw new UnsupportedOperationException(); }
		void interpolateZ(double deltaZ) { throw new UnsupportedOperationException(); }
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		public DensityFunction wrapped() { throw new UnsupportedOperationException(); }
		private void swapBuffers() { throw new UnsupportedOperationException(); }
		public DensityFunctionTypes.Wrapping.Type type() { throw new UnsupportedOperationException(); }
		public DensityInterpolator() {}
	}
	class FlatCache implements DensityFunctionTypes.Wrapper, ChunkNoiseSampler.ParentedNoiseType {
		private DensityFunction delegate;
		public double[] cache;
		public int horizontalCacheSize;
		public FlatCache(DensityFunction delegate, boolean sample) { throw new UnsupportedOperationException(); }
		public double sample(DensityFunction.NoisePos pos) { throw new UnsupportedOperationException(); }
		public void fill(double[] densities, DensityFunction.EachApplier applier) { throw new UnsupportedOperationException(); }
		public DensityFunction wrapped() { throw new UnsupportedOperationException(); }
		public DensityFunctionTypes.Wrapping.Type type() { throw new UnsupportedOperationException(); }
		public FlatCache() {}
	}
	interface ParentedNoiseType extends DensityFunction {
		DensityFunction wrapped();
		default double minValue() { throw new UnsupportedOperationException(); }
		default double maxValue() { throw new UnsupportedOperationException(); }
	}
	public ChunkNoiseSampler() {}
}
