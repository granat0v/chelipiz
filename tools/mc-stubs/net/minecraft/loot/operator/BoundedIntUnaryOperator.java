package net.minecraft.loot.operator;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSet.Builder;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.LootNumberProvider;
import net.minecraft.loot.provider.number.LootNumberProviderTypes;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Set;
import java.util.function.Function;

public class BoundedIntUnaryOperator {
	private static Codec<BoundedIntUnaryOperator> OPERATOR_CODEC;
	public static Codec<BoundedIntUnaryOperator> CODEC;
	private LootNumberProvider min;
	private LootNumberProvider max;
	private BoundedIntUnaryOperator.Applier applier;
	private BoundedIntUnaryOperator.Tester tester;
	public Set<ContextParameter<?>> getRequiredParameters() { throw new UnsupportedOperationException(); }
	public BoundedIntUnaryOperator(Optional<LootNumberProvider> min, Optional<LootNumberProvider> max) { throw new UnsupportedOperationException(); }
	public BoundedIntUnaryOperator(LootNumberProvider min, LootNumberProvider max) { throw new UnsupportedOperationException(); }
	public static BoundedIntUnaryOperator create(int value) { throw new UnsupportedOperationException(); }
	public static BoundedIntUnaryOperator create(int min, int max) { throw new UnsupportedOperationException(); }
	public static BoundedIntUnaryOperator createMin(int min) { throw new UnsupportedOperationException(); }
	public static BoundedIntUnaryOperator createMax(int max) { throw new UnsupportedOperationException(); }
	public int apply(LootContext context, int value) { throw new UnsupportedOperationException(); }
	public boolean test(LootContext context, int value) { throw new UnsupportedOperationException(); }
	private OptionalInt getConstantValue() { throw new UnsupportedOperationException(); }
	interface Applier {
		int apply(LootContext context, int value);
	}
	interface Tester {
		boolean test(LootContext context, int value);
	}
	public BoundedIntUnaryOperator() {}
}
