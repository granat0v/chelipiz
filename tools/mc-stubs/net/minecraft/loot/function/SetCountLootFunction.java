package net.minecraft.loot.function;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.provider.number.LootNumberProvider;
import net.minecraft.loot.provider.number.LootNumberProviderTypes;
import net.minecraft.util.context.ContextParameter;
import java.util.List;
import java.util.Set;

public class SetCountLootFunction extends ConditionalLootFunction {
	public static MapCodec<SetCountLootFunction> CODEC;
	private LootNumberProvider countRange;
	private boolean add;
	public SetCountLootFunction(List<LootCondition> conditions, LootNumberProvider countRange, boolean add) { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetCountLootFunction> getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> builder(LootNumberProvider countRange) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> builder(LootNumberProvider countRange, boolean add) { throw new UnsupportedOperationException(); }
	public SetCountLootFunction() {}
}
