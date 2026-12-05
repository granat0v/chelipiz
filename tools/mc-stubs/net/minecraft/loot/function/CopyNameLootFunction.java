package net.minecraft.loot.function;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootEntityValueSource;
import net.minecraft.util.Nameable;
import net.minecraft.util.context.ContextParameter;
import java.util.List;
import java.util.Set;

public class CopyNameLootFunction extends ConditionalLootFunction {
	public static MapCodec<CopyNameLootFunction> CODEC;
	private LootEntityValueSource<Object> source;
	public CopyNameLootFunction(List<LootCondition> conditions, LootEntityValueSource<?> source) { throw new UnsupportedOperationException(); }
	public LootFunctionType<CopyNameLootFunction> getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> builder(LootEntityValueSource<?> source) { throw new UnsupportedOperationException(); }
	public CopyNameLootFunction() {}
}
