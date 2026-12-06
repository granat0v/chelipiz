package net.minecraft.registry.entry;

import com.mojang.datafixers.util.Either;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryOps;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.dynamic.Codecs;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RegistryEntryListCodec<E> implements Codec<RegistryEntryList<E>> {
	private RegistryKey<? extends Registry<E>> registry;
	private Codec<RegistryEntry<E>> entryCodec;
	private Codec<List<RegistryEntry<E>>> directEntryListCodec;
	private Codec<Either<TagKey<E>, List<RegistryEntry<E>>>> entryListStorageCodec;
	private static <E>Codec<List<RegistryEntry<E>>> createDirectEntryListCodec(Codec<RegistryEntry<E>> entryCodec, boolean alwaysSerializeAsList) { throw new UnsupportedOperationException(); }
	public static <E>Codec<RegistryEntryList<E>> create(RegistryKey<? extends Registry<E>> registryRef, Codec<RegistryEntry<E>> entryCodec, boolean alwaysSerializeAsList) { throw new UnsupportedOperationException(); }
	public RegistryEntryListCodec(RegistryKey<? extends Registry<E>> registry, Codec<RegistryEntry<E>> entryCodec, boolean alwaysSerializeAsList) { throw new UnsupportedOperationException(); }
	public <T>DataResult<Pair<RegistryEntryList<E>, T>> decode(DynamicOps<T> ops, T input) { throw new UnsupportedOperationException(); }
	private static <E>DataResult<RegistryEntryList<E>> get(RegistryEntryLookup<E> registry, TagKey<E> tag) { throw new UnsupportedOperationException(); }
	public <T>DataResult<T> encode(RegistryEntryList<E> registryEntryList, DynamicOps<T> dynamicOps, T object) { throw new UnsupportedOperationException(); }
	private <T>DataResult<Pair<RegistryEntryList<E>, T>> decodeDirect(DynamicOps<T> ops, T input) { throw new UnsupportedOperationException(); }
	private <T>DataResult<T> encodeDirect(RegistryEntryList<E> entryList, DynamicOps<T> ops, T prefix) { throw new UnsupportedOperationException(); }
	public RegistryEntryListCodec() {}
}
