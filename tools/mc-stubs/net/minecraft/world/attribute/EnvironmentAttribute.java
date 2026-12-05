package net.minecraft.world.attribute;

import com.mojang.serialization.Codec;
import net.minecraft.registry.Registries;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.util.Objects;

public class EnvironmentAttribute<Value> {
	private EnvironmentAttributeType<Value> type;
	private Value defaultValue;
	private AttributeValidator<Value> validator;
	private boolean synced;
	private boolean positional;
	private boolean interpolated;
	public EnvironmentAttribute(EnvironmentAttributeType<Value> type, Value defaultValue, AttributeValidator<Value> validator, boolean synced, boolean positional, boolean interpolated) { throw new UnsupportedOperationException(); }
	public static <Value>Builder<Value> builder(EnvironmentAttributeType<Value> type) { throw new UnsupportedOperationException(); }
	public EnvironmentAttributeType<Value> getType() { throw new UnsupportedOperationException(); }
	public Value getDefaultValue() { throw new UnsupportedOperationException(); }
	public Codec<Value> getCodec() { throw new UnsupportedOperationException(); }
	public Value clamp(Value value) { throw new UnsupportedOperationException(); }
	public boolean isSynced() { throw new UnsupportedOperationException(); }
	public boolean isPositional() { throw new UnsupportedOperationException(); }
	public boolean isInterpolated() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public static class Builder<Value> {
		private EnvironmentAttributeType<Value> type;
		private Value defaultValue;
		private AttributeValidator<Value> validator;
		private boolean synced;
		private boolean positional;
		private boolean interpolated;
		public Builder(EnvironmentAttributeType<Value> type) { throw new UnsupportedOperationException(); }
		public Builder<Value> defaultValue(Value defaultValue) { throw new UnsupportedOperationException(); }
		public Builder<Value> validator(AttributeValidator<Value> validator) { throw new UnsupportedOperationException(); }
		public Builder<Value> synced() { throw new UnsupportedOperationException(); }
		public Builder<Value> global() { throw new UnsupportedOperationException(); }
		public Builder<Value> interpolated() { throw new UnsupportedOperationException(); }
		public EnvironmentAttribute<Value> build() { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public EnvironmentAttribute() {}
}
