package net.minecraft.world.gen.placementmodifier;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import net.minecraft.world.gen.feature.FeaturePlacementContext;

public class BlockFilterPlacementModifier extends AbstractConditionalPlacementModifier {
	public static MapCodec<BlockFilterPlacementModifier> MODIFIER_CODEC;
	private BlockPredicate predicate;
	public BlockFilterPlacementModifier(BlockPredicate predicate) { throw new UnsupportedOperationException(); }
	public static BlockFilterPlacementModifier of(BlockPredicate predicate) { throw new UnsupportedOperationException(); }
	protected boolean shouldPlace(FeaturePlacementContext context, Random random, BlockPos pos) { throw new UnsupportedOperationException(); }
	public PlacementModifierType<?> getType() { throw new UnsupportedOperationException(); }
	public BlockFilterPlacementModifier() {}
}
