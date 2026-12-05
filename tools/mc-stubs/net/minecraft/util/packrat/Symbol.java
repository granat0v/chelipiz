package net.minecraft.util.packrat;

public record Symbol<T>(String name) {
	public String toString() { throw new UnsupportedOperationException(); }
	public static <T>Symbol<T> of(String name) { throw new UnsupportedOperationException(); }
}
