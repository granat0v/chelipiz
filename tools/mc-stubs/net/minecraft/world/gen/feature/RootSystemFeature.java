package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.feature.util.FeatureContext;
import java.util.function.Predicate;

public class RootSystemFeature extends Feature<RootSystemFeatureConfig> {
	public RootSystemFeature(Codec<RootSystemFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<RootSystemFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private static boolean hasSpaceForTree(StructureWorldAccess world, RootSystemFeatureConfig config, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean isAirOrWater(BlockState state, int height, int allowedWaterHeight) { throw new UnsupportedOperationException(); }
	private static boolean generateTreeAndRoots(StructureWorldAccess world, ChunkGenerator generator, RootSystemFeatureConfig config, Random random, BlockPos.Mutable mutablePos, BlockPos origin) { throw new UnsupportedOperationException(); }
	private static void generateRootsColumn(BlockPos origin, int maxY, StructureWorldAccess world, RootSystemFeatureConfig config, Random random) { throw new UnsupportedOperationException(); }
	private static void generateRoots(StructureWorldAccess world, RootSystemFeatureConfig config, Random random, int baseX, int baseZ, BlockPos.Mutable mutablePos) { throw new UnsupportedOperationException(); }
	private static void generateHangingRoots(StructureWorldAccess world, RootSystemFeatureConfig config, Random random, BlockPos origin, BlockPos.Mutable mutablePos) { throw new UnsupportedOperationException(); }
	public RootSystemFeature() {}
}
