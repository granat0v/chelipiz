package net.minecraft.loot.function;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.WrittenBookContentComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.text.RawFilteredPair;
import net.minecraft.util.dynamic.Codecs;
import java.util.List;
import java.util.Optional;

public class SetBookCoverLootFunction extends ConditionalLootFunction {
	public static MapCodec<SetBookCoverLootFunction> CODEC;
	private Optional<RawFilteredPair<String>> title;
	private Optional<String> author;
	private Optional<Integer> generation;
	public SetBookCoverLootFunction(List<LootCondition> conditions, Optional<RawFilteredPair<String>> title, Optional<String> author, Optional<Integer> generation) { throw new UnsupportedOperationException(); }
	protected ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	private WrittenBookContentComponent applyToBook(WrittenBookContentComponent current) { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetBookCoverLootFunction> getType() { throw new UnsupportedOperationException(); }
	public SetBookCoverLootFunction() {}
}
