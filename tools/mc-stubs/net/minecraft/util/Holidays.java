package net.minecraft.util;

import java.time.Month;
import java.time.MonthDay;
import java.time.ZonedDateTime;
import java.util.List;

public class Holidays {
	public static MonthDay HALLOWEEN;
	public static MonthDay CHRISTMAS_EVE;
	public static MonthDay NEW_YEARS_DAY;
	public static List<MonthDay> CHRISTMAS_PERIOD;
	public static MonthDay now() { throw new UnsupportedOperationException(); }
	public static boolean isHalloween() { throw new UnsupportedOperationException(); }
	public static boolean isAroundChristmas() { throw new UnsupportedOperationException(); }
}
