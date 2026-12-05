package net.minecraft.predicate.collection;

import com.google.common.collect.Iterables;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.predicate.NumberRange;
import java.util.Optional;
import java.util.function.Predicate;

public record CollectionPredicate<T, P>(Optional<CollectionContainsPredicate<T, P>> contains, Optional<CollectionCountsPredicate<T, P>> counts, Optional<NumberRange.IntRange> size) implements Predicate<Iterable<T>> {
	public static <T, P extends Predicate<T>>Codec<CollectionPredicate<T, P>> createCodec(Codec<P> predicateCodec) { throw new UnsupportedOperationException(); }
	public boolean test(Iterable<T> iterable) { throw new UnsupportedOperationException(); }
}
