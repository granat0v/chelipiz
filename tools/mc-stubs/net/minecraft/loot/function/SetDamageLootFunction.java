package net.minecraft.loot.function;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.provider.number.LootNumberProvider;
import net.minecraft.loot.provider.number.LootNumberProviderTypes;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.math.MathHelper;
import org.slf4j.Logger;
import java.util.List;
import java.util.Set;

public class SetDamageLootFunction extends ConditionalLootFunction {
	private static Logger LOGGER;
	public static MapCodec<SetDamageLootFunction> CODEC;
	private LootNumberProvider durabilityRange;
	private boolean add;
	public SetDamageLootFunction(List<LootCondition> conditions, LootNumberProvider durabilityRange, boolean add) { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetDamageLootFunction> getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> builder(LootNumberProvider durabilityRange) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> builder(LootNumberProvider durabilityRange, boolean add) { throw new UnsupportedOperationException(); }
	public SetDamageLootFunction() {}
}
