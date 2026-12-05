package net.minecraft.world.gen.placementmodifier;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.feature.FeaturePlacementContext;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public abstract class AbstractCountPlacementModifier extends PlacementModifier {
	protected abstract int getCount(Random random, BlockPos pos);
	public Stream<BlockPos> getPositions(FeaturePlacementContext context, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
}
