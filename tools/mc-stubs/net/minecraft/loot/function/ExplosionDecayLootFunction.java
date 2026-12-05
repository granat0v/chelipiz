package net.minecraft.loot.function;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.util.math.random.Random;
import java.util.List;

public class ExplosionDecayLootFunction extends ConditionalLootFunction {
	public static MapCodec<ExplosionDecayLootFunction> CODEC;
	public ExplosionDecayLootFunction(List<LootCondition> conditions) { throw new UnsupportedOperationException(); }
	public LootFunctionType<ExplosionDecayLootFunction> getType() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> builder() { throw new UnsupportedOperationException(); }
	public ExplosionDecayLootFunction() {}
}
