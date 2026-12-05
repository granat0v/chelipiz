package net.minecraft.predicate.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.predicate.NumberRange;
import net.minecraft.predicate.collection.CollectionPredicate;
import net.minecraft.predicate.component.ComponentSubPredicate;
import net.minecraft.registry.RegistryCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.util.Identifier;
import java.util.Optional;
import java.util.function.Predicate;

public record AttributeModifiersPredicate(Optional<CollectionPredicate<AttributeModifiersComponent.Entry, AttributeModifiersPredicate.AttributeModifierPredicate>> modifiers) implements ComponentSubPredicate<AttributeModifiersComponent> {
	public static Codec<AttributeModifiersPredicate> CODEC;
	public ComponentType<AttributeModifiersComponent> getComponentType() { throw new UnsupportedOperationException(); }
	public boolean test(AttributeModifiersComponent component) { throw new UnsupportedOperationException(); }
	public record AttributeModifierPredicate(Optional<RegistryEntryList<EntityAttribute>> attribute, Optional<Identifier> id, NumberRange.DoubleRange amount, Optional<EntityAttributeModifier.Operation> operation, Optional<AttributeModifierSlot> slot) implements Predicate<AttributeModifiersComponent.Entry> {
		public static Codec<AttributeModifiersPredicate.AttributeModifierPredicate> CODEC;
		public boolean test(AttributeModifiersComponent.Entry entry) { throw new UnsupportedOperationException(); }
	}
}
