package net.minecraft;

public record SaveVersion(int id, String series) {
	public static String MAIN_SERIES;
	public boolean isNotMainSeries() { throw new UnsupportedOperationException(); }
	public boolean isAvailableTo(SaveVersion other) { throw new UnsupportedOperationException(); }
}
