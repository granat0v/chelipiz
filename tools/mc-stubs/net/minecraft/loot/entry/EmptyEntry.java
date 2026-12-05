package net.minecraft.loot.entry;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.function.LootFunction;
import java.util.List;
import java.util.function.Consumer;

public class EmptyEntry extends LeafEntry {
	public static MapCodec<EmptyEntry> CODEC;
	public EmptyEntry(int weight, int quality, List<LootCondition> conditions, List<LootFunction> functions) { throw new UnsupportedOperationException(); }
	public LootPoolEntryType getType() { throw new UnsupportedOperationException(); }
	public void generateLoot(Consumer<ItemStack> lootConsumer, LootContext context) { throw new UnsupportedOperationException(); }
	public static LeafEntry.Builder<?> builder() { throw new UnsupportedOperationException(); }
	public EmptyEntry() {}
}
