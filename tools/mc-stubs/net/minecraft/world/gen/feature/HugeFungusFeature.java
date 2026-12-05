package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class HugeFungusFeature extends Feature<HugeFungusFeatureConfig> {
	private static float DECORATION_CHANCE;
	private static float THICK_STEM_CORNER_CHANCE;
	private static float VINE_CHANCE_INNER;
	private static int STEM_HEIGHT_MIN;
	private static int STEM_HEIGHT_MAX;
	private static int STEM_HEIGHT_RARE_MULTIPLIER;
	public HugeFungusFeature(Codec<HugeFungusFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<HugeFungusFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private static boolean isReplaceable(StructureWorldAccess world, BlockPos pos, HugeFungusFeatureConfig config, boolean checkConfig) { throw new UnsupportedOperationException(); }
	private void generateStem(StructureWorldAccess world, Random random, HugeFungusFeatureConfig config, BlockPos pos, int stemHeight, boolean thickStem) { throw new UnsupportedOperationException(); }
	private void generateHat(StructureWorldAccess world, Random random, HugeFungusFeatureConfig config, BlockPos pos, int hatHeight, boolean thickStem) { throw new UnsupportedOperationException(); }
	private void placeHatBlock(WorldAccess world, Random random, HugeFungusFeatureConfig config, BlockPos.Mutable pos, float decorationChance, float generationChance, float vineChance) { throw new UnsupportedOperationException(); }
	private void placeWithOptionalVines(WorldAccess world, Random random, BlockPos pos, BlockState state, boolean vines) { throw new UnsupportedOperationException(); }
	private static void generateVines(BlockPos pos, WorldAccess world, Random random) { throw new UnsupportedOperationException(); }
	public HugeFungusFeature() {}
}
