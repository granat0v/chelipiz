package net.minecraft.loot.function;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.WritableBookContentComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.text.RawFilteredPair;
import net.minecraft.util.collection.ListOperation;
import java.util.List;

public class SetWritableBookPagesLootFunction extends ConditionalLootFunction {
	public static MapCodec<SetWritableBookPagesLootFunction> CODEC;
	private List<RawFilteredPair<String>> pages;
	private ListOperation operation;
	public SetWritableBookPagesLootFunction(List<LootCondition> conditions, List<RawFilteredPair<String>> pages, ListOperation operation) { throw new UnsupportedOperationException(); }
	protected ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public WritableBookContentComponent applyToBook(WritableBookContentComponent current) { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetWritableBookPagesLootFunction> getType() { throw new UnsupportedOperationException(); }
	public SetWritableBookPagesLootFunction() {}
}
