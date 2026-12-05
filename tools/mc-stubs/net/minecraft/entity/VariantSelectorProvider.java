package net.minecraft.entity;

import com.mojang.datafixers.DataFixUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Util;
import net.minecraft.util.math.random.Random;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

public interface VariantSelectorProvider<Context, Condition> {
	List<VariantSelectorProvider.Selector<Context, Condition>> getSelectors();
	static <C, T>Stream<T> select(Stream<T> entries, Function<T, VariantSelectorProvider<C, ?>> providerGetter, C context) { throw new UnsupportedOperationException(); }
	static <C, T>Optional<T> select(Stream<T> entries, Function<T, VariantSelectorProvider<C, ?>> providerGetter, Random random, C context) { throw new UnsupportedOperationException(); }
	static <Context, Condition extends SelectorCondition<Context>>List<Selector<Context, Condition>> createSingle(Condition condition, int priority) { throw new UnsupportedOperationException(); }
	static <Context, Condition extends SelectorCondition<Context>>List<Selector<Context, Condition>> createFallback(int priority) { throw new UnsupportedOperationException(); }
	record Selector<Context, Condition>(Optional<Condition> condition, int priority) {
		public static <Context, Condition extends SelectorCondition<Context>>Codec<Selector<Context, Condition>> createCodec(Codec<Condition> conditionCodec) { throw new UnsupportedOperationException(); }
	}
	interface SelectorCondition<C> extends Predicate<C> {
		static <C>SelectorCondition<C> alwaysTrue() { throw new UnsupportedOperationException(); }
	}
	record UnwrappedSelector<C, T>(T entry, int priority, SelectorCondition<C> condition) {
		public static Comparator<UnwrappedSelector<?, ?>> PRIORITY_COMPARATOR;
	}
}
