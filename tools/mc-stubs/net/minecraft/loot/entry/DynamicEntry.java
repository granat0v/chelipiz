package net.minecraft.loot.entry;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.function.LootFunction;
import net.minecraft.util.Identifier;
import java.util.List;
import java.util.function.Consumer;

public class DynamicEntry extends LeafEntry {
	public static MapCodec<DynamicEntry> CODEC;
	private Identifier name;
	public DynamicEntry(Identifier name, int weight, int quality, List<LootCondition> conditions, List<LootFunction> functions) { throw new UnsupportedOperationException(); }
	public LootPoolEntryType getType() { throw new UnsupportedOperationException(); }
	public void generateLoot(Consumer<ItemStack> lootConsumer, LootContext context) { throw new UnsupportedOperationException(); }
	public static LeafEntry.Builder<?> builder(Identifier name) { throw new UnsupportedOperationException(); }
	public DynamicEntry() {}
}
