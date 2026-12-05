package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.util.function.Consumer;

public class EmptyWidget implements Widget {
	private int x;
	private int y;
	private int width;
	private int height;
	public EmptyWidget(int width, int height) { throw new UnsupportedOperationException(); }
	public EmptyWidget(int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
	public static EmptyWidget ofWidth(int width) { throw new UnsupportedOperationException(); }
	public static EmptyWidget ofHeight(int height) { throw new UnsupportedOperationException(); }
	public void setX(int x) { throw new UnsupportedOperationException(); }
	public void setY(int y) { throw new UnsupportedOperationException(); }
	public int getX() { throw new UnsupportedOperationException(); }
	public int getY() { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public void forEachChild(Consumer<ClickableWidget> consumer) { throw new UnsupportedOperationException(); }
	public EmptyWidget() {}
}
