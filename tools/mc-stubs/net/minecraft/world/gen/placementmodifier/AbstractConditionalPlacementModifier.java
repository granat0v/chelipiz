package net.minecraft.world.gen.placementmodifier;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.feature.FeaturePlacementContext;
import java.util.stream.Stream;

public abstract class AbstractConditionalPlacementModifier extends PlacementModifier {
	public final Stream<BlockPos> getPositions(FeaturePlacementContext context, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected abstract boolean shouldPlace(FeaturePlacementContext context, Random random, BlockPos pos);
}
