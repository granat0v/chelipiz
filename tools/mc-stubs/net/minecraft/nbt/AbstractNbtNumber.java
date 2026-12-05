package net.minecraft.nbt;

import java.util.Optional;

public interface AbstractNbtNumber extends NbtPrimitive {
	byte byteValue();
	short shortValue();
	int intValue();
	long longValue();
	float floatValue();
	double doubleValue();
	Number numberValue();
	default Optional<Number> asNumber() { throw new UnsupportedOperationException(); }
	default Optional<Byte> asByte() { throw new UnsupportedOperationException(); }
	default Optional<Short> asShort() { throw new UnsupportedOperationException(); }
	default Optional<Integer> asInt() { throw new UnsupportedOperationException(); }
	default Optional<Long> asLong() { throw new UnsupportedOperationException(); }
	default Optional<Float> asFloat() { throw new UnsupportedOperationException(); }
	default Optional<Double> asDouble() { throw new UnsupportedOperationException(); }
	default Optional<Boolean> asBoolean() { throw new UnsupportedOperationException(); }
}
