package net.minecraft.predicate.entity;

import com.mojang.serialization.Codec;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.Util;
import java.util.List;
import java.util.function.Predicate;

public class LootContextPredicate {
	public static Codec<LootContextPredicate> CODEC;
	private List<LootCondition> conditions;
	private Predicate<LootContext> combinedCondition;
	public LootContextPredicate(List<LootCondition> conditions) { throw new UnsupportedOperationException(); }
	public static LootContextPredicate create(LootCondition... conditions) { throw new UnsupportedOperationException(); }
	public boolean test(LootContext context) { throw new UnsupportedOperationException(); }
	public void validateConditions(LootTableReporter reporter) { throw new UnsupportedOperationException(); }
	public LootContextPredicate() {}
}
