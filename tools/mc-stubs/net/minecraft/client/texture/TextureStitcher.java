package net.minecraft.client.texture;

import com.google.common.collect.ImmutableList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TextureStitcher<T> {
	private static Comparator<Holder<?>> COMPARATOR;
	private int mipLevel;
	private List<Holder<T>> holders;
	private List<Slot<T>> slots;
	private int width;
	private int height;
	private int maxWidth;
	private int maxHeight;
	private int padding;
	public TextureStitcher(int maxWidth, int maxHeight, int mipLevel, int anisotropy) { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public void add(T info) { throw new UnsupportedOperationException(); }
	public void stitch() { throw new UnsupportedOperationException(); }
	public void getStitchedSprites(SpriteConsumer<T> consumer) { throw new UnsupportedOperationException(); }
	private static int applyMipLevel(int size, int mipLevel) { throw new UnsupportedOperationException(); }
	private boolean fit(Holder<T> holder) { throw new UnsupportedOperationException(); }
	private boolean growAndFit(Holder<T> holder) { throw new UnsupportedOperationException(); }
	record Holder<T>(T sprite, int width, int height) {
	}
	public static class Slot<T> {
		private int x;
		private int y;
		private int width;
		private int height;
		private List<Slot<T>> subSlots;
		private Holder<T> texture;
		public Slot(int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
		public int getX() { throw new UnsupportedOperationException(); }
		public int getY() { throw new UnsupportedOperationException(); }
		public boolean fit(Holder<T> holder) { throw new UnsupportedOperationException(); }
		public void addAllFilledSlots(SpriteConsumer<T> consumer, int padding) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public Slot() {}
	}
	public interface SpriteConsumer<T> {
		void load(T info, int x, int y, int padding);
	}
	public interface Stitchable {
		int getWidth();
		int getHeight();
		Identifier getId();
	}
	public TextureStitcher() {}
}
