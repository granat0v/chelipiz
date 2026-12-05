package net.minecraft.loot.function;

import java.util.Arrays;
import java.util.function.Function;

public interface LootFunctionConsumingBuilder<T> {
	T apply(LootFunction.Builder function);
	default <E>T apply(Iterable<E> functions, Function<E, LootFunction.Builder> toBuilderFunction) { throw new UnsupportedOperationException(); }
	default <E>T apply(E[] functions, Function<E, LootFunction.Builder> toBuilderFunction) { throw new UnsupportedOperationException(); }
	T getThisFunctionConsumingBuilder();
}
