package net.minecraft.world.gen.placementmodifier;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import net.minecraft.world.gen.feature.FeaturePlacementContext;
import java.util.stream.Stream;

public class EnvironmentScanPlacementModifier extends PlacementModifier {
	private Direction direction;
	private BlockPredicate targetPredicate;
	private BlockPredicate allowedSearchPredicate;
	private int maxSteps;
	public static MapCodec<EnvironmentScanPlacementModifier> MODIFIER_CODEC;
	public EnvironmentScanPlacementModifier(Direction direction, BlockPredicate targetPredicate, BlockPredicate allowedSearchPredicate, int maxSteps) { throw new UnsupportedOperationException(); }
	public static EnvironmentScanPlacementModifier of(Direction direction, BlockPredicate targetPredicate, BlockPredicate allowedSearchPredicate, int maxSteps) { throw new UnsupportedOperationException(); }
	public static EnvironmentScanPlacementModifier of(Direction direction, BlockPredicate targetPredicate, int maxSteps) { throw new UnsupportedOperationException(); }
	public Stream<BlockPos> getPositions(FeaturePlacementContext context, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public PlacementModifierType<?> getType() { throw new UnsupportedOperationException(); }
	public EnvironmentScanPlacementModifier() {}
}
