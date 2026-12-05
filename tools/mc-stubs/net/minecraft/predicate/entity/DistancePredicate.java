package net.minecraft.predicate.entity;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.predicate.NumberRange;
import net.minecraft.util.math.MathHelper;

public record DistancePredicate(NumberRange.DoubleRange x, NumberRange.DoubleRange y, NumberRange.DoubleRange z, NumberRange.DoubleRange horizontal, NumberRange.DoubleRange absolute) {
	public static Codec<DistancePredicate> CODEC;
	public static DistancePredicate horizontal(NumberRange.DoubleRange horizontal) { throw new UnsupportedOperationException(); }
	public static DistancePredicate y(NumberRange.DoubleRange y) { throw new UnsupportedOperationException(); }
	public static DistancePredicate absolute(NumberRange.DoubleRange absolute) { throw new UnsupportedOperationException(); }
	public boolean test(double x0, double y0, double z0, double x1, double y1, double z1) { throw new UnsupportedOperationException(); }
}
