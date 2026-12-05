package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Util;
import net.minecraft.util.math.Divider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

public class AxisGridWidget extends WrapperWidget {
	private AxisGridWidget.DisplayAxis axis;
	private List<AxisGridWidget.Element> elements;
	private Positioner mainPositioner;
	public AxisGridWidget(int width, int height, AxisGridWidget.DisplayAxis axis) { throw new UnsupportedOperationException(); }
	public AxisGridWidget(int x, int y, int width, int height, AxisGridWidget.DisplayAxis axis) { throw new UnsupportedOperationException(); }
	public void refreshPositions() { throw new UnsupportedOperationException(); }
	public void forEachElement(Consumer<Widget> consumer) { throw new UnsupportedOperationException(); }
	public Positioner copyPositioner() { throw new UnsupportedOperationException(); }
	public Positioner getMainPositioner() { throw new UnsupportedOperationException(); }
	public <T extends Widget>T add(T widget) { throw new UnsupportedOperationException(); }
	public <T extends Widget>T add(T widget, Positioner positioner) { throw new UnsupportedOperationException(); }
	public <T extends Widget>T add(T widget, Consumer<Positioner> callback) { throw new UnsupportedOperationException(); }
	public enum DisplayAxis {
		HORIZONTAL, VERTICAL;
		int getSameAxisLength(Widget widget) { throw new UnsupportedOperationException(); }
		int getSameAxisLength(AxisGridWidget.Element element) { throw new UnsupportedOperationException(); }
		int getOtherAxisLength(Widget widget) { throw new UnsupportedOperationException(); }
		int getOtherAxisLength(AxisGridWidget.Element element) { throw new UnsupportedOperationException(); }
		void setSameAxisCoordinate(AxisGridWidget.Element element, int position) { throw new UnsupportedOperationException(); }
		void setOtherAxisCoordinate(AxisGridWidget.Element element, int origin, int size) { throw new UnsupportedOperationException(); }
		int getSameAxisCoordinate(Widget widget) { throw new UnsupportedOperationException(); }
		int getOtherAxisCoordinate(Widget widget) { throw new UnsupportedOperationException(); }
	}
	static class Element extends WrapperWidget.WrappedElement {
		public Element(Widget widget, Positioner positioner) { throw new UnsupportedOperationException(); }
		public Element() {}
	}
	public AxisGridWidget() {}
}
