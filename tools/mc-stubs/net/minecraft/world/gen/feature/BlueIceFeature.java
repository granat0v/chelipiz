package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class BlueIceFeature extends Feature<DefaultFeatureConfig> {
	public BlueIceFeature(Codec<DefaultFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	private static int SPREAD_ITERATIONS;
	private static int BASE_SPREAD_RADIUS;
	public boolean generate(FeatureContext<DefaultFeatureConfig> context) { throw new UnsupportedOperationException(); }
	public BlueIceFeature() {}
}
