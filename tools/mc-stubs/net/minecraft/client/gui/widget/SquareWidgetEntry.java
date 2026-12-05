package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public interface SquareWidgetEntry {
	default boolean isInside(int x, int y, int sideLength) { throw new UnsupportedOperationException(); }
	default boolean isLeft(int x, int y, int sideLength) { throw new UnsupportedOperationException(); }
	default boolean isRight(int x, int y, int sideLength) { throw new UnsupportedOperationException(); }
	default boolean isBottomRight(int x, int y, int sideLength) { throw new UnsupportedOperationException(); }
	default boolean isTopRight(int x, int y, int sideLength) { throw new UnsupportedOperationException(); }
	default boolean isBottomLeft(int x, int y, int sideLength) { throw new UnsupportedOperationException(); }
	default boolean isTopLeft(int x, int y, int sideLength) { throw new UnsupportedOperationException(); }
}
