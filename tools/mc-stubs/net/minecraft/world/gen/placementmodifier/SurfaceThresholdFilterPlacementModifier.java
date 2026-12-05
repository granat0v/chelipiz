package net.minecraft.world.gen.placementmodifier;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.gen.feature.FeaturePlacementContext;

public class SurfaceThresholdFilterPlacementModifier extends AbstractConditionalPlacementModifier {
	public static MapCodec<SurfaceThresholdFilterPlacementModifier> MODIFIER_CODEC;
	private Heightmap.Type heightmap;
	private int min;
	private int max;
	public SurfaceThresholdFilterPlacementModifier(Heightmap.Type heightmap, int min, int max) { throw new UnsupportedOperationException(); }
	public static SurfaceThresholdFilterPlacementModifier of(Heightmap.Type heightmap, int min, int max) { throw new UnsupportedOperationException(); }
	protected boolean shouldPlace(FeaturePlacementContext context, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public PlacementModifierType<?> getType() { throw new UnsupportedOperationException(); }
	public SurfaceThresholdFilterPlacementModifier() {}
}
