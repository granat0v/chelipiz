package net.minecraft.predicate.collection;

import com.mojang.serialization.Codec;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public interface CollectionContainsPredicate<T, P> extends Predicate<Iterable<T>> {
	List<P> getPredicates();
	static <T, P extends Predicate<T>>Codec<CollectionContainsPredicate<T, P>> createCodec(Codec<P> predicateCodec) { throw new UnsupportedOperationException(); }
	static <T, P extends Predicate<T>>CollectionContainsPredicate<T, P> create(P... predicates) { throw new UnsupportedOperationException(); }
	static <T, P extends Predicate<T>>CollectionContainsPredicate<T, P> create(List<P> predicates) { throw new UnsupportedOperationException(); }
	class Empty<T, P> implements CollectionContainsPredicate<T, P> {
		public boolean test(Iterable<T> iterable) { throw new UnsupportedOperationException(); }
		public List<P> getPredicates() { throw new UnsupportedOperationException(); }
	}
	record Multiple<T, P>(List<P> tests) implements CollectionContainsPredicate<T, P> {
		public boolean test(Iterable<T> iterable) { throw new UnsupportedOperationException(); }
		public List<P> getPredicates() { throw new UnsupportedOperationException(); }
	}
	record Single<T, P>(P test) implements CollectionContainsPredicate<T, P> {
		public boolean test(Iterable<T> iterable) { throw new UnsupportedOperationException(); }
		public List<P> getPredicates() { throw new UnsupportedOperationException(); }
	}
}
