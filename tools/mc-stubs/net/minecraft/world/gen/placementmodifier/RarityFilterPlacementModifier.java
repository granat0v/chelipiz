package net.minecraft.world.gen.placementmodifier;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.feature.FeaturePlacementContext;

public class RarityFilterPlacementModifier extends AbstractConditionalPlacementModifier {
	public static MapCodec<RarityFilterPlacementModifier> MODIFIER_CODEC;
	private int chance;
	public RarityFilterPlacementModifier(int chance) { throw new UnsupportedOperationException(); }
	public static RarityFilterPlacementModifier of(int chance) { throw new UnsupportedOperationException(); }
	protected boolean shouldPlace(FeaturePlacementContext context, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public PlacementModifierType<?> getType() { throw new UnsupportedOperationException(); }
	public RarityFilterPlacementModifier() {}
}
