package net.minecraft.loot.function;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.CustomModelDataComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.LootNumberProvider;
import net.minecraft.loot.provider.number.LootNumberProviderTypes;
import net.minecraft.util.collection.ListOperation;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.dynamic.Codecs;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SetCustomModelDataLootFunction extends ConditionalLootFunction {
	private static Codec<LootNumberProvider> COLOR_CODEC;
	public static MapCodec<SetCustomModelDataLootFunction> CODEC;
	private Optional<ListOperation.Values<LootNumberProvider>> floats;
	private Optional<ListOperation.Values<Boolean>> flags;
	private Optional<ListOperation.Values<String>> strings;
	private Optional<ListOperation.Values<LootNumberProvider>> colors;
	public SetCustomModelDataLootFunction(List<LootCondition> conditions, Optional<ListOperation.Values<LootNumberProvider>> floats, Optional<ListOperation.Values<Boolean>> flags, Optional<ListOperation.Values<String>> strings, Optional<ListOperation.Values<LootNumberProvider>> colors) { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetCustomModelDataLootFunction> getType() { throw new UnsupportedOperationException(); }
	private static <T>List<T> applyValues(Optional<ListOperation.Values<T>> values, List<T> current) { throw new UnsupportedOperationException(); }
	private static <T, E>List<E> applyMapped(Optional<ListOperation.Values<T>> values, List<E> current, Function<T, E> mapper) { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public SetCustomModelDataLootFunction() {}
}
