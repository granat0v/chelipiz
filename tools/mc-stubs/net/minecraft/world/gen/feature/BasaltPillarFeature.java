package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class BasaltPillarFeature extends Feature<DefaultFeatureConfig> {
	public BasaltPillarFeature(Codec<DefaultFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<DefaultFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private void tryPlaceBasalt(WorldAccess world, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	private boolean stopOrPlaceBasalt(WorldAccess world, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public BasaltPillarFeature() {}
}
