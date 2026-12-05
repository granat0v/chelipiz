package net.minecraft.world.gen.placementmodifier;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.gen.feature.FeaturePlacementContext;
import java.util.stream.Stream;
import java.util.stream.Stream.Builder;

public class CountMultilayerPlacementModifier extends PlacementModifier {
	public static MapCodec<CountMultilayerPlacementModifier> MODIFIER_CODEC;
	private IntProvider count;
	public CountMultilayerPlacementModifier(IntProvider count) { throw new UnsupportedOperationException(); }
	public static CountMultilayerPlacementModifier of(IntProvider count) { throw new UnsupportedOperationException(); }
	public static CountMultilayerPlacementModifier of(int count) { throw new UnsupportedOperationException(); }
	public Stream<BlockPos> getPositions(FeaturePlacementContext context, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public PlacementModifierType<?> getType() { throw new UnsupportedOperationException(); }
	private static int findPos(FeaturePlacementContext context, int x, int y, int z, int targetLayer) { throw new UnsupportedOperationException(); }
	private static boolean blocksSpawn(BlockState state) { throw new UnsupportedOperationException(); }
	public CountMultilayerPlacementModifier() {}
}
