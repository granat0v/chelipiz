package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.MathHelper;

public abstract class WrapperWidget implements LayoutWidget {
	private int x;
	private int y;
	protected int width;
	protected int height;
	public WrapperWidget(int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
	public void setX(int x) { throw new UnsupportedOperationException(); }
	public void setY(int y) { throw new UnsupportedOperationException(); }
	public int getX() { throw new UnsupportedOperationException(); }
	public int getY() { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	protected abstract static class WrappedElement {
		public Widget widget;
		public Positioner.Impl positioner;
		public WrappedElement(Widget widget, Positioner positioner) { throw new UnsupportedOperationException(); }
		public int getHeight() { throw new UnsupportedOperationException(); }
		public int getWidth() { throw new UnsupportedOperationException(); }
		public void setX(int left, int right) { throw new UnsupportedOperationException(); }
		public void setY(int top, int bottom) { throw new UnsupportedOperationException(); }
		public WrappedElement() {}
	}
	public WrapperWidget() {}
}
