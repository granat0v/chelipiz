package net.minecraft.loot.entry;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.function.LootFunction;
import net.minecraft.registry.entry.RegistryEntry;
import java.util.List;
import java.util.function.Consumer;

public class ItemEntry extends LeafEntry {
	public static MapCodec<ItemEntry> CODEC;
	private RegistryEntry<Item> item;
	public ItemEntry(RegistryEntry<Item> item, int weight, int quality, List<LootCondition> conditions, List<LootFunction> functions) { throw new UnsupportedOperationException(); }
	public LootPoolEntryType getType() { throw new UnsupportedOperationException(); }
	public void generateLoot(Consumer<ItemStack> lootConsumer, LootContext context) { throw new UnsupportedOperationException(); }
	public static LeafEntry.Builder<?> builder(ItemConvertible drop) { throw new UnsupportedOperationException(); }
	public ItemEntry() {}
}
