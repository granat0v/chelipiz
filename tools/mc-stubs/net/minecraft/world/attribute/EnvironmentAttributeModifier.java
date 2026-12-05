package net.minecraft.world.attribute;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.Interpolator;
import java.util.Map;

public interface EnvironmentAttributeModifier<Subject, Argument> {
	public static final Map<Type, EnvironmentAttributeModifier<Boolean, ?>> BOOLEAN_MODIFIERS = null;
	public static final Map<Type, EnvironmentAttributeModifier<Float, ?>> FLOAT_MODIFIERS = null;
	public static final Map<Type, EnvironmentAttributeModifier<Integer, ?>> RGB = null;
	public static final Map<Type, EnvironmentAttributeModifier<Integer, ?>> ARGB = null;
	static <Value>EnvironmentAttributeModifier<Value, Value> override() { throw new UnsupportedOperationException(); }
	Subject apply(Subject value, Argument argument);
	Codec<Argument> argumentCodec(EnvironmentAttribute<Subject> attribute);
	Interpolator<Argument> argumentKeyframeLerp(EnvironmentAttribute<Subject> attribute);
	record OverrideModifier<Value>() implements EnvironmentAttributeModifier<Value, Value> {
		static OverrideModifier<?> INSTANCE;
		public Value apply(Value current, Value argument) { throw new UnsupportedOperationException(); }
		public Codec<Value> argumentCodec(EnvironmentAttribute<Value> attribute) { throw new UnsupportedOperationException(); }
		public Interpolator<Value> argumentKeyframeLerp(EnvironmentAttribute<Value> attribute) { throw new UnsupportedOperationException(); }
	}
	enum Type implements StringIdentifiable {
		OVERRIDE, ALPHA_BLEND, ADD, SUBTRACT, MULTIPLY, BLEND_TO_GRAY, MINIMUM, MAXIMUM, AND, NAND, OR, NOR, XOR, XNOR;
		Type() {}
		public static Codec<Type> CODEC;
		private String name;
		Type(String name) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
}
