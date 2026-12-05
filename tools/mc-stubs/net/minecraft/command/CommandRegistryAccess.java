package net.minecraft.command;

import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.resource.featuretoggle.FeatureSet;
import java.util.Optional;
import java.util.stream.Stream;

public interface CommandRegistryAccess extends RegistryWrapper.WrapperLookup {
	static CommandRegistryAccess of(RegistryWrapper.WrapperLookup registries, FeatureSet enabledFeatures) { throw new UnsupportedOperationException(); }
	FeatureSet getEnabledFeatures();
}
