package net.minecraft.client.data;

import com.google.common.collect.ImmutableList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.state.property.Property;
import net.minecraft.util.Util;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public record PropertiesMap(List<Property.Value<?>> values) {
	public static PropertiesMap EMPTY;
	private static Comparator<Property.Value<?>> COMPARATOR;
	public PropertiesMap withValue(Property.Value<?> value) { throw new UnsupportedOperationException(); }
	public PropertiesMap copyOf(PropertiesMap propertiesMap) { throw new UnsupportedOperationException(); }
	public static PropertiesMap withValues(Property.Value<?>... values) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
}
