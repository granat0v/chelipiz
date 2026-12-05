package net.minecraft.registry;

import com.mojang.serialization.Lifecycle;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryInfo;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class SimpleDefaultedRegistry<T> extends SimpleRegistry<T> implements DefaultedRegistry<T> {
	private Identifier defaultId;
	private RegistryEntry.Reference<T> defaultEntry;
	public SimpleDefaultedRegistry(String defaultId, RegistryKey<? extends Registry<T>> key, Lifecycle lifecycle, boolean intrusive) { throw new UnsupportedOperationException(); }
	public RegistryEntry.Reference<T> add(RegistryKey<T> key, T value, RegistryEntryInfo info) { throw new UnsupportedOperationException(); }
	public int getRawId(T value) { throw new UnsupportedOperationException(); }
	public Identifier getId(T value) { throw new UnsupportedOperationException(); }
	public T get(Identifier id) { throw new UnsupportedOperationException(); }
	public Optional<T> getOptionalValue(Identifier id) { throw new UnsupportedOperationException(); }
	public Optional<RegistryEntry.Reference<T>> getDefaultEntry() { throw new UnsupportedOperationException(); }
	public T get(int index) { throw new UnsupportedOperationException(); }
	public Optional<RegistryEntry.Reference<T>> getRandom(Random random) { throw new UnsupportedOperationException(); }
	public Identifier getDefaultId() { throw new UnsupportedOperationException(); }
	public SimpleDefaultedRegistry() {}
}
