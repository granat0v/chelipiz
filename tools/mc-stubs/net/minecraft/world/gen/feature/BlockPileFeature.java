package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class BlockPileFeature extends Feature<BlockPileFeatureConfig> {
	public BlockPileFeature(Codec<BlockPileFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<BlockPileFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private boolean canPlace(WorldAccess world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	private void addPileBlock(WorldAccess world, BlockPos pos, Random random, BlockPileFeatureConfig config) { throw new UnsupportedOperationException(); }
	public BlockPileFeature() {}
}
