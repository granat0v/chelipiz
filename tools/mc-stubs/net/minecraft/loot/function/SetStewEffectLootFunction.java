package net.minecraft.loot.function;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.SuspiciousStewEffectsComponent;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.provider.number.LootNumberProvider;
import net.minecraft.loot.provider.number.LootNumberProviderTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Util;
import net.minecraft.util.context.ContextParameter;
import java.util.List;
import java.util.Set;

public class SetStewEffectLootFunction extends ConditionalLootFunction {
	private static Codec<List<SetStewEffectLootFunction.StewEffect>> STEW_EFFECT_LIST_CODEC;
	public static MapCodec<SetStewEffectLootFunction> CODEC;
	private List<SetStewEffectLootFunction.StewEffect> stewEffects;
	public SetStewEffectLootFunction(List<LootCondition> conditions, List<SetStewEffectLootFunction.StewEffect> stewEffects) { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetStewEffectLootFunction> getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	public static SetStewEffectLootFunction.Builder builder() { throw new UnsupportedOperationException(); }
	public static class Builder extends ConditionalLootFunction.Builder<SetStewEffectLootFunction.Builder> {
		private ImmutableList.Builder<SetStewEffectLootFunction.StewEffect> effects;
		protected SetStewEffectLootFunction.Builder getThisBuilder() { throw new UnsupportedOperationException(); }
		public SetStewEffectLootFunction.Builder withEffect(RegistryEntry<StatusEffect> effect, LootNumberProvider durationRange) { throw new UnsupportedOperationException(); }
		public LootFunction build() { throw new UnsupportedOperationException(); }
	}
	record StewEffect(RegistryEntry<StatusEffect> effect, LootNumberProvider duration) {
		public static Codec<SetStewEffectLootFunction.StewEffect> CODEC;
	}
	public SetStewEffectLootFunction() {}
}
