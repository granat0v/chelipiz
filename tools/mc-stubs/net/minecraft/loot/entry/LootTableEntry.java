package net.minecraft.loot.entry;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.function.LootFunction;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.ErrorReporter;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

public class LootTableEntry extends LeafEntry {
	public static MapCodec<LootTableEntry> CODEC;
	public static ErrorReporter.Context INLINE_CONTEXT;
	private Either<RegistryKey<LootTable>, LootTable> value;
	public LootTableEntry(Either<RegistryKey<LootTable>, LootTable> value, int weight, int quality, List<LootCondition> conditions, List<LootFunction> functions) { throw new UnsupportedOperationException(); }
	public LootPoolEntryType getType() { throw new UnsupportedOperationException(); }
	public void generateLoot(Consumer<ItemStack> lootConsumer, LootContext context) { throw new UnsupportedOperationException(); }
	public void validate(LootTableReporter reporter) { throw new UnsupportedOperationException(); }
	public static LeafEntry.Builder<?> builder(RegistryKey<LootTable> key) { throw new UnsupportedOperationException(); }
	public static LeafEntry.Builder<?> builder(LootTable table) { throw new UnsupportedOperationException(); }
	public LootTableEntry() {}
}
