package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;

public class RootSystemFeatureConfig implements FeatureConfig {
	public static Codec<RootSystemFeatureConfig> CODEC;
	public RegistryEntry<PlacedFeature> feature;
	public int requiredVerticalSpaceForTree;
	public int rootRadius;
	public TagKey<Block> rootReplaceable;
	public BlockStateProvider rootStateProvider;
	public int rootPlacementAttempts;
	public int maxRootColumnHeight;
	public int hangingRootRadius;
	public int hangingRootVerticalSpan;
	public BlockStateProvider hangingRootStateProvider;
	public int hangingRootPlacementAttempts;
	public int allowedVerticalWaterForTree;
	public BlockPredicate predicate;
	public RootSystemFeatureConfig(RegistryEntry<PlacedFeature> feature, int requiredVerticalSpaceForTree, int rootRadius, TagKey<Block> rootReplaceable, BlockStateProvider rootStateProvider, int rootPlacementAttempts, int maxRootColumnHeight, int hangingRootRadius, int hangingRootVerticalSpan, BlockStateProvider hangingRootStateProvider, int hangingRootPlacementAttempts, int allowedVerticalWaterForTree, BlockPredicate predicate) { throw new UnsupportedOperationException(); }
	public RootSystemFeatureConfig() {}
}
