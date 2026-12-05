package net.minecraft.block;

import com.google.common.base.Preconditions;
import net.minecraft.util.math.ColorHelper;
import org.jspecify.annotations.Nullable;

public class MapColor {
	private static MapColor[] COLORS;
	public static MapColor CLEAR;
	public static MapColor PALE_GREEN;
	public static MapColor PALE_YELLOW;
	public static MapColor WHITE_GRAY;
	public static MapColor BRIGHT_RED;
	public static MapColor PALE_PURPLE;
	public static MapColor IRON_GRAY;
	public static MapColor DARK_GREEN;
	public static MapColor WHITE;
	public static MapColor LIGHT_BLUE_GRAY;
	public static MapColor DIRT_BROWN;
	public static MapColor STONE_GRAY;
	public static MapColor WATER_BLUE;
	public static MapColor OAK_TAN;
	public static MapColor OFF_WHITE;
	public static MapColor ORANGE;
	public static MapColor MAGENTA;
	public static MapColor LIGHT_BLUE;
	public static MapColor YELLOW;
	public static MapColor LIME;
	public static MapColor PINK;
	public static MapColor GRAY;
	public static MapColor LIGHT_GRAY;
	public static MapColor CYAN;
	public static MapColor PURPLE;
	public static MapColor BLUE;
	public static MapColor BROWN;
	public static MapColor GREEN;
	public static MapColor RED;
	public static MapColor BLACK;
	public static MapColor GOLD;
	public static MapColor DIAMOND_BLUE;
	public static MapColor LAPIS_BLUE;
	public static MapColor EMERALD_GREEN;
	public static MapColor SPRUCE_BROWN;
	public static MapColor DARK_RED;
	public static MapColor TERRACOTTA_WHITE;
	public static MapColor TERRACOTTA_ORANGE;
	public static MapColor TERRACOTTA_MAGENTA;
	public static MapColor TERRACOTTA_LIGHT_BLUE;
	public static MapColor TERRACOTTA_YELLOW;
	public static MapColor TERRACOTTA_LIME;
	public static MapColor TERRACOTTA_PINK;
	public static MapColor TERRACOTTA_GRAY;
	public static MapColor TERRACOTTA_LIGHT_GRAY;
	public static MapColor TERRACOTTA_CYAN;
	public static MapColor TERRACOTTA_PURPLE;
	public static MapColor TERRACOTTA_BLUE;
	public static MapColor TERRACOTTA_BROWN;
	public static MapColor TERRACOTTA_GREEN;
	public static MapColor TERRACOTTA_RED;
	public static MapColor TERRACOTTA_BLACK;
	public static MapColor DULL_RED;
	public static MapColor DULL_PINK;
	public static MapColor DARK_CRIMSON;
	public static MapColor TEAL;
	public static MapColor DARK_AQUA;
	public static MapColor DARK_DULL_PINK;
	public static MapColor BRIGHT_TEAL;
	public static MapColor DEEPSLATE_GRAY;
	public static MapColor RAW_IRON_PINK;
	public static MapColor LICHEN_GREEN;
	public int color;
	public int id;
	public MapColor(int id, int color) { throw new UnsupportedOperationException(); }
	public int getRenderColor(MapColor.Brightness brightness) { throw new UnsupportedOperationException(); }
	public static MapColor get(int id) { throw new UnsupportedOperationException(); }
	private static MapColor getUnchecked(int id) { throw new UnsupportedOperationException(); }
	public static int getRenderColor(int colorByte) { throw new UnsupportedOperationException(); }
	public byte getRenderColorByte(MapColor.Brightness brightness) { throw new UnsupportedOperationException(); }
	public enum Brightness {
		LOW, NORMAL, HIGH, LOWEST;
		Brightness() {}
		private static MapColor.Brightness[] VALUES;
		public int id;
		public int brightness;
		Brightness(int id, int brightness) { throw new UnsupportedOperationException(); }
		public static MapColor.Brightness validateAndGet(int id) { throw new UnsupportedOperationException(); }
		static MapColor.Brightness get(int id) { throw new UnsupportedOperationException(); }
	}
	public MapColor() {}
}
