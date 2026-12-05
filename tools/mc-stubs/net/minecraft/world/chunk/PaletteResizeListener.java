package net.minecraft.world.chunk;

public interface PaletteResizeListener<T> {
	int onResize(int newBits, T object);
	static <T>PaletteResizeListener<T> throwing() { throw new UnsupportedOperationException(); }
}
