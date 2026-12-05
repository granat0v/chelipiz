package net.minecraft.registry;

import com.mojang.serialization.Codec;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.entry.RegistryEntryListCodec;
import net.minecraft.registry.entry.RegistryFixedCodec;

public class RegistryCodecs {
	public static <E>Codec<RegistryEntryList<E>> entryList(RegistryKey<? extends Registry<E>> registryRef, Codec<E> elementCodec) { throw new UnsupportedOperationException(); }
	public static <E>Codec<RegistryEntryList<E>> entryList(RegistryKey<? extends Registry<E>> registryRef, Codec<E> elementCodec, boolean alwaysSerializeAsList) { throw new UnsupportedOperationException(); }
	public static <E>Codec<RegistryEntryList<E>> entryList(RegistryKey<? extends Registry<E>> registryRef) { throw new UnsupportedOperationException(); }
	public static <E>Codec<RegistryEntryList<E>> entryList(RegistryKey<? extends Registry<E>> registryRef, boolean alwaysSerializeAsList) { throw new UnsupportedOperationException(); }
}
