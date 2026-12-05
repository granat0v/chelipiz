package net.minecraft.screen;

public abstract class Property {
	private int previousValue;
	public static Property create(PropertyDelegate delegate, int index) { throw new UnsupportedOperationException(); }
	public static Property create(int[] array, int index) { throw new UnsupportedOperationException(); }
	public static Property create() { throw new UnsupportedOperationException(); }
	public abstract int get();
	public abstract void set(int value);
	public boolean hasChanged() { throw new UnsupportedOperationException(); }
}
