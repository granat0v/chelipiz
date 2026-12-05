package net.minecraft.data.tag;

import com.google.common.collect.Maps;
import net.minecraft.data.DataOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.DataWriter;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.TagBuilder;
import net.minecraft.registry.tag.TagEntry;
import net.minecraft.registry.tag.TagFile;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public abstract class TagProvider<T> implements DataProvider {
	protected DataOutput.PathResolver pathResolver;
	private CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture;
	private CompletableFuture<Void> registryLoadFuture;
	private CompletableFuture<TagProvider.TagLookup<T>> parentTagLookupFuture;
	protected RegistryKey<? extends Registry<T>> registryRef;
	private Map<Identifier, TagBuilder> tagBuilders;
	public TagProvider(DataOutput output, RegistryKey<? extends Registry<T>> registryRef, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) { throw new UnsupportedOperationException(); }
	public TagProvider(DataOutput output, RegistryKey<? extends Registry<T>> registryRef, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture, CompletableFuture<TagProvider.TagLookup<T>> parentTagLookupFuture) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	protected abstract void configure(RegistryWrapper.WrapperLookup registries);
	public CompletableFuture<?> run(DataWriter writer) { throw new UnsupportedOperationException(); }
	protected TagBuilder getTagBuilder(TagKey<T> tag) { throw new UnsupportedOperationException(); }
	public CompletableFuture<TagProvider.TagLookup<T>> getTagLookupFuture() { throw new UnsupportedOperationException(); }
	protected CompletableFuture<RegistryWrapper.WrapperLookup> getRegistriesFuture() { throw new UnsupportedOperationException(); }
	public interface TagLookup<T> extends Function<TagKey<T>, Optional<TagBuilder>> {
		static <T>TagProvider.TagLookup<T> empty() { throw new UnsupportedOperationException(); }
		default boolean contains(TagKey<T> tag) { throw new UnsupportedOperationException(); }
	}
	public TagProvider() {}
}
