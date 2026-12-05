package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class ScatteredOreFeature extends Feature<OreFeatureConfig> {
	private static int MAX_SPREAD;
	public ScatteredOreFeature(Codec<OreFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<OreFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private void setPos(BlockPos.Mutable mutable, Random random, BlockPos origin, int spread) { throw new UnsupportedOperationException(); }
	private int getSpread(Random random, int spread) { throw new UnsupportedOperationException(); }
	public ScatteredOreFeature() {}
}
