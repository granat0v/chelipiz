package net.minecraft.loot.condition;

import com.mojang.serialization.Codec;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextAware;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryElementCodec;
import net.minecraft.registry.entry.RegistryEntry;
import java.util.function.Predicate;

public interface LootCondition extends LootContextAware, Predicate<LootContext> {
	public static final Codec<LootCondition> BASE_CODEC = null;
	public static final Codec<LootCondition> CODEC = null;
	public static final Codec<RegistryEntry<LootCondition>> ENTRY_CODEC = null;
	LootConditionType getType();
	interface Builder {
		LootCondition build();
		default LootCondition.Builder invert() { throw new UnsupportedOperationException(); }
		default AnyOfLootCondition.Builder or(LootCondition.Builder condition) { throw new UnsupportedOperationException(); }
		default AllOfLootCondition.Builder and(LootCondition.Builder condition) { throw new UnsupportedOperationException(); }
	}
}
