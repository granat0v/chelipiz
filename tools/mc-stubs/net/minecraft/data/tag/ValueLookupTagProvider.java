package net.minecraft.data.tag;

import net.minecraft.data.DataOutput;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.TagBuilder;
import net.minecraft.registry.tag.TagKey;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

public abstract class ValueLookupTagProvider<T> extends TagProvider<T> {
	private Function<T, RegistryKey<T>> valueToKey;
	public ValueLookupTagProvider(DataOutput output, RegistryKey<? extends Registry<T>> registryRef, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture, Function<T, RegistryKey<T>> valueToKey) { throw new UnsupportedOperationException(); }
	public ValueLookupTagProvider(DataOutput output, RegistryKey<? extends Registry<T>> registryRef, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture, CompletableFuture<TagProvider.TagLookup<T>> parentTagLookupFuture, Function<T, RegistryKey<T>> valueToKey) { throw new UnsupportedOperationException(); }
	protected ProvidedTagBuilder<T, T> builder(TagKey<T> tag) { throw new UnsupportedOperationException(); }
	public ValueLookupTagProvider() {}
}
