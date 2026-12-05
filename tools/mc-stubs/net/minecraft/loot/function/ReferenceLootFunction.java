package net.minecraft.loot.function;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTableReporter;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.ErrorReporter;
import org.slf4j.Logger;
import java.util.List;

public class ReferenceLootFunction extends ConditionalLootFunction {
	private static Logger LOGGER;
	public static MapCodec<ReferenceLootFunction> CODEC;
	private RegistryKey<LootFunction> name;
	public ReferenceLootFunction(List<LootCondition> conditions, RegistryKey<LootFunction> name) { throw new UnsupportedOperationException(); }
	public LootFunctionType<ReferenceLootFunction> getType() { throw new UnsupportedOperationException(); }
	public void validate(LootTableReporter reporter) { throw new UnsupportedOperationException(); }
	protected ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> builder(RegistryKey<LootFunction> name) { throw new UnsupportedOperationException(); }
	public ReferenceLootFunction() {}
}
