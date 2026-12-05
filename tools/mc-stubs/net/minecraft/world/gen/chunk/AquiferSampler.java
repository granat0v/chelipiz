package net.minecraft.world.gen.chunk;

import net.minecraft.SharedConstants;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.math.random.RandomSplitter;
import net.minecraft.world.biome.source.util.VanillaBiomeParameters;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.gen.densityfunction.DensityFunction;
import net.minecraft.world.gen.noise.NoiseRouter;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;

public interface AquiferSampler {
	static AquiferSampler aquifer(ChunkNoiseSampler chunkNoiseSampler, ChunkPos chunkPos, NoiseRouter noiseRouter, RandomSplitter randomSplitter, int minimumY, int height, AquiferSampler.FluidLevelSampler fluidLevelSampler) { throw new UnsupportedOperationException(); }
	static AquiferSampler seaLevel(AquiferSampler.FluidLevelSampler fluidLevelSampler) { throw new UnsupportedOperationException(); }
	BlockState apply(DensityFunction.NoisePos pos, double density);
	boolean needsFluidTick();
	public record FluidLevel(int y, BlockState state) {
		public BlockState getBlockState(int blockY) { throw new UnsupportedOperationException(); }
	}
	public interface FluidLevelSampler {
		AquiferSampler.FluidLevel getFluidLevel(int x, int y, int z);
	}
	public static class Impl implements AquiferSampler {
		private static int GRID_SIZE_X;
		private static int GRID_SIZE_Y;
		private static int GRID_SIZE_Z;
		private static int GRID_STEP_X;
		private static int GRID_STEP_Y;
		private static int GRID_STEP_Z;
		private static int BLOCK_STEP_X;
		private static int BLOCK_STEP_Y;
		private static int BLOCK_STEP_Z;
		private static int GRID_HALF_X;
		private static int GRID_HALF_Z;
		private static int Y_SCALE;
		private static double NEEDS_FLUID_TICK_DISTANCE_THRESHOLD;
		private static int START_X_OFFSET;
		private static int START_X_STEP;
		private static int START_Z_OFFSET;
		private static int START_Z_STEP;
		private static int START_Y_OFFSET;
		private static int START_Y_STEP;
		private static int END_X_STEP;
		private static int END_Y_STEP;
		private static int END_Z_STEP;
		private ChunkNoiseSampler chunkNoiseSampler;
		private DensityFunction barrierNoise;
		private DensityFunction fluidLevelFloodednessNoise;
		private DensityFunction fluidLevelSpreadNoise;
		private DensityFunction fluidTypeNoise;
		private RandomSplitter randomDeriver;
		private AquiferSampler.FluidLevel[] waterLevels;
		private long[] blockPositions;
		private AquiferSampler.FluidLevelSampler fluidLevelSampler;
		private DensityFunction erosionDensityFunction;
		private DensityFunction depthDensityFunction;
		private boolean needsFluidTick;
		private int maxLocalY;
		private int startX;
		private int startY;
		private int startZ;
		private int sizeX;
		private int sizeZ;
		private static int[][] CHUNK_POS_OFFSETS;
		public Impl(ChunkNoiseSampler chunkNoiseSampler, ChunkPos chunkPos, NoiseRouter noiseRouter, RandomSplitter randomSplitter, int minimumY, int height, AquiferSampler.FluidLevelSampler fluidLevelSampler) { throw new UnsupportedOperationException(); }
		private int index(int x, int y, int z) { throw new UnsupportedOperationException(); }
		public BlockState apply(DensityFunction.NoisePos pos, double density) { throw new UnsupportedOperationException(); }
		public boolean needsFluidTick() { throw new UnsupportedOperationException(); }
		private static double maxDistance(int i, int a) { throw new UnsupportedOperationException(); }
		private double calculateDensity(DensityFunction.NoisePos pos, MutableDouble barrierCache, AquiferSampler.FluidLevel levelA, AquiferSampler.FluidLevel levelB) { throw new UnsupportedOperationException(); }
		private static int getLocalX(int i) { throw new UnsupportedOperationException(); }
		private static int toWorldX(int i, int j) { throw new UnsupportedOperationException(); }
		private static int getLocalY(int i) { throw new UnsupportedOperationException(); }
		private static int toWorldY(int i, int j) { throw new UnsupportedOperationException(); }
		private static int getLocalZ(int i) { throw new UnsupportedOperationException(); }
		private static int toWorldZ(int i, int j) { throw new UnsupportedOperationException(); }
		private AquiferSampler.FluidLevel getWaterLevel(int cellIndex) { throw new UnsupportedOperationException(); }
		private AquiferSampler.FluidLevel getFluidLevel(int blockX, int blockY, int blockZ) { throw new UnsupportedOperationException(); }
		private int addSurfaceOffset(int i) { throw new UnsupportedOperationException(); }
		private int getFluidBlockY(int blockX, int blockY, int blockZ, AquiferSampler.FluidLevel defaultFluidLevel, int surfaceHeightEstimate, boolean nearSurface) { throw new UnsupportedOperationException(); }
		private int getNoiseBasedFluidLevel(int blockX, int blockY, int blockZ, int surfaceHeightEstimate) { throw new UnsupportedOperationException(); }
		private BlockState getFluidBlockState(int blockX, int blockY, int blockZ, AquiferSampler.FluidLevel defaultFluidLevel, int fluidLevel) { throw new UnsupportedOperationException(); }
		public Impl() {}
	}
}
