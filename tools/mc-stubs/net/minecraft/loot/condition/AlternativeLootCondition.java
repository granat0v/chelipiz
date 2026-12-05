package net.minecraft.loot.condition;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.context.LootContext;
import net.minecraft.util.ErrorReporter;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public abstract class AlternativeLootCondition implements LootCondition {
	protected List<LootCondition> terms;
	private Predicate<LootContext> predicate;
	public AlternativeLootCondition(List<LootCondition> terms, Predicate<LootContext> predicate) { throw new UnsupportedOperationException(); }
	protected static <T extends AlternativeLootCondition>MapCodec<T> createCodec(Function<List<LootCondition>, T> termsToCondition) { throw new UnsupportedOperationException(); }
	protected static <T extends AlternativeLootCondition>Codec<T> createInlineCodec(Function<List<LootCondition>, T> termsToCondition) { throw new UnsupportedOperationException(); }
	public final boolean test(LootContext lootContext) { throw new UnsupportedOperationException(); }
	public void validate(LootTableReporter reporter) { throw new UnsupportedOperationException(); }
	public abstract static class Builder implements LootCondition.Builder {
		private ImmutableList.Builder<LootCondition> terms;
		public Builder(LootCondition.Builder... builders) { throw new UnsupportedOperationException(); }
		public void add(LootCondition.Builder builder) { throw new UnsupportedOperationException(); }
		public LootCondition build() { throw new UnsupportedOperationException(); }
		protected abstract LootCondition build(List<LootCondition> terms);
		public Builder() {}
	}
	public AlternativeLootCondition() {}
}
