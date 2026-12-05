package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class IceSpikeFeature extends Feature<DefaultFeatureConfig> {
	private static int MIN_Y_ABOVE_BOTTOM;
	private static int TALL_SPIKE_CHANCE;
	private static int TALL_SPIKE_LIFT_MIN;
	private static int TALL_SPIKE_LIFT_EXTRA;
	private static int ROOT_DEPTH_LIMIT;
	private static int ROOT_SKIP_CHANCE;
	public IceSpikeFeature(Codec<DefaultFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<DefaultFeatureConfig> context) { throw new UnsupportedOperationException(); }
	public IceSpikeFeature() {}
}
