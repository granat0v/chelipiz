package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.WorldAccess;
import java.util.List;
import java.util.stream.Stream;

public class CoralClawFeature extends CoralFeature {
	public CoralClawFeature(Codec<DefaultFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	protected boolean generateCoral(WorldAccess world, Random random, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public CoralClawFeature() {}
}
