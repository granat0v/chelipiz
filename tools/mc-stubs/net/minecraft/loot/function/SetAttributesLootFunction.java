package net.minecraft.loot.function;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.loot.context.LootContext;
import net.minecraft.loot.provider.number.LootNumberProvider;
import net.minecraft.loot.provider.number.LootNumberProviderTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.random.Random;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public class SetAttributesLootFunction extends ConditionalLootFunction {
	public static MapCodec<SetAttributesLootFunction> CODEC;
	private List<Attribute> attributes;
	private boolean replace;
	public SetAttributesLootFunction(List<LootCondition> conditions, List<Attribute> attributes, boolean replace) { throw new UnsupportedOperationException(); }
	public LootFunctionType<SetAttributesLootFunction> getType() { throw new UnsupportedOperationException(); }
	public Set<ContextParameter<?>> getAllowedParameters() { throw new UnsupportedOperationException(); }
	public ItemStack process(ItemStack stack, LootContext context) { throw new UnsupportedOperationException(); }
	private AttributeModifiersComponent applyTo(LootContext context, AttributeModifiersComponent component) { throw new UnsupportedOperationException(); }
	public static AttributeBuilder attributeBuilder(Identifier id, RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier.Operation operation, LootNumberProvider amountRange) { throw new UnsupportedOperationException(); }
	public static Builder builder() { throw new UnsupportedOperationException(); }
	record Attribute(Identifier id, RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier.Operation operation, LootNumberProvider amount, List<AttributeModifierSlot> slots) {
		private static Codec<List<AttributeModifierSlot>> EQUIPMENT_SLOT_LIST_CODEC;
		public static Codec<Attribute> CODEC;
	}
	public static class AttributeBuilder {
		private Identifier id;
		private RegistryEntry<EntityAttribute> attribute;
		private EntityAttributeModifier.Operation operation;
		private LootNumberProvider amount;
		private Set<AttributeModifierSlot> slots;
		public AttributeBuilder(Identifier id, RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier.Operation operation, LootNumberProvider amount) { throw new UnsupportedOperationException(); }
		public AttributeBuilder slot(AttributeModifierSlot slot) { throw new UnsupportedOperationException(); }
		public Attribute build() { throw new UnsupportedOperationException(); }
		public AttributeBuilder() {}
	}
	public static class Builder extends ConditionalLootFunction.Builder<Builder> {
		private boolean replace;
		private List<Attribute> attributes;
		public Builder(boolean replace) { throw new UnsupportedOperationException(); }
		public Builder() { throw new UnsupportedOperationException(); }
		protected Builder getThisBuilder() { throw new UnsupportedOperationException(); }
		public Builder attribute(AttributeBuilder attribute) { throw new UnsupportedOperationException(); }
		public LootFunction build() { throw new UnsupportedOperationException(); }
	}
	public SetAttributesLootFunction() {}
}
