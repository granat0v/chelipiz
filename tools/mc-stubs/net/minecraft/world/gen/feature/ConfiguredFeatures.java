package net.minecraft.world.gen.feature;

import net.minecraft.block.Block;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import java.util.List;

public class ConfiguredFeatures {
	public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> featureRegisterable) { throw new UnsupportedOperationException(); }
	private static BlockPredicate createBlockPredicate(List<Block> validGround) { throw new UnsupportedOperationException(); }
	public static RandomPatchFeatureConfig createRandomPatchFeatureConfig(int tries, RegistryEntry<PlacedFeature> feature) { throw new UnsupportedOperationException(); }
	public static <FC extends FeatureConfig, F extends Feature<FC>>RandomPatchFeatureConfig createRandomPatchFeatureConfig(F feature, FC config, List<Block> predicateBlocks, int tries) { throw new UnsupportedOperationException(); }
	public static <FC extends FeatureConfig, F extends Feature<FC>>RandomPatchFeatureConfig createRandomPatchFeatureConfig(F feature, FC config, List<Block> predicateBlocks) { throw new UnsupportedOperationException(); }
	public static <FC extends FeatureConfig, F extends Feature<FC>>RandomPatchFeatureConfig createRandomPatchFeatureConfig(F feature, FC config) { throw new UnsupportedOperationException(); }
	public static RegistryKey<ConfiguredFeature<?, ?>> of(String id) { throw new UnsupportedOperationException(); }
	public static void register(Registerable<ConfiguredFeature<?, ?>> registerable, RegistryKey<ConfiguredFeature<?, ?>> key, Feature<DefaultFeatureConfig> feature) { throw new UnsupportedOperationException(); }
	public static <FC extends FeatureConfig, F extends Feature<FC>>void register(Registerable<ConfiguredFeature<?, ?>> registerable, RegistryKey<ConfiguredFeature<?, ?>> key, F feature, FC config) { throw new UnsupportedOperationException(); }
}
