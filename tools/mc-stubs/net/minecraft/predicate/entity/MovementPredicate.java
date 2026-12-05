package net.minecraft.predicate.entity;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.predicate.NumberRange;
import net.minecraft.util.math.MathHelper;

public record MovementPredicate(NumberRange.DoubleRange x, NumberRange.DoubleRange y, NumberRange.DoubleRange z, NumberRange.DoubleRange speed, NumberRange.DoubleRange horizontalSpeed, NumberRange.DoubleRange verticalSpeed, NumberRange.DoubleRange fallDistance) {
	public static Codec<MovementPredicate> CODEC;
	public static MovementPredicate speed(NumberRange.DoubleRange speed) { throw new UnsupportedOperationException(); }
	public static MovementPredicate horizontalSpeed(NumberRange.DoubleRange horizontalSpeed) { throw new UnsupportedOperationException(); }
	public static MovementPredicate verticalSpeed(NumberRange.DoubleRange verticalSpeed) { throw new UnsupportedOperationException(); }
	public static MovementPredicate fallDistance(NumberRange.DoubleRange fallDistance) { throw new UnsupportedOperationException(); }
	public boolean test(double x, double y, double z, double fallDistance) { throw new UnsupportedOperationException(); }
}
