package net.minecraft.loot.condition;

import java.util.function.Function;

public interface LootConditionConsumingBuilder<T> {
	T conditionally(LootCondition.Builder condition);
	T getThisConditionConsumingBuilder();
	default <E>T conditionally(Iterable<E> conditions, Function<E, LootCondition.Builder> toBuilderFunction) { throw new UnsupportedOperationException(); }
}
