package net.minecraft.stat;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Locale;

public interface StatFormatter {
	public static final DecimalFormat DECIMAL_FORMAT = null;
	public static final StatFormatter DEFAULT = null;
	public static final StatFormatter DIVIDE_BY_TEN = null;
	public static final StatFormatter DISTANCE = null;
	public static final StatFormatter TIME = null;
	String format(int value);
}
