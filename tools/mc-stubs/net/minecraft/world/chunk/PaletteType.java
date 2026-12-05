package net.minecraft.world.chunk;

import java.util.List;

public interface PaletteType {
	boolean shouldRepack();
	int bitsInMemory();
	int bitsInStorage();
	<T>Palette<T> createPalette(PaletteProvider<T> provider, List<T> values);
	record Dynamic(int bitsInMemory, int bitsInStorage) implements PaletteType {
		public boolean shouldRepack() { throw new UnsupportedOperationException(); }
		public <T>Palette<T> createPalette(PaletteProvider<T> provider, List<T> values) { throw new UnsupportedOperationException(); }
	}
	record Static(Palette.Factory factory, int bits) implements PaletteType {
		public boolean shouldRepack() { throw new UnsupportedOperationException(); }
		public <T>Palette<T> createPalette(PaletteProvider<T> provider, List<T> values) { throw new UnsupportedOperationException(); }
		public int bitsInMemory() { throw new UnsupportedOperationException(); }
		public int bitsInStorage() { throw new UnsupportedOperationException(); }
	}
}
