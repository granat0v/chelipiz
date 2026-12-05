package net.minecraft.client.util;

import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.DyeColor;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class ColorLerper {
	public static DyeColor[] RAINBOW_COLORS;
	public static int lerpColor(Type type, float step) { throw new UnsupportedOperationException(); }
	static int getArgb(DyeColor color, float multiplier) { throw new UnsupportedOperationException(); }
	public enum Type {
		SHEEP, MUSIC_NOTE;
		Type() {}
		public int colorDuration;
		public DyeColor[] colors;
		private Map<DyeColor, Integer> colorToArgb;
		Type(int colorDuration, DyeColor[] colors, float multiplier) { throw new UnsupportedOperationException(); }
		public int getArgb(DyeColor color) { throw new UnsupportedOperationException(); }
	}
}
