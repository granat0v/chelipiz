package net.minecraft.resource.featuretoggle;

import com.mojang.serialization.Codec;
import net.minecraft.util.Identifier;
import java.util.Set;
import java.util.stream.Collectors;

public class FeatureFlags {
	public static FeatureFlag VANILLA;
	public static FeatureFlag TRADE_REBALANCE;
	public static FeatureFlag REDSTONE_EXPERIMENTS;
	public static FeatureFlag MINECART_IMPROVEMENTS;
	public static FeatureManager FEATURE_MANAGER;
	public static Codec<FeatureSet> CODEC;
	public static FeatureSet VANILLA_FEATURES;
	public static FeatureSet DEFAULT_ENABLED_FEATURES;
	public static String printMissingFlags(FeatureSet featuresToCheck, FeatureSet features) { throw new UnsupportedOperationException(); }
	public static String printMissingFlags(FeatureManager featureManager, FeatureSet featuresToCheck, FeatureSet features) { throw new UnsupportedOperationException(); }
	public static boolean isNotVanilla(FeatureSet features) { throw new UnsupportedOperationException(); }
}
