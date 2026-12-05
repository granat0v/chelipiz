package net.minecraft.world.gen.placementmodifier;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.gen.feature.FeaturePlacementContext;
import java.util.stream.Stream;

public class HeightmapPlacementModifier extends PlacementModifier {
	public static MapCodec<HeightmapPlacementModifier> MODIFIER_CODEC;
	private Heightmap.Type heightmap;
	public HeightmapPlacementModifier(Heightmap.Type heightmap) { throw new UnsupportedOperationException(); }
	public static HeightmapPlacementModifier of(Heightmap.Type heightmap) { throw new UnsupportedOperationException(); }
	public Stream<BlockPos> getPositions(FeaturePlacementContext context, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public PlacementModifierType<?> getType() { throw new UnsupportedOperationException(); }
	public HeightmapPlacementModifier() {}
}
