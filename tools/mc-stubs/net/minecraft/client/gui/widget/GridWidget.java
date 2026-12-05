package net.minecraft.client.gui.widget;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Util;
import net.minecraft.util.math.Divider;
import net.minecraft.util.math.MathHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class GridWidget extends WrapperWidget {
	private List<Widget> children;
	private List<GridWidget.Element> grids;
	private Positioner mainPositioner;
	private int rowSpacing;
	private int columnSpacing;
	public GridWidget() { throw new UnsupportedOperationException(); }
	public GridWidget(int x, int y) { throw new UnsupportedOperationException(); }
	public void refreshPositions() { throw new UnsupportedOperationException(); }
	public <T extends Widget>T add(T widget, int row, int column) { throw new UnsupportedOperationException(); }
	public <T extends Widget>T add(T widget, int row, int column, Positioner positioner) { throw new UnsupportedOperationException(); }
	public <T extends Widget>T add(T widget, int row, int column, Consumer<Positioner> callback) { throw new UnsupportedOperationException(); }
	public <T extends Widget>T add(T widget, int row, int column, int occupiedRows, int occupiedColumns) { throw new UnsupportedOperationException(); }
	public <T extends Widget>T add(T widget, int row, int column, int occupiedRows, int occupiedColumns, Positioner positioner) { throw new UnsupportedOperationException(); }
	public <T extends Widget>T add(T widget, int row, int column, int occupiedRows, int occupiedColumns, Consumer<Positioner> callback) { throw new UnsupportedOperationException(); }
	public GridWidget setColumnSpacing(int columnSpacing) { throw new UnsupportedOperationException(); }
	public GridWidget setRowSpacing(int rowSpacing) { throw new UnsupportedOperationException(); }
	public GridWidget setSpacing(int spacing) { throw new UnsupportedOperationException(); }
	public void forEachElement(Consumer<Widget> consumer) { throw new UnsupportedOperationException(); }
	public Positioner copyPositioner() { throw new UnsupportedOperationException(); }
	public Positioner getMainPositioner() { throw new UnsupportedOperationException(); }
	public GridWidget.Adder createAdder(int columns) { throw new UnsupportedOperationException(); }
	public final class Adder {
		private int columns;
		private int totalOccupiedColumns;
		public Adder(int columns) { throw new UnsupportedOperationException(); }
		public <T extends Widget>T add(T widget) { throw new UnsupportedOperationException(); }
		public <T extends Widget>T add(T widget, int occupiedColumns) { throw new UnsupportedOperationException(); }
		public <T extends Widget>T add(T widget, Positioner positioner) { throw new UnsupportedOperationException(); }
		public <T extends Widget>T add(T widget, int occupiedColumns, Positioner positioner) { throw new UnsupportedOperationException(); }
		public GridWidget getGridWidget() { throw new UnsupportedOperationException(); }
		public Positioner copyPositioner() { throw new UnsupportedOperationException(); }
		public Positioner getMainPositioner() { throw new UnsupportedOperationException(); }
		public Adder() {}
	}
	static class Element extends WrapperWidget.WrappedElement {
		public int row;
		public int column;
		public int occupiedRows;
		public int occupiedColumns;
		public Element(Widget widget, int row, int column, int occupiedRows, int occupiedColumns, Positioner positioner) { throw new UnsupportedOperationException(); }
		public int getRowEnd() { throw new UnsupportedOperationException(); }
		public int getColumnEnd() { throw new UnsupportedOperationException(); }
		public Element() {}
	}
}
