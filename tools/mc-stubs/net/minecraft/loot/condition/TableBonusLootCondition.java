package net.minecraft.loot.condition;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.dynamic.Codecs;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public record TableBonusLootCondition(RegistryEntry<Enchantment> enchantment, List<Float> chances) implements LootCondition {
	public static MapCodec<TableBonusLootCondition> CODEC;
	public LootConditionType getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public boolean test(LootContext lootContext) { throw new UnsupportedOperationException(); }
	public static LootCondition.Builder builder(RegistryEntry<Enchantment> enchantment, float... chances) { throw new UnsupportedOperationException(); }
}
