package net.minecraft.predicate;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;

public record TagPredicate<T>(TagKey<T> tag, boolean expected) {
	public static <T>Codec<TagPredicate<T>> createCodec(RegistryKey<? extends Registry<T>> registryRef) { throw new UnsupportedOperationException(); }
	public static <T>TagPredicate<T> expected(TagKey<T> tag) { throw new UnsupportedOperationException(); }
	public static <T>TagPredicate<T> unexpected(TagKey<T> tag) { throw new UnsupportedOperationException(); }
	public boolean test(RegistryEntry<T> registryEntry) { throw new UnsupportedOperationException(); }
}
