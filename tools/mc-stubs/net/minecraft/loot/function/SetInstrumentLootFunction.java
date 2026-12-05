package net.minecraft.loot.function;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.InstrumentComponent;
import net.minecraft.item.Instrument;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import java.util.List;
import java.util.Optional;

public class SetInstrumentLootFunction extends ConditionalLootFunction {
	public static MapCodec<SetInstrumentLootFunction> CODEC;
	private TagKey<Instrument> options;
	public SetInstrumentLootFunction(List<LootCondition> conditions, TagKey<Instrument> options) { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetInstrumentLootFunction> getType() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> builder(TagKey<Instrument> options) { throw new UnsupportedOperationException(); }
	public SetInstrumentLootFunction() {}
}
