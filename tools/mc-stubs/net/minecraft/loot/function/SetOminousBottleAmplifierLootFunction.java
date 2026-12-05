package net.minecraft.loot.function;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.OminousBottleAmplifierComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.provider.number.LootNumberProvider;
import net.minecraft.loot.provider.number.LootNumberProviderTypes;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.math.MathHelper;
import java.util.List;
import java.util.Set;

public class SetOminousBottleAmplifierLootFunction extends ConditionalLootFunction {
	private static int MIN_AMPLIFIER;
	private static int MAX_AMPLIFIER;
	static MapCodec<SetOminousBottleAmplifierLootFunction> CODEC;
	private LootNumberProvider amplifier;
	public SetOminousBottleAmplifierLootFunction(List<LootCondition> conditions, LootNumberProvider amplifier) { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetOminousBottleAmplifierLootFunction> getType() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> builder(LootNumberProvider amplifier) { throw new UnsupportedOperationException(); }
	public SetOminousBottleAmplifierLootFunction() {}
}
