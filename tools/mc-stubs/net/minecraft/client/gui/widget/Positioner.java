package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public interface Positioner {
	Positioner margin(int value);
	Positioner margin(int x, int y);
	Positioner margin(int left, int top, int right, int bottom);
	Positioner marginLeft(int marginLeft);
	Positioner marginTop(int marginTop);
	Positioner marginRight(int marginRight);
	Positioner marginBottom(int marginBottom);
	Positioner marginX(int marginX);
	Positioner marginY(int marginY);
	Positioner relative(float x, float y);
	Positioner relativeX(float relativeX);
	Positioner relativeY(float relativeY);
	default Positioner alignLeft() { throw new UnsupportedOperationException(); }
	default Positioner alignHorizontalCenter() { throw new UnsupportedOperationException(); }
	default Positioner alignRight() { throw new UnsupportedOperationException(); }
	default Positioner alignTop() { throw new UnsupportedOperationException(); }
	default Positioner alignVerticalCenter() { throw new UnsupportedOperationException(); }
	default Positioner alignBottom() { throw new UnsupportedOperationException(); }
	Positioner copy();
	Positioner.Impl toImpl();
	static Positioner create() { throw new UnsupportedOperationException(); }
	class Impl implements Positioner {
		public int marginLeft;
		public int marginTop;
		public int marginRight;
		public int marginBottom;
		public float relativeX;
		public float relativeY;
		public Impl() { throw new UnsupportedOperationException(); }
		public Impl(Positioner.Impl original) { throw new UnsupportedOperationException(); }
		public Positioner.Impl margin(int value) { throw new UnsupportedOperationException(); }
		public Positioner.Impl margin(int x, int y) { throw new UnsupportedOperationException(); }
		public Positioner.Impl margin(int left, int top, int right, int bottom) { throw new UnsupportedOperationException(); }
		public Positioner.Impl marginLeft(int value) { throw new UnsupportedOperationException(); }
		public Positioner.Impl marginTop(int value) { throw new UnsupportedOperationException(); }
		public Positioner.Impl marginRight(int value) { throw new UnsupportedOperationException(); }
		public Positioner.Impl marginBottom(int value) { throw new UnsupportedOperationException(); }
		public Positioner.Impl marginX(int value) { throw new UnsupportedOperationException(); }
		public Positioner.Impl marginY(int value) { throw new UnsupportedOperationException(); }
		public Positioner.Impl relative(float x, float y) { throw new UnsupportedOperationException(); }
		public Positioner.Impl relativeX(float value) { throw new UnsupportedOperationException(); }
		public Positioner.Impl relativeY(float value) { throw new UnsupportedOperationException(); }
		public Positioner.Impl copy() { throw new UnsupportedOperationException(); }
		public Positioner.Impl toImpl() { throw new UnsupportedOperationException(); }
	}
}
