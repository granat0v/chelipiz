package net.minecraft.world.gen.placementmodifier;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.feature.FeaturePlacementContext;
import net.minecraft.world.gen.heightprovider.HeightProvider;
import net.minecraft.world.gen.heightprovider.TrapezoidHeightProvider;
import net.minecraft.world.gen.heightprovider.UniformHeightProvider;
import java.util.stream.Stream;

public class HeightRangePlacementModifier extends PlacementModifier {
	public static MapCodec<HeightRangePlacementModifier> MODIFIER_CODEC;
	private HeightProvider height;
	public HeightRangePlacementModifier(HeightProvider height) { throw new UnsupportedOperationException(); }
	public static HeightRangePlacementModifier of(HeightProvider height) { throw new UnsupportedOperationException(); }
	public static HeightRangePlacementModifier uniform(YOffset minOffset, YOffset maxOffset) { throw new UnsupportedOperationException(); }
	public static HeightRangePlacementModifier trapezoid(YOffset minOffset, YOffset maxOffset) { throw new UnsupportedOperationException(); }
	public Stream<BlockPos> getPositions(FeaturePlacementContext context, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public PlacementModifierType<?> getType() { throw new UnsupportedOperationException(); }
	public HeightRangePlacementModifier() {}
}
