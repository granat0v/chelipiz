package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class SimplePositioningWidget extends WrapperWidget {
	private List<SimplePositioningWidget.Element> elements;
	private int minWidth;
	private int minHeight;
	private Positioner mainPositioner;
	public SimplePositioningWidget() { throw new UnsupportedOperationException(); }
	public SimplePositioningWidget(int width, int height) { throw new UnsupportedOperationException(); }
	public SimplePositioningWidget(int x, int y, int width, int height) { throw new UnsupportedOperationException(); }
	public SimplePositioningWidget setDimensions(int minWidth, int minHeight) { throw new UnsupportedOperationException(); }
	public SimplePositioningWidget setMinHeight(int minHeight) { throw new UnsupportedOperationException(); }
	public SimplePositioningWidget setMinWidth(int minWidth) { throw new UnsupportedOperationException(); }
	public Positioner copyPositioner() { throw new UnsupportedOperationException(); }
	public Positioner getMainPositioner() { throw new UnsupportedOperationException(); }
	public void refreshPositions() { throw new UnsupportedOperationException(); }
	public <T extends Widget>T add(T widget) { throw new UnsupportedOperationException(); }
	public <T extends Widget>T add(T widget, Positioner positioner) { throw new UnsupportedOperationException(); }
	public <T extends Widget>T add(T widget, Consumer<Positioner> callback) { throw new UnsupportedOperationException(); }
	public void forEachElement(Consumer<Widget> consumer) { throw new UnsupportedOperationException(); }
	public static void setPos(Widget widget, int left, int top, int right, int bottom) { throw new UnsupportedOperationException(); }
	public static void setPos(Widget widget, ScreenRect rect) { throw new UnsupportedOperationException(); }
	public static void setPos(Widget widget, ScreenRect rect, float relativeX, float relativeY) { throw new UnsupportedOperationException(); }
	public static void setPos(Widget widget, int left, int top, int right, int bottom, float relativeX, float relativeY) { throw new UnsupportedOperationException(); }
	public static void setPos(int low, int high, int length, Consumer<Integer> setter, float relative) { throw new UnsupportedOperationException(); }
	static class Element extends WrapperWidget.WrappedElement {
		public Element(Widget widget, Positioner positioner) { throw new UnsupportedOperationException(); }
		public Element() {}
	}
}
