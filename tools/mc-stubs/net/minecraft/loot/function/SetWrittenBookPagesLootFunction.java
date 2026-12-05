package net.minecraft.loot.function;

import com.google.common.annotations.VisibleForTesting;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.WrittenBookContentComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.text.RawFilteredPair;
import net.minecraft.text.Text;
import net.minecraft.util.collection.ListOperation;
import java.util.List;

public class SetWrittenBookPagesLootFunction extends ConditionalLootFunction {
	public static MapCodec<SetWrittenBookPagesLootFunction> CODEC;
	private List<RawFilteredPair<Text>> pages;
	private ListOperation operation;
	public SetWrittenBookPagesLootFunction(List<LootCondition> conditions, List<RawFilteredPair<Text>> pages, ListOperation operation) { throw new UnsupportedOperationException(); }
	protected ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public WrittenBookContentComponent applyToBook(WrittenBookContentComponent current) { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetWrittenBookPagesLootFunction> getType() { throw new UnsupportedOperationException(); }
	public SetWrittenBookPagesLootFunction() {}
}
