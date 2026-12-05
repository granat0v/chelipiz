package net.minecraft.util.collection;

import java.util.Locale;
import java.util.function.Consumer;

public class BoundedRegionArray<T> {
	private int minX;
	private int minZ;
	private int maxX;
	private int maxZ;
	private Object[] array;
	public static <T>BoundedRegionArray<T> create(int centerX, int centerZ, int radius, Getter<T> getter) { throw new UnsupportedOperationException(); }
	public BoundedRegionArray(int minX, int minZ, int maxX, int maxZ, Getter<T> getter) { throw new UnsupportedOperationException(); }
	public void forEach(Consumer<T> callback) { throw new UnsupportedOperationException(); }
	public T get(int x, int z) { throw new UnsupportedOperationException(); }
	public boolean isWithinBounds(int x, int z) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	private int toIndex(int x, int z) { throw new UnsupportedOperationException(); }
	public interface Getter<T> {
		T get(int x, int z);
	}
	public BoundedRegionArray() {}
}
