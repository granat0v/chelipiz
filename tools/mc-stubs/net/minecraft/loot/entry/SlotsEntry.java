package net.minecraft.loot.entry;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.function.LootFunction;
import net.minecraft.loot.slot.SlotSource;
import net.minecraft.loot.slot.SlotSources;
import net.minecraft.util.ErrorReporter;
import java.util.List;
import java.util.function.Consumer;

public class SlotsEntry extends LeafEntry {
	public static MapCodec<SlotsEntry> CODEC;
	private SlotSource slotSource;
	public SlotsEntry(SlotSource slotSource, int weight, int quality, List<LootCondition> conditions, List<LootFunction> functions) { throw new UnsupportedOperationException(); }
	public LootPoolEntryType getType() { throw new UnsupportedOperationException(); }
	public void generateLoot(Consumer<ItemStack> lootConsumer, LootContext context) { throw new UnsupportedOperationException(); }
	public void validate(LootTableReporter reporter) { throw new UnsupportedOperationException(); }
	public SlotsEntry() {}
}
