package net.minecraft.enchantment;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.math.MathHelper;
import java.util.List;

public interface EnchantmentLevelBasedValue {
	public static final Codec<EnchantmentLevelBasedValue> BASE_CODEC = null;
	public static final Codec<EnchantmentLevelBasedValue> CODEC = null;
	static MapCodec<? extends EnchantmentLevelBasedValue> registerAndGetDefault(Registry<MapCodec<? extends EnchantmentLevelBasedValue>> registry) { throw new UnsupportedOperationException(); }
	static Constant constant(float value) { throw new UnsupportedOperationException(); }
	static Linear linear(float base, float perLevelAboveFirst) { throw new UnsupportedOperationException(); }
	static Linear linear(float base) { throw new UnsupportedOperationException(); }
	static Lookup lookup(List<Float> values, EnchantmentLevelBasedValue fallback) { throw new UnsupportedOperationException(); }
	float getValue(int level);
	MapCodec<? extends EnchantmentLevelBasedValue> getCodec();
	record Clamped(EnchantmentLevelBasedValue value, float min, float max) implements EnchantmentLevelBasedValue {
		public static MapCodec<Clamped> CODEC;
		public float getValue(int level) { throw new UnsupportedOperationException(); }
		public MapCodec<Clamped> getCodec() { throw new UnsupportedOperationException(); }
	}
	record Constant(float value) implements EnchantmentLevelBasedValue {
		public static Codec<Constant> CODEC;
		public static MapCodec<Constant> TYPE_CODEC;
		public float getValue(int level) { throw new UnsupportedOperationException(); }
		public MapCodec<Constant> getCodec() { throw new UnsupportedOperationException(); }
	}
	record Exponent(EnchantmentLevelBasedValue base, EnchantmentLevelBasedValue power) implements EnchantmentLevelBasedValue {
		public static MapCodec<Exponent> CODEC;
		public float getValue(int level) { throw new UnsupportedOperationException(); }
		public MapCodec<Exponent> getCodec() { throw new UnsupportedOperationException(); }
	}
	record Fraction(EnchantmentLevelBasedValue numerator, EnchantmentLevelBasedValue denominator) implements EnchantmentLevelBasedValue {
		public static MapCodec<Fraction> CODEC;
		public float getValue(int level) { throw new UnsupportedOperationException(); }
		public MapCodec<Fraction> getCodec() { throw new UnsupportedOperationException(); }
	}
	record LevelsSquared(float added) implements EnchantmentLevelBasedValue {
		public static MapCodec<LevelsSquared> CODEC;
		public float getValue(int level) { throw new UnsupportedOperationException(); }
		public MapCodec<LevelsSquared> getCodec() { throw new UnsupportedOperationException(); }
	}
	record Linear(float base, float perLevelAboveFirst) implements EnchantmentLevelBasedValue {
		public static MapCodec<Linear> CODEC;
		public float getValue(int level) { throw new UnsupportedOperationException(); }
		public MapCodec<Linear> getCodec() { throw new UnsupportedOperationException(); }
	}
	record Lookup(List<Float> values, EnchantmentLevelBasedValue fallback) implements EnchantmentLevelBasedValue {
		public static MapCodec<Lookup> CODEC;
		public float getValue(int level) { throw new UnsupportedOperationException(); }
		public MapCodec<Lookup> getCodec() { throw new UnsupportedOperationException(); }
	}
}
