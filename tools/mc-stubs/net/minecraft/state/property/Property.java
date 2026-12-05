package net.minecraft.state.property;

import com.google.common.base.MoreObjects;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import net.minecraft.state.State;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public abstract class Property<T> {
	private Class<T> type;
	private String name;
	private Integer hashCodeCache;
	private Codec<T> codec;
	private Codec<Property.Value<T>> valueCodec;
	public Property(String name, Class<T> type) { throw new UnsupportedOperationException(); }
	public Property.Value<T> createValue(T value) { throw new UnsupportedOperationException(); }
	public Property.Value<T> createValue(State<?, ?> state) { throw new UnsupportedOperationException(); }
	public Stream<Property.Value<T>> stream() { throw new UnsupportedOperationException(); }
	public Codec<T> getCodec() { throw new UnsupportedOperationException(); }
	public Codec<Property.Value<T>> getValueCodec() { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public Class<T> getType() { throw new UnsupportedOperationException(); }
	public abstract List<T> getValues();
	public abstract String name(T value);
	public abstract Optional<T> parse(String name);
	public abstract int ordinal(T value);
	public String toString() { throw new UnsupportedOperationException(); }
	public boolean equals(Object other) { throw new UnsupportedOperationException(); }
	public final int hashCode() { throw new UnsupportedOperationException(); }
	public int computeHashCode() { throw new UnsupportedOperationException(); }
	public <U, S extends State<?, S>>DataResult<S> parse(DynamicOps<U> ops, S state, U input) { throw new UnsupportedOperationException(); }
	public record Value<T>(Property<T> property, T value) {
		public String toString() { throw new UnsupportedOperationException(); }
	}
	public Property() {}
}
