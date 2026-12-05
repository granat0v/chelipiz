package net.minecraft.state.property;

import com.google.common.collect.ImmutableMap;
import net.minecraft.util.StringIdentifiable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public final class EnumProperty<T> extends Property<T> {
	private List<T> values;
	private Map<String, T> byName;
	private int[] enumOrdinalToPropertyOrdinal;
	public EnumProperty(String name, Class<T> type, List<T> values) { throw new UnsupportedOperationException(); }
	public List<T> getValues() { throw new UnsupportedOperationException(); }
	public Optional<T> parse(String name) { throw new UnsupportedOperationException(); }
	public String name(T value) { throw new UnsupportedOperationException(); }
	public int ordinal(T value) { throw new UnsupportedOperationException(); }
	public boolean equals(Object other) { throw new UnsupportedOperationException(); }
	public int computeHashCode() { throw new UnsupportedOperationException(); }
	public static <T extends Enum<T> & StringIdentifiable>EnumProperty<T> of(String name, Class<T> type) { throw new UnsupportedOperationException(); }
	public static <T extends Enum<T> & StringIdentifiable>EnumProperty<T> of(String name, Class<T> type, Predicate<T> filter) { throw new UnsupportedOperationException(); }
	public static <T extends Enum<T> & StringIdentifiable>EnumProperty<T> of(String name, Class<T> type, T... values) { throw new UnsupportedOperationException(); }
	public static <T extends Enum<T> & StringIdentifiable>EnumProperty<T> of(String name, Class<T> type, List<T> values) { throw new UnsupportedOperationException(); }
	public EnumProperty() {}
}
