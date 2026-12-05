package net.minecraft.loot;

import com.mojang.serialization.Codec;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContextAware;
import net.minecraft.loot.function.LootFunction;
import net.minecraft.loot.function.LootFunctionTypes;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.ErrorReporter;
import java.util.stream.Stream;

public record LootDataType<T>(RegistryKey<Registry<T>> registryKey, Codec<T> codec, LootDataType.Validator<T> validator) {
	public static LootDataType<LootCondition> PREDICATES;
	public static LootDataType<LootFunction> ITEM_MODIFIERS;
	public static LootDataType<LootTable> LOOT_TABLES;
	public void validate(LootTableReporter reporter, RegistryKey<T> key, T value) { throw new UnsupportedOperationException(); }
	public static Stream<LootDataType<?>> stream() { throw new UnsupportedOperationException(); }
	private static <T extends LootContextAware>LootDataType.Validator<T> simpleValidator() { throw new UnsupportedOperationException(); }
	private static LootDataType.Validator<LootTable> tableValidator() { throw new UnsupportedOperationException(); }
	public interface Validator<T> {
		void run(LootTableReporter reporter, RegistryKey<T> key, T value);
	}
}
