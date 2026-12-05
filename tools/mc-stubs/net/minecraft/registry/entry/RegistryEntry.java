package net.minecraft.registry.entry;

import com.mojang.datafixers.util.Either;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;

public interface RegistryEntry<T> {
	T value();
	boolean hasKeyAndValue();
	boolean matchesId(Identifier id);
	boolean matchesKey(RegistryKey<T> key);
	boolean matches(Predicate<RegistryKey<T>> predicate);
	boolean isIn(TagKey<T> tag);
	boolean matches(RegistryEntry<T> entry);
	Stream<TagKey<T>> streamTags();
	Either<RegistryKey<T>, T> getKeyOrValue();
	Optional<RegistryKey<T>> getKey();
	RegistryEntry.Type getType();
	boolean ownerEquals(RegistryEntryOwner<T> owner);
	default String getIdAsString() { throw new UnsupportedOperationException(); }
	static <T>RegistryEntry<T> of(T value) { throw new UnsupportedOperationException(); }
	record Direct<T>(T value) implements RegistryEntry<T> {
		public boolean hasKeyAndValue() { throw new UnsupportedOperationException(); }
		public boolean matchesId(Identifier id) { throw new UnsupportedOperationException(); }
		public boolean matchesKey(RegistryKey<T> key) { throw new UnsupportedOperationException(); }
		public boolean isIn(TagKey<T> tag) { throw new UnsupportedOperationException(); }
		public boolean matches(RegistryEntry<T> entry) { throw new UnsupportedOperationException(); }
		public boolean matches(Predicate<RegistryKey<T>> predicate) { throw new UnsupportedOperationException(); }
		public Either<RegistryKey<T>, T> getKeyOrValue() { throw new UnsupportedOperationException(); }
		public Optional<RegistryKey<T>> getKey() { throw new UnsupportedOperationException(); }
		public RegistryEntry.Type getType() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public boolean ownerEquals(RegistryEntryOwner<T> owner) { throw new UnsupportedOperationException(); }
		public Stream<TagKey<T>> streamTags() { throw new UnsupportedOperationException(); }
	}
	class Reference<T> implements RegistryEntry<T> {
		private RegistryEntryOwner<T> owner;
		private Set<TagKey<T>> tags;
		private RegistryEntry.Reference.Type referenceType;
		private RegistryKey<T> registryKey;
		private T value;
		public Reference(RegistryEntry.Reference.Type referenceType, RegistryEntryOwner<T> owner, RegistryKey<T> registryKey, T value) { throw new UnsupportedOperationException(); }
		public static <T>RegistryEntry.Reference<T> standAlone(RegistryEntryOwner<T> owner, RegistryKey<T> registryKey) { throw new UnsupportedOperationException(); }
		public static <T>RegistryEntry.Reference<T> intrusive(RegistryEntryOwner<T> owner, T value) { throw new UnsupportedOperationException(); }
		public RegistryKey<T> registryKey() { throw new UnsupportedOperationException(); }
		public T value() { throw new UnsupportedOperationException(); }
		public boolean matchesId(Identifier id) { throw new UnsupportedOperationException(); }
		public boolean matchesKey(RegistryKey<T> key) { throw new UnsupportedOperationException(); }
		private Set<TagKey<T>> getTags() { throw new UnsupportedOperationException(); }
		public boolean isIn(TagKey<T> tag) { throw new UnsupportedOperationException(); }
		public boolean matches(RegistryEntry<T> entry) { throw new UnsupportedOperationException(); }
		public boolean matches(Predicate<RegistryKey<T>> predicate) { throw new UnsupportedOperationException(); }
		public boolean ownerEquals(RegistryEntryOwner<T> owner) { throw new UnsupportedOperationException(); }
		public Either<RegistryKey<T>, T> getKeyOrValue() { throw new UnsupportedOperationException(); }
		public Optional<RegistryKey<T>> getKey() { throw new UnsupportedOperationException(); }
		public RegistryEntry.Type getType() { throw new UnsupportedOperationException(); }
		public boolean hasKeyAndValue() { throw new UnsupportedOperationException(); }
		public void setRegistryKey(RegistryKey<T> registryKey) { throw new UnsupportedOperationException(); }
		public void setValue(T value) { throw new UnsupportedOperationException(); }
		public void setTags(Collection<TagKey<T>> tags) { throw new UnsupportedOperationException(); }
		public Stream<TagKey<T>> streamTags() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		protected enum Type {
			STAND_ALONE, INTRUSIVE;
		}
		public Reference() {}
	}
	enum Type {
		REFERENCE, DIRECT;
	}
}
