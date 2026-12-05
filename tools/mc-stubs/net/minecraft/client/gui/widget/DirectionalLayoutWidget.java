package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Util;
import java.util.function.Consumer;

public class DirectionalLayoutWidget implements LayoutWidget {
	private GridWidget grid;
	private DirectionalLayoutWidget.DisplayAxis axis;
	private int currentIndex;
	public DirectionalLayoutWidget(DirectionalLayoutWidget.DisplayAxis axis) { throw new UnsupportedOperationException(); }
	public DirectionalLayoutWidget(int x, int y, DirectionalLayoutWidget.DisplayAxis axis) { throw new UnsupportedOperationException(); }
	public DirectionalLayoutWidget spacing(int spacing) { throw new UnsupportedOperationException(); }
	public Positioner copyPositioner() { throw new UnsupportedOperationException(); }
	public Positioner getMainPositioner() { throw new UnsupportedOperationException(); }
	public <T extends Widget>T add(T widget, Positioner positioner) { throw new UnsupportedOperationException(); }
	public <T extends Widget>T add(T widget) { throw new UnsupportedOperationException(); }
	public <T extends Widget>T add(T widget, Consumer<Positioner> callback) { throw new UnsupportedOperationException(); }
	public void forEachElement(Consumer<Widget> consumer) { throw new UnsupportedOperationException(); }
	public void refreshPositions() { throw new UnsupportedOperationException(); }
	public int getWidth() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public void setX(int x) { throw new UnsupportedOperationException(); }
	public void setY(int y) { throw new UnsupportedOperationException(); }
	public int getX() { throw new UnsupportedOperationException(); }
	public int getY() { throw new UnsupportedOperationException(); }
	public static DirectionalLayoutWidget vertical() { throw new UnsupportedOperationException(); }
	public static DirectionalLayoutWidget horizontal() { throw new UnsupportedOperationException(); }
	public static enum DisplayAxis {
		HORIZONTAL, VERTICAL;
		void setSpacing(GridWidget grid, int spacing) { throw new UnsupportedOperationException(); }
		public <T extends Widget>T add(GridWidget grid, T widget, int index, Positioner positioner) { throw new UnsupportedOperationException(); }
	}
	public DirectionalLayoutWidget() {}
}
