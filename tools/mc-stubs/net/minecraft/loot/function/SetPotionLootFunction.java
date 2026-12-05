package net.minecraft.loot.function;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.potion.Potion;
import net.minecraft.registry.entry.RegistryEntry;
import java.util.List;

public class SetPotionLootFunction extends ConditionalLootFunction {
	public static MapCodec<SetPotionLootFunction> CODEC;
	private RegistryEntry<Potion> potion;
	public SetPotionLootFunction(List<LootCondition> conditions, RegistryEntry<Potion> potion) { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetPotionLootFunction> getType() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static ConditionalLootFunction.Builder<?> builder(RegistryEntry<Potion> potion) { throw new UnsupportedOperationException(); }
	public SetPotionLootFunction() {}
}
