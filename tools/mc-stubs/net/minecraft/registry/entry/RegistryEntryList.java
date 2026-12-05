package net.minecraft.registry.entry;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.datafixers.util.Either;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Util;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Stream;

public interface RegistryEntryList<T> extends Iterable<RegistryEntry<T>> {
	Stream<RegistryEntry<T>> stream();
	int size();
	boolean isBound();
	Either<TagKey<T>, List<RegistryEntry<T>>> getStorage();
	Optional<RegistryEntry<T>> getRandom(Random random);
	RegistryEntry<T> get(int index);
	boolean contains(RegistryEntry<T> entry);
	boolean ownerEquals(RegistryEntryOwner<T> owner);
	Optional<TagKey<T>> getTagKey();
	static <T>RegistryEntryList.Named<T> of(RegistryEntryOwner<T> owner, TagKey<T> tagKey) { throw new UnsupportedOperationException(); }
	static <T>RegistryEntryList<T> empty() { throw new UnsupportedOperationException(); }
	static <T>RegistryEntryList.Direct<T> of(RegistryEntry<T>... entries) { throw new UnsupportedOperationException(); }
	static <T>RegistryEntryList.Direct<T> of(List<? extends RegistryEntry<T>> entries) { throw new UnsupportedOperationException(); }
	static <E, T>RegistryEntryList.Direct<T> of(Function<E, RegistryEntry<T>> mapper, E... values) { throw new UnsupportedOperationException(); }
	static <E, T>RegistryEntryList.Direct<T> of(Function<E, RegistryEntry<T>> mapper, Collection<E> values) { throw new UnsupportedOperationException(); }
	final class Direct<T> extends RegistryEntryList.ListBacked<T> {
		static RegistryEntryList.Direct<?> EMPTY;
		private List<RegistryEntry<T>> entries;
		private Set<RegistryEntry<T>> entrySet;
		public Direct(List<RegistryEntry<T>> entries) { throw new UnsupportedOperationException(); }
		protected List<RegistryEntry<T>> getEntries() { throw new UnsupportedOperationException(); }
		public boolean isBound() { throw new UnsupportedOperationException(); }
		public Either<TagKey<T>, List<RegistryEntry<T>>> getStorage() { throw new UnsupportedOperationException(); }
		public Optional<TagKey<T>> getTagKey() { throw new UnsupportedOperationException(); }
		public boolean contains(RegistryEntry<T> entry) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public boolean equals(Object o) { throw new UnsupportedOperationException(); }
		public int hashCode() { throw new UnsupportedOperationException(); }
		public Direct() {}
	}
	abstract class ListBacked<T> implements RegistryEntryList<T> {
		protected abstract List<RegistryEntry<T>> getEntries();
		public int size() { throw new UnsupportedOperationException(); }
		public Spliterator<RegistryEntry<T>> spliterator() { throw new UnsupportedOperationException(); }
		public Iterator<RegistryEntry<T>> iterator() { throw new UnsupportedOperationException(); }
		public Stream<RegistryEntry<T>> stream() { throw new UnsupportedOperationException(); }
		public Optional<RegistryEntry<T>> getRandom(Random random) { throw new UnsupportedOperationException(); }
		public RegistryEntry<T> get(int index) { throw new UnsupportedOperationException(); }
		public boolean ownerEquals(RegistryEntryOwner<T> owner) { throw new UnsupportedOperationException(); }
	}
	class Named<T> extends RegistryEntryList.ListBacked<T> {
		private RegistryEntryOwner<T> owner;
		private TagKey<T> tag;
		private List<RegistryEntry<T>> entries;
		public Named(RegistryEntryOwner<T> owner, TagKey<T> tag) { throw new UnsupportedOperationException(); }
		public void setEntries(List<RegistryEntry<T>> entries) { throw new UnsupportedOperationException(); }
		public TagKey<T> getTag() { throw new UnsupportedOperationException(); }
		protected List<RegistryEntry<T>> getEntries() { throw new UnsupportedOperationException(); }
		public boolean isBound() { throw new UnsupportedOperationException(); }
		public Either<TagKey<T>, List<RegistryEntry<T>>> getStorage() { throw new UnsupportedOperationException(); }
		public Optional<TagKey<T>> getTagKey() { throw new UnsupportedOperationException(); }
		public boolean contains(RegistryEntry<T> entry) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public boolean ownerEquals(RegistryEntryOwner<T> owner) { throw new UnsupportedOperationException(); }
		public Named() {}
	}
}
