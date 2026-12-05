package net.minecraft.data.tag.vanilla;

import net.minecraft.data.DataOutput;
import net.minecraft.data.tag.SimpleTagProvider;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.FlatLevelGeneratorPresetTags;
import net.minecraft.world.gen.FlatLevelGeneratorPreset;
import net.minecraft.world.gen.FlatLevelGeneratorPresets;
import java.util.concurrent.CompletableFuture;

public class VanillaFlatLevelGeneratorPresetTagProvider extends SimpleTagProvider<FlatLevelGeneratorPreset> {
	public VanillaFlatLevelGeneratorPresetTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) { throw new UnsupportedOperationException(); }
	protected void configure(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public VanillaFlatLevelGeneratorPresetTagProvider() {}
}
