package net.minecraft.client.data;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jspecify.annotations.Nullable;

public final class TextureKey {
	public static TextureKey ALL;
	public static TextureKey TEXTURE;
	public static TextureKey PARTICLE;
	public static TextureKey END;
	public static TextureKey BOTTOM;
	public static TextureKey TOP;
	public static TextureKey FRONT;
	public static TextureKey BACK;
	public static TextureKey SIDE;
	public static TextureKey NORTH;
	public static TextureKey SOUTH;
	public static TextureKey EAST;
	public static TextureKey WEST;
	public static TextureKey UP;
	public static TextureKey DOWN;
	public static TextureKey CROSS;
	public static TextureKey CROSS_EMISSIVE;
	public static TextureKey PLANT;
	public static TextureKey WALL;
	public static TextureKey RAIL;
	public static TextureKey WOOL;
	public static TextureKey PATTERN;
	public static TextureKey PANE;
	public static TextureKey EDGE;
	public static TextureKey FAN;
	public static TextureKey STEM;
	public static TextureKey UPPERSTEM;
	public static TextureKey CROP;
	public static TextureKey DIRT;
	public static TextureKey FIRE;
	public static TextureKey LANTERN;
	public static TextureKey PLATFORM;
	public static TextureKey UNSTICKY;
	public static TextureKey TORCH;
	public static TextureKey LAYER0;
	public static TextureKey LAYER1;
	public static TextureKey LAYER2;
	public static TextureKey LIT_LOG;
	public static TextureKey CANDLE;
	public static TextureKey INSIDE;
	public static TextureKey CONTENT;
	public static TextureKey INNER_TOP;
	public static TextureKey FLOWERBED;
	public static TextureKey TENTACLES;
	public static TextureKey BARS;
	private String name;
	private TextureKey parent;
	public static TextureKey of(String name) { throw new UnsupportedOperationException(); }
	public static TextureKey of(String name, TextureKey parent) { throw new UnsupportedOperationException(); }
	public TextureKey(String name, TextureKey parent) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public TextureKey getParent() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public TextureKey() {}
}
