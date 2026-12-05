package net.minecraft.loot.entry;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootChoice;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.function.LootFunction;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import java.util.List;
import java.util.function.Consumer;

public class TagEntry extends LeafEntry {
	public static MapCodec<TagEntry> CODEC;
	private TagKey<Item> name;
	private boolean expand;
	public TagEntry(TagKey<Item> name, boolean expand, int weight, int quality, List<LootCondition> conditions, List<LootFunction> functions) { throw new UnsupportedOperationException(); }
	public LootPoolEntryType getType() { throw new UnsupportedOperationException(); }
	public void generateLoot(Consumer<ItemStack> lootConsumer, LootContext context) { throw new UnsupportedOperationException(); }
	private boolean grow(LootContext context, Consumer<LootChoice> choiceConsumer) { throw new UnsupportedOperationException(); }
	public boolean expand(LootContext lootContext, Consumer<LootChoice> consumer) { throw new UnsupportedOperationException(); }
	public static LeafEntry.Builder<?> builder(TagKey<Item> name) { throw new UnsupportedOperationException(); }
	public static LeafEntry.Builder<?> expandBuilder(TagKey<Item> name) { throw new UnsupportedOperationException(); }
	public TagEntry() {}
}
