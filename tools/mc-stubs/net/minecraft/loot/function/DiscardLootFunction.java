package net.minecraft.loot.function;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import java.util.List;

public class DiscardLootFunction extends ConditionalLootFunction {
	public static MapCodec<DiscardLootFunction> CODEC;
	public DiscardLootFunction(List<LootCondition> conditions) { throw new UnsupportedOperationException(); }
	public LootFunctionType<DiscardLootFunction> getType() { throw new UnsupportedOperationException(); }
	protected ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> builder() { throw new UnsupportedOperationException(); }
	public DiscardLootFunction() {}
}
