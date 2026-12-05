package net.minecraft.loot.function;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.registry.entry.RegistryEntry;
import java.util.List;

public class SetItemLootFunction extends ConditionalLootFunction {
	public static MapCodec<SetItemLootFunction> CODEC;
	private RegistryEntry<Item> item;
	public SetItemLootFunction(List<LootCondition> conditions, RegistryEntry<Item> item) { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetItemLootFunction> getType() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public SetItemLootFunction() {}
}
