package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;

public abstract class HugeMushroomFeature extends Feature<HugeMushroomFeatureConfig> {
	public HugeMushroomFeature(Codec<HugeMushroomFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	protected void generateStem(WorldAccess world, Random random, BlockPos pos, HugeMushroomFeatureConfig config, int height, BlockPos.Mutable mutablePos) { throw new UnsupportedOperationException(); }
	protected void generateStem(WorldAccess world, BlockPos.Mutable pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected int getHeight(Random random) { throw new UnsupportedOperationException(); }
	protected boolean canGenerate(WorldAccess world, BlockPos pos, int height, BlockPos.Mutable mutablePos, HugeMushroomFeatureConfig config) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<HugeMushroomFeatureConfig> context) { throw new UnsupportedOperationException(); }
	protected abstract int getCapSize(int i, int j, int capSize, int y);
	protected abstract void generateCap(WorldAccess world, Random random, BlockPos start, int y, BlockPos.Mutable mutable, HugeMushroomFeatureConfig config);
	public HugeMushroomFeature() {}
}
