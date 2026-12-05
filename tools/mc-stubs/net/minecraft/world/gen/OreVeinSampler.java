package net.minecraft.world.gen;

import net.minecraft.SharedConstants;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.math.random.RandomSplitter;
import net.minecraft.world.gen.chunk.ChunkNoiseSampler;
import net.minecraft.world.gen.densityfunction.DensityFunction;

public final class OreVeinSampler {
	private static float DENSITY_THRESHOLD;
	private static int MAX_DENSITY_INTRUSION;
	private static double LIMINAL_DENSITY_REDUCTION;
	private static float BLOCK_GENERATION_CHANCE;
	private static float MIN_ORE_CHANCE;
	private static float MAX_ORE_CHANCE;
	private static float DENSITY_FOR_MAX_ORE_CHANCE;
	private static float RAW_ORE_BLOCK_CHANCE;
	private static float VEIN_GAP_THRESHOLD;
	public OreVeinSampler() { throw new UnsupportedOperationException(); }
	public static ChunkNoiseSampler.BlockStateSampler create(DensityFunction veinToggle, DensityFunction veinRidged, DensityFunction veinGap, RandomSplitter randomDeriver) { throw new UnsupportedOperationException(); }
	public enum VeinType {
		COPPER, IRON;
		VeinType() {}
		public BlockState ore;
		public BlockState rawOreBlock;
		public BlockState stone;
		public int minY;
		public int maxY;
		VeinType(BlockState ore, BlockState rawOreBlock, BlockState stone, int minY, int maxY) { throw new UnsupportedOperationException(); }
	}
}
