package net.minecraft.client.realms;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.util.Locale;

public enum SizeUnit {
	B, KB, MB, GB;
	private static int BASE;
	private static String SIZE_PREFIXES;
	public static SizeUnit getLargestUnit(long bytes) { throw new UnsupportedOperationException(); }
	public static double convertToUnit(long bytes, SizeUnit unit) { throw new UnsupportedOperationException(); }
	public static String getUserFriendlyString(long bytes) { throw new UnsupportedOperationException(); }
	public static String humanReadableSize(long bytes, SizeUnit unit) { throw new UnsupportedOperationException(); }
}
