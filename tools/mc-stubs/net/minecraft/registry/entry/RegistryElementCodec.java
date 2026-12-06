package net.minecraft.registry.entry;

import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Lifecycle;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryOps;
import net.minecraft.util.Identifier;
import java.util.Optional;

public final class RegistryElementCodec<E> implements Codec<RegistryEntry<E>> {
	private RegistryKey<? extends Registry<E>> registryRef;
	private Codec<E> elementCodec;
	private boolean allowInlineDefinitions;
	public static <E>RegistryElementCodec<E> of(RegistryKey<? extends Registry<E>> registryRef, Codec<E> elementCodec) { throw new UnsupportedOperationException(); }
	public static <E>RegistryElementCodec<E> of(RegistryKey<? extends Registry<E>> registryRef, Codec<E> elementCodec, boolean allowInlineDefinitions) { throw new UnsupportedOperationException(); }
	public RegistryElementCodec(RegistryKey<? extends Registry<E>> registryRef, Codec<E> elementCodec, boolean allowInlineDefinitions) { throw new UnsupportedOperationException(); }
	public <T>DataResult<T> encode(RegistryEntry<E> registryEntry, DynamicOps<T> dynamicOps, T object) { throw new UnsupportedOperationException(); }
	public <T>DataResult<Pair<RegistryEntry<E>, T>> decode(DynamicOps<T> ops, T input) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public RegistryElementCodec() {}
}
