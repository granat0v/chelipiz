package net.minecraft.entity;

import net.minecraft.entity.spawn.SpawnContext;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Identifier;
import net.minecraft.world.ServerWorldAccess;
import java.util.Optional;
import java.util.stream.Stream;

public class Variants {
	public static String VARIANT_NBT_KEY;
	public static <T>RegistryEntry<T> getOrDefaultOrThrow(DynamicRegistryManager registries, RegistryKey<T> variantKey) { throw new UnsupportedOperationException(); }
	public static <T>RegistryEntry<T> getDefaultOrThrow(DynamicRegistryManager registries, RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
	public static <T>void writeData(WriteView view, RegistryEntry<T> variantEntry) { throw new UnsupportedOperationException(); }
	public static <T>Optional<RegistryEntry<T>> fromData(ReadView view, RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
	public static <T extends VariantSelectorProvider<SpawnContext, ?>>Optional<RegistryEntry.Reference<T>> select(SpawnContext context, RegistryKey<Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
}
