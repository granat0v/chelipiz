package net.minecraft.world.gen.placementmodifier;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.gen.feature.FeaturePlacementContext;

public class SurfaceWaterDepthFilterPlacementModifier extends AbstractConditionalPlacementModifier {
	public static MapCodec<SurfaceWaterDepthFilterPlacementModifier> MODIFIER_CODEC;
	private int maxWaterDepth;
	public SurfaceWaterDepthFilterPlacementModifier(int maxWaterDepth) { throw new UnsupportedOperationException(); }
	public static SurfaceWaterDepthFilterPlacementModifier of(int maxWaterDepth) { throw new UnsupportedOperationException(); }
	protected boolean shouldPlace(FeaturePlacementContext context, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public PlacementModifierType<?> getType() { throw new UnsupportedOperationException(); }
	public SurfaceWaterDepthFilterPlacementModifier() {}
}
