package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class BlockColumnFeature extends Feature<BlockColumnFeatureConfig> {
	public BlockColumnFeature(Codec<BlockColumnFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<BlockColumnFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private static void adjustLayerHeights(int[] layerHeights, int expectedHeight, int actualHeight, boolean prioritizeTip) { throw new UnsupportedOperationException(); }
	public BlockColumnFeature() {}
}
