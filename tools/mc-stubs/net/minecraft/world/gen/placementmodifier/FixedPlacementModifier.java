package net.minecraft.world.gen.placementmodifier;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.feature.FeaturePlacementContext;
import java.util.List;
import java.util.stream.Stream;

public class FixedPlacementModifier extends PlacementModifier {
	public static MapCodec<FixedPlacementModifier> CODEC;
	private List<BlockPos> positions;
	public static FixedPlacementModifier of(BlockPos... positions) { throw new UnsupportedOperationException(); }
	public FixedPlacementModifier(List<BlockPos> positions) { throw new UnsupportedOperationException(); }
	public Stream<BlockPos> getPositions(FeaturePlacementContext context, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static boolean chunkSectionMatchesPos(int chunkSectionX, int chunkSectionZ, BlockPos pos) { throw new UnsupportedOperationException(); }
	public PlacementModifierType<?> getType() { throw new UnsupportedOperationException(); }
	public FixedPlacementModifier() {}
}
