package net.minecraft.predicate.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.predicate.NumberRange;
import net.minecraft.predicate.component.ComponentPredicate;

public record DamagePredicate(NumberRange.IntRange durability, NumberRange.IntRange damage) implements ComponentPredicate {
	public static Codec<DamagePredicate> CODEC;
	public static DamagePredicate durability(NumberRange.IntRange durability) { throw new UnsupportedOperationException(); }
	public boolean test(ComponentsAccess components) { throw new UnsupportedOperationException(); }
}
