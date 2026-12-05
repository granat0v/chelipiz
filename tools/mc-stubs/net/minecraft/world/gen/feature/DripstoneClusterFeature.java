package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.floatprovider.ClampedNormalFloatProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.gen.feature.util.CaveSurface;
import net.minecraft.world.gen.feature.util.DripstoneHelper;
import net.minecraft.world.gen.feature.util.FeatureContext;
import java.util.Optional;
import java.util.OptionalInt;

public class DripstoneClusterFeature extends Feature<DripstoneClusterFeatureConfig> {
	public DripstoneClusterFeature(Codec<DripstoneClusterFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<DripstoneClusterFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private void generateColumn(StructureWorldAccess world, Random random, BlockPos pos, int localX, int localZ, float wetness, double dripstoneChance, int maxHeight, float density, DripstoneClusterFeatureConfig config) { throw new UnsupportedOperationException(); }
	private boolean isLava(WorldView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private int getHeight(Random random, int localX, int localZ, float density, int maxHeight, DripstoneClusterFeatureConfig config) { throw new UnsupportedOperationException(); }
	private boolean canWaterSpawn(StructureWorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private boolean isStoneOrWater(WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void placeDripstoneBlocks(StructureWorldAccess world, BlockPos pos, int height, Direction direction) { throw new UnsupportedOperationException(); }
	private double dripstoneChance(int radiusX, int radiusZ, int localX, int localZ, DripstoneClusterFeatureConfig config) { throw new UnsupportedOperationException(); }
	private static float clampedGaussian(Random random, float min, float max, float mean, float deviation) { throw new UnsupportedOperationException(); }
	public DripstoneClusterFeature() {}
}
