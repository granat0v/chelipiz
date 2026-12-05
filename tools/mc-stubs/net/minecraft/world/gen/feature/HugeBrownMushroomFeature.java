package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.block.MushroomBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.WorldAccess;

public class HugeBrownMushroomFeature extends HugeMushroomFeature {
	private static int CAP_MIN_Y;
	public HugeBrownMushroomFeature(Codec<HugeMushroomFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	protected void generateCap(WorldAccess world, Random random, BlockPos start, int y, BlockPos.Mutable mutable, HugeMushroomFeatureConfig config) { throw new UnsupportedOperationException(); }
	protected int getCapSize(int i, int j, int capSize, int y) { throw new UnsupportedOperationException(); }
	public HugeBrownMushroomFeature() {}
}
