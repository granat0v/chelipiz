package net.minecraft.world.gen.feature;

import com.google.common.collect.Lists;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.BuddingAmethystBlock;
import net.minecraft.fluid.FluidState;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
import net.minecraft.util.math.random.CheckedRandom;
import net.minecraft.util.math.random.ChunkRandom;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;
import java.util.List;
import java.util.function.Predicate;

public class GeodeFeature extends Feature<GeodeFeatureConfig> {
	private static Direction[] DIRECTIONS;
	private static int NOISE_OCTAVE;
	private static int CRACK_DIRECTION_COUNT;
	public GeodeFeature(Codec<GeodeFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<GeodeFeatureConfig> context) { throw new UnsupportedOperationException(); }
	public GeodeFeature() {}
}
