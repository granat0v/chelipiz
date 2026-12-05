package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.BambooBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.enums.BambooLeaves;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.ProbabilityConfig;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class BambooFeature extends Feature<ProbabilityConfig> {
	private static BlockState BAMBOO;
	private static BlockState BAMBOO_TOP_1;
	private static BlockState BAMBOO_TOP_2;
	private static BlockState BAMBOO_TOP_3;
	public BambooFeature(Codec<ProbabilityConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<ProbabilityConfig> context) { throw new UnsupportedOperationException(); }
	public BambooFeature() {}
}
