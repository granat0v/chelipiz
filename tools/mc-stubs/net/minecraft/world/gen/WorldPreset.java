package net.minecraft.world.gen;

import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.world.dimension.DimensionOptions;
import net.minecraft.world.dimension.DimensionOptionsRegistryHolder;
import java.util.Map;
import java.util.Optional;

public class WorldPreset {
	public static Codec<WorldPreset> CODEC;
	public static Codec<RegistryEntry<WorldPreset>> ENTRY_CODEC;
	private Map<RegistryKey<DimensionOptions>, DimensionOptions> dimensions;
	public WorldPreset(Map<RegistryKey<DimensionOptions>, DimensionOptions> dimensions) { throw new UnsupportedOperationException(); }
	private ImmutableMap<RegistryKey<DimensionOptions>, DimensionOptions> collectDimensions() { throw new UnsupportedOperationException(); }
	public DimensionOptionsRegistryHolder createDimensionsRegistryHolder() { throw new UnsupportedOperationException(); }
	public Optional<DimensionOptions> getOverworld() { throw new UnsupportedOperationException(); }
	private static DataResult<WorldPreset> validate(WorldPreset preset) { throw new UnsupportedOperationException(); }
	public WorldPreset() {}
}
