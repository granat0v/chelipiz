package net.minecraft.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.math.VerticalSurfaceType;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;

public class VegetationPatchFeatureConfig implements FeatureConfig {
	public static Codec<VegetationPatchFeatureConfig> CODEC;
	public TagKey<Block> replaceable;
	public BlockStateProvider groundState;
	public RegistryEntry<PlacedFeature> vegetationFeature;
	public VerticalSurfaceType surface;
	public IntProvider depth;
	public float extraBottomBlockChance;
	public int verticalRange;
	public float vegetationChance;
	public IntProvider horizontalRadius;
	public float extraEdgeColumnChance;
	public VegetationPatchFeatureConfig(TagKey<Block> replaceable, BlockStateProvider groundState, RegistryEntry<PlacedFeature> vegetationFeature, VerticalSurfaceType surface, IntProvider depth, float extraBottomBlockChance, int verticalRange, float vegetationChance, IntProvider horizontalRadius, float extraEdgeColumnChance) { throw new UnsupportedOperationException(); }
	public VegetationPatchFeatureConfig() {}
}
