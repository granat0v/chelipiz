package net.minecraft.resource.featuretoggle;

import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import java.util.Set;

public interface ToggleableFeature {
	public static final Set<RegistryKey<? extends Registry<? extends ToggleableFeature>>> FEATURE_ENABLED_REGISTRY_KEYS = null;
	FeatureSet getRequiredFeatures();
	default boolean isEnabled(FeatureSet enabledFeatures) { throw new UnsupportedOperationException(); }
}
