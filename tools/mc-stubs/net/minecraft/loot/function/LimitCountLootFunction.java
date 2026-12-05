package net.minecraft.loot.function;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.operator.BoundedIntUnaryOperator;
import net.minecraft.util.context.ContextParameter;
import java.util.List;
import java.util.Set;

public class LimitCountLootFunction extends ConditionalLootFunction {
	public static MapCodec<LimitCountLootFunction> CODEC;
	private BoundedIntUnaryOperator limit;
	public LimitCountLootFunction(List<LootCondition> conditions, BoundedIntUnaryOperator limit) { throw new UnsupportedOperationException(); }
	public LootFunctionType<LimitCountLootFunction> getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> builder(BoundedIntUnaryOperator limit) { throw new UnsupportedOperationException(); }
	public LimitCountLootFunction() {}
}
