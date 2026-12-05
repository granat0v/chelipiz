package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.TallSeagrassBlock;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.ProbabilityConfig;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class SeagrassFeature extends Feature<ProbabilityConfig> {
	public SeagrassFeature(Codec<ProbabilityConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<ProbabilityConfig> context) { throw new UnsupportedOperationException(); }
	public SeagrassFeature() {}
}
