package net.minecraft.predicate.collection;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.predicate.NumberRange;
import java.util.List;
import java.util.function.Predicate;

public interface CollectionCountsPredicate<T, P> extends Predicate<Iterable<T>> {
	List<CollectionCountsPredicate.Entry<T, P>> getEntries();
	static <T, P extends Predicate<T>>Codec<CollectionCountsPredicate<T, P>> createCodec(Codec<P> predicateCodec) { throw new UnsupportedOperationException(); }
	static <T, P extends Predicate<T>>CollectionCountsPredicate<T, P> create(CollectionCountsPredicate.Entry<T, P>... entries) { throw new UnsupportedOperationException(); }
	static <T, P extends Predicate<T>>CollectionCountsPredicate<T, P> create(List<CollectionCountsPredicate.Entry<T, P>> entries) { throw new UnsupportedOperationException(); }
	class Empty<T, P> implements CollectionCountsPredicate<T, P> {
		public boolean test(Iterable<T> iterable) { throw new UnsupportedOperationException(); }
		public List<CollectionCountsPredicate.Entry<T, P>> getEntries() { throw new UnsupportedOperationException(); }
	}
	record Entry<T, P>(P test, NumberRange.IntRange count) {
		public static <T, P extends Predicate<T>>Codec<CollectionCountsPredicate.Entry<T, P>> createCodec(Codec<P> predicateCodec) { throw new UnsupportedOperationException(); }
		public boolean test(Iterable<T> collection) { throw new UnsupportedOperationException(); }
	}
	record Multiple<T, P>(List<CollectionCountsPredicate.Entry<T, P>> entries) implements CollectionCountsPredicate<T, P> {
		public boolean test(Iterable<T> iterable) { throw new UnsupportedOperationException(); }
		public List<CollectionCountsPredicate.Entry<T, P>> getEntries() { throw new UnsupportedOperationException(); }
	}
	record Single<T, P>(CollectionCountsPredicate.Entry<T, P> entry) implements CollectionCountsPredicate<T, P> {
		public boolean test(Iterable<T> iterable) { throw new UnsupportedOperationException(); }
		public List<CollectionCountsPredicate.Entry<T, P>> getEntries() { throw new UnsupportedOperationException(); }
	}
}
