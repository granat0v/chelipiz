package net.minecraft.loot.function;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.context.LootContext;
import net.minecraft.util.ErrorReporter;
import java.util.List;
import java.util.function.BiFunction;

public class AndLootFunction implements LootFunction {
	public static MapCodec<AndLootFunction> CODEC;
	public static Codec<AndLootFunction> INLINE_CODEC;
	private List<LootFunction> terms;
	private BiFunction<ItemStack, LootContext, ItemStack> applier;
	public AndLootFunction(List<LootFunction> terms) { throw new UnsupportedOperationException(); }
	public static AndLootFunction create(List<LootFunction> terms) { throw new UnsupportedOperationException(); }
	public ItemStack apply(ItemStack itemStack, LootContext lootContext) { throw new UnsupportedOperationException(); }
	public void validate(LootTableReporter reporter) { throw new UnsupportedOperationException(); }
	public LootFunctionType<AndLootFunction> getType() { throw new UnsupportedOperationException(); }
	public AndLootFunction() {}
}
