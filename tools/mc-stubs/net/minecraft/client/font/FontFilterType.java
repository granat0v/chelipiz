package net.minecraft.client.font;

import com.mojang.serialization.Codec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.StringIdentifiable;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public enum FontFilterType implements StringIdentifiable {
	UNIFORM, JAPANESE_VARIANTS;
	FontFilterType() {}
	public static Codec<FontFilterType> CODEC;
	private String id;
	FontFilterType(String id) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public static class FilterMap {
		public static Codec<FontFilterType.FilterMap> CODEC;
		public static FontFilterType.FilterMap NO_FILTER;
		private Map<FontFilterType, Boolean> activeFilters;
		public FilterMap(Map<FontFilterType, Boolean> activeFilters) { throw new UnsupportedOperationException(); }
		public boolean isAllowed(Set<FontFilterType> activeFilters) { throw new UnsupportedOperationException(); }
		public FontFilterType.FilterMap apply(FontFilterType.FilterMap base) { throw new UnsupportedOperationException(); }
		public FilterMap() {}
	}
}
