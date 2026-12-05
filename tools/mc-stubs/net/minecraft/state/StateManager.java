package net.minecraft.state;

import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSortedMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.Encoder;
import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import net.minecraft.state.property.Property;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StateManager<O, S> {
	static Pattern VALID_NAME_PATTERN;
	private O owner;
	private ImmutableSortedMap<String, Property<?>> properties;
	private ImmutableList<S> states;
	public StateManager(Function<O, S> defaultStateGetter, O owner, StateManager.Factory<O, S> factory, Map<String, Property<?>> propertiesMap) { throw new UnsupportedOperationException(); }
	private static <S extends State<?, S>, T extends Comparable<T>>MapCodec<S> addFieldToMapCodec(MapCodec<S> mapCodec, Supplier<S> defaultState, String key, Property<T> property) { throw new UnsupportedOperationException(); }
	public ImmutableList<S> getStates() { throw new UnsupportedOperationException(); }
	public S getDefaultState() { throw new UnsupportedOperationException(); }
	public O getOwner() { throw new UnsupportedOperationException(); }
	public Collection<Property<?>> getProperties() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public Property<?> getProperty(String name) { throw new UnsupportedOperationException(); }
	public static class Builder<O, S> {
		private O owner;
		private Map<String, Property<?>> namedProperties;
		public Builder(O owner) { throw new UnsupportedOperationException(); }
		public StateManager.Builder<O, S> add(Property<?>... properties) { throw new UnsupportedOperationException(); }
		private <T extends Comparable<T>>void validate(Property<T> property) { throw new UnsupportedOperationException(); }
		public StateManager<O, S> build(Function<O, S> defaultStateGetter, StateManager.Factory<O, S> factory) { throw new UnsupportedOperationException(); }
		public Builder() {}
	}
	public interface Factory<O, S> {
		S create(O owner, Reference2ObjectArrayMap<Property<?>, Comparable<?>> propertyMap, MapCodec<S> codec);
	}
	public StateManager() {}
}
