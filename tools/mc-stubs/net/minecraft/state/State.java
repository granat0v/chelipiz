package net.minecraft.state;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import net.minecraft.state.property.Property;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public abstract class State<O, S> {
	public static String NAME;
	public static String PROPERTIES;
	private static Function<Map.Entry<Property<?>, Comparable<?>>, String> PROPERTY_MAP_PRINTER;
	protected O owner;
	private Reference2ObjectArrayMap<Property<?>, Comparable<?>> propertyMap;
	private Map<Property<?>, S[]> withMap;
	protected MapCodec<S> codec;
	public State(O owner, Reference2ObjectArrayMap<Property<?>, Comparable<?>> propertyMap, MapCodec<S> codec) { throw new UnsupportedOperationException(); }
	public <T extends Comparable<T>>S cycle(Property<T> property) { throw new UnsupportedOperationException(); }
	protected static <T>T getNext(java.util.List<T> values, T value) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public final boolean equals(Object object) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public Collection<Property<?>> getProperties() { throw new UnsupportedOperationException(); }
	public boolean contains(Property<?> property) { throw new UnsupportedOperationException(); }
	public <T extends Comparable<T>>T get(Property<T> property) { throw new UnsupportedOperationException(); }
	public <T extends Comparable<T>>Optional<T> getOrEmpty(Property<T> property) { throw new UnsupportedOperationException(); }
	public <T extends Comparable<T>>T get(Property<T> property, T fallback) { throw new UnsupportedOperationException(); }
	private <T extends Comparable<T>>T getNullable(Property<T> property) { throw new UnsupportedOperationException(); }
	public <T extends Comparable<T>, V extends T>S with(Property<T> property, V value) { throw new UnsupportedOperationException(); }
	public <T extends Comparable<T>, V extends T>S withIfExists(Property<T> property, V value) { throw new UnsupportedOperationException(); }
	private <T extends Comparable<T>, V extends T>S withInternal(Property<T> property, V newValue, Comparable<?> oldValue) { throw new UnsupportedOperationException(); }
	public void createWithMap(Map<Map<Property<?>, Comparable<?>>, S> states) { throw new UnsupportedOperationException(); }
	private Map<Property<?>, Comparable<?>> toMapWith(Property<?> property, Comparable<?> value) { throw new UnsupportedOperationException(); }
	public Map<Property<?>, Comparable<?>> getEntries() { throw new UnsupportedOperationException(); }
	protected static <O, S extends State<O, S>>Codec<S> createCodec(Codec<O> ownerCodec, Function<O, S> ownerToStateFunction) { throw new UnsupportedOperationException(); }
	private static <T extends Comparable<T>>String nameValue(Property<T> property, Comparable<?> value) { throw new UnsupportedOperationException(); }
	public State() {}
}
