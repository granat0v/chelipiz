package net.minecraft.world.gen.placementmodifier;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.feature.FeaturePlacementContext;
import java.util.stream.Stream;

public class SquarePlacementModifier extends PlacementModifier {
	private static SquarePlacementModifier INSTANCE;
	public static MapCodec<SquarePlacementModifier> MODIFIER_CODEC;
	public static SquarePlacementModifier of() { throw new UnsupportedOperationException(); }
	public Stream<BlockPos> getPositions(FeaturePlacementContext context, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public PlacementModifierType<?> getType() { throw new UnsupportedOperationException(); }
}
