package net.minecraft.client.gui;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.navigation.NavigationAxis;
import net.minecraft.client.gui.navigation.NavigationDirection;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix3x2fc;
import org.joml.Vector2f;
import org.jspecify.annotations.Nullable;

public record ScreenRect(ScreenPos position, int width, int height) {
	private static ScreenRect EMPTY;
	public static ScreenRect empty() { throw new UnsupportedOperationException(); }
	public static ScreenRect of(NavigationAxis axis, int sameAxisCoord, int otherAxisCoord, int sameAxisLength, int otherAxisLength) { throw new UnsupportedOperationException(); }
	public ScreenRect add(NavigationDirection direction) { throw new UnsupportedOperationException(); }
	public int getLength(NavigationAxis axis) { throw new UnsupportedOperationException(); }
	public int getBoundingCoordinate(NavigationDirection direction) { throw new UnsupportedOperationException(); }
	public ScreenRect getBorder(NavigationDirection direction) { throw new UnsupportedOperationException(); }
	public boolean overlaps(ScreenRect other) { throw new UnsupportedOperationException(); }
	public boolean overlaps(ScreenRect other, NavigationAxis axis) { throw new UnsupportedOperationException(); }
	public int getCenter(NavigationAxis axis) { throw new UnsupportedOperationException(); }
	public ScreenRect intersection(ScreenRect other) { throw new UnsupportedOperationException(); }
	public boolean intersects(ScreenRect other) { throw new UnsupportedOperationException(); }
	public boolean contains(ScreenRect other) { throw new UnsupportedOperationException(); }
	public int getTop() { throw new UnsupportedOperationException(); }
	public int getBottom() { throw new UnsupportedOperationException(); }
	public int getLeft() { throw new UnsupportedOperationException(); }
	public int getRight() { throw new UnsupportedOperationException(); }
	public boolean contains(int x, int y) { throw new UnsupportedOperationException(); }
	public ScreenRect transform(Matrix3x2fc matrix) { throw new UnsupportedOperationException(); }
	public ScreenRect transformEachVertex(Matrix3x2fc matrix) { throw new UnsupportedOperationException(); }
}
