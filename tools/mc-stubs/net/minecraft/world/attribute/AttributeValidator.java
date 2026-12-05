package net.minecraft.world.attribute;

import com.mojang.serialization.DataResult;
import net.minecraft.util.math.MathHelper;

public interface AttributeValidator<Value> {
	public static final AttributeValidator<Float> PROBABILITY = null;
	public static final AttributeValidator<Float> NON_NEGATIVE_FLOAT = null;
	static <Value>AttributeValidator<Value> all() { throw new UnsupportedOperationException(); }
	static AttributeValidator<Float> ranged(float min, float max) { throw new UnsupportedOperationException(); }
	DataResult<Value> validate(Value value);
	Value clamp(Value value);
}
