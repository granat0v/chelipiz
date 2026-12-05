package net.minecraft.world.gen.placementmodifier;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.feature.FeaturePlacementContext;
import java.util.stream.Stream;

public class RandomOffsetPlacementModifier extends PlacementModifier {
	public static MapCodec<RandomOffsetPlacementModifier> MODIFIER_CODEC;
	private IntProvider spreadXz;
	private IntProvider spreadY;
	public static RandomOffsetPlacementModifier of(IntProvider spreadXz, IntProvider spreadY) { throw new UnsupportedOperationException(); }
	public static RandomOffsetPlacementModifier vertically(IntProvider spreadY) { throw new UnsupportedOperationException(); }
	public static RandomOffsetPlacementModifier horizontally(IntProvider spreadXz) { throw new UnsupportedOperationException(); }
	public RandomOffsetPlacementModifier(IntProvider spreadXz, IntProvider spreadY) { throw new UnsupportedOperationException(); }
	public Stream<BlockPos> getPositions(FeaturePlacementContext context, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public PlacementModifierType<?> getType() { throw new UnsupportedOperationException(); }
	public RandomOffsetPlacementModifier() {}
}
